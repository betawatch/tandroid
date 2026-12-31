// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class d49 extends FrameLayout implements ss7 {
    public static final long[] O = {5449505950283078474L, 5420315771991497307L, 5373141891321699086L, 5373026167722876724L, 5435957248314579621L, 5440354006335495210L, 5436040291507247633L, 5445284980978621387L, 5442983582882601962L, 5409008750893734809L, 5371017798065592581L, 5472030678633684592L, 5467583879948803288L, 5471952986970267163L, 5415696465945173620L, 5397915559037785261L, 5283020991981693429L, 5283051451889756068L, 5282816560128336499L, 5465449362807070392L, 5470012829983580233L};
    public static final PorterDuffColorFilter P = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    public dpd H;
    public boolean I;
    public boolean J;
    public final HashSet K;
    public final HashSet L;
    public ArrayList M;
    public boolean N;
    public final int a;
    public final q49 b;
    public final y39 c;
    public final va5 d;
    public final w39 e;
    public final vz6 f;
    public final c49 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public d49(Activity activity, int i, q49 q49Var) {
        super(activity);
        r49 r49Var = (r49) this;
        w39 w39Var = new w39(r49Var);
        this.e = w39Var;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.K = new HashSet();
        this.L = new HashSet();
        this.a = i;
        this.b = q49Var;
        this.x = zhf.h(i).p();
        y39 y39Var = new y39(activity, null);
        this.c = y39Var;
        va5 va5Var = new va5(this.r);
        this.d = va5Var;
        va5Var.O = new rv(r49Var, (byte) 17);
        y39Var.setLayoutManager(va5Var);
        vz6 vz6Var = new vz6(y39Var, va5Var);
        this.f = vz6Var;
        vz6Var.i = new hy3(r49Var, (byte) 3);
        y39Var.setAdapter(w39Var);
        y39Var.setSelectorDrawableColor(0);
        y39Var.setOnItemClickListener(new t39(q49Var, (byte) 0));
        y39Var.setItemAnimator(null);
        y39Var.setOverScrollMode(2);
        y39Var.setVerticalScrollBarEnabled(false);
        y39Var.setClipToPadding(false);
        y39Var.l(new q87(r49Var, (byte) 13));
        addView(y39Var, g2i.c(-1.0f, -1));
        c49 c49Var = new c49(r49Var, activity);
        this.h = c49Var;
        addView(c49Var, g2i.e(-1, 36, 48));
        e();
    }

    public static void b(Canvas canvas, Drawable drawable) {
        boolean d = d(drawable);
        if (d) {
            drawable.setColorFilter(P);
        }
        drawable.draw(canvas);
        if (d) {
            drawable.setColorFilter(null);
        }
    }

    public static boolean d(Drawable drawable) {
        return (drawable instanceof en) && z77.P4(((en) drawable).e);
    }

    public final ArrayList a() {
        if (this.M == null) {
            this.M = new ArrayList();
            for (String str : gg7.w1(this.a).d4.getString("qrAppliedEmoji", "").split(",")) {
                try {
                    if (!str.isEmpty()) {
                        this.M.add(Long.valueOf(Long.parseLong(str)));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return this.M;
    }

    public final int c() {
        int U;
        y39 y39Var = this.c;
        int paddingTop = y39Var.getPaddingTop();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < y39Var.getChildCount(); i3++) {
            View childAt = y39Var.getChildAt(i3);
            this.d.getClass();
            int y = cc9.y(childAt);
            if (y >= paddingTop && y < i && (U = RecyclerView.U(childAt)) != -1) {
                i2 = U;
                i = y;
            }
        }
        if (i2 != -1) {
            return i2;
        }
        return 0;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.z0 && objArr.length > 0) {
            Object obj = objArr[0];
            if ((obj instanceof Integer) && ((Integer) obj).intValue() != 5) {
                return;
            }
        }
        e();
    }

    public final void e() {
        String str;
        String str2;
        long j;
        long j2;
        ArrayList<qzc> arrayList;
        ArrayList<Long> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        int i;
        ArrayList arrayList4;
        int i2;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList5;
        int i3 = this.a;
        cw6 e0 = cw6.e0(i3);
        ArrayList<a49> arrayList6 = this.n;
        arrayList6.clear();
        ArrayList arrayList7 = new ArrayList();
        ArrayList u0 = e0.u0(5);
        int size = u0.size();
        int i4 = 0;
        while (true) {
            str = "application/x-tgsticker";
            if (i4 >= size) {
                break;
            }
            Object obj = u0.get(i4);
            i4++;
            dpd dpdVar = (dpd) obj;
            if (dpdVar != null && dpdVar.set != null && dpdVar.documents != null) {
                ArrayList arrayList8 = new ArrayList();
                ArrayList<TLRPC.Document> arrayList9 = dpdVar.documents;
                int size2 = arrayList9.size();
                int i5 = 0;
                while (i5 < size2) {
                    TLRPC.Document document2 = arrayList9.get(i5);
                    i5++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null && "application/x-tgsticker".equals(document3.mime_type)) {
                        arrayList8.add(document3);
                    }
                }
                if (!arrayList8.isEmpty()) {
                    arrayList7.add(new a49(2, dpdVar.set.title, arrayList8));
                }
            }
        }
        if (this.H == null && !this.I) {
            this.I = true;
            c7c c7cVar = new c7c();
            c7cVar.short_name = "RestrictedEmoji";
            dpd n0 = cw6.e0(i3).n0(c7cVar, null, false, true, new i87(this, (byte) 22));
            if (n0 != null && (arrayList5 = n0.documents) != null && !arrayList5.isEmpty()) {
                this.H = n0;
            }
        }
        ArrayList arrayList10 = new ArrayList(21);
        HashSet hashSet = this.L;
        hashSet.clear();
        if (this.H != null || this.J) {
            HashMap hashMap = new HashMap();
            dpd dpdVar2 = this.H;
            if (dpdVar2 != null && (arrayList3 = dpdVar2.documents) != null) {
                int size3 = arrayList3.size();
                int i6 = 0;
                while (i6 < size3) {
                    TLRPC.Document document4 = arrayList3.get(i6);
                    i6++;
                    TLRPC.Document document5 = document4;
                    String str3 = str;
                    if (document5 != null) {
                        hashMap.put(Long.valueOf(document5.id), document5);
                    }
                    str = str3;
                }
            }
            str2 = str;
            dpd dpdVar3 = this.H;
            if (dpdVar3 != null && (arrayList = dpdVar3.packs) != null) {
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    qzc qzcVar = arrayList.get(i7);
                    i7++;
                    qzc qzcVar2 = qzcVar;
                    if (qzcVar2 != null) {
                        j = 0;
                        String str4 = qzcVar2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = qzcVar2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = qzcVar2.documents.get(0).longValue();
                            break;
                        }
                    }
                }
            }
            j = 0;
            j2 = 0;
            int i8 = 0;
            while (i8 < 21) {
                long j3 = (i8 == 4 && j2 != j && hashMap.containsKey(Long.valueOf(j2))) ? j2 : O[i8];
                TLRPC.Document document6 = (TLRPC.Document) hashMap.get(Long.valueOf(j3));
                if (document6 == null) {
                    document6 = en.e(i3, j3);
                }
                if (document6 != null) {
                    arrayList10.add(document6);
                    hashSet.add(Long.valueOf(document6.id));
                } else if (this.K.add(Long.valueOf(j3))) {
                    en.g(i3).b(j3, new q77(this, (byte) 1));
                }
                i8++;
            }
        } else {
            for (int i9 = 0; i9 < 21; i9++) {
                arrayList10.add(new TLRPC.TL_documentEmpty());
            }
            str2 = "application/x-tgsticker";
        }
        if (!arrayList10.isEmpty()) {
            arrayList6.add(new a49(0, rf6.M0(2131746028, null), arrayList10));
        }
        ArrayList arrayList11 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        int i10 = this.r * 3;
        ArrayList a = a();
        int i11 = 0;
        while (i11 < a.size() && arrayList11.size() < i10) {
            long longValue = ((Long) a.get(i11)).longValue();
            int size5 = arrayList10.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size5) {
                    arrayList4 = a;
                    i2 = i11;
                    document = null;
                    break;
                }
                Object obj2 = arrayList10.get(i12);
                i12++;
                document = (TLRPC.Document) obj2;
                arrayList4 = a;
                i2 = i11;
                if (document.id == longValue) {
                    break;
                }
                a = arrayList4;
                i11 = i2;
            }
            if (document == null) {
                document = en.e(i3, longValue);
            }
            if (document != null && str2.equals(document.mime_type) && hashSet2.add(Long.valueOf(document.id))) {
                arrayList11.add(document);
            }
            i11 = i2 + 1;
            a = arrayList4;
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList12 = wx3.i;
            if (i13 >= arrayList12.size() || arrayList11.size() >= i10) {
                break;
            }
            String str5 = (String) arrayList12.get(i13);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    TLRPC.Document e = en.e(i3, Long.parseLong(str5.substring(9)));
                    if ((e != null && str2.equals(e.mime_type)) && hashSet2.add(Long.valueOf(e.id))) {
                        arrayList11.add(e);
                    }
                } catch (NumberFormatException unused) {
                }
            }
            i13++;
        }
        if (arrayList11.isEmpty()) {
            i = 1;
        } else {
            i = 1;
            arrayList6.add(new a49(1, rf6.M0(2131745892, null), arrayList11));
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i14 = 0;
        int i15 = 0;
        while (i14 < size6) {
            a49 a49Var = arrayList6.get(i14);
            i14++;
            a49 a49Var2 = a49Var;
            a49Var2.d = i15;
            i15 += a49Var2.c.size() + (a49Var2.b != null ? i : 0);
        }
        this.s = i15;
        this.e.f();
        c49 c49Var = this.h;
        c49Var.setSections(arrayList6);
        c49Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((a49) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public y39 getGrid() {
        return this.c;
    }

    public c49 getTabs() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ws7.f(i).b(this, ws7.z0);
        ws7.f(i).b(this, ws7.D0);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.z0);
        ws7.f(i).n(this, ws7.D0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        y39 y39Var = this.c;
        int max = Math.max(5, ((i - y39Var.getPaddingLeft()) - y39Var.getPaddingRight()) / pm.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new s39(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        int i2 = 0;
        while (true) {
            y39 y39Var = this.c;
            if (i2 >= y39Var.getChildCount()) {
                return;
            }
            View childAt = y39Var.getChildAt(i2);
            if (childAt instanceof z39) {
                ((z39) childAt).a.setTextColor(i);
            }
            i2++;
        }
    }
}
