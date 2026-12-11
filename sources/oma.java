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
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oma extends FrameLayout implements nu7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public jia H;
    public nma I;
    public final ky3[] a;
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

    public oma(Activity activity, ewb ewbVar) {
        super(activity);
        this.a = new ky3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            ky3[] ky3VarArr = this.a;
            if (i >= ky3VarArr.length) {
                ky3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                ky3VarArr[i] = new ky3(this, activity, ewbVar);
                addView(this.a[i], b1f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(ky3 ky3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) ky3Var.c;
        lf0 lf0Var = (lf0) ky3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) ky3Var.c).setVisibility(0);
        ((FrameLayout) ky3Var.h).setVisibility(8);
        ((ImageView) ky3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((kua) ky3Var.d).l(str2, false);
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
        ((kua) ky3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = gf4.x(photo.sizes, ru7.q5, false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(webPage.photo.sizes, am.M(40.0f), false, null, false);
            if (x != null) {
                lf0Var.setRoundRadius(am.M(4.0f));
                lf0Var.i(1, 0L, vs5.f(x, webPage.photo), vs5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                lf0Var.setVisibility(0);
            } else {
                lf0Var.setVisibility(8);
            }
        } else {
            lf0Var.setVisibility(8);
        }
        ((LinearLayout) ky3Var.b).setClickable(false);
    }

    public static void b(lf0 lf0Var, vt6 vt6Var) {
        if (vt6Var == null) {
            lf0Var.setVisibility(8);
            return;
        }
        int i = vt6Var.C;
        lf0Var.setVisibility(0);
        lf0Var.r();
        String str = vt6Var.c;
        if (str != null) {
            lf0Var.p(str, null, null);
            return;
        }
        if (vt6Var.I == null) {
            lf0Var.setImageDrawable(null);
            return;
        }
        if (vt6Var.b) {
            StringBuilder m = gp9.m(i, "vthumb://", ":");
            m.append(vt6Var.I);
            lf0Var.p(m.toString(), null, null);
        } else {
            lf0Var.s(vt6Var.J, vt6Var.K, true);
            lf0Var.p("thumb://" + i + ":" + vt6Var.I, null, null);
        }
    }

    public final String c(ky3 ky3Var) {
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
                sb.append(jh6.M0(2131745557, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? fi3.k(i2, longValue) : fi3.r(i2, longValue));
            }
        }
        String a0 = jh6.a0(null, null, 2131745089, sb.toString());
        kua kuaVar = (kua) ky3Var.e;
        return (arrayList.size() > 2 || kuaVar.getPaint().measureText(a0) > ((float) (kuaVar.getMeasuredWidth() <= 0 ? am.q.x - am.M(140.0f) : kuaVar.getMeasuredWidth()))) ? jh6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.y0 && this.x != null && i2 == this.c) {
            vn6 vn6Var = (vn6) objArr[0];
            for (int i3 = 0; i3 < vn6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) vn6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            nma nmaVar = this.I;
                            if (nmaVar != null) {
                                ((gj3) nmaVar).h(0);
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
        nma nmaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = am.S.matcher(charSequence);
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
                    ky3[] ky3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(ky3VarArr[0], webPage, str);
                    } else {
                        ky3 ky3Var = ky3VarArr[0];
                        ((ImageView) ky3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) ky3Var.c).setVisibility(0);
                        ((FrameLayout) ky3Var.h).setVisibility(8);
                        ((lf0) ky3Var.r).setVisibility(8);
                        ((ImageView) ky3Var.s).setVisibility(0);
                        ((kua) ky3Var.d).l(jh6.M0(2131750426, null), false);
                        ((kua) ky3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) ky3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new wg7((Object) this, i2, (Object) str, (byte) 14));
                        }
                    }
                    ky3 ky3Var2 = ky3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((kua) ky3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (nmaVar = this.I) == null) {
                        return;
                    }
                    ((gj3) nmaVar).h(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                nma nmaVar2 = this.I;
                if (nmaVar2 != null) {
                    ((gj3) nmaVar2).h(0);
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

    public final lf0 f(int i) {
        lf0[] lf0VarArr;
        if (this.b != 1 || (lf0VarArr = (lf0[]) this.a[0].n) == null || i < 0 || i >= lf0VarArr.length || lf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return lf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = djc.h(k5.a(i).a).e();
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
        int i3 = ru7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ru7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ru7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ru7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        nma nmaVar;
        h(i);
        this.d = djc.h(k5.a(i).a).e();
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
        ky3[] ky3VarArr = this.a;
        ky3 ky3Var = ky3VarArr[0];
        ImageView imageView = (ImageView) ky3Var.c;
        kua kuaVar = (kua) ky3Var.e;
        lf0[] lf0VarArr = (lf0[]) ky3Var.n;
        kua kuaVar2 = (kua) ky3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) ky3Var.c).setVisibility(0);
        ((lf0) ky3Var.r).setVisibility(8);
        ((FrameLayout) ky3Var.h).setVisibility(0);
        ((ImageView) ky3Var.s).setVisibility(8);
        ((LinearLayout) ky3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            kuaVar2.l("", false);
            kuaVar.l("", false);
            for (lf0 lf0Var : lf0VarArr) {
                lf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((vt6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                kuaVar2.l(jh6.M0(((vt6) arrayList2.get(0)).b ? 2131745083 : 2131745094, null), false);
            } else if (i2 == 0) {
                kuaVar2.l(jh6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                kuaVar2.l(jh6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                kuaVar2.l(jh6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            kuaVar.l(c(ky3Var), false);
            b(lf0VarArr[0], arrayList2.size() > 0 ? (vt6) arrayList2.get(0) : null);
            b(lf0VarArr[1], arrayList2.size() > 1 ? (vt6) arrayList2.get(1) : null);
            b(lf0VarArr[2], arrayList2.size() > 2 ? (vt6) arrayList2.get(2) : null);
        }
        ky3 ky3Var2 = ky3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((kua) ky3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (nmaVar = this.I) == null) {
            return;
        }
        ((gj3) nmaVar).h(b2);
    }

    public final void j() {
        jia jiaVar = this.H;
        if (jiaVar != null) {
            am.r(jiaVar);
            this.H = null;
        }
        this.F = false;
        for (ky3 ky3Var : this.a) {
            kua kuaVar = (kua) ky3Var.e;
            kuaVar.setAlpha(1.0f);
            kuaVar.setScaleX(1.0f);
            kuaVar.setScaleY(1.0f);
            ((kua) ky3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        ky3[] ky3VarArr = this.a;
        ky3 ky3Var = ky3VarArr[0];
        ky3 ky3Var2 = ky3VarArr[1];
        ky3VarArr[0] = ky3Var2;
        ky3VarArr[1] = ky3Var;
        ky3Var2.getClass();
        ky3VarArr[0].setVisibility(0);
        ky3VarArr[0].setScaleX(0.8f);
        ky3VarArr[0].setScaleY(0.8f);
        ky3VarArr[0].setAlpha(0.0f);
        ky3VarArr[0].setTranslationY(am.M(20.0f));
        ViewPropertyAnimator translationY = ky3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        r63 r63Var = r63.h;
        zr8.t(translationY, r63Var, 320L);
        ky3 ky3Var3 = ky3VarArr[1];
        ky3Var3.getClass();
        ky3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-am.M(20.0f)).setInterpolator(r63Var).setDuration(320L).withEndAction(new jia(ky3Var3, (byte) 2)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.c).b(this, ru7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.c).n(this, ru7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (ky3 ky3Var : this.a) {
            ((LinearLayout) ky3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(nma nmaVar) {
        this.I = nmaVar;
    }
}
