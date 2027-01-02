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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class t09 extends FrameLayout implements fq7 {
    public static final long[] O = {5449505950283078474L, 5420315771991497307L, 5373141891321699086L, 5373026167722876724L, 5435957248314579621L, 5440354006335495210L, 5436040291507247633L, 5445284980978621387L, 5442983582882601962L, 5409008750893734809L, 5371017798065592581L, 5472030678633684592L, 5467583879948803288L, 5471952986970267163L, 5415696465945173620L, 5397915559037785261L, 5283020991981693429L, 5283051451889756068L, 5282816560128336499L, 5465449362807070392L, 5470012829983580233L};
    public static final PorterDuffColorFilter P = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    public jpd H;
    public boolean I;
    public boolean J;
    public final HashSet K;
    public final HashSet L;
    public ArrayList M;
    public boolean N;
    public final int a;
    public final mq6 b;
    public final o09 c;
    public final z85 d;
    public final xs e;
    public final ox6 f;
    public final s09 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public t09(Activity activity, int i, mq6 mq6Var) {
        super(activity);
        f19 f19Var = (f19) this;
        xs xsVar = new xs(f19Var, (byte) 8);
        this.e = xsVar;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.K = new HashSet();
        this.L = new HashSet();
        this.a = i;
        this.b = mq6Var;
        this.x = yhf.h(i).p();
        o09 o09Var = new o09(activity, null);
        this.c = o09Var;
        z85 z85Var = new z85(this.r);
        this.d = z85Var;
        z85Var.O = new rv(f19Var, (byte) 17);
        o09Var.setLayoutManager(z85Var);
        ox6 ox6Var = new ox6(o09Var, z85Var);
        this.f = ox6Var;
        ox6Var.d = new uw3(f19Var, (byte) 3);
        o09Var.setAdapter(xsVar);
        o09Var.setSelectorDrawableColor(0);
        o09Var.setOnItemClickListener(new k09(mq6Var, (byte) 0));
        o09Var.setItemAnimator(null);
        o09Var.setOverScrollMode(2);
        o09Var.setVerticalScrollBarEnabled(false);
        o09Var.setClipToPadding(false);
        o09Var.l(new d67(f19Var, (byte) 13));
        addView(o09Var, f2i.c(-1.0f, -1));
        s09 s09Var = new s09(f19Var, activity);
        this.h = s09Var;
        addView(s09Var, f2i.e(-1, 36, 48));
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
        return (drawable instanceof en) && n57.P4(((en) drawable).e);
    }

    public final ArrayList a() {
        if (this.M == null) {
            this.M = new ArrayList();
            for (String str : rd7.w1(this.a).d4.getString("qrAppliedEmoji", "").split(",")) {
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
        o09 o09Var = this.c;
        int paddingTop = o09Var.getPaddingTop();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < o09Var.getChildCount(); i3++) {
            View childAt = o09Var.getChildAt(i3);
            this.d.getClass();
            int y = k89.y(childAt);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.z0 && objArr.length > 0) {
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
        ArrayList<tzc> arrayList;
        ArrayList<Long> arrayList2;
        ArrayList<dsb> arrayList3;
        int i;
        ArrayList arrayList4;
        int i2;
        dsb dsbVar;
        ArrayList<dsb> arrayList5;
        int i3 = this.a;
        ut6 e0 = ut6.e0(i3);
        ArrayList<q09> arrayList6 = this.n;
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
            jpd jpdVar = (jpd) obj;
            if (jpdVar != null && jpdVar.set != null && jpdVar.documents != null) {
                ArrayList arrayList8 = new ArrayList();
                ArrayList<dsb> arrayList9 = jpdVar.documents;
                int size2 = arrayList9.size();
                int i5 = 0;
                while (i5 < size2) {
                    dsb dsbVar2 = arrayList9.get(i5);
                    i5++;
                    dsb dsbVar3 = dsbVar2;
                    if (dsbVar3 != null && "application/x-tgsticker".equals(dsbVar3.mime_type)) {
                        arrayList8.add(dsbVar3);
                    }
                }
                if (!arrayList8.isEmpty()) {
                    arrayList7.add(new q09(2, jpdVar.set.title, arrayList8));
                }
            }
        }
        if (this.H == null && !this.I) {
            this.I = true;
            m5c m5cVar = new m5c();
            m5cVar.short_name = "RestrictedEmoji";
            jpd n0 = ut6.e0(i3).n0(m5cVar, null, false, true, new w57(this, (byte) 22));
            if (n0 != null && (arrayList5 = n0.documents) != null && !arrayList5.isEmpty()) {
                this.H = n0;
            }
        }
        ArrayList arrayList10 = new ArrayList(21);
        HashSet hashSet = this.L;
        hashSet.clear();
        if (this.H != null || this.J) {
            HashMap hashMap = new HashMap();
            jpd jpdVar2 = this.H;
            if (jpdVar2 != null && (arrayList3 = jpdVar2.documents) != null) {
                int size3 = arrayList3.size();
                int i6 = 0;
                while (i6 < size3) {
                    dsb dsbVar4 = arrayList3.get(i6);
                    i6++;
                    dsb dsbVar5 = dsbVar4;
                    String str3 = str;
                    if (dsbVar5 != null) {
                        hashMap.put(Long.valueOf(dsbVar5.id), dsbVar5);
                    }
                    str = str3;
                }
            }
            str2 = str;
            jpd jpdVar3 = this.H;
            if (jpdVar3 != null && (arrayList = jpdVar3.packs) != null) {
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    tzc tzcVar = arrayList.get(i7);
                    i7++;
                    tzc tzcVar2 = tzcVar;
                    if (tzcVar2 != null) {
                        j = 0;
                        String str4 = tzcVar2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = tzcVar2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = tzcVar2.documents.get(0).longValue();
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
                dsb dsbVar6 = (dsb) hashMap.get(Long.valueOf(j3));
                if (dsbVar6 == null) {
                    dsbVar6 = en.e(i3, j3);
                }
                if (dsbVar6 != null) {
                    arrayList10.add(dsbVar6);
                    hashSet.add(Long.valueOf(dsbVar6.id));
                } else if (this.K.add(Long.valueOf(j3))) {
                    en.g(i3).b(j3, new e57(this, (byte) 1));
                }
                i8++;
            }
        } else {
            for (int i9 = 0; i9 < 21; i9++) {
                arrayList10.add(new ssb());
            }
            str2 = "application/x-tgsticker";
        }
        if (!arrayList10.isEmpty()) {
            arrayList6.add(new q09(0, md6.M0(2131746028, null), arrayList10));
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
                    dsbVar = null;
                    break;
                }
                Object obj2 = arrayList10.get(i12);
                i12++;
                dsbVar = (dsb) obj2;
                arrayList4 = a;
                i2 = i11;
                if (dsbVar.id == longValue) {
                    break;
                }
                a = arrayList4;
                i11 = i2;
            }
            if (dsbVar == null) {
                dsbVar = en.e(i3, longValue);
            }
            if (dsbVar != null && str2.equals(dsbVar.mime_type) && hashSet2.add(Long.valueOf(dsbVar.id))) {
                arrayList11.add(dsbVar);
            }
            i11 = i2 + 1;
            a = arrayList4;
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList12 = lw3.i;
            if (i13 >= arrayList12.size() || arrayList11.size() >= i10) {
                break;
            }
            String str5 = (String) arrayList12.get(i13);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    dsb e = en.e(i3, Long.parseLong(str5.substring(9)));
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
            arrayList6.add(new q09(1, md6.M0(2131745892, null), arrayList11));
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i14 = 0;
        int i15 = 0;
        while (i14 < size6) {
            q09 q09Var = arrayList6.get(i14);
            i14++;
            q09 q09Var2 = q09Var;
            q09Var2.d = i15;
            i15 += q09Var2.c.size() + (q09Var2.b != null ? i : 0);
        }
        this.s = i15;
        this.e.f();
        s09 s09Var = this.h;
        s09Var.setSections(arrayList6);
        s09Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((q09) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public o09 getGrid() {
        return this.c;
    }

    public s09 getTabs() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        jq7.f(i).b(this, jq7.z0);
        jq7.f(i).b(this, jq7.D0);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.z0);
        jq7.f(i).n(this, jq7.D0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        o09 o09Var = this.c;
        int max = Math.max(5, ((i - o09Var.getPaddingLeft()) - o09Var.getPaddingRight()) / pm.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new j09(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        int i2 = 0;
        while (true) {
            o09 o09Var = this.c;
            if (i2 >= o09Var.getChildCount()) {
                return;
            }
            View childAt = o09Var.getChildAt(i2);
            if (childAt instanceof p09) {
                ((p09) childAt).a.setTextColor(i);
            }
            i2++;
        }
    }
}
