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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sx6 extends aa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public qx6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ ux6 x;

    public sx6(ux6 ux6Var) {
        this.x = ux6Var;
        Context context = ux6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = xwe.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = xwe.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = xwe.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = xwe.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        this.x.M.values().remove(xa9Var);
    }

    public final void D(int i, View view) {
        sw6 sw6Var = new sw6(i, view.getLayoutParams().height, view, (byte) 1);
        sw6Var.setAnimationListener(new me(this, (byte) 2));
        sw6Var.setDuration(this.s);
        sw6Var.setInterpolator(this.w);
        view.startAnimation(sw6Var);
    }

    public final Drawable E(gy6 gy6Var) {
        Uri uri = gy6Var.f;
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
        int i = gy6Var.n;
        return i != 1 ? i != 2 ? gy6Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        wx6 wx6Var;
        ux6 ux6Var = this.x;
        ArrayList arrayList = ux6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = ux6Var.w;
        ArrayList arrayList3 = new ArrayList();
        fy6 fy6Var = ux6Var.r.a;
        iy6.b();
        for (gy6 gy6Var : DesugarCollections.unmodifiableList(fy6Var.b)) {
            ci4 b = ux6Var.r.b(gy6Var);
            if (b != null && (wx6Var = (wx6) b.b) != null && wx6Var.d) {
                arrayList3.add(gy6Var);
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
        ux6 ux6Var = this.x;
        ArrayList arrayList2 = ux6Var.x;
        Context context = ux6Var.E;
        ArrayList arrayList3 = ux6Var.w;
        this.r = new qx6(ux6Var.r, 1);
        ArrayList arrayList4 = ux6Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new qx6(ux6Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new qx6((gy6) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                gy6 gy6Var = (gy6) obj2;
                if (!arrayList4.contains(gy6Var)) {
                    if (!z2) {
                        ux6Var.r.getClass();
                        xx6 a = gy6.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new qx6(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new qx6(gy6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                gy6 gy6Var2 = (gy6) obj3;
                gy6 gy6Var3 = ux6Var.r;
                if (gy6Var3 != gy6Var2) {
                    if (!z) {
                        gy6Var3.getClass();
                        xx6 a2 = gy6.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new qx6(k, 2));
                        z = true;
                    }
                    arrayList.add(new qx6(gy6Var2, 4));
                }
            }
        }
        F();
    }

    @Override // aa9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        qx6 qx6Var;
        if (i == 0) {
            qx6Var = this.r;
        } else {
            qx6Var = (qx6) this.c.get(i - 1);
        }
        return qx6Var.b;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ci4 b;
        wx6 wx6Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (qx6) arrayList.get(i - 1)).b;
        boolean z = true;
        qx6 qx6Var = i == 0 ? this.r : (qx6) arrayList.get(i - 1);
        ux6 ux6Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            ux6Var.M.put(((gy6) qx6Var.a).c, (mx6) xa9Var);
            ox6 ox6Var = (ox6) xa9Var;
            View view = ox6Var.a;
            ux6 ux6Var2 = ox6Var.B.x;
            if (ux6Var2.j0 && DesugarCollections.unmodifiableList(ux6Var2.r.v).size() > 1) {
                i2 = ox6Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            gy6 gy6Var = (gy6) qx6Var.a;
            ox6Var.t(gy6Var);
            ox6Var.z.setText(gy6Var.d);
            return;
        }
        if (b2 == 2) {
            ((px6) xa9Var).v.setText(qx6Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                okb.c();
                return;
            }
            nx6 nx6Var = (nx6) xa9Var;
            View view2 = nx6Var.v;
            gy6 gy6Var2 = (gy6) qx6Var.a;
            nx6Var.A = gy6Var2;
            ImageView imageView = nx6Var.w;
            imageView.setVisibility(0);
            nx6Var.x.setVisibility(4);
            sx6 sx6Var = nx6Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(sx6Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == gy6Var2) ? nx6Var.z : 1.0f);
            view2.setOnClickListener(new g6(nx6Var, (byte) 11));
            imageView.setImageDrawable(sx6Var.E(gy6Var2));
            nx6Var.y.setText(gy6Var2.d);
            return;
        }
        ux6Var.M.put(((gy6) qx6Var.a).c, (mx6) xa9Var);
        rx6 rx6Var = (rx6) xa9Var;
        float f = rx6Var.F;
        g6 g6Var = rx6Var.H;
        ImageView imageView2 = rx6Var.A;
        View view3 = rx6Var.z;
        CheckBox checkBox = rx6Var.E;
        gy6 gy6Var3 = (gy6) qx6Var.a;
        sx6 sx6Var2 = rx6Var.I;
        ux6 ux6Var3 = sx6Var2.x;
        if (gy6Var3 == ux6Var3.r && DesugarCollections.unmodifiableList(gy6Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(gy6Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                gy6 gy6Var4 = (gy6) it.next();
                if (!ux6Var3.w.contains(gy6Var4)) {
                    gy6Var3 = gy6Var4;
                    break;
                }
            }
        }
        rx6Var.t(gy6Var3);
        imageView2.setImageDrawable(sx6Var2.E(gy6Var3));
        rx6Var.C.setText(gy6Var3.d);
        checkBox.setVisibility(0);
        boolean v = rx6Var.v(gy6Var3);
        boolean z2 = !ux6Var3.y.contains(gy6Var3) && (!rx6Var.v(gy6Var3) || DesugarCollections.unmodifiableList(ux6Var3.r.v).size() >= 2) && (!rx6Var.v(gy6Var3) || ((b = ux6Var3.r.b(gy6Var3)) != null && ((wx6Var = (wx6) b.b) == null || wx6Var.c)));
        checkBox.setChecked(v);
        rx6Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        rx6Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = rx6Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(g6Var);
        checkBox.setOnClickListener(g6Var);
        RelativeLayout relativeLayout = rx6Var.D;
        if (v && !rx6Var.v.e()) {
            i2 = rx6Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new ox6(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new px6(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new rx6(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new nx6(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        okb.c();
        return null;
    }
}
