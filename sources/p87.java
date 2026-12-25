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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p87 extends zn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public n87 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ r87 x;

    public p87(r87 r87Var) {
        this.x = r87Var;
        Context context = r87Var.H;
        this.d = LayoutInflater.from(context);
        this.e = vgf.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = vgf.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = vgf.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = vgf.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        this.x.P.values().remove(vo9Var);
    }

    public final void D(int i, View view) {
        p77 p77Var = new p77(i, view.getLayoutParams().height, view, (byte) 1);
        p77Var.setAnimationListener(new jf(this, (byte) 2));
        p77Var.setDuration(this.s);
        p77Var.setInterpolator(this.w);
        view.startAnimation(p77Var);
    }

    public final Drawable E(e97 e97Var) {
        Uri uri = e97Var.f;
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
        int i = e97Var.n;
        return i != 1 ? i != 2 ? e97Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        t87 t87Var;
        r87 r87Var = this.x;
        ArrayList arrayList = r87Var.y;
        arrayList.clear();
        ArrayList arrayList2 = r87Var.w;
        ArrayList arrayList3 = new ArrayList();
        d97 d97Var = r87Var.r.a;
        g97.b();
        for (e97 e97Var : DesugarCollections.unmodifiableList(d97Var.b)) {
            ci3 b = r87Var.r.b(e97Var);
            if (b != null && (t87Var = (t87) b.a) != null && t87Var.d) {
                arrayList3.add(e97Var);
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
        r87 r87Var = this.x;
        ArrayList arrayList2 = r87Var.x;
        Context context = r87Var.H;
        ArrayList arrayList3 = r87Var.w;
        this.r = new n87(r87Var.r, 1);
        ArrayList arrayList4 = r87Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new n87(r87Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new n87((e97) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                e97 e97Var = (e97) obj2;
                if (!arrayList4.contains(e97Var)) {
                    if (!z2) {
                        r87Var.r.getClass();
                        u87 a = e97.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new n87(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new n87(e97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                e97 e97Var2 = (e97) obj3;
                e97 e97Var3 = r87Var.r;
                if (e97Var3 != e97Var2) {
                    if (!z) {
                        e97Var3.getClass();
                        u87 a2 = e97.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new n87(k, 2));
                        z = true;
                    }
                    arrayList.add(new n87(e97Var2, 4));
                }
            }
        }
        F();
    }

    @Override // zn9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // zn9
    public final int d(int i) {
        n87 n87Var;
        if (i == 0) {
            n87Var = this.r;
        } else {
            n87Var = (n87) this.c.get(i - 1);
        }
        return n87Var.b;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ci3 b;
        t87 t87Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (n87) arrayList.get(i - 1)).b;
        boolean z = true;
        n87 n87Var = i == 0 ? this.r : (n87) arrayList.get(i - 1);
        r87 r87Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            r87Var.P.put(((e97) n87Var.a).c, (j87) vo9Var);
            l87 l87Var = (l87) vo9Var;
            View view = l87Var.a;
            r87 r87Var2 = l87Var.B.x;
            if (r87Var2.m0 && DesugarCollections.unmodifiableList(r87Var2.r.v).size() > 1) {
                i2 = l87Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            e97 e97Var = (e97) n87Var.a;
            l87Var.t(e97Var);
            l87Var.z.setText(e97Var.d);
            return;
        }
        if (b2 == 2) {
            ((m87) vo9Var).v.setText(n87Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                qac.e();
                return;
            }
            k87 k87Var = (k87) vo9Var;
            View view2 = k87Var.v;
            e97 e97Var2 = (e97) n87Var.a;
            k87Var.A = e97Var2;
            ImageView imageView = k87Var.w;
            imageView.setVisibility(0);
            k87Var.x.setVisibility(4);
            p87 p87Var = k87Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(p87Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == e97Var2) ? k87Var.z : 1.0f);
            view2.setOnClickListener(new h6(k87Var, (byte) 11));
            imageView.setImageDrawable(p87Var.E(e97Var2));
            k87Var.y.setText(e97Var2.d);
            return;
        }
        r87Var.P.put(((e97) n87Var.a).c, (j87) vo9Var);
        o87 o87Var = (o87) vo9Var;
        float f = o87Var.F;
        h6 h6Var = o87Var.H;
        ImageView imageView2 = o87Var.A;
        View view3 = o87Var.z;
        CheckBox checkBox = o87Var.E;
        e97 e97Var3 = (e97) n87Var.a;
        p87 p87Var2 = o87Var.I;
        r87 r87Var3 = p87Var2.x;
        if (e97Var3 == r87Var3.r && DesugarCollections.unmodifiableList(e97Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(e97Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e97 e97Var4 = (e97) it.next();
                if (!r87Var3.w.contains(e97Var4)) {
                    e97Var3 = e97Var4;
                    break;
                }
            }
        }
        o87Var.t(e97Var3);
        imageView2.setImageDrawable(p87Var2.E(e97Var3));
        o87Var.C.setText(e97Var3.d);
        checkBox.setVisibility(0);
        boolean v = o87Var.v(e97Var3);
        boolean z2 = !r87Var3.y.contains(e97Var3) && (!o87Var.v(e97Var3) || DesugarCollections.unmodifiableList(r87Var3.r.v).size() >= 2) && (!o87Var.v(e97Var3) || ((b = r87Var3.r.b(e97Var3)) != null && ((t87Var = (t87) b.a) == null || t87Var.c)));
        checkBox.setChecked(v);
        o87Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        o87Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = o87Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = o87Var.D;
        if (v && !o87Var.v.e()) {
            i2 = o87Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new l87(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new m87(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new o87(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new k87(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        qac.e();
        return null;
    }
}
