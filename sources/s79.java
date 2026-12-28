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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class s79 extends FrameLayout implements uv7 {
    public static final long[] O = {5449505950283078474L, 5420315771991497307L, 5373141891321699086L, 5373026167722876724L, 5435957248314579621L, 5440354006335495210L, 5436040291507247633L, 5445284980978621387L, 5442983582882601962L, 5409008750893734809L, 5371017798065592581L, 5472030678633684592L, 5467583879948803288L, 5471952986970267163L, 5415696465945173620L, 5397915559037785261L, 5283020991981693429L, 5283051451889756068L, 5282816560128336499L, 5465449362807070392L, 5470012829983580233L};
    public static final PorterDuffColorFilter P = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    public TLRPC.TL_messages_stickerSet H;
    public boolean I;
    public boolean J;
    public final HashSet K;
    public final HashSet L;
    public ArrayList M;
    public boolean N;
    public final int a;
    public final f89 b;
    public final n79 c;
    public final nd5 d;
    public final l79 e;
    public final m27 f;
    public final r79 h;
    public final ArrayList n;
    public int r;
    public int s;
    public boolean w;
    public final boolean x;
    public int y;

    public s79(Activity activity, int i, f89 f89Var) {
        super(activity);
        g89 g89Var = (g89) this;
        l79 l79Var = new l79(g89Var);
        this.e = l79Var;
        this.n = new ArrayList();
        this.r = 7;
        this.y = -1711276033;
        this.K = new HashSet();
        this.L = new HashSet();
        this.a = i;
        this.b = f89Var;
        this.x = b6f.h(i).p();
        n79 n79Var = new n79(activity, null);
        this.c = n79Var;
        nd5 nd5Var = new nd5(this.r);
        this.d = nd5Var;
        nd5Var.O = new ts0(g89Var, (byte) 15);
        n79Var.setLayoutManager(nd5Var);
        m27 m27Var = new m27(n79Var, nd5Var);
        this.f = m27Var;
        m27Var.i = new xz3(g89Var, (byte) 3);
        n79Var.setAdapter(l79Var);
        n79Var.setSelectorDrawableColor(0);
        n79Var.setOnItemClickListener(new i79(f89Var, (byte) 0));
        n79Var.setItemAnimator(null);
        n79Var.setOverScrollMode(2);
        n79Var.setVerticalScrollBarEnabled(false);
        n79Var.setClipToPadding(false);
        n79Var.l(new rc7(g89Var, (byte) 12));
        addView(n79Var, nqh.c(-1.0f, -1));
        r79 r79Var = new r79(g89Var, activity);
        this.h = r79Var;
        addView(r79Var, nqh.e(-1, 36, 48));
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
        return (drawable instanceof cn) && xa7.O4(((cn) drawable).e);
    }

    public final ArrayList a() {
        if (this.M == null) {
            this.M = new ArrayList();
            for (String str : gj7.w1(this.a).d4.getString("qrAppliedEmoji", "").split(",")) {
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
        n79 n79Var = this.c;
        int paddingTop = n79Var.getPaddingTop();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = -1;
        for (int i3 = 0; i3 < n79Var.getChildCount(); i3++) {
            View childAt = n79Var.getChildAt(i3);
            this.d.getClass();
            int y = vf9.y(childAt);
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

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.z0 && objArr.length > 0) {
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
        ArrayList<qrc> arrayList;
        ArrayList<Long> arrayList2;
        ArrayList<TLRPC.Document> arrayList3;
        int i;
        ArrayList arrayList4;
        int i2;
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList5;
        int i3 = this.a;
        sy6 e0 = sy6.e0(i3);
        ArrayList<p79> arrayList6 = this.n;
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
                    arrayList7.add(new p79(2, tL_messages_stickerSet.set.title, arrayList8));
                }
            }
        }
        if (this.H == null && !this.I) {
            this.I = true;
            h8c h8cVar = new h8c();
            h8cVar.short_name = "RestrictedEmoji";
            TLRPC.TL_messages_stickerSet n0 = sy6.e0(i3).n0(h8cVar, null, false, true, new gb7(this, (byte) 22));
            if (n0 != null && (arrayList5 = n0.documents) != null && !arrayList5.isEmpty()) {
                this.H = n0;
            }
        }
        ArrayList arrayList10 = new ArrayList(21);
        HashSet hashSet = this.L;
        hashSet.clear();
        if (this.H != null || this.J) {
            HashMap hashMap = new HashMap();
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.H;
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
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.H;
            if (tL_messages_stickerSet3 != null && (arrayList = tL_messages_stickerSet3.packs) != null) {
                int size4 = arrayList.size();
                int i7 = 0;
                while (i7 < size4) {
                    qrc qrcVar = arrayList.get(i7);
                    i7++;
                    qrc qrcVar2 = qrcVar;
                    if (qrcVar2 != null) {
                        j = 0;
                        String str4 = qrcVar2.emoticon;
                        if (str4 != null && str4.replace("️", "").equals("❄") && (arrayList2 = qrcVar2.documents) != null && !arrayList2.isEmpty()) {
                            j2 = qrcVar2.documents.get(0).longValue();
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
                    document6 = cn.e(i3, j3);
                }
                if (document6 != null) {
                    arrayList10.add(document6);
                    hashSet.add(Long.valueOf(document6.id));
                } else if (this.K.add(Long.valueOf(j3))) {
                    cn.g(i3).b(j3, new na7(this, (byte) 1));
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
            arrayList6.add(new p79(0, ki6.M0(2131746061, null), arrayList10));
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
                document = cn.e(i3, longValue);
            }
            if (document != null && str2.equals(document.mime_type) && hashSet2.add(Long.valueOf(document.id))) {
                arrayList11.add(document);
            }
            i11 = i2 + 1;
            a = arrayList4;
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList12 = nz3.i;
            if (i13 >= arrayList12.size() || arrayList11.size() >= i10) {
                break;
            }
            String str5 = (String) arrayList12.get(i13);
            if (str5 != null && str5.startsWith("animated_")) {
                try {
                    TLRPC.Document e = cn.e(i3, Long.parseLong(str5.substring(9)));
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
            arrayList6.add(new p79(1, ki6.M0(2131745925, null), arrayList11));
        }
        arrayList6.addAll(arrayList7);
        int size6 = arrayList6.size();
        int i14 = 0;
        int i15 = 0;
        while (i14 < size6) {
            p79 p79Var = arrayList6.get(i14);
            i14++;
            p79 p79Var2 = p79Var;
            p79Var2.d = i15;
            i15 += p79Var2.c.size() + (p79Var2.b != null ? i : 0);
        }
        this.s = i15;
        this.e.f();
        r79 r79Var = this.h;
        r79Var.setSections(arrayList6);
        r79Var.a(f(c()), false);
    }

    public final int f(int i) {
        ArrayList arrayList = this.n;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((p79) arrayList.get(size)).d <= i) {
                return size;
            }
        }
        return 0;
    }

    public n79 getGrid() {
        return this.c;
    }

    public r79 getTabs() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        yv7.f(i).b(this, yv7.z0);
        yv7.f(i).b(this, yv7.D0);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.z0);
        yv7.f(i).n(this, yv7.D0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        n79 n79Var = this.c;
        int max = Math.max(5, ((i - n79Var.getPaddingLeft()) - n79Var.getPaddingRight()) / nm.M(46.0f));
        if (max != this.r) {
            this.r = max;
            this.d.x1(max);
            post(new h79(this));
        }
    }

    public void setHeaderColor(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        int i2 = 0;
        while (true) {
            n79 n79Var = this.c;
            if (i2 >= n79Var.getChildCount()) {
                return;
            }
            View childAt = n79Var.getChildAt(i2);
            if (childAt instanceof o79) {
                ((o79) childAt).a.setTextColor(i);
            }
            i2++;
        }
    }
}
