// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jz6 extends vb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public hz6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ lz6 x;

    public jz6(lz6 lz6Var) {
        this.x = lz6Var;
        Context context = lz6Var.H;
        this.d = LayoutInflater.from(context);
        this.e = v3i.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = v3i.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = v3i.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = v3i.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        this.x.P.values().remove(rc9Var);
    }

    public final void D(int i, View view) {
        jy6 jy6Var = new jy6(i, view.getLayoutParams().height, view, (byte) 1);
        jy6Var.setAnimationListener(new ff(this, (byte) 2));
        jy6Var.setDuration(this.s);
        jy6Var.setInterpolator(this.w);
        view.startAnimation(jy6Var);
    }

    public final Drawable E(xz6 xz6Var) {
        Uri uri = xz6Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = xz6Var.n;
        return i != 1 ? i != 2 ? xz6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        nz6 nz6Var;
        lz6 lz6Var = this.x;
        ArrayList arrayList = lz6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = lz6Var.w;
        ArrayList arrayList3 = new ArrayList();
        wz6 wz6Var = lz6Var.r.a;
        zz6.b();
        for (xz6 xz6Var : DesugarCollections.unmodifiableList(wz6Var.b)) {
            ej4 b = lz6Var.r.b(xz6Var);
            if (b != null && (nz6Var = (nz6) b.b) != null && nz6Var.d) {
                arrayList3.add(xz6Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        lz6 lz6Var = this.x;
        ArrayList arrayList2 = lz6Var.x;
        Context context = lz6Var.H;
        ArrayList arrayList3 = lz6Var.w;
        this.r = new hz6(lz6Var.r, 1);
        ArrayList arrayList4 = lz6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new hz6(lz6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new hz6((xz6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                xz6 xz6Var = (xz6) obj2;
                if (!arrayList4.contains(xz6Var)) {
                    if (!z2) {
                        lz6Var.r.getClass();
                        oz6 a = xz6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new hz6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new hz6(xz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                xz6 xz6Var2 = (xz6) obj3;
                xz6 xz6Var3 = lz6Var.r;
                if (xz6Var3 != xz6Var2) {
                    if (!z) {
                        xz6Var3.getClass();
                        oz6 a2 = xz6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new hz6(k, 2));
                        z = true;
                    }
                    arrayList.add(new hz6(xz6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // vb9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // vb9
    public final int d(int i) {
        hz6 hz6Var;
        if (i == 0) {
            hz6Var = this.r;
        } else {
            hz6Var = (hz6) this.c.get(i - 1);
        }
        return hz6Var.b;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        ej4 b;
        nz6 nz6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (hz6) arrayList.get(i - 1)).b;
        boolean z = true;
        hz6 hz6Var = i == 0 ? this.r : (hz6) arrayList.get(i - 1);
        lz6 lz6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            lz6Var.P.put(((xz6) hz6Var.a).c, (dz6) rc9Var);
            fz6 fz6Var = (fz6) rc9Var;
            View view = fz6Var.a;
            lz6 lz6Var2 = fz6Var.B.x;
            if (lz6Var2.m0 && DesugarCollections.unmodifiableList(lz6Var2.r.v).size() > 1) {
                i2 = fz6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            xz6 xz6Var = (xz6) hz6Var.a;
            fz6Var.t(xz6Var);
            fz6Var.z.setText(xz6Var.d);
            return;
        }
        if (b2 == 2) {
            ((gz6) rc9Var).v.setText(hz6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                une.a();
                return;
            }
            ez6 ez6Var = (ez6) rc9Var;
            View view2 = ez6Var.v;
            xz6 xz6Var2 = (xz6) hz6Var.a;
            ez6Var.A = xz6Var2;
            ImageView imageView = ez6Var.w;
            imageView.setVisibility(0);
            ez6Var.x.setVisibility(4);
            jz6 jz6Var = ez6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(jz6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == xz6Var2) ? ez6Var.z : 1.0f);
            view2.setOnClickListener(new i6(ez6Var, (byte) 12));
            imageView.setImageDrawable(jz6Var.E(xz6Var2));
            ez6Var.y.setText(xz6Var2.d);
            return;
        }
        lz6Var.P.put(((xz6) hz6Var.a).c, (dz6) rc9Var);
        iz6 iz6Var = (iz6) rc9Var;
        float f = iz6Var.F;
        i6 i6Var = iz6Var.H;
        ImageView imageView2 = iz6Var.A;
        View view3 = iz6Var.z;
        CheckBox checkBox = iz6Var.E;
        xz6 xz6Var3 = (xz6) hz6Var.a;
        jz6 jz6Var2 = iz6Var.I;
        lz6 lz6Var3 = jz6Var2.x;
        if (xz6Var3 == lz6Var3.r && DesugarCollections.unmodifiableList(xz6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(xz6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xz6 xz6Var4 = (xz6) it.next();
                if (!lz6Var3.w.contains(xz6Var4)) {
                    xz6Var3 = xz6Var4;
                    break;
                }
            }
        }
        iz6Var.t(xz6Var3);
        imageView2.setImageDrawable(jz6Var2.E(xz6Var3));
        iz6Var.C.setText(xz6Var3.d);
        checkBox.setVisibility(0);
        boolean v = iz6Var.v(xz6Var3);
        boolean z2 = !lz6Var3.y.contains(xz6Var3) && (!iz6Var.v(xz6Var3) || DesugarCollections.unmodifiableList(lz6Var3.r.v).size() >= 2) && (!iz6Var.v(xz6Var3) || ((b = lz6Var3.r.b(xz6Var3)) != null && ((nz6Var = (nz6) b.b) == null || nz6Var.c)));
        checkBox.setChecked(v);
        iz6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        iz6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = iz6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(i6Var);
        checkBox.setOnClickListener(i6Var);
        RelativeLayout relativeLayout = iz6Var.D;
        if (v && !iz6Var.v.e()) {
            i2 = iz6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new fz6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new gz6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new iz6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new ez6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        une.a();
        return null;
    }
}
