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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ay6 extends xa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public yx6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ cy6 x;

    public ay6(cy6 cy6Var) {
        this.x = cy6Var;
        Context context = cy6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = hye.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = hye.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = hye.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = hye.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        this.x.M.values().remove(ub9Var);
    }

    public final void D(int i, View view) {
        ax6 ax6Var = new ax6(i, view.getLayoutParams().height, view, (byte) 1);
        ax6Var.setAnimationListener(new md(this, (byte) 2));
        ax6Var.setDuration(this.s);
        ax6Var.setInterpolator(this.w);
        view.startAnimation(ax6Var);
    }

    public final Drawable E(oy6 oy6Var) {
        Uri uri = oy6Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = oy6Var.n;
        return i != 1 ? i != 2 ? oy6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        ey6 ey6Var;
        cy6 cy6Var = this.x;
        ArrayList arrayList = cy6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = cy6Var.w;
        ArrayList arrayList3 = new ArrayList();
        ny6 ny6Var = cy6Var.r.a;
        qy6.b();
        for (oy6 oy6Var : DesugarCollections.unmodifiableList(ny6Var.b)) {
            zh4 b = cy6Var.r.b(oy6Var);
            if (b != null && (ey6Var = (ey6) b.b) != null && ey6Var.d) {
                arrayList3.add(oy6Var);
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
        cy6 cy6Var = this.x;
        ArrayList arrayList2 = cy6Var.x;
        Context context = cy6Var.E;
        ArrayList arrayList3 = cy6Var.w;
        this.r = new yx6(cy6Var.r, 1);
        ArrayList arrayList4 = cy6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new yx6(cy6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new yx6((oy6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                oy6 oy6Var = (oy6) obj2;
                if (!arrayList4.contains(oy6Var)) {
                    if (!z2) {
                        cy6Var.r.getClass();
                        fy6 a = oy6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new yx6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new yx6(oy6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                oy6 oy6Var2 = (oy6) obj3;
                oy6 oy6Var3 = cy6Var.r;
                if (oy6Var3 != oy6Var2) {
                    if (!z) {
                        oy6Var3.getClass();
                        fy6 a2 = oy6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new yx6(k, 2));
                        z = true;
                    }
                    arrayList.add(new yx6(oy6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // xa9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        yx6 yx6Var;
        if (i == 0) {
            yx6Var = this.r;
        } else {
            yx6Var = (yx6) this.c.get(i - 1);
        }
        return yx6Var.b;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        zh4 b;
        ey6 ey6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (yx6) arrayList.get(i - 1)).b;
        boolean z = true;
        yx6 yx6Var = i == 0 ? this.r : (yx6) arrayList.get(i - 1);
        cy6 cy6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            cy6Var.M.put(((oy6) yx6Var.a).c, (ux6) ub9Var);
            wx6 wx6Var = (wx6) ub9Var;
            View view = wx6Var.a;
            cy6 cy6Var2 = wx6Var.B.x;
            if (cy6Var2.j0 && DesugarCollections.unmodifiableList(cy6Var2.r.v).size() > 1) {
                i2 = wx6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            oy6 oy6Var = (oy6) yx6Var.a;
            wx6Var.t(oy6Var);
            wx6Var.z.setText(oy6Var.d);
            return;
        }
        if (b2 == 2) {
            ((xx6) ub9Var).v.setText(yx6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                llb.c();
                return;
            }
            vx6 vx6Var = (vx6) ub9Var;
            View view2 = vx6Var.v;
            oy6 oy6Var2 = (oy6) yx6Var.a;
            vx6Var.A = oy6Var2;
            ImageView imageView = vx6Var.w;
            imageView.setVisibility(0);
            vx6Var.x.setVisibility(4);
            ay6 ay6Var = vx6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(ay6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == oy6Var2) ? vx6Var.z : 1.0f);
            view2.setOnClickListener(new g6(vx6Var, (byte) 11));
            imageView.setImageDrawable(ay6Var.E(oy6Var2));
            vx6Var.y.setText(oy6Var2.d);
            return;
        }
        cy6Var.M.put(((oy6) yx6Var.a).c, (ux6) ub9Var);
        zx6 zx6Var = (zx6) ub9Var;
        float f = zx6Var.F;
        g6 g6Var = zx6Var.H;
        ImageView imageView2 = zx6Var.A;
        View view3 = zx6Var.z;
        CheckBox checkBox = zx6Var.E;
        oy6 oy6Var3 = (oy6) yx6Var.a;
        ay6 ay6Var2 = zx6Var.I;
        cy6 cy6Var3 = ay6Var2.x;
        if (oy6Var3 == cy6Var3.r && DesugarCollections.unmodifiableList(oy6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(oy6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                oy6 oy6Var4 = (oy6) it.next();
                if (!cy6Var3.w.contains(oy6Var4)) {
                    oy6Var3 = oy6Var4;
                    break;
                }
            }
        }
        zx6Var.t(oy6Var3);
        imageView2.setImageDrawable(ay6Var2.E(oy6Var3));
        zx6Var.C.setText(oy6Var3.d);
        checkBox.setVisibility(0);
        boolean v = zx6Var.v(oy6Var3);
        boolean z2 = !cy6Var3.y.contains(oy6Var3) && (!zx6Var.v(oy6Var3) || DesugarCollections.unmodifiableList(cy6Var3.r.v).size() >= 2) && (!zx6Var.v(oy6Var3) || ((b = cy6Var3.r.b(oy6Var3)) != null && ((ey6Var = (ey6) b.b) == null || ey6Var.c)));
        checkBox.setChecked(v);
        zx6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        zx6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = zx6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = zx6Var.D;
        if (v && !zx6Var.v.e()) {
            i2 = zx6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new wx6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new xx6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new zx6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new vx6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        llb.c();
        return null;
    }
}
