// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ana extends FrameLayout implements uv7 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public i7a K;
    public zma L;
    public final wz3[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public j2d x;
    public int y;

    public ana(Activity activity, wie wieVar) {
        super(activity);
        this.a = new wz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            wz3[] wz3VarArr = this.a;
            if (i >= wz3VarArr.length) {
                wz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                wz3VarArr[i] = new wz3(this, activity, wieVar);
                addView(this.a[i], nqh.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(wz3 wz3Var, j2d j2dVar, String str) {
        ImageView imageView = (ImageView) wz3Var.c;
        cg0 cg0Var = (cg0) wz3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) wz3Var.c).setVisibility(0);
        ((FrameLayout) wz3Var.h).setVisibility(8);
        ((ImageView) wz3Var.s).setVisibility(0);
        String str2 = j2dVar.site_name;
        if (str2 == null) {
            str2 = j2dVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((hua) wz3Var.d).l(str2, false);
        String str3 = j2dVar.title;
        if (str3 == null || j2dVar.site_name == null) {
            str3 = j2dVar.description;
        }
        if (str3 == null) {
            String str4 = j2dVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((hua) wz3Var.e).l(str3, false);
        TLRPC.Photo photo = j2dVar.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = og4.y(photo.sizes, yv7.q5, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(j2dVar.photo.sizes, nm.M(40.0f), false, null, false);
            if (y != null) {
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.h(1, 0L, yt5.f(y, j2dVar.photo), yt5.f(y2, j2dVar.photo), j2dVar, "50_50", "50_50_b", null);
                cg0Var.setVisibility(0);
            } else {
                cg0Var.setVisibility(8);
            }
        } else {
            cg0Var.setVisibility(8);
        }
        ((LinearLayout) wz3Var.b).setClickable(false);
    }

    public static void b(cg0 cg0Var, uu6 uu6Var) {
        if (uu6Var == null) {
            cg0Var.setVisibility(8);
            return;
        }
        int i = uu6Var.C;
        cg0Var.setVisibility(0);
        cg0Var.r();
        String str = uu6Var.c;
        if (str != null) {
            cg0Var.p(str, null, null);
            return;
        }
        if (uu6Var.I == null) {
            cg0Var.setImageDrawable(null);
            return;
        }
        if (uu6Var.b) {
            StringBuilder m = emb.m(i, "vthumb://", ":");
            m.append(uu6Var.I);
            cg0Var.p(m.toString(), null, null);
        } else {
            cg0Var.s(uu6Var.J, uu6Var.K, true);
            cg0Var.p("thumb://" + i + ":" + uu6Var.I, null, null);
        }
    }

    public final String c(wz3 wz3Var) {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(ki6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? fj3.k(i2, longValue) : fj3.r(i2, longValue));
            }
        }
        String a0 = ki6.a0(null, null, 2131744995, sb.toString());
        hua huaVar = (hua) wz3Var.e;
        return (arrayList.size() > 2 || huaVar.getPaint().measureText(a0) > ((float) (huaVar.getMeasuredWidth() <= 0 ? nm.q.x - nm.M(140.0f) : huaVar.getMeasuredWidth()))) ? ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(j5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.y0 && this.x != null && i2 == this.c) {
            xo6 xo6Var = (xo6) objArr[0];
            for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                j2d j2dVar = (j2d) xo6Var.n(i3);
                if (j2dVar != null && j2dVar.id == this.x.id) {
                    if (j2dVar instanceof l2d) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            zma zmaVar = this.L;
                            if (zmaVar != null) {
                                ((hk3) zmaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (j2dVar instanceof k2d) {
                        this.x = j2dVar;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, j2dVar);
                        }
                        a(this.a[0], j2dVar, str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(CharSequence charSequence, boolean z) {
        ArrayList arrayList;
        zma zmaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = nm.S.matcher(charSequence);
                arrayList = null;
                while (matcher.find()) {
                    try {
                        if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            ArrayList arrayList2 = this.s;
            if (!z) {
                if (arrayList != null) {
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) arrayList2.get(i))) {
                            }
                        }
                        z2 = true;
                    }
                    z2 = false;
                    break;
                }
                z2 = arrayList2.isEmpty();
                if (z2) {
                    return;
                }
            }
            arrayList2.clear();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    String str = TextUtils.join(" ", arrayList).toString();
                    if (!this.n) {
                        String str2 = this.r;
                        if (str2 != null && str2.equals(str)) {
                            return;
                        }
                        this.n = true;
                        this.r = null;
                    }
                    byte b = this.b;
                    boolean z3 = (b == 2 || b == 0) ? false : true;
                    if (b != 2) {
                        this.b = (byte) 2;
                    }
                    if (z3) {
                        k();
                    }
                    j2d j2dVar = (j2d) this.w.get(str);
                    wz3[] wz3VarArr = this.a;
                    if (j2dVar != null) {
                        this.x = j2dVar;
                        a(wz3VarArr[0], j2dVar, str);
                    } else {
                        wz3 wz3Var = wz3VarArr[0];
                        ((ImageView) wz3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) wz3Var.c).setVisibility(0);
                        ((FrameLayout) wz3Var.h).setVisibility(8);
                        ((cg0) wz3Var.r).setVisibility(8);
                        ((ImageView) wz3Var.s).setVisibility(0);
                        ((hua) wz3Var.d).l(ki6.M0(2131750351, null), false);
                        ((hua) wz3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) wz3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            r0e r0eVar = new r0e();
                            r0eVar.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(j5.a(this.c).a).sendRequest(r0eVar, new uh7((Object) this, i2, (Object) str, (byte) 13));
                        }
                    }
                    wz3 wz3Var2 = wz3VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((hua) wz3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (zmaVar = this.L) == null) {
                        return;
                    }
                    ((hk3) zmaVar).g(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                zma zmaVar2 = this.L;
                if (zmaVar2 != null) {
                    ((hk3) zmaVar2).g(0);
                    return;
                }
                return;
            }
            return;
        }
        arrayList = null;
        ArrayList arrayList22 = this.s;
        if (!z) {
        }
        arrayList22.clear();
        if (arrayList != null) {
        }
        d();
        this.x = null;
        if (this.b == 0) {
        }
    }

    public final cg0 f(int i) {
        cg0[] cg0VarArr;
        if (this.b != 1 || (cg0VarArr = (cg0[]) this.a[0].n) == null || i < 0 || i >= cg0VarArr.length || cg0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return cg0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = b6f.h(j5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public j2d getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = yv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                yv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            yv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            yv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        zma zmaVar;
        h(i);
        this.d = b6f.h(j5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        boolean z = (b == 1 || b == 0) ? false : true;
        this.b = (byte) 1;
        if (z) {
            k();
        }
        wz3[] wz3VarArr = this.a;
        wz3 wz3Var = wz3VarArr[0];
        ImageView imageView = (ImageView) wz3Var.c;
        hua huaVar = (hua) wz3Var.e;
        cg0[] cg0VarArr = (cg0[]) wz3Var.n;
        hua huaVar2 = (hua) wz3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) wz3Var.c).setVisibility(0);
        ((cg0) wz3Var.r).setVisibility(8);
        ((FrameLayout) wz3Var.h).setVisibility(0);
        ((ImageView) wz3Var.s).setVisibility(8);
        ((LinearLayout) wz3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            huaVar2.l("", false);
            huaVar.l("", false);
            for (cg0 cg0Var : cg0VarArr) {
                cg0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((uu6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                huaVar2.l(ki6.M0(((uu6) arrayList2.get(0)).b ? 2131744989 : 2131745000, null), false);
            } else if (i2 == 0) {
                huaVar2.l(ki6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                huaVar2.l(ki6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                huaVar2.l(ki6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            huaVar.l(c(wz3Var), false);
            b(cg0VarArr[0], arrayList2.size() > 0 ? (uu6) arrayList2.get(0) : null);
            b(cg0VarArr[1], arrayList2.size() > 1 ? (uu6) arrayList2.get(1) : null);
            b(cg0VarArr[2], arrayList2.size() > 2 ? (uu6) arrayList2.get(2) : null);
        }
        wz3 wz3Var2 = wz3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((hua) wz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (zmaVar = this.L) == null) {
            return;
        }
        ((hk3) zmaVar).g(b2);
    }

    public final void j() {
        i7a i7aVar = this.K;
        if (i7aVar != null) {
            nm.r(i7aVar);
            this.K = null;
        }
        this.I = false;
        for (wz3 wz3Var : this.a) {
            hua huaVar = (hua) wz3Var.e;
            huaVar.setAlpha(1.0f);
            huaVar.setScaleX(1.0f);
            huaVar.setScaleY(1.0f);
            ((hua) wz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        wz3[] wz3VarArr = this.a;
        wz3 wz3Var = wz3VarArr[0];
        wz3 wz3Var2 = wz3VarArr[1];
        wz3VarArr[0] = wz3Var2;
        wz3VarArr[1] = wz3Var;
        wz3Var2.getClass();
        wz3VarArr[0].setVisibility(0);
        wz3VarArr[0].setScaleX(0.8f);
        wz3VarArr[0].setScaleY(0.8f);
        wz3VarArr[0].setAlpha(0.0f);
        wz3VarArr[0].setTranslationY(nm.M(20.0f));
        ViewPropertyAnimator translationY = wz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        h63 h63Var = h63.h;
        vs8.u(translationY, h63Var, 320L);
        wz3 wz3Var3 = wz3VarArr[1];
        wz3Var3.getClass();
        wz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-nm.M(20.0f)).setInterpolator(h63Var).setDuration(320L).withEndAction(new i7a(wz3Var3, (byte) 17)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.c).b(this, yv7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.c).n(this, yv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (wz3 wz3Var : this.a) {
            ((LinearLayout) wz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(zma zmaVar) {
        this.L = zmaVar;
    }
}
