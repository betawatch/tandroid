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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bx6 extends d89 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public zw6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ dx6 x;

    public bx6(dx6 dx6Var) {
        this.x = dx6Var;
        Context context = dx6Var.H;
        this.d = LayoutInflater.from(context);
        this.e = z3i.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = z3i.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = z3i.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = z3i.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // d89
    public final void A(z89 z89Var) {
        this.x.P.values().remove(z89Var);
    }

    public final void D(int i, View view) {
        bw6 bw6Var = new bw6(i, view.getLayoutParams().height, view, (byte) 1);
        bw6Var.setAnimationListener(new ff(this, (byte) 2));
        bw6Var.setDuration(this.s);
        bw6Var.setInterpolator(this.w);
        view.startAnimation(bw6Var);
    }

    public final Drawable E(qx6 qx6Var) {
        Uri uri = qx6Var.f;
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
        int i = qx6Var.n;
        return i != 1 ? i != 2 ? qx6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        fx6 fx6Var;
        dx6 dx6Var = this.x;
        ArrayList arrayList = dx6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = dx6Var.w;
        ArrayList arrayList3 = new ArrayList();
        px6 px6Var = dx6Var.r.a;
        sx6.b();
        for (qx6 qx6Var : DesugarCollections.unmodifiableList(px6Var.b)) {
            ya3 b = dx6Var.r.b(qx6Var);
            if (b != null && (fx6Var = (fx6) b.b) != null && fx6Var.d) {
                arrayList3.add(qx6Var);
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
        dx6 dx6Var = this.x;
        ArrayList arrayList2 = dx6Var.x;
        Context context = dx6Var.H;
        ArrayList arrayList3 = dx6Var.w;
        this.r = new zw6(dx6Var.r, 1);
        ArrayList arrayList4 = dx6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new zw6(dx6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new zw6((qx6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                qx6 qx6Var = (qx6) obj2;
                if (!arrayList4.contains(qx6Var)) {
                    if (!z2) {
                        dx6Var.r.getClass();
                        gx6 a = qx6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new zw6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new zw6(qx6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                qx6 qx6Var2 = (qx6) obj3;
                qx6 qx6Var3 = dx6Var.r;
                if (qx6Var3 != qx6Var2) {
                    if (!z) {
                        qx6Var3.getClass();
                        gx6 a2 = qx6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new zw6(k, 2));
                        z = true;
                    }
                    arrayList.add(new zw6(qx6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // d89
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // d89
    public final int d(int i) {
        zw6 zw6Var;
        if (i == 0) {
            zw6Var = this.r;
        } else {
            zw6Var = (zw6) this.c.get(i - 1);
        }
        return zw6Var.b;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        ya3 b;
        fx6 fx6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (zw6) arrayList.get(i - 1)).b;
        boolean z = true;
        zw6 zw6Var = i == 0 ? this.r : (zw6) arrayList.get(i - 1);
        dx6 dx6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            dx6Var.P.put(((qx6) zw6Var.a).c, (vw6) z89Var);
            xw6 xw6Var = (xw6) z89Var;
            View view = xw6Var.a;
            dx6 dx6Var2 = xw6Var.B.x;
            if (dx6Var2.m0 && DesugarCollections.unmodifiableList(dx6Var2.r.v).size() > 1) {
                i2 = xw6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            qx6 qx6Var = (qx6) zw6Var.a;
            xw6Var.t(qx6Var);
            xw6Var.z.setText(qx6Var.d);
            return;
        }
        if (b2 == 2) {
            ((yw6) z89Var).v.setText(zw6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                fce.a();
                return;
            }
            ww6 ww6Var = (ww6) z89Var;
            View view2 = ww6Var.v;
            qx6 qx6Var2 = (qx6) zw6Var.a;
            ww6Var.A = qx6Var2;
            ImageView imageView = ww6Var.w;
            imageView.setVisibility(0);
            ww6Var.x.setVisibility(4);
            bx6 bx6Var = ww6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(bx6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == qx6Var2) ? ww6Var.z : 1.0f);
            view2.setOnClickListener(new i6(ww6Var, (byte) 12));
            imageView.setImageDrawable(bx6Var.E(qx6Var2));
            ww6Var.y.setText(qx6Var2.d);
            return;
        }
        dx6Var.P.put(((qx6) zw6Var.a).c, (vw6) z89Var);
        ax6 ax6Var = (ax6) z89Var;
        float f = ax6Var.F;
        i6 i6Var = ax6Var.H;
        ImageView imageView2 = ax6Var.A;
        View view3 = ax6Var.z;
        CheckBox checkBox = ax6Var.E;
        qx6 qx6Var3 = (qx6) zw6Var.a;
        bx6 bx6Var2 = ax6Var.I;
        dx6 dx6Var3 = bx6Var2.x;
        if (qx6Var3 == dx6Var3.r && DesugarCollections.unmodifiableList(qx6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(qx6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                qx6 qx6Var4 = (qx6) it.next();
                if (!dx6Var3.w.contains(qx6Var4)) {
                    qx6Var3 = qx6Var4;
                    break;
                }
            }
        }
        ax6Var.t(qx6Var3);
        imageView2.setImageDrawable(bx6Var2.E(qx6Var3));
        ax6Var.C.setText(qx6Var3.d);
        checkBox.setVisibility(0);
        boolean v = ax6Var.v(qx6Var3);
        boolean z2 = !dx6Var3.y.contains(qx6Var3) && (!ax6Var.v(qx6Var3) || DesugarCollections.unmodifiableList(dx6Var3.r.v).size() >= 2) && (!ax6Var.v(qx6Var3) || ((b = dx6Var3.r.b(qx6Var3)) != null && ((fx6Var = (fx6) b.b) == null || fx6Var.c)));
        checkBox.setChecked(v);
        ax6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        ax6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = ax6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(i6Var);
        checkBox.setOnClickListener(i6Var);
        RelativeLayout relativeLayout = ax6Var.D;
        if (v && !ax6Var.v.e()) {
            i2 = ax6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new xw6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new yw6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new ax6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new ww6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        fce.a();
        return null;
    }
}
