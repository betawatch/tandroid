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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cwa extends FrameLayout implements r18 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public cla K;
    public bwa L;
    public final v14[] a;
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

    public cwa(Activity activity, f6c f6cVar) {
        super(activity);
        this.a = new v14[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            v14[] v14VarArr = this.a;
            if (i >= v14VarArr.length) {
                v14VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                v14VarArr[i] = new v14(this, activity, f6cVar);
                addView(this.a[i], zdf.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(v14 v14Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) v14Var.c;
        xf0 xf0Var = (xf0) v14Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) v14Var.c).setVisibility(0);
        ((FrameLayout) v14Var.h).setVisibility(8);
        ((ImageView) v14Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((t3b) v14Var.d).l(str2, false);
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
        ((t3b) v14Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = kj4.x(photo.sizes, v18.q5, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(webPage.photo.sizes, cm.M(40.0f), false, null, false);
            if (x != null) {
                xf0Var.setRoundRadius(cm.M(4.0f));
                xf0Var.h(1, 0L, qy5.f(x, webPage.photo), qy5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                xf0Var.setVisibility(0);
            } else {
                xf0Var.setVisibility(8);
            }
        } else {
            xf0Var.setVisibility(8);
        }
        ((LinearLayout) v14Var.b).setClickable(false);
    }

    public static void b(xf0 xf0Var, p07 p07Var) {
        if (p07Var == null) {
            xf0Var.setVisibility(8);
            return;
        }
        int i = p07Var.C;
        xf0Var.setVisibility(0);
        xf0Var.r();
        String str = p07Var.c;
        if (str != null) {
            xf0Var.p(str, null, null);
            return;
        }
        if (p07Var.I == null) {
            xf0Var.setImageDrawable(null);
            return;
        }
        if (p07Var.b) {
            StringBuilder m = le9.m(i, "vthumb://", ":");
            m.append(p07Var.I);
            xf0Var.p(m.toString(), null, null);
        } else {
            xf0Var.s(p07Var.J, p07Var.K, true);
            xf0Var.p("thumb://" + i + ":" + p07Var.I, null, null);
        }
    }

    public final String c(v14 v14Var) {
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
                sb.append(on6.M0(2131745505, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? gl3.k(i2, longValue) : gl3.r(i2, longValue));
            }
        }
        String a0 = on6.a0(null, null, 2131745037, sb.toString());
        t3b t3bVar = (t3b) v14Var.e;
        return (arrayList.size() > 2 || t3bVar.getPaint().measureText(a0) > ((float) (t3bVar.getMeasuredWidth() <= 0 ? cm.q.x - cm.M(140.0f) : t3bVar.getMeasuredWidth()))) ? on6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.y0 && this.x != null && i2 == this.c) {
            cu6 cu6Var = (cu6) objArr[0];
            for (int i3 = 0; i3 < cu6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) cu6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            bwa bwaVar = this.L;
                            if (bwaVar != null) {
                                ((hm3) bwaVar).g(0);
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
        bwa bwaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = cm.S.matcher(charSequence);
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
                    v14[] v14VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(v14VarArr[0], webPage, str);
                    } else {
                        v14 v14Var = v14VarArr[0];
                        ((ImageView) v14Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) v14Var.c).setVisibility(0);
                        ((FrameLayout) v14Var.h).setVisibility(8);
                        ((xf0) v14Var.r).setVisibility(8);
                        ((ImageView) v14Var.s).setVisibility(0);
                        ((t3b) v14Var.d).l(on6.M0(2131750398, null), false);
                        ((t3b) v14Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) v14Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new qn7((Object) this, i2, (Object) str, (byte) 14));
                        }
                    }
                    v14 v14Var2 = v14VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((t3b) v14Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (bwaVar = this.L) == null) {
                        return;
                    }
                    ((hm3) bwaVar).g(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                bwa bwaVar2 = this.L;
                if (bwaVar2 != null) {
                    ((hm3) bwaVar2).g(0);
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

    public final xf0 f(int i) {
        xf0[] xf0VarArr;
        if (this.b != 1 || (xf0VarArr = (xf0[]) this.a[0].n) == null || i < 0 || i >= xf0VarArr.length || xf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return xf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = ztc.h(k5.a(i).a).e();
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
        int i3 = v18.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                v18.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            v18.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            v18.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        bwa bwaVar;
        h(i);
        this.d = ztc.h(k5.a(i).a).e();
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
        v14[] v14VarArr = this.a;
        v14 v14Var = v14VarArr[0];
        ImageView imageView = (ImageView) v14Var.c;
        t3b t3bVar = (t3b) v14Var.e;
        xf0[] xf0VarArr = (xf0[]) v14Var.n;
        t3b t3bVar2 = (t3b) v14Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) v14Var.c).setVisibility(0);
        ((xf0) v14Var.r).setVisibility(8);
        ((FrameLayout) v14Var.h).setVisibility(0);
        ((ImageView) v14Var.s).setVisibility(8);
        ((LinearLayout) v14Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            t3bVar2.l("", false);
            t3bVar.l("", false);
            for (xf0 xf0Var : xf0VarArr) {
                xf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((p07) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                t3bVar2.l(on6.M0(((p07) arrayList2.get(0)).b ? 2131745031 : 2131745042, null), false);
            } else if (i2 == 0) {
                t3bVar2.l(on6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                t3bVar2.l(on6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                t3bVar2.l(on6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            t3bVar.l(c(v14Var), false);
            b(xf0VarArr[0], arrayList2.size() > 0 ? (p07) arrayList2.get(0) : null);
            b(xf0VarArr[1], arrayList2.size() > 1 ? (p07) arrayList2.get(1) : null);
            b(xf0VarArr[2], arrayList2.size() > 2 ? (p07) arrayList2.get(2) : null);
        }
        v14 v14Var2 = v14VarArr[0];
        String str = this.J;
        if (str != null) {
            ((t3b) v14Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (bwaVar = this.L) == null) {
            return;
        }
        ((hm3) bwaVar).g(b2);
    }

    public final void j() {
        cla claVar = this.K;
        if (claVar != null) {
            cm.r(claVar);
            this.K = null;
        }
        this.I = false;
        for (v14 v14Var : this.a) {
            t3b t3bVar = (t3b) v14Var.e;
            t3bVar.setAlpha(1.0f);
            t3bVar.setScaleX(1.0f);
            t3bVar.setScaleY(1.0f);
            ((t3b) v14Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        v14[] v14VarArr = this.a;
        v14 v14Var = v14VarArr[0];
        v14 v14Var2 = v14VarArr[1];
        v14VarArr[0] = v14Var2;
        v14VarArr[1] = v14Var;
        v14Var2.getClass();
        v14VarArr[0].setVisibility(0);
        v14VarArr[0].setScaleX(0.8f);
        v14VarArr[0].setScaleY(0.8f);
        v14VarArr[0].setAlpha(0.0f);
        v14VarArr[0].setTranslationY(cm.M(20.0f));
        ViewPropertyAnimator translationY = v14VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 320L);
        v14 v14Var3 = v14VarArr[1];
        v14Var3.getClass();
        v14Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cm.M(20.0f)).setInterpolator(i83Var).setDuration(320L).withEndAction(new cla(v14Var3, (byte) 10)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.c).b(this, v18.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.c).n(this, v18.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (v14 v14Var : this.a) {
            ((LinearLayout) v14Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(bwa bwaVar) {
        this.L = bwaVar;
    }
}
