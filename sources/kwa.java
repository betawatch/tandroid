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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kwa extends FrameLayout implements m28 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public xia K;
    public jwa L;
    public final x24[] a;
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

    public kwa(Activity activity, bqd bqdVar) {
        super(activity);
        this.a = new x24[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            x24[] x24VarArr = this.a;
            if (i >= x24VarArr.length) {
                x24VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                x24VarArr[i] = new x24(this, activity, bqdVar);
                addView(this.a[i], hyg.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(x24 x24Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) x24Var.c;
        vg0 vg0Var = (vg0) x24Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) x24Var.c).setVisibility(0);
        ((FrameLayout) x24Var.h).setVisibility(8);
        ((ImageView) x24Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((j4b) x24Var.d).l(str2, false);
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
        ((j4b) x24Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = gk4.y(photo.sizes, q28.q5, false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(webPage.photo.sizes, an.M(40.0f), false, null, false);
            if (y != null) {
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.h(1, 0L, mz5.f(y, webPage.photo), mz5.f(y2, webPage.photo), webPage, "50_50", "50_50_b", null);
                vg0Var.setVisibility(0);
            } else {
                vg0Var.setVisibility(8);
            }
        } else {
            vg0Var.setVisibility(8);
        }
        ((LinearLayout) x24Var.b).setClickable(false);
    }

    public static void b(vg0 vg0Var, f17 f17Var) {
        if (f17Var == null) {
            vg0Var.setVisibility(8);
            return;
        }
        int i = f17Var.C;
        vg0Var.setVisibility(0);
        vg0Var.r();
        String str = f17Var.c;
        if (str != null) {
            vg0Var.p(str, null, null);
            return;
        }
        if (f17Var.I == null) {
            vg0Var.setImageDrawable(null);
            return;
        }
        if (f17Var.b) {
            StringBuilder l = uwb.l(i, "vthumb://", ":");
            l.append(f17Var.I);
            vg0Var.p(l.toString(), null, null);
        } else {
            vg0Var.s(f17Var.J, f17Var.K, true);
            vg0Var.p("thumb://" + i + ":" + f17Var.I, null, null);
        }
    }

    public final String c(x24 x24Var) {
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
                sb.append(oo6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? cm3.k(i2, longValue) : cm3.r(i2, longValue));
            }
        }
        String a0 = oo6.a0(null, null, 2131744995, sb.toString());
        j4b j4bVar = (j4b) x24Var.e;
        return (arrayList.size() > 2 || j4bVar.getPaint().measureText(a0) > ((float) (j4bVar.getMeasuredWidth() <= 0 ? an.q.x - an.M(140.0f) : j4bVar.getMeasuredWidth()))) ? oo6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.y0 && this.x != null && i2 == this.c) {
            dv6 dv6Var = (dv6) objArr[0];
            for (int i3 = 0; i3 < dv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) dv6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            jwa jwaVar = this.L;
                            if (jwaVar != null) {
                                ((en3) jwaVar).g(0);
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
        jwa jwaVar;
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
                    x24[] x24VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(x24VarArr[0], webPage, str);
                    } else {
                        x24 x24Var = x24VarArr[0];
                        ((ImageView) x24Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) x24Var.c).setVisibility(0);
                        ((FrameLayout) x24Var.h).setVisibility(8);
                        ((vg0) x24Var.r).setVisibility(8);
                        ((ImageView) x24Var.s).setVisibility(0);
                        ((j4b) x24Var.d).l(oo6.M0(2131750351, null), false);
                        ((j4b) x24Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) x24Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            j7d j7dVar = new j7d();
                            j7dVar.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(j7dVar, new io7((Object) this, i2, (Object) str, (byte) 13));
                        }
                    }
                    x24 x24Var2 = x24VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((j4b) x24Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (jwaVar = this.L) == null) {
                        return;
                    }
                    ((en3) jwaVar).g(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                jwa jwaVar2 = this.L;
                if (jwaVar2 != null) {
                    ((en3) jwaVar2).g(0);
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
        this.d = aee.h(k5.a(i).a).e();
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
        int i3 = q28.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                q28.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            q28.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            q28.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        jwa jwaVar;
        h(i);
        this.d = aee.h(k5.a(i).a).e();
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
        x24[] x24VarArr = this.a;
        x24 x24Var = x24VarArr[0];
        ImageView imageView = (ImageView) x24Var.c;
        j4b j4bVar = (j4b) x24Var.e;
        vg0[] vg0VarArr = (vg0[]) x24Var.n;
        j4b j4bVar2 = (j4b) x24Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) x24Var.c).setVisibility(0);
        ((vg0) x24Var.r).setVisibility(8);
        ((FrameLayout) x24Var.h).setVisibility(0);
        ((ImageView) x24Var.s).setVisibility(8);
        ((LinearLayout) x24Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            j4bVar2.l("", false);
            j4bVar.l("", false);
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
                if (((f17) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                j4bVar2.l(oo6.M0(((f17) arrayList2.get(0)).b ? 2131744989 : 2131745000, null), false);
            } else if (i2 == 0) {
                j4bVar2.l(oo6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                j4bVar2.l(oo6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                j4bVar2.l(oo6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            j4bVar.l(c(x24Var), false);
            b(vg0VarArr[0], arrayList2.size() > 0 ? (f17) arrayList2.get(0) : null);
            b(vg0VarArr[1], arrayList2.size() > 1 ? (f17) arrayList2.get(1) : null);
            b(vg0VarArr[2], arrayList2.size() > 2 ? (f17) arrayList2.get(2) : null);
        }
        x24 x24Var2 = x24VarArr[0];
        String str = this.J;
        if (str != null) {
            ((j4b) x24Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (jwaVar = this.L) == null) {
            return;
        }
        ((en3) jwaVar).g(b2);
    }

    public final void j() {
        xia xiaVar = this.K;
        if (xiaVar != null) {
            an.r(xiaVar);
            this.K = null;
        }
        this.I = false;
        for (x24 x24Var : this.a) {
            j4b j4bVar = (j4b) x24Var.e;
            j4bVar.setAlpha(1.0f);
            j4bVar.setScaleX(1.0f);
            j4bVar.setScaleY(1.0f);
            ((j4b) x24Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        x24[] x24VarArr = this.a;
        x24 x24Var = x24VarArr[0];
        x24 x24Var2 = x24VarArr[1];
        x24VarArr[0] = x24Var2;
        x24VarArr[1] = x24Var;
        x24Var2.getClass();
        x24VarArr[0].setVisibility(0);
        x24VarArr[0].setScaleX(0.8f);
        x24VarArr[0].setScaleY(0.8f);
        x24VarArr[0].setAlpha(0.0f);
        x24VarArr[0].setTranslationY(an.M(20.0f));
        ViewPropertyAnimator translationY = x24VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        c93 c93Var = c93.h;
        g09.u(translationY, c93Var, 320L);
        x24 x24Var3 = x24VarArr[1];
        x24Var3.getClass();
        x24Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-an.M(20.0f)).setInterpolator(c93Var).setDuration(320L).withEndAction(new xia(x24Var3, (byte) 14)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.c).b(this, q28.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.c).n(this, q28.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (x24 x24Var : this.a) {
            ((LinearLayout) x24Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(jwa jwaVar) {
        this.L = jwaVar;
    }
}
