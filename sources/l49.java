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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class l49 extends FrameLayout implements zr7 {
    public static final long[] L = {5449505950283078474L, 5420315771991497307L, 5373141891321699086L, 5373026167722876724L, 5435957248314579621L, 5440354006335495210L, 5436040291507247633L, 5445284980978621387L, 5442983582882601962L, 5409008750893734809L, 5371017798065592581L, 5472030678633684592L, 5467583879948803288L, 5471952986970267163L, 5415696465945173620L, 5397915559037785261L, 5283020991981693429L, 5283051451889756068L, 5282816560128336499L, 5465449362807070392L, 5470012829983580233L};
    public static final PorterDuffColorFilter M = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    public TLRPC.TL_messages_stickerSet E;
    public boolean F;
    public boolean G;
    public final HashSet H;
    public final HashSet I;
    public ArrayList J;
    public boolean K;
    public final int a;
    public final y49 b;
    public final g49 c;
    public final l95 d;
    public final e49 e;
    public final d07 f;
    public final k49 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public l49(Activity activity, int i, y49 y49Var) {
        super(activity);
        z49 z49Var = (z49) this;
        e49 e49Var = new e49(z49Var);
        this.e = e49Var;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.H = new HashSet();
        this.I = new HashSet();
        this.a = i;
        this.b = y49Var;
        this.x = xgc.h(i).p();
        g49 g49Var = new g49(activity, null);
        this.c = g49Var;
        l95 l95Var = new l95(this.r);
        this.d = l95Var;
        l95Var.O = new as1(z49Var, (byte) 13);
        g49Var.setLayoutManager(l95Var);
        d07 d07Var = new d07(g49Var, l95Var);
        this.f = d07Var;
        d07Var.r = new dy3(z49Var, (byte) 2);
        g49Var.setAdapter(e49Var);
        g49Var.setSelectorDrawableColor(0);
        g49Var.setOnItemClickListener(new uj4(y49Var, (byte) 28));
        g49Var.setItemAnimator(null);
        g49Var.setOverScrollMode(2);
        g49Var.setVerticalScrollBarEnabled(false);
        g49Var.setClipToPadding(false);
        g49Var.j(new lu7(z49Var, (byte) 8));
        addView(g49Var, sye.c(-1.0f, -1));
        k49 k49Var = new k49(z49Var, activity);
        this.h = k49Var;
        addView(k49Var, sye.e(-1, 36, 48));
        e();
    }

    public static void b(Canvas canvas, Drawable drawable) {
        boolean d = d(drawable);
        if (d) {
            drawable.setColorFilter(M);
        }
        drawable.draw(canvas);
        if (d) {
            drawable.setColorFilter(null);
        }
    }

    public static boolean d(Drawable drawable) {
        return (drawable instanceof dm) && s87.B4(((dm) drawable).e);
    }

    public final ArrayList a() {
        if (this.J == null) {
            this.J = new ArrayList();
            for (String str : yg7.s1(this.a).Y3.getString("qrAppliedEmoji", "").split(",")) {
                try {
                    if (!str.isEmpty()) {
                        this.J.add(Long.valueOf(Long.parseLong(str)));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return this.J;
    }

    public final int c() {
        int S;
        g49 g49Var = this.c;
        int paddingTop = g49Var.getPaddingTop();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < g49Var.getChildCount(); i3++) {
            View childAt = g49Var.getChildAt(i3);
            this.d.getClass();
            int y = zc9.y(childAt);
            if (y >= paddingTop && y < i && (S = RecyclerView.S(childAt)) != -1) {
                i2 = S;
                i = y;
            }
        }
        if (i2 != -1) {
            return i2;
        }
        return 0;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.x0 && objArr.length > 0) {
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
        ArrayList<TLRPC.TL_stickerPack> arrayList;
        ArrayList<Long> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        int i;
        ArrayList arrayList4;
        int i2;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList5;
        int i3 = this.a;
        gw6 d0 = gw6.d0(i3);
        ArrayList<i49> arrayList6 = this.n;
        arrayList6.clear();
        ArrayList arrayList7 = new ArrayList();
        ArrayList t0 = d0.t0(5);
        int size = t0.size();
        int i4 = 0;
        while (true) {
            str = "application/x-tgsticker";
            if (i4 >= size) {
                break;
            }
            Object obj = t0.get(i4);
            i4++;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null && tL_messages_stickerSet.documents != null) {
                ArrayList arrayList8 = new ArrayList();
                ArrayList<TLRPC.Document> arrayList9 = tL_messages_stickerSet.documents;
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
                    arrayList7.add(new i49(2, tL_messages_stickerSet.set.title, arrayList8));
                }
            }
        }
        byte b = 21;
        if (this.E == null && !this.F) {
            this.F = true;
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            TLRPC.TL_messages_stickerSet m0 = gw6.d0(i3).m0(tL_inputStickerSetShortName, null, false, true, new km7(this, b));
            if (m0 != null && (arrayList5 = m0.documents) != null && !arrayList5.isEmpty()) {
                this.E = m0;
            }
        }
        ArrayList arrayList10 = new ArrayList(21);
        HashSet hashSet = this.I;
        hashSet.clear();
        if (this.E != null || this.G) {
            HashMap hashMap = new HashMap();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.E;
            if (tL_messages_stickerSet2 != null && (arrayList3 = tL_messages_stickerSet2.documents) != null) {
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
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.E;
            if (tL_messages_stickerSet3 != null && (arrayList = tL_messages_stickerSet3.packs) != null) {
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    TLRPC.TL_stickerPack tL_stickerPack = arrayList.get(i7);
                    i7++;
                    TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                    if (tL_stickerPack2 != null) {
                        j = 0;
                        String str4 = tL_stickerPack2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = tL_stickerPack2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = tL_stickerPack2.documents.get(0).longValue();
                            break;
                        }
                    }
                }
            }
            j = 0;
            j2 = 0;
            int i8 = 0;
            while (i8 < 21) {
                long j3 = (i8 == 4 && j2 != j && hashMap.containsKey(Long.valueOf(j2))) ? j2 : L[i8];
                TLRPC.Document document6 = (TLRPC.Document) hashMap.get(Long.valueOf(j3));
                if (document6 == null) {
                    document6 = dm.e(i3, j3);
                }
                if (document6 != null) {
                    arrayList10.add(document6);
                    hashSet.add(Long.valueOf(document6.id));
                } else if (this.H.add(Long.valueOf(j3))) {
                    dm.g(i3).b(j3, new i87(this, (byte) 1));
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
            arrayList6.add(new i49(0, of6.M0(2131746211, null), arrayList10));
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
                document = dm.e(i3, longValue);
            }
            if (document != null && str2.equals(document.mime_type) && hashSet2.add(Long.valueOf(document.id))) {
                arrayList11.add(document);
            }
            i11 = i2 + 1;
            a = arrayList4;
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList12 = sx3.i;
            if (i13 >= arrayList12.size() || arrayList11.size() >= i10) {
                break;
            }
            String str5 = (String) arrayList12.get(i13);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    TLRPC.Document e = dm.e(i3, Long.parseLong(str5.substring(9)));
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
            arrayList6.add(new i49(1, of6.M0(2131746075, null), arrayList11));
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i14 = 0;
        int i15 = 0;
        while (i14 < size6) {
            i49 i49Var = arrayList6.get(i14);
            i14++;
            i49 i49Var2 = i49Var;
            i49Var2.d = i15;
            i15 += i49Var2.c.size() + (i49Var2.b != null ? i : 0);
        }
        this.s = i15;
        this.e.f();
        k49 k49Var = this.h;
        k49Var.setSections(arrayList6);
        k49Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((i49) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public g49 getGrid() {
        return this.c;
    }

    public k49 getTabs() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ds7.f(i).b(this, ds7.x0);
        ds7.f(i).b(this, ds7.B0);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.x0);
        ds7.f(i).n(this, ds7.B0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        g49 g49Var = this.c;
        int max = Math.max(5, ((i - g49Var.getPaddingLeft()) - g49Var.getPaddingRight()) / ol.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new b49(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        int i2 = 0;
        while (true) {
            g49 g49Var = this.c;
            if (i2 >= g49Var.getChildCount()) {
                return;
            }
            View childAt = g49Var.getChildAt(i2);
            if (childAt instanceof h49) {
                ((h49) childAt).a.setTextColor(i);
            }
            i2++;
        }
    }
}
