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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kxa extends FrameLayout implements a38 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public yja K;
    public jxa L;
    public final y24[] a;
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
    public TLRPC.WebPage x;
    public int y;

    public kxa(Activity activity, krd krdVar) {
        super(activity);
        this.a = new y24[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            y24[] y24VarArr = this.a;
            if (i >= y24VarArr.length) {
                y24VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                y24VarArr[i] = new y24(this, activity, krdVar);
                addView(this.a[i], tzg.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(y24 y24Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) y24Var.c;
        vg0 vg0Var = (vg0) y24Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) y24Var.c).setVisibility(0);
        ((FrameLayout) y24Var.h).setVisibility(8);
        ((ImageView) y24Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((i5b) y24Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((i5b) y24Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = hk4.y(photo.sizes, e38.q5, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(webPage.photo.sizes, an.M(40.0f), false, null, false);
            if (y != null) {
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.h(1, 0L, oz5.f(y, webPage.photo), oz5.f(y2, webPage.photo), webPage, "50_50", "50_50_b", null);
                vg0Var.setVisibility(0);
            } else {
                vg0Var.setVisibility(8);
            }
        } else {
            vg0Var.setVisibility(8);
        }
        ((LinearLayout) y24Var.b).setClickable(false);
    }

    public static void b(vg0 vg0Var, t17 t17Var) {
        if (t17Var == null) {
            vg0Var.setVisibility(8);
            return;
        }
        int i = t17Var.C;
        vg0Var.setVisibility(0);
        vg0Var.r();
        String str = t17Var.c;
        if (str != null) {
            vg0Var.p(str, null, null);
            return;
        }
        if (t17Var.I == null) {
            vg0Var.setImageDrawable(null);
            return;
        }
        if (t17Var.b) {
            StringBuilder l = ayb.l(i, "vthumb://", ":");
            l.append(t17Var.I);
            vg0Var.p(l.toString(), null, null);
        } else {
            vg0Var.s(t17Var.J, t17Var.K, true);
            vg0Var.p("thumb://" + i + ":" + t17Var.I, null, null);
        }
    }

    public final String c(y24 y24Var) {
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
                sb.append(qo6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? dm3.k(i2, longValue) : dm3.r(i2, longValue));
            }
        }
        String a0 = qo6.a0(null, null, 2131744995, sb.toString());
        i5b i5bVar = (i5b) y24Var.e;
        return (arrayList.size() > 2 || i5bVar.getPaint().measureText(a0) > ((float) (i5bVar.getMeasuredWidth() <= 0 ? an.q.x - an.M(140.0f) : i5bVar.getMeasuredWidth()))) ? qo6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.y0 && this.x != null && i2 == this.c) {
            fv6 fv6Var = (fv6) objArr[0];
            for (int i3 = 0; i3 < fv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fv6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            jxa jxaVar = this.L;
                            if (jxaVar != null) {
                                ((fn3) jxaVar).h(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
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
        jxa jxaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = an.S.matcher(charSequence);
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
                    TLRPC.WebPage webPage = (TLRPC.WebPage) this.w.get(str);
                    y24[] y24VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(y24VarArr[0], webPage, str);
                    } else {
                        y24 y24Var = y24VarArr[0];
                        ((ImageView) y24Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) y24Var.c).setVisibility(0);
                        ((FrameLayout) y24Var.h).setVisibility(8);
                        ((vg0) y24Var.r).setVisibility(8);
                        ((ImageView) y24Var.s).setVisibility(0);
                        ((i5b) y24Var.d).l(qo6.M0(2131750351, null), false);
                        ((i5b) y24Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) y24Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            t8d t8dVar = new t8d();
                            t8dVar.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(t8dVar, new wo7((Object) this, i2, (Object) str, (byte) 13));
                        }
                    }
                    y24 y24Var2 = y24VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((i5b) y24Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (jxaVar = this.L) == null) {
                        return;
                    }
                    ((fn3) jxaVar).h(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                jxa jxaVar2 = this.L;
                if (jxaVar2 != null) {
                    ((fn3) jxaVar2).h(0);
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

    public final vg0 f(int i) {
        vg0[] vg0VarArr;
        if (this.b != 1 || (vg0VarArr = (vg0[]) this.a[0].n) == null || i < 0 || i >= vg0VarArr.length || vg0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return vg0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = mfe.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = e38.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                e38.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            e38.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            e38.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        jxa jxaVar;
        h(i);
        this.d = mfe.h(k5.a(i).a).e();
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
        y24[] y24VarArr = this.a;
        y24 y24Var = y24VarArr[0];
        ImageView imageView = (ImageView) y24Var.c;
        i5b i5bVar = (i5b) y24Var.e;
        vg0[] vg0VarArr = (vg0[]) y24Var.n;
        i5b i5bVar2 = (i5b) y24Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) y24Var.c).setVisibility(0);
        ((vg0) y24Var.r).setVisibility(8);
        ((FrameLayout) y24Var.h).setVisibility(0);
        ((ImageView) y24Var.s).setVisibility(8);
        ((LinearLayout) y24Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            i5bVar2.l("", false);
            i5bVar.l("", false);
            for (vg0 vg0Var : vg0VarArr) {
                vg0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((t17) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                i5bVar2.l(qo6.M0(((t17) arrayList2.get(0)).b ? 2131744989 : 2131745000, null), false);
            } else if (i2 == 0) {
                i5bVar2.l(qo6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                i5bVar2.l(qo6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                i5bVar2.l(qo6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            i5bVar.l(c(y24Var), false);
            b(vg0VarArr[0], arrayList2.size() > 0 ? (t17) arrayList2.get(0) : null);
            b(vg0VarArr[1], arrayList2.size() > 1 ? (t17) arrayList2.get(1) : null);
            b(vg0VarArr[2], arrayList2.size() > 2 ? (t17) arrayList2.get(2) : null);
        }
        y24 y24Var2 = y24VarArr[0];
        String str = this.J;
        if (str != null) {
            ((i5b) y24Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (jxaVar = this.L) == null) {
            return;
        }
        ((fn3) jxaVar).h(b2);
    }

    public final void j() {
        yja yjaVar = this.K;
        if (yjaVar != null) {
            an.r(yjaVar);
            this.K = null;
        }
        this.I = false;
        for (y24 y24Var : this.a) {
            i5b i5bVar = (i5b) y24Var.e;
            i5bVar.setAlpha(1.0f);
            i5bVar.setScaleX(1.0f);
            i5bVar.setScaleY(1.0f);
            ((i5b) y24Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        y24[] y24VarArr = this.a;
        y24 y24Var = y24VarArr[0];
        y24 y24Var2 = y24VarArr[1];
        y24VarArr[0] = y24Var2;
        y24VarArr[1] = y24Var;
        y24Var2.getClass();
        y24VarArr[0].setVisibility(0);
        y24VarArr[0].setScaleX(0.8f);
        y24VarArr[0].setScaleY(0.8f);
        y24VarArr[0].setAlpha(0.0f);
        y24VarArr[0].setTranslationY(an.M(20.0f));
        ViewPropertyAnimator translationY = y24VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        d93 d93Var = d93.h;
        g19.u(translationY, d93Var, 320L);
        y24 y24Var3 = y24VarArr[1];
        y24Var3.getClass();
        y24Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-an.M(20.0f)).setInterpolator(d93Var).setDuration(320L).withEndAction(new yja(y24Var3, (byte) 14)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.c).b(this, e38.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.c).n(this, e38.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (y24 y24Var : this.a) {
            ((LinearLayout) y24Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(jxa jxaVar) {
        this.L = jxaVar;
    }
}
