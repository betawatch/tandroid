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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mha extends FrameLayout implements kp7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public xy9 H;
    public lha I;
    public final ex3[] a;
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

    public mha(Activity activity, wqb wqbVar) {
        super(activity);
        this.a = new ex3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            ex3[] ex3VarArr = this.a;
            if (i >= ex3VarArr.length) {
                ex3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                ex3VarArr[i] = new ex3(this, activity, wqbVar);
                addView(this.a[i], dve.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(ex3 ex3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) ex3Var.c;
        df0 df0Var = (df0) ex3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) ex3Var.c).setVisibility(0);
        ((FrameLayout) ex3Var.h).setVisibility(8);
        ((ImageView) ex3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((yoa) ex3Var.d).l(str2, false);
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
        ((yoa) ex3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize w = ad4.w(photo.sizes, op7.q5, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(webPage.photo.sizes, hm.L(40.0f), false, null, false);
            if (w != null) {
                df0Var.setRoundRadius(hm.L(4.0f));
                df0Var.i(1, 0L, ep5.f(w, webPage.photo), ep5.f(w2, webPage.photo), webPage, "50_50", "50_50_b", null);
                df0Var.setVisibility(0);
            } else {
                df0Var.setVisibility(8);
            }
        } else {
            df0Var.setVisibility(8);
        }
        ((LinearLayout) ex3Var.b).setClickable(false);
    }

    public static void b(df0 df0Var, lq6 lq6Var) {
        if (lq6Var == null) {
            df0Var.setVisibility(8);
            return;
        }
        int i = lq6Var.C;
        df0Var.setVisibility(0);
        df0Var.r();
        String str = lq6Var.c;
        if (str != null) {
            df0Var.p(str, null, null);
            return;
        }
        if (lq6Var.I == null) {
            df0Var.setImageDrawable(null);
            return;
        }
        if (lq6Var.b) {
            StringBuilder m = mk9.m(i, "vthumb://", ":");
            m.append(lq6Var.I);
            df0Var.p(m.toString(), null, null);
        } else {
            df0Var.s(lq6Var.J, lq6Var.K, true);
            df0Var.p("thumb://" + i + ":" + lq6Var.I, null, null);
        }
    }

    public final String c(ex3 ex3Var) {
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
                sb.append(nd6.M0(2131745597, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? fh3.k(i2, longValue) : fh3.r(i2, longValue));
            }
        }
        String a0 = nd6.a0(null, null, 2131745135, sb.toString());
        yoa yoaVar = (yoa) ex3Var.e;
        return (arrayList.size() > 2 || yoaVar.getPaint().measureText(a0) > ((float) (yoaVar.getMeasuredWidth() <= 0 ? hm.q.x - hm.L(140.0f) : yoaVar.getMeasuredWidth()))) ? nd6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.w0 && this.x != null && i2 == this.c) {
            zj6 zj6Var = (zj6) objArr[0];
            for (int i3 = 0; i3 < zj6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) zj6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            lha lhaVar = this.I;
                            if (lhaVar != null) {
                                ((gi3) lhaVar).e(0);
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
        lha lhaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = hm.S.matcher(charSequence);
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
                    ex3[] ex3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(ex3VarArr[0], webPage, str);
                    } else {
                        ex3 ex3Var = ex3VarArr[0];
                        ((ImageView) ex3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) ex3Var.c).setVisibility(0);
                        ((FrameLayout) ex3Var.h).setVisibility(8);
                        ((df0) ex3Var.r).setVisibility(8);
                        ((ImageView) ex3Var.s).setVisibility(0);
                        ((yoa) ex3Var.d).l(nd6.M0(2131750400, null), false);
                        ((yoa) ex3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) ex3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new ld7((Object) this, i2, (Object) str, (byte) 11));
                        }
                    }
                    ex3 ex3Var2 = ex3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((yoa) ex3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (lhaVar = this.I) == null) {
                        return;
                    }
                    ((gi3) lhaVar).e(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                lha lhaVar2 = this.I;
                if (lhaVar2 != null) {
                    ((gi3) lhaVar2).e(0);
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

    public final df0 f(int i) {
        df0[] df0VarArr;
        if (this.b != 1 || (df0VarArr = (df0[]) this.a[0].n) == null || i < 0 || i >= df0VarArr.length || df0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return df0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = aec.h(k5.a(i).a).e();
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
        int i3 = op7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                op7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            op7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            op7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        lha lhaVar;
        h(i);
        this.d = aec.h(k5.a(i).a).e();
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
        ex3[] ex3VarArr = this.a;
        ex3 ex3Var = ex3VarArr[0];
        ImageView imageView = (ImageView) ex3Var.c;
        yoa yoaVar = (yoa) ex3Var.e;
        df0[] df0VarArr = (df0[]) ex3Var.n;
        yoa yoaVar2 = (yoa) ex3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) ex3Var.c).setVisibility(0);
        ((df0) ex3Var.r).setVisibility(8);
        ((FrameLayout) ex3Var.h).setVisibility(0);
        ((ImageView) ex3Var.s).setVisibility(8);
        ((LinearLayout) ex3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            yoaVar2.l("", false);
            yoaVar.l("", false);
            for (df0 df0Var : df0VarArr) {
                df0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((lq6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                yoaVar2.l(nd6.M0(((lq6) arrayList2.get(0)).b ? 2131745129 : 2131745140, null), false);
            } else if (i2 == 0) {
                yoaVar2.l(nd6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                yoaVar2.l(nd6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                yoaVar2.l(nd6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            yoaVar.l(c(ex3Var), false);
            b(df0VarArr[0], arrayList2.size() > 0 ? (lq6) arrayList2.get(0) : null);
            b(df0VarArr[1], arrayList2.size() > 1 ? (lq6) arrayList2.get(1) : null);
            b(df0VarArr[2], arrayList2.size() > 2 ? (lq6) arrayList2.get(2) : null);
        }
        ex3 ex3Var2 = ex3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((yoa) ex3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (lhaVar = this.I) == null) {
            return;
        }
        ((gi3) lhaVar).e(b2);
    }

    public final void j() {
        xy9 xy9Var = this.H;
        if (xy9Var != null) {
            hm.r(xy9Var);
            this.H = null;
        }
        this.F = false;
        for (ex3 ex3Var : this.a) {
            yoa yoaVar = (yoa) ex3Var.e;
            yoaVar.setAlpha(1.0f);
            yoaVar.setScaleX(1.0f);
            yoaVar.setScaleY(1.0f);
            ((yoa) ex3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        ex3[] ex3VarArr = this.a;
        ex3 ex3Var = ex3VarArr[0];
        ex3 ex3Var2 = ex3VarArr[1];
        ex3VarArr[0] = ex3Var2;
        ex3VarArr[1] = ex3Var;
        ex3Var2.getClass();
        ex3VarArr[0].setVisibility(0);
        ex3VarArr[0].setScaleX(0.8f);
        ex3VarArr[0].setScaleY(0.8f);
        ex3VarArr[0].setAlpha(0.0f);
        ex3VarArr[0].setTranslationY(hm.L(20.0f));
        ViewPropertyAnimator translationY = ex3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        r53 r53Var = r53.h;
        um8.t(translationY, r53Var, 320L);
        ex3 ex3Var3 = ex3VarArr[1];
        ex3Var3.getClass();
        ex3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-hm.L(20.0f)).setInterpolator(r53Var).setDuration(320L).withEndAction(new xy9(ex3Var3, (byte) 21)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.c).b(this, op7.w0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.c).n(this, op7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (ex3 ex3Var : this.a) {
            ((LinearLayout) ex3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(lha lhaVar) {
        this.I = lhaVar;
    }
}
