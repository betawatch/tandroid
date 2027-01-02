// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.io.File;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ni9 extends ogf {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public wb9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public f72 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public dlc O3;
    public dlc P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public gh9 U3;
    public int V3;
    public kg9 W3;
    public final h72 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public em0 d4;
    public boolean e4;
    public final hi9 f4;
    public final qh9 g4;
    public final ii9 h4;
    public final ji9 i4;
    public final ki9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public em0 m4;
    public em0 n4;
    public final li9 o4;
    public final wh9 p4;
    public final int q3;
    public final xh9 q4;
    public final ave r3;
    public final yh9 r4;
    public final mi9 s3;
    public final zh9 s4;
    public n57 t3;
    public nl9 t4;
    public boolean u3;
    public uv5 u4;
    public prc v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final rh9 x4;
    public final di9 y3;
    public final ai9 y4;
    public final pte z3;
    public final dk8 z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ni9(Context context, int i, ave aveVar, mi9 mi9Var) {
        super(context, i, 0, false, new uk8(r2, (byte) 14), new jx8(r2, r12), null, aveVar);
        byte b = 13;
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new h72(this, (byte) 3);
        this.c4 = true;
        this.f4 = new hi9(this);
        this.g4 = new qh9(this);
        this.h4 = new ii9(this);
        this.i4 = new ji9(this);
        this.j4 = new ki9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new li9(this);
        this.p4 = new wh9(this);
        this.q4 = new xh9(this);
        this.r4 = new yh9(this);
        this.s4 = new zh9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new rh9(this);
        this.y4 = new ai9(this);
        dk8 dk8Var = new dk8(this, (byte) 11);
        this.z4 = dk8Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        ni9[] ni9VarArr = {this};
        this.q3 = i;
        this.r3 = aveVar;
        this.s3 = mi9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new uk8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        di9 di9Var = new di9(this, mi9Var);
        this.y3 = di9Var;
        di9Var.Q(this);
        di9Var.z0 = this.i3;
        pte m = di9Var.m(context);
        this.z3 = m;
        pm.F2(m);
        di9Var.D = new fi9(this, mi9Var);
        l(new tj1(this, mi9Var, b));
        this.U3 = new gh9(dk8Var);
    }

    public static boolean A3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public static int B2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public static boolean C3(em0 em0Var) {
        return em0Var != null && (em0Var.b instanceof ejc);
    }

    public static boolean E3(oic oicVar) {
        return ((oicVar instanceof vic) || (oicVar instanceof wic) || (oicVar instanceof ekc) || J3(oicVar) || (oicVar instanceof ejc) || !wl9.y(oicVar).isEmpty()) ? false : true;
    }

    public static boolean F3(oic oicVar) {
        return (J3(oicVar) || (oicVar instanceof ejc)) ? false : true;
    }

    public static boolean G3(oic oicVar) {
        return (oicVar instanceof bjc) || (oicVar instanceof gkc);
    }

    public static boolean H3(oic oicVar) {
        return (oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc);
    }

    public static boolean I3(oic oicVar) {
        return (oicVar instanceof bkc) || (oicVar instanceof okc) || G3(oicVar);
    }

    public static boolean J3(oic oicVar) {
        return (oicVar instanceof fjc) || (oicVar instanceof bkc) || (oicVar instanceof okc) || (oicVar instanceof bjc) || (oicVar instanceof gkc) || (oicVar instanceof ric) || (oicVar instanceof gjc) || (oicVar instanceof xjc) || (oicVar instanceof wjc) || (oicVar instanceof kkc) || (oicVar instanceof zic) || (oicVar instanceof vjc) || (oicVar instanceof yjc);
    }

    public static boolean K3(em0 em0Var) {
        return em0Var != null && !em0Var.i && !C3(em0Var) && (em0Var.b instanceof akc) && em0Var.c == 0 && em0Var.d == 0 && !em0Var.e && em0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O2(em0 em0Var, ArrayList arrayList) {
        dsb dsbVar;
        bjc bjcVar;
        oic oicVar = em0Var.b;
        if (oicVar instanceof fjc) {
            arrayList.add(oicVar);
            return;
        }
        if (oicVar instanceof bkc) {
            x17 x17Var = em0Var.g;
            if (x17Var == null || !x17Var.b()) {
                return;
            }
            oic oicVar2 = em0Var.b;
            if (((bkc) oicVar2).photo_id != 0) {
                if (oicVar2.caption == null) {
                    oicVar2.caption = new rkc();
                    em0Var.b.caption.text = new fsc();
                    em0Var.b.caption.credit = new fsc();
                }
                arrayList.add(em0Var.b);
                return;
            }
            return;
        }
        if (oicVar instanceof okc) {
            x17 x17Var2 = em0Var.g;
            if (x17Var2 == null || !x17Var2.b()) {
                return;
            }
            oic oicVar3 = em0Var.b;
            if (((okc) oicVar3).video_id != 0) {
                if (oicVar3.caption == null) {
                    oicVar3.caption = new rkc();
                    em0Var.b.caption.text = new fsc();
                    em0Var.b.caption.credit = new fsc();
                }
                arrayList.add(em0Var.b);
                return;
            }
            return;
        }
        boolean G3 = G3(oicVar);
        oic oicVar4 = em0Var.b;
        if (G3) {
            ArrayList l3 = l3(oicVar4);
            List W3 = W3(em0Var);
            ArrayList<oic> arrayList2 = new ArrayList<>();
            for (int i = 0; l3 != null && i < l3.size() && i < W3.size(); i++) {
                oic oicVar5 = (oic) l3.get(i);
                if (((x17) W3.get(i)).b()) {
                    if ((oicVar5 instanceof bkc ? ((bkc) oicVar5).photo_id : oicVar5 instanceof okc ? ((okc) oicVar5).video_id : 0L) != 0) {
                        mi4.y(oicVar5);
                        arrayList2.add(oicVar5);
                    }
                }
            }
            if (arrayList2.size() < 2) {
                if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                    return;
                }
                return;
            }
            if (em0Var.b instanceof gkc) {
                gkc gkcVar = new gkc();
                gkcVar.items = arrayList2;
                gkcVar.caption = em0Var.b.caption;
                bjcVar = gkcVar;
            } else {
                bjc bjcVar2 = new bjc();
                bjcVar2.items = arrayList2;
                bjcVar2.caption = em0Var.b.caption;
                bjcVar = bjcVar2;
            }
            mi4.y(bjcVar);
            arrayList.add(bjcVar);
            return;
        }
        if (oicVar4 instanceof ric) {
            x17 x17Var3 = em0Var.g;
            if (x17Var3 == null || !x17Var3.b()) {
                return;
            }
            oic oicVar6 = em0Var.b;
            if (((ric) oicVar6).audio_id != 0) {
                if (oicVar6.caption == null) {
                    oicVar6.caption = new rkc();
                    em0Var.b.caption.text = new fsc();
                    em0Var.b.caption.credit = new fsc();
                }
                arrayList.add(em0Var.b);
                return;
            }
            return;
        }
        if (oicVar4 instanceof gjc) {
            x17 x17Var4 = em0Var.g;
            if (x17Var4 != null && (dsbVar = x17Var4.h) != null) {
                ((gjc) oicVar4).document_id = dsbVar.id;
            }
            if (x17Var4 == null || !x17Var4.b()) {
                return;
            }
            oic oicVar7 = em0Var.b;
            if (((gjc) oicVar7).document_id != 0) {
                mi4.y(oicVar7);
                arrayList.add(em0Var.b);
                return;
            }
            return;
        }
        if (oicVar4 instanceof wjc) {
            wjc wjcVar = (wjc) oicVar4;
            int i2 = cj9.Q;
            if (wjcVar.geo instanceof fwb) {
                if (wjcVar.caption == null) {
                    rkc rkcVar = new rkc();
                    wjcVar.caption = rkcVar;
                    rkcVar.text = new fsc();
                    wjcVar.caption.credit = new fsc();
                }
                arrayList.add(wjcVar);
                return;
            }
            return;
        }
        if (oicVar4 instanceof xjc) {
            if (TextUtils.isEmpty(((xjc) oicVar4).source)) {
                return;
            }
            arrayList.add(em0Var.b);
            return;
        }
        if (!(oicVar4 instanceof kkc)) {
            if (!(oicVar4 instanceof zic)) {
                arrayList.add(oicVar4);
                return;
            }
            zic zicVar = (zic) oicVar4;
            ArrayList<qkc> arrayList3 = zicVar.buttons;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                return;
            }
            arrayList.add(zicVar);
            return;
        }
        kkc kkcVar = (kkc) oicVar4;
        if (kkcVar.title == null) {
            kkcVar.title = new fsc();
        }
        if (kkcVar.rows != null) {
            for (int i3 = 0; i3 < kkcVar.rows.size(); i3++) {
                elc elcVar = kkcVar.rows.get(i3);
                if (elcVar.cells != null) {
                    for (int i4 = 0; i4 < elcVar.cells.size(); i4++) {
                        dlc dlcVar = elcVar.cells.get(i4);
                        if (dlcVar.text == null) {
                            lqe.c(dlcVar, "");
                        }
                        int i5 = dlcVar.colspan;
                        int i6 = dlcVar.flags;
                        int i7 = i5 > 1 ? i6 | 2 : i6 & (-3);
                        dlcVar.flags = i7;
                        dlcVar.flags = dlcVar.rowspan > 1 ? i7 | 4 : i7 & (-5);
                    }
                }
            }
        }
        if (a5(kkcVar)) {
            arrayList.add(kkcVar);
        }
    }

    public static boolean P2(oic oicVar) {
        return (oicVar instanceof dkc) || (oicVar instanceof vic) || (oicVar instanceof ekc);
    }

    public static void Q2(oic oicVar) {
        if (oicVar != null) {
            if (oicVar.text == null) {
                oicVar.text = new fsc();
            }
            if (oicVar instanceof dkc) {
                dkc dkcVar = (dkc) oicVar;
                if (dkcVar.language == null) {
                    dkcVar.language = "";
                    return;
                }
            }
            if (oicVar instanceof vic) {
                vic vicVar = (vic) oicVar;
                if (vicVar.caption_text == null) {
                    vicVar.caption_text = new fsc();
                    return;
                }
            }
            if (oicVar instanceof ekc) {
                ekc ekcVar = (ekc) oicVar;
                if (ekcVar.caption_text == null) {
                    ekcVar.caption_text = new fsc();
                }
            }
        }
    }

    public static void S2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                oic oicVar = (oic) arrayList2.get(i3);
                if ((oicVar instanceof vjc) || (oicVar instanceof yjc)) {
                    if (!z4) {
                        X1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    T2(arrayList, oicVar, i + 1);
                } else if (z4) {
                    arrayList.add(new em0(oicVar, i, z ? 1 : 0));
                } else {
                    if (oicVar instanceof akc) {
                        X1(arrayList, ((akc) oicVar).text, i, i2, z2, z3);
                    } else {
                        em0 em0Var = new em0(oicVar, i, i2);
                        em0Var.e = z2;
                        em0Var.f = z3;
                        arrayList.add(em0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        X1(arrayList, null, i, i2, z2, z3);
    }

    public static oic S3(em0 em0Var, x17 x17Var) {
        boolean G3 = G3(em0Var.b);
        oic oicVar = em0Var.b;
        if (!G3) {
            return oicVar;
        }
        ArrayList l3 = l3(oicVar);
        ArrayList arrayList = em0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(x17Var) : -1;
        if (indexOf < 0 || l3 == null || indexOf >= l3.size()) {
            return null;
        }
        return (oic) l3.get(indexOf);
    }

    public static void T2(ArrayList arrayList, oic oicVar, int i) {
        int i2 = 0;
        if (!(oicVar instanceof yjc)) {
            ArrayList<skc> arrayList2 = ((vjc) oicVar).items;
            int size = arrayList2.size();
            while (i2 < size) {
                skc skcVar = arrayList2.get(i2);
                i2++;
                skc skcVar2 = skcVar;
                if (skcVar2 instanceof vkc) {
                    X1(arrayList, ((vkc) skcVar2).text, i, 0, skcVar2.checkbox, skcVar2.checked);
                } else if (skcVar2 instanceof tkc) {
                    S2(arrayList, ((tkc) skcVar2).blocks, i, false, 0, skcVar2.checkbox, skcVar2.checked);
                }
            }
            return;
        }
        ArrayList<xkc> arrayList3 = ((yjc) oicVar).items;
        int size2 = arrayList3.size();
        int i3 = 1;
        while (i2 < size2) {
            xkc xkcVar = arrayList3.get(i2);
            i2++;
            xkc xkcVar2 = xkcVar;
            if (xkcVar2 instanceof alc) {
                X1(arrayList, ((alc) xkcVar2).text, i, i3, xkcVar2.checkbox, xkcVar2.checked);
            } else if (xkcVar2 instanceof ykc) {
                int i4 = i3;
                S2(arrayList, ((ykc) xkcVar2).blocks, i, true, i4, xkcVar2.checkbox, xkcVar2.checked);
                i3 = i4;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0126, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0152, code lost:
    
        r22.L();
        r12 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void T3(ni9[] ni9VarArr, ArrayList arrayList, jgf jgfVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        ni9 ni9Var = ni9VarArr[0];
        if (ni9Var != null) {
            ArrayList arrayList3 = ni9Var.w3;
            ni9Var.e2();
            ArrayList arrayList4 = ni9Var.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                em0 em0Var = (em0) arrayList3.get(i4);
                boolean z3 = em0Var.i;
                ArrayList arrayList5 = em0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new a11((byte) 1));
                    }
                    if (em0Var.b instanceof akc) {
                        i5++;
                    }
                }
                i4++;
            }
            boolean z4 = i5 == 1;
            ArrayList arrayList6 = new ArrayList();
            int i7 = -1;
            int i8 = 0;
            int i9 = 0;
            int i10 = -1;
            em0 em0Var2 = null;
            while (i8 < arrayList3.size()) {
                em0 em0Var3 = (em0) arrayList3.get(i8);
                boolean z5 = em0Var3.i;
                ArrayList arrayList7 = em0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        vd4.w(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                jgfVar.L();
                                i9 = 0;
                            }
                            int i12 = ag9.b;
                            zef M = zef.M(ag9.class);
                            M.H = em0Var3;
                            arrayList.add(M);
                            arrayList4.add(em0Var3);
                        }
                        z = z4;
                        arrayList2 = arrayList6;
                        i2 = i;
                    } else {
                        z = z4;
                        arrayList2 = arrayList6;
                        i2 = i;
                        i10 = i7;
                    }
                } else {
                    int i13 = i10 != i7 ? i : 0;
                    if (C3(em0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((ejc) em0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    jgfVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                jgfVar.M();
                                i9 = i;
                            }
                            zh9 zh9Var = ni9Var.s4;
                            int i14 = yf9.b;
                            zef M2 = zef.M(yf9.class);
                            M2.H = em0Var3;
                            M2.I = zh9Var;
                            arrayList.add(M2);
                            arrayList4.add(em0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(em0Var3);
                    } else if (i13 == 0) {
                        if (em0Var2 != null) {
                            ArrayList arrayList8 = em0Var2.k;
                            int size = arrayList8.size();
                            int i15 = 0;
                            while (true) {
                                z = z4;
                                if (i15 >= size || i15 >= arrayList7.size()) {
                                    break;
                                }
                                arrayList2 = arrayList6;
                                if (!((Long) arrayList8.get(i15)).equals(arrayList7.get(i15))) {
                                    break;
                                }
                                i15++;
                                z4 = z;
                                arrayList6 = arrayList2;
                            }
                            int i16 = size - 1;
                            while (i16 >= i15) {
                                Long l = (Long) arrayList8.get(i16);
                                l.getClass();
                                Integer num = (Integer) hashMap.get(l);
                                if (num != null) {
                                    i3 = i15;
                                    if (num.intValue() >= 2 || i16 > 0 || ni9Var.x3.containsKey(l)) {
                                    }
                                } else {
                                    i3 = i15;
                                }
                                i16--;
                                i15 = i3;
                            }
                        } else {
                            z = z4;
                            arrayList2 = arrayList6;
                        }
                        if (em0Var2 != null) {
                            ni9Var.x3(em0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                jgfVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            jgfVar.L();
                            i9 = 0;
                        }
                        oic oicVar = em0Var3.b;
                        if (oicVar instanceof fjc) {
                            qh9 qh9Var = ni9Var.g4;
                            int i17 = cg9.b;
                            zef M3 = zef.M(cg9.class);
                            M3.H = em0Var3;
                            M3.I = qh9Var;
                            arrayList.add(M3);
                        } else if (I3(oicVar)) {
                            ii9 ii9Var = ni9Var.h4;
                            int i18 = hj9.b;
                            zef M4 = zef.M(hj9.class);
                            M4.d = (int) em0Var3.a;
                            M4.H = em0Var3;
                            M4.I = ii9Var;
                            arrayList.add(M4);
                        } else {
                            oic oicVar2 = em0Var3.b;
                            if (oicVar2 instanceof ric) {
                                ji9 ji9Var = ni9Var.i4;
                                int i19 = jf9.b;
                                zef M5 = zef.M(jf9.class);
                                M5.H = em0Var3;
                                M5.I = ji9Var;
                                arrayList.add(M5);
                            } else if (oicVar2 instanceof gjc) {
                                ki9 ki9Var = ni9Var.j4;
                                int i20 = eg9.b;
                                zef M6 = zef.M(eg9.class);
                                M6.H = em0Var3;
                                M6.I = ki9Var;
                                arrayList.add(M6);
                            } else if (oicVar2 instanceof wjc) {
                                li9 li9Var = ni9Var.o4;
                                int i21 = bj9.b;
                                zef M7 = zef.M(bj9.class);
                                M7.H = em0Var3;
                                M7.I = li9Var;
                                arrayList.add(M7);
                            } else if (oicVar2 instanceof xjc) {
                                wh9 wh9Var = ni9Var.p4;
                                int i22 = dj9.b;
                                zef M8 = zef.M(dj9.class);
                                M8.H = em0Var3;
                                M8.I = wh9Var;
                                arrayList.add(M8);
                            } else if (oicVar2 instanceof kkc) {
                                yh9 yh9Var = ni9Var.r4;
                                int i23 = ll9.b;
                                zef M9 = zef.M(ll9.class);
                                M9.H = em0Var3;
                                M9.I = yh9Var;
                                arrayList.add(M9);
                            } else if (oicVar2 instanceof zic) {
                                hi9 hi9Var = ni9Var.f4;
                                int i24 = pf9.b;
                                zef M10 = zef.M(pf9.class);
                                M10.H = em0Var3;
                                M10.I = hi9Var;
                                arrayList.add(M10);
                            } else {
                                em0Var3.p = i8 == 0;
                                em0Var3.q = z && (oicVar2 instanceof akc);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (em0Var3.b instanceof akc) && (((em0) arrayList3.get(0)).b instanceof ojc)) {
                                        z2 = true;
                                        ai9 ai9Var = ni9Var.y4;
                                        int i25 = vl9.b;
                                        zef M11 = zef.M(vl9.class);
                                        M11.H = em0Var3;
                                        M11.I = ai9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(em0Var3);
                                        em0Var2 = em0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                ai9 ai9Var2 = ni9Var.y4;
                                int i252 = vl9.b;
                                zef M112 = zef.M(vl9.class);
                                M112.H = em0Var3;
                                M112.I = ai9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(em0Var3);
                                em0Var2 = em0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(em0Var3);
                        em0Var2 = em0Var3;
                    }
                    z = z4;
                    arrayList2 = arrayList6;
                    i2 = i;
                }
                i8++;
                i = i2;
                z4 = z;
                arrayList6 = arrayList2;
                i7 = -1;
            }
            int i26 = i;
            if (i9 != 0) {
                jgfVar.L();
            }
            if (em0Var2 != null) {
                ni9Var.x3(em0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                em0 em0Var4 = (em0) arrayList4.get(i27);
                em0Var4.n = false;
                em0Var4.o = false;
                em0Var4.l = 0;
                em0Var4.m = 0;
                int size2 = em0Var4.k.size();
                if (size2 != 0) {
                    em0 em0Var5 = i27 > 0 ? (em0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    em0 em0Var6 = i28 < arrayList4.size() ? (em0) arrayList4.get(i28) : null;
                    em0Var4.l = size2 - v4(em0Var4, em0Var5);
                    int v4 = size2 - v4(em0Var4, em0Var6);
                    em0Var4.m = v4;
                    em0Var4.n = em0Var4.l > 0 ? i26 : 0;
                    em0Var4.o = v4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List W3(em0 em0Var) {
        if (em0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(em0Var.b)) {
            ArrayList arrayList = em0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        x17 x17Var = em0Var.g;
        return x17Var != null ? Collections.singletonList(x17Var) : Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, qrc qrcVar, int i, int i2, boolean z, boolean z2) {
        akc akcVar = new akc();
        if (qrcVar == null) {
            qrcVar = new fsc();
        }
        akcVar.text = qrcVar;
        em0 em0Var = new em0(akcVar, i, i2);
        em0Var.e = z;
        em0Var.f = z2;
        arrayList.add(em0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kg9 X3(View view) {
        if (view instanceof wl9) {
            return ((wl9) view).getEditText();
        }
        if (view instanceof tf9) {
            return ((tf9) view).getCaptionEditText();
        }
        if (view instanceof zf9) {
            return ((zf9) view).getEditText();
        }
        return null;
    }

    public static oic Y3(oic oicVar) {
        if (oicVar instanceof ojc) {
            return new ojc();
        }
        if (oicVar instanceof pjc) {
            return new pjc();
        }
        if (oicVar instanceof qjc) {
            return new qjc();
        }
        if (oicVar instanceof rjc) {
            return new rjc();
        }
        if (oicVar instanceof sjc) {
            return new sjc();
        }
        if (oicVar instanceof tjc) {
            return new tjc();
        }
        if (oicVar instanceof vic) {
            return new vic();
        }
        if (oicVar instanceof ekc) {
            return new ekc();
        }
        if (!(oicVar instanceof dkc)) {
            return oicVar instanceof ljc ? new ljc() : new akc();
        }
        dkc dkcVar = new dkc();
        dkcVar.language = ((dkc) oicVar).language;
        return dkcVar;
    }

    public static nl9 Z2(kg9 kg9Var) {
        for (ViewParent parent = kg9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof nl9) {
                return (nl9) parent;
            }
        }
        return null;
    }

    public static x17 Z3(vp6 vp6Var, String str) {
        x17 x17Var = new x17();
        x17Var.b = vp6Var.b;
        x17Var.e = str;
        x17Var.j = vp6Var.F;
        x17Var.k = vp6Var.G;
        String str2 = vp6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        x17Var.l = z ? 0 : vp6Var.J;
        x17Var.m = z ? 0 : vp6Var.K;
        x17Var.a = (byte) 1;
        x17Var.f = 0.0f;
        return x17Var;
    }

    public static boolean a5(kkc kkcVar) {
        qrc qrcVar = kkcVar.title;
        if (qrcVar != null && !TextUtils.isEmpty(gqg.l(qrcVar))) {
            return true;
        }
        if (kkcVar.rows == null) {
            return false;
        }
        for (int i = 0; i < kkcVar.rows.size(); i++) {
            elc elcVar = kkcVar.rows.get(i);
            for (int i2 = 0; i2 < elcVar.cells.size(); i2++) {
                if (!lqe.g(elcVar.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b3(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        qrc qrcVar;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                oic oicVar = (oic) obj;
                if ((oicVar instanceof vjc) || (oicVar instanceof yjc)) {
                    T2(arrayList, oicVar, 1);
                } else if (oicVar instanceof ejc) {
                    ejc ejcVar = (ejc) oicVar;
                    if (ejcVar.title == null) {
                        ejcVar.title = new fsc();
                    }
                    arrayList.add(new em0(ejcVar, 0, 0));
                    int size2 = arrayList.size();
                    b3(arrayList, ejcVar.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new em0(new akc(), 0, 0));
                    }
                    em0 em0Var = new em0(new akc(), 0, 0);
                    em0Var.i = true;
                    arrayList.add(em0Var);
                } else if (oicVar instanceof wic) {
                    wic wicVar = (wic) oicVar;
                    long a = xf9.a();
                    b3(arrayList, wicVar.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((em0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (qrcVar = wicVar.caption_text) != null && !(qrcVar instanceof fsc)) {
                        map.put(Long.valueOf(a), wicVar.caption_text);
                    }
                } else {
                    arrayList.add(new em0(oicVar, 0, 0));
                }
            }
        }
    }

    public static FrameLayout b5(nl9 nl9Var, boolean z) {
        ql9 m;
        lqe model = nl9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            dlc dlcVar = null;
            for (dlc dlcVar2 : nl9Var.getSelectedCells()) {
                int a = model.a(dlcVar2);
                int n = z ? (lqe.n(dlcVar2) + model.b(dlcVar2)) - 1 : model.b(dlcVar2);
                if (!z ? n < i2 || (n == i2 && a < i) : n > i2 || (n == i2 && a < i)) {
                    dlcVar = dlcVar2;
                    i = a;
                    i2 = n;
                }
            }
            if (dlcVar != null && (m = nl9Var.getGrid().m(dlcVar)) != null) {
                return m;
            }
        }
        return nl9Var;
    }

    public static ArrayList c3(prc prcVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, prcVar.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList l3(oic oicVar) {
        if (oicVar instanceof bjc) {
            return ((bjc) oicVar).items;
        }
        if (oicVar instanceof gkc) {
            return ((gkc) oicVar).items;
        }
        return null;
    }

    public static int[] n5(nl9 nl9Var) {
        lqe lqeVar = nl9Var.J;
        for (int size = lqeVar != null ? lqeVar.g.size() : 0; size >= 0; size--) {
            kg9 m = nl9Var.m(size);
            int length = m != null ? m.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean q3(oic oicVar) {
        return (oicVar instanceof wjc) || (oicVar instanceof ric) || (oicVar instanceof gjc) || I3(oicVar);
    }

    public static boolean q4(kg9 kg9Var, float f, float f2) {
        if (kg9Var != null && kg9Var.getVisibility() == 0) {
            kg9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= kg9Var.getWidth() && f4 <= kg9Var.getHeight()) {
                int offsetForPosition = kg9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                kg9Var.Q();
                kg9Var.setSelection(Math.max(0, Math.min(offsetForPosition, kg9Var.length())));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wl9) {
                ((wl9) childAt).setLocked(z);
            } else if (childAt instanceof nl9) {
                ((nl9) childAt).setLocked(z);
            } else if (childAt instanceof tf9) {
                ((tf9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof zf9) {
                ((zf9) childAt).setLocked(z);
            } else if (childAt instanceof dg9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, em0 em0Var, boolean z) {
        if (em0Var == null) {
            return pm.M(2.0f);
        }
        return s98.w(16.0f, Math.max(0, i - (em0Var.k.size() - (z ? em0Var.l : em0Var.m))), pm.M(2.0f));
    }

    public static int v4(em0 em0Var, em0 em0Var2) {
        ArrayList arrayList = em0Var.k;
        int i = 0;
        if (em0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = em0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public final void A2() {
        L2();
        this.v3 = null;
        this.m4 = null;
        this.n4 = null;
        this.U3 = new gh9(this.z4);
        K4();
        this.U3.j();
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.L();
        }
    }

    public final void A4(em0 em0Var, x17 x17Var) {
        if (em0Var == null) {
            return;
        }
        if (!G3(em0Var.b)) {
            B4(em0Var);
            return;
        }
        ArrayList l3 = l3(em0Var.b);
        ArrayList arrayList = em0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(x17Var) : -1;
        if (indexOf >= 0) {
            em0Var.h.remove(indexOf);
            if (l3 != null && indexOf < l3.size()) {
                l3.remove(indexOf);
            }
        }
        if (em0Var.h.isEmpty()) {
            B4(em0Var);
            return;
        }
        int size = em0Var.h.size();
        jgf jgfVar = this.j3;
        if (size != 1) {
            jgfVar.O(true);
            x4(em0Var);
            return;
        }
        rkc rkcVar = em0Var.b.caption;
        oic oicVar = (oic) l3.get(0);
        em0Var.b = oicVar;
        oicVar.caption = rkcVar;
        em0Var.g = (x17) em0Var.h.get(0);
        em0Var.h = null;
        jgfVar.O(true);
        x4(em0Var);
    }

    public final boolean B3() {
        int i;
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w() || (i = di9Var.p0) != di9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return L4(i) instanceof tf9;
    }

    public final void B4(em0 em0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.j3.O(true);
        }
    }

    public final boolean C2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            em0 em0Var = (em0) arrayList.get(i);
            boolean z = em0Var.i;
            ArrayList arrayList2 = em0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new a11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            em0 em0Var2 = (em0) arrayList.get(i3);
            ArrayList arrayList3 = em0Var2.k;
            if (arrayList3.size() == 1 && (em0Var2.b instanceof akc)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    vic vicVar = new vic();
                    qrc qrcVar = em0Var2.b.text;
                    if (qrcVar == null) {
                        qrcVar = new fsc();
                    }
                    vicVar.text = qrcVar;
                    qrc qrcVar2 = (qrc) this.x3.remove(l);
                    if (qrcVar2 == null) {
                        qrcVar2 = new fsc();
                    }
                    vicVar.caption_text = qrcVar2;
                    em0Var2.b = vicVar;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void C4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            em0 em0Var = (em0) arrayList.get(i);
            if (em0Var.c > 0 && em0Var.d > 0 && !J3(em0Var.b)) {
                int i2 = em0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    em0 em0Var2 = (em0) arrayList.get(i4);
                    int i5 = em0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !J3(em0Var2.b)) {
                        if (em0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                em0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList D2() {
        dsb dsbVar;
        x17 x17Var;
        dsb dsbVar2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            em0 em0Var = (em0) arrayList2.get(i);
            if ((em0Var.b instanceof gjc) && (x17Var = em0Var.g) != null && x17Var.b() && (dsbVar2 = em0Var.g.h) != null) {
                ((gjc) em0Var.b).document_id = dsbVar2.id;
            }
            for (x17 x17Var2 : W3(em0Var)) {
                if (x17Var2.b() && (dsbVar = x17Var2.h) != null) {
                    long j = dsbVar.id;
                    if (j != 0 && dsbVar.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(x17Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean D3() {
        int i;
        di9 di9Var = this.y3;
        return di9Var != null && di9Var.w() && (i = di9Var.p0) == di9Var.s0 && C3(J4(i));
    }

    public final void D4(String str) {
        di9 di9Var = this.y3;
        b2(di9Var.p0, di9Var.r0, di9Var.s0, di9Var.u0, str.split("\n", -1));
    }

    public final ArrayList E2(int i, int i2) {
        dsb dsbVar;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (x17 x17Var : W3((em0) arrayList2.get(i))) {
                if (x17Var.b() && (dsbVar = x17Var.h) != null && hashSet.add(Long.valueOf(dsbVar.id))) {
                    arrayList.add(x17Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final x17 E4(oic oicVar) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (oicVar instanceof ric) {
            dsb X2 = X2(((ric) oicVar).audio_id);
            if (X2 != null) {
                x17 x17Var = new x17();
                x17Var.c = true;
                x17Var.a = (byte) 2;
                x17Var.h = X2;
                x17Var.i = X2;
                return x17Var;
            }
        } else if (oicVar instanceof gjc) {
            dsb X22 = X2(((gjc) oicVar).document_id);
            if (X22 != null) {
                x17 x17Var2 = new x17();
                x17Var2.d = true;
                x17Var2.a = (byte) 2;
                x17Var2.h = X22;
                return x17Var2;
            }
        } else {
            if (oicVar instanceof okc) {
                okc okcVar = (okc) oicVar;
                dsb X23 = X2(okcVar.video_id);
                if (X23 != null) {
                    x17 x17Var3 = new x17();
                    x17Var3.b = true;
                    x17Var3.a = (byte) 2;
                    x17Var3.h = X23;
                    x17Var3.n = okcVar.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof psb) {
                            psb psbVar = (psb) X23.attributes.get(i);
                            x17Var3.j = psbVar.w;
                            x17Var3.k = psbVar.h;
                            return x17Var3;
                        }
                    }
                    return x17Var3;
                }
            } else if (oicVar instanceof bkc) {
                bkc bkcVar = (bkc) oicVar;
                long j = bkcVar.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.w3.size()) {
                            for (x17 x17Var4 : W3((em0) this.w3.get(i2))) {
                                if (x17Var4 != null && (photo = x17Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            prc prcVar = this.v3;
                            if (prcVar != null && (arrayList = prcVar.photos) != null) {
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    TLRPC.Photo photo2 = arrayList.get(i3);
                                    i3++;
                                    photo = photo2;
                                    if (photo != null && photo.id == j) {
                                        break;
                                    }
                                }
                            }
                            HashMap hashMap = jj9.a;
                            synchronized (jj9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) jj9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    x17 x17Var5 = new x17();
                    x17Var5.a = (byte) 2;
                    x17Var5.g = photo;
                    x17Var5.n = bkcVar.spoiler;
                    qnc y = sc4.y(photo.sizes, pm.b1(false), false, null, false);
                    if (y != null) {
                        x17Var5.j = y.w;
                        x17Var5.k = y.h;
                    }
                    return x17Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList F2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (x17 x17Var : W3((em0) arrayList2.get(i))) {
                if (x17Var.b() && (photo = x17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(x17Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(em0 em0Var) {
        oic oicVar;
        if (this.v3 == null || em0Var == null || (oicVar = em0Var.b) == null) {
            return;
        }
        boolean G3 = G3(oicVar);
        oic oicVar2 = em0Var.b;
        if (!G3) {
            x17 E4 = E4(oicVar2);
            if (E4 != null) {
                em0Var.g = E4;
                return;
            }
            return;
        }
        ArrayList l3 = l3(oicVar2);
        em0Var.h = new ArrayList();
        if (l3 != null) {
            for (int i = 0; i < l3.size(); i++) {
                x17 E42 = E4((oic) l3.get(i));
                ArrayList arrayList = em0Var.h;
                if (E42 == null) {
                    E42 = new x17();
                }
                arrayList.add(E42);
            }
        }
    }

    public final ArrayList G2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (x17 x17Var : W3((em0) arrayList2.get(i))) {
                if (x17Var.b() && (photo = x17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(x17Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList G4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            em0 em0Var = (em0) obj;
            boolean G3 = G3(em0Var.b);
            oic oicVar = em0Var.b;
            if (G3) {
                ArrayList l3 = l3(oicVar);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (l3 != null) {
                    int size2 = l3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = l3.get(i2);
                        i2++;
                        oic oicVar2 = (oic) obj2;
                        x17 E4 = E4(oicVar2);
                        if (E4 != null) {
                            arrayList3.add(oicVar2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    em0Var.h = arrayList4;
                    arrayList2.add(em0Var);
                }
            } else if ((oicVar instanceof bkc) || (oicVar instanceof okc) || (oicVar instanceof ric) || (oicVar instanceof gjc)) {
                x17 E42 = E4(oicVar);
                if (E42 != null) {
                    em0Var.g = E42;
                    arrayList2.add(em0Var);
                }
            } else {
                arrayList2.add(em0Var);
            }
        }
        return arrayList2;
    }

    public final void H2() {
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = n8i.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, n8i.b(g), hashMap);
        this.j3.O(false);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.onContentChanged();
            mi9Var.L();
        }
    }

    public final void H4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof wl9) {
                wl9 wl9Var = (wl9) m;
                kg9 authorEditText = (i2 == 1 && wl9Var.l()) ? wl9Var.getAuthorEditText() : wl9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof nl9)) {
                if (m instanceof tf9) {
                    kg9 captionEditText = ((tf9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            nl9 nl9Var = (nl9) m;
            kg9 m2 = nl9Var.m(i2);
            if (m2 == null) {
                m2 = nl9Var.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final em0 I2() {
        int i;
        em0 J4;
        em0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        di9 di9Var = this.y3;
        if (di9Var == null || (i = di9Var.p0) < 0 || (J4 = J4(i)) == null) {
            return null;
        }
        return J4;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof lf9) {
                lf9 lf9Var = (lf9) childAt;
                lf9Var.b.a(lf9Var.a, new jx8((Object) lf9Var, (byte) 10));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        di9 di9Var = this.y3;
        int i = di9Var.p0;
        int i2 = di9Var.r0;
        int i3 = di9Var.s0;
        if (b2(i, i2, i3, di9Var.u0, new String[]{""})) {
            return;
        }
        if (i > i3) {
            i3 = i;
            i = i3;
        }
        ArrayList arrayList2 = new ArrayList();
        byte b = 0;
        int max = Math.max(0, i);
        while (true) {
            arrayList = this.w3;
            if (max > i3) {
                break;
            }
            ArrayList arrayList3 = this.A4;
            if (max >= arrayList3.size()) {
                break;
            }
            em0 em0Var = (em0) arrayList3.get(max);
            if (em0Var.t == 0 && arrayList.indexOf(em0Var) >= 0) {
                arrayList2.add(em0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new em0(new akc(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((em0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        C2();
        b4();
        C4();
        di9Var.e(false);
        this.j3.O(false);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        post(new mh9(this, (em0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final em0 J4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (em0) arrayList.get(i);
        }
        return null;
    }

    public final boolean K2() {
        di9 di9Var = this.y3;
        if (di9Var != null && di9Var.w()) {
            di9Var.e(false);
            return true;
        }
        if (this.t4 == null) {
            return false;
        }
        R2();
        return true;
    }

    public final void K4() {
        ArrayList arrayList = this.w3;
        arrayList.clear();
        arrayList.add(new em0(new ojc(), 0, 0));
        arrayList.add(new em0(new akc(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        di9 di9Var = this.y3;
        if (di9Var != null) {
            di9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((oj9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((kj9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        em0 J4;
        di9 di9Var = this.y3;
        return di9Var != null && di9Var.w() && (i = di9Var.p0) == di9Var.s0 && i >= 0 && i < this.A4.size() && di9Var.q0 == 1 && di9Var.t0 == 1 && (J4 = J4(i)) != null && wl9.n(J4.b);
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // ogf
    public final boolean M1() {
        return this.e4;
    }

    public final int M2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (C3((em0) arrayList.get(i3))) {
                i2++;
            } else if (((em0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean M3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    em0 em0Var = (em0) arrayList.get(i);
                    if (!em0Var.i && !C3(em0Var)) {
                        if (!em0Var.k.isEmpty() || wl9.n(em0Var.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final int[] M4() {
        ArrayList arrayList = this.w3;
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w()) {
            em0 V2 = V2();
            int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(J4(di9Var.p0));
        int indexOf3 = arrayList.indexOf(J4(di9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final kg9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (L4 instanceof zf9) {
            return ((zf9) L4).getEditText();
        }
        return null;
    }

    public final boolean N3() {
        di9 di9Var = this.y3;
        if (di9Var != null && di9Var.w()) {
            int i = di9Var.p0;
            int i2 = di9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    em0 J4 = J4(i);
                    if (J4 != null) {
                        if (H3(J4.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final boolean N4() {
        di9 di9Var = this.y3;
        if (di9Var != null && di9Var.w()) {
            if (Q3()) {
                int i = di9Var.p0;
                int i2 = di9Var.q0;
                int i3 = di9Var.t0;
                int i4 = di9Var.r0;
                int i5 = di9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    kg9 Z4 = Z4(i, i6);
                    if (Z4 != null) {
                        int length = Z4.length();
                        int i7 = i6 == i2 ? i4 : 0;
                        int i8 = i6 == i3 ? i5 : length;
                        if (i2 == i3) {
                            i7 = Math.min(i4, i5);
                            i8 = Math.max(i4, i5);
                        }
                        if (Math.max(0, Math.min(i7, length)) < Math.max(0, Math.min(i8, length))) {
                            return true;
                        }
                    }
                    i6++;
                }
            } else if (D3()) {
                kg9 N2 = N2(di9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(di9Var.r0, di9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(di9Var.r0, di9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                kg9 x2 = x2(di9Var.p0);
                if (x2 != null) {
                    int i9 = di9Var.r0;
                    int i10 = di9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), x2.length())) < Math.max(0, Math.min(Math.max(i9, i10), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i11 = di9Var.p0;
                if (L3) {
                    kg9 t4 = t4(i11);
                    if (t4 != null) {
                        int i12 = di9Var.r0;
                        int i13 = di9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), t4.length())) < Math.max(0, Math.min(Math.max(i12, i13), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = di9Var.s0;
                    int i15 = di9Var.r0;
                    int i16 = di9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            em0 J4 = J4(i17);
                            if (J4 != null) {
                                if (J4.t == 0) {
                                    oic oicVar = J4.b;
                                    if (!F3(oicVar)) {
                                        continue;
                                    } else if (oicVar instanceof dkc) {
                                        continue;
                                    }
                                }
                                int m2 = m2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, m2)) < Math.max(0, Math.min(i17 == i14 ? i16 : m2, m2))) {
                                    return true;
                                }
                            }
                            i17++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // ogf
    public final void O1() {
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.s();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int x;
        int v;
        int max;
        int max2;
        if (D3()) {
            kg9 N2 = N2(i2);
            return (N2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), N2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), N2.length()))) || (N2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!L3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                em0 J4 = J4(i6);
                if (J4 != null) {
                    oic oicVar = J4.b;
                    if (F3(oicVar) && !(oicVar instanceof dkc)) {
                        int m2 = m2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : m2;
                        int max3 = Math.max(0, Math.min(i7, m2));
                        int max4 = Math.max(0, Math.min(i8, m2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            wl9 z2 = z2(i6);
                            if (z2 != null ? (z2.getStyleDelegate().c(max3, max4) & i) != 0 : gqg.i(max3, max4, i, wl9.z(J4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        kg9 t4 = t4(i2);
        if (t4 == null || (x = s98.x(i3, i5, (length = t4.length()), 0)) >= (v = s98.v(i3, i5, length, 0)) || (t4.c(x, v) & i) == 0) {
        }
    }

    public final int[] O4() {
        di9 di9Var = this.y3;
        if (di9Var == null) {
            return null;
        }
        int i = di9Var.p0;
        int i2 = di9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        em0 J4 = J4(i);
        em0 J42 = J4(i2);
        if (J4 == null || J42 == null) {
            return null;
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // ogf
    public final void P1() {
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.D();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            kg9 Z4 = Z4(i2, i7);
            if (Z4 != null) {
                int length = Z4.length();
                int i8 = i7 == i3 ? i4 : 0;
                int i9 = i7 == i5 ? i6 : length;
                if (i3 == i5) {
                    i8 = Math.min(i4, i6);
                    i9 = Math.max(i4, i6);
                }
                int max = Math.max(0, Math.min(i8, length));
                int max2 = Math.max(0, Math.min(i9, length));
                if (max >= max2) {
                    continue;
                } else {
                    if ((Z4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void P4(kg9 kg9Var) {
        kg9Var.g2 = this.u3;
        kg9Var.E(new f72(this, (byte) 4));
    }

    @Override // ogf
    public final void Q1(z89 z89Var) {
        mi9 mi9Var = this.s3;
        if (mi9Var == null || z89Var == null) {
            return;
        }
        View view = z89Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = mi9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean Q3() {
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w()) {
            return false;
        }
        int i = di9Var.p0;
        int i2 = di9Var.s0;
        em0 J4 = J4(i);
        return i == i2 && J4 != null && (J4.b instanceof kkc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        if (r8 > 1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0203 A[LOOP:12: B:134:0x01fd->B:136:0x0203, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x048b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04b4 A[LOOP:17: B:216:0x04b2->B:217:0x04b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c5 A[LOOP:18: B:220:0x04c3->B:221:0x04c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x048f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0465 A[EDGE_INSN: B:294:0x0465->B:181:0x0465 BREAK  A[LOOP:13: B:168:0x0441->B:286:0x0441], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[LOOP:3: B:41:0x00ba->B:43:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120 A[LOOP:6: B:70:0x011a->B:72:0x0120, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(nl9 nl9Var) {
        int i;
        int i2;
        HashSet hashSet;
        Iterator<dlc> it;
        boolean z;
        HashSet hashSet2;
        Iterator<dlc> it2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        uv5 uv5Var;
        int i8;
        int M;
        int i9;
        int[] iArr;
        FrameLayout b5;
        ?? r1;
        int i10;
        int i11;
        boolean z5;
        Iterator it3;
        Iterator it4;
        int i12;
        int i13;
        int i14;
        int i15;
        final int i16;
        final int i17;
        boolean z6;
        String M0;
        String str;
        int i18;
        String str2;
        final ?? r9;
        int i19;
        int i20;
        HashSet hashSet3;
        Iterator<dlc> it5;
        boolean equals;
        final nl9 nl9Var2 = nl9Var;
        final lqe model = nl9Var2.getModel();
        LinkedHashSet linkedHashSet = nl9Var2.L;
        if (model != null) {
            kkc kkcVar = model.a;
            Set<dlc> selectedCells = nl9Var2.getSelectedCells();
            if (selectedCells.isEmpty()) {
                return;
            }
            int size = selectedCells.size();
            int i21 = 1;
            if (size >= 2) {
                int i22 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i23 = Integer.MAX_VALUE;
                int i24 = -1;
                int i25 = -1;
                for (dlc dlcVar : selectedCells) {
                    int b = model.b(dlcVar);
                    int a = model.a(dlcVar);
                    int n = lqe.n(dlcVar);
                    int i26 = dlcVar.colspan;
                    if (i26 == 0) {
                        i26 = 1;
                    }
                    i22 = Math.min(i22, b);
                    i23 = Math.min(i23, a);
                    i24 = Math.max(i24, (b + n) - 1);
                    i25 = Math.max(i25, (a + i26) - 1);
                }
                HashSet hashSet4 = new HashSet();
                loop1: while (i22 <= i24) {
                    for (int i27 = i23; i27 <= i25; i27++) {
                        if (i22 < 0 || i27 < 0 || i22 >= model.b || i27 >= model.c) {
                            equals = false;
                            break loop1;
                        }
                        hashSet4.add(model.d[i22][i27]);
                    }
                    i22++;
                }
                equals = hashSet4.equals(new HashSet(selectedCells));
                if (equals) {
                    i = 1;
                    if (size == 1) {
                        dlc next = selectedCells.iterator().next();
                        if (lqe.m(next) <= 1) {
                            int i28 = next.rowspan;
                            if (i28 == 0) {
                                i28 = 1;
                            }
                        }
                        i2 = 1;
                        hashSet = new HashSet();
                        it = selectedCells.iterator();
                        while (it.hasNext()) {
                            hashSet.add(Integer.valueOf(model.b(it.next())));
                        }
                        if (!hashSet.isEmpty()) {
                            Iterator it6 = hashSet.iterator();
                            loop4: while (it6.hasNext()) {
                                int intValue = ((Integer) it6.next()).intValue();
                                if (intValue >= 0 && intValue < model.b) {
                                    for (int i29 = 0; i29 < model.c; i29++) {
                                        if (model.e[intValue][i29] == intValue && selectedCells.contains(model.d[intValue][i29])) {
                                        }
                                    }
                                }
                            }
                            z = true;
                            hashSet2 = new HashSet();
                            it2 = selectedCells.iterator();
                            while (it2.hasNext()) {
                                hashSet2.add(Integer.valueOf(model.a(it2.next())));
                            }
                            if (!hashSet2.isEmpty()) {
                                Iterator it7 = hashSet2.iterator();
                                loop7: while (it7.hasNext()) {
                                    int intValue2 = ((Integer) it7.next()).intValue();
                                    if (intValue2 >= 0 && intValue2 < model.c) {
                                        for (int i30 = 0; i30 < model.b; i30++) {
                                            if (model.f[i30][intValue2] == intValue2 && selectedCells.contains(model.d[i30][intValue2])) {
                                            }
                                        }
                                    }
                                }
                                z2 = true;
                                if (!selectedCells.isEmpty() || model.b <= 0 || model.c <= 0) {
                                    z3 = false;
                                } else {
                                    HashSet hashSet5 = new HashSet();
                                    for (int i31 = 0; i31 < model.b; i31++) {
                                        for (int i32 = 0; i32 < model.c; i32++) {
                                            hashSet5.add(model.d[i31][i32]);
                                        }
                                    }
                                    z3 = hashSet5.equals(new HashSet(selectedCells));
                                }
                                z4 = z3 || (model.b == 1 && model.c == 1);
                                if (z || z3) {
                                    i3 = 1;
                                } else {
                                    HashSet hashSet6 = new HashSet();
                                    Iterator<dlc> it8 = selectedCells.iterator();
                                    while (it8.hasNext()) {
                                        hashSet6.add(Integer.valueOf(model.b(it8.next())));
                                        i21 = i21;
                                    }
                                    i3 = i21;
                                    if (hashSet6.size() < model.b) {
                                        i4 = i3;
                                        if (z2 && !z3) {
                                            hashSet3 = new HashSet();
                                            it5 = selectedCells.iterator();
                                            while (it5.hasNext()) {
                                                hashSet3.add(Integer.valueOf(model.a(it5.next())));
                                            }
                                            if (hashSet3.size() < model.c) {
                                                i5 = i3;
                                                i6 = (z4 || !z2 || model.c >= rd7.w1(this.q3).r4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                uv5Var = this.u4;
                                                i8 = i;
                                                if (uv5Var != null) {
                                                    this.u4 = null;
                                                    uv5Var.v();
                                                }
                                                M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout b52 = b5(nl9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                b52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                                    b5 = b52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    b5 = b5(nl9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final uv5 G = this.s3.G(b5);
                                                G.s = (short) 0;
                                                G.t = false;
                                                G.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(pm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                vd4.v(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = eve.s6;
                                                ave aveVar = this.r3;
                                                fwe.X(textView, i33, aveVar);
                                                linearLayout.addView(textView, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, f2i.r(-2, -2, 17));
                                                yg9 yg9Var = new yg9(R.drawable.iv_align_horiz_left, aveVar, getContext());
                                                yg9Var.e = (byte) 4;
                                                yg9Var.updateColors();
                                                yg9Var.b();
                                                int i34 = eve.A8;
                                                yg9Var.c(i34);
                                                linearLayout2.addView(yg9Var, f2i.o(32, 32));
                                                yg9 yg9Var2 = new yg9(R.drawable.iv_align_horiz_middle, aveVar, getContext());
                                                yg9Var2.e = (byte) 4;
                                                yg9Var2.updateColors();
                                                yg9Var2.b();
                                                yg9Var2.c(i34);
                                                linearLayout2.addView(yg9Var2, f2i.o(32, 32));
                                                yg9 yg9Var3 = new yg9(R.drawable.iv_align_horiz_right, aveVar, getContext());
                                                yg9Var3.e = (byte) 4;
                                                yg9Var3.updateColors();
                                                yg9Var3.b();
                                                yg9Var3.c(i34);
                                                final yg9[] yg9VarArr = {yg9Var, yg9Var2, yg9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(yg9Var3, f2i.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), f2i.o(8, 0));
                                                yg9 yg9Var4 = new yg9(R.drawable.iv_align_vert_top, aveVar, getContext());
                                                yg9Var4.e = (byte) 4;
                                                yg9Var4.updateColors();
                                                yg9Var4.b();
                                                yg9Var4.c(i34);
                                                linearLayout2.addView(yg9Var4, f2i.o(32, 32));
                                                yg9 yg9Var5 = new yg9(R.drawable.iv_align_vert_middle, aveVar, getContext());
                                                yg9Var5.e = (byte) 4;
                                                yg9Var5.updateColors();
                                                yg9Var5.b();
                                                yg9Var5.c(i34);
                                                linearLayout2.addView(yg9Var5, f2i.o(32, 32));
                                                yg9 yg9Var6 = new yg9(R.drawable.iv_align_vert_bottom, aveVar, getContext());
                                                yg9Var6.e = (byte) 4;
                                                yg9Var6.updateColors();
                                                yg9Var6.b();
                                                yg9Var6.c(i34);
                                                final yg9[] yg9VarArr2 = {yg9Var4, yg9Var5, yg9Var6};
                                                linearLayout2.addView(yg9Var6, f2i.o(32, 32));
                                                G.q(linearLayout);
                                                it3 = linkedHashSet.iterator();
                                                int i35 = -1;
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    }
                                                    dlc dlcVar2 = (dlc) it3.next();
                                                    if (dlcVar2 != null) {
                                                        if (dlcVar2.align_right) {
                                                            i20 = 2;
                                                        } else if (dlcVar2.align_center) {
                                                            i20 = 1;
                                                        }
                                                        if (i35 == -1) {
                                                            if (i35 != i20) {
                                                                i35 = -1;
                                                                break;
                                                            }
                                                        } else {
                                                            i35 = i20;
                                                        }
                                                    }
                                                    i20 = 0;
                                                    if (i35 == -1) {
                                                    }
                                                }
                                                it4 = linkedHashSet.iterator();
                                                int i36 = -1;
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        i12 = i36;
                                                        break;
                                                    }
                                                    dlc dlcVar3 = (dlc) it4.next();
                                                    if (dlcVar3 != null) {
                                                        if (dlcVar3.valign_bottom) {
                                                            i19 = 2;
                                                        } else if (dlcVar3.valign_middle) {
                                                            i19 = 1;
                                                        }
                                                        if (i36 == -1) {
                                                            if (i36 != i19) {
                                                                i12 = -1;
                                                                break;
                                                            }
                                                        } else {
                                                            i36 = i19;
                                                        }
                                                    }
                                                    i19 = 0;
                                                    if (i36 == -1) {
                                                    }
                                                }
                                                i13 = 0;
                                                while (i13 < 3) {
                                                    yg9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    yg9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    yg9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: jh9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            yg9[] yg9VarArr3 = yg9VarArr;
                                                            int i37 = i16;
                                                            nl9 nl9Var3 = nl9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    pl9 pl9Var = nl9Var3.w;
                                                                    Iterator it9 = nl9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        dlc dlcVar4 = (dlc) it9.next();
                                                                        lqe.k(dlcVar4, i37);
                                                                        ql9 m = pl9Var.m(dlcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    pl9Var.invalidate();
                                                                    yh9 yh9Var = nl9Var3.I;
                                                                    if (yh9Var != null && nl9Var3.a != null) {
                                                                        yh9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        yg9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    pl9 pl9Var2 = nl9Var3.w;
                                                                    Iterator it10 = nl9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        dlc dlcVar5 = (dlc) it10.next();
                                                                        lqe.l(dlcVar5, i37);
                                                                        ql9 m2 = pl9Var2.m(dlcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    pl9Var2.invalidate();
                                                                    yh9 yh9Var2 = nl9Var3.I;
                                                                    if (yh9Var2 != null && nl9Var3.a != null) {
                                                                        yh9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        yg9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                }
                                                i17 = 0;
                                                for (i14 = 3; i17 < i14; i14 = 3) {
                                                    final byte b3 = 1;
                                                    yg9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: jh9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            yg9[] yg9VarArr3 = yg9VarArr2;
                                                            int i37 = i17;
                                                            nl9 nl9Var3 = nl9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    pl9 pl9Var = nl9Var3.w;
                                                                    Iterator it9 = nl9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        dlc dlcVar4 = (dlc) it9.next();
                                                                        lqe.k(dlcVar4, i37);
                                                                        ql9 m = pl9Var.m(dlcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    pl9Var.invalidate();
                                                                    yh9 yh9Var = nl9Var3.I;
                                                                    if (yh9Var != null && nl9Var3.a != null) {
                                                                        yh9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        yg9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    pl9 pl9Var2 = nl9Var3.w;
                                                                    Iterator it10 = nl9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        dlc dlcVar5 = (dlc) it10.next();
                                                                        lqe.l(dlcVar5, i37);
                                                                        ql9 m2 = pl9Var2.m(dlcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    pl9Var2.invalidate();
                                                                    yh9 yh9Var2 = nl9Var3.I;
                                                                    if (yh9Var2 != null && nl9Var3.a != null) {
                                                                        yh9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        yg9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                G.o(true);
                                                G.j0 = jq7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((dlc) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = md6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = md6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = md6.M0(i18, str);
                                                    }
                                                    G.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        G.b(R.drawable.iv_table_merge, md6.M0(2131753953, null), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b9 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b10 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b6 = lqeVar2.b(dlcVar8)) >= 0 && b6 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b6).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        G.b(R.drawable.iv_table_unmerge, md6.M0(2131753945, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b9 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b10 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        G.b(R.drawable.iv_table_insert_left, md6.M0(2131753963, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b9 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b10 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        G.b(R.drawable.iv_table_insert_right, md6.M0(2131753962, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b9 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b10 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b9 = 6;
                                                        G.b(R.drawable.iv_table_insert_top, md6.M0(2131753965, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b92 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b10 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b10 = 7;
                                                        G.b(R.drawable.iv_table_insert_bottom, md6.M0(2131753964, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b92 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b102 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b11, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = md6.M0(2131753992, str2);
                                                        final byte b11 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b92 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b102 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b112, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b12 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b12, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        G.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b12 = 0;
                                                        G.b(R.drawable.iv_table_remove, md6.M0(2131753988, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b12;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b92 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b102 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b112, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b122 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b122, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        G.b(R.drawable.iv_table_remove, md6.M0(2131753987, str2), new Runnable(this) { // from class: kh9
                                                            public final /* synthetic */ ni9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                ni9 ni9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                ni9 ni9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = nl9Var3.L;
                                                                        if (nl9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ni9Var = ni9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = nl9Var3.J.b((dlc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            lqe lqeVar = nl9Var3.J;
                                                                            lqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ni9Var = ni9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[lqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < lqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[lqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < lqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    lqeVar.a.rows.clear();
                                                                                    lqeVar.i();
                                                                                    ni9Var = ni9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = lqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        dlc dlcVar4 = (dlc) obj;
                                                                                        int b92 = lqeVar.b(dlcVar4);
                                                                                        int a2 = lqeVar.a(dlcVar4);
                                                                                        int n2 = lqe.n(dlcVar4);
                                                                                        int i41 = dlcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ni9 ni9Var3 = ni9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + n2 && i44 < lqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(dlcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        ni9Var2 = ni9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ni9Var = ni9Var2;
                                                                                    lqeVar.j(identityHashMap, i38);
                                                                                    lqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z10) {
                                                                                nl9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ni9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        em0 row = nl9Var3.getRow();
                                                                        ni9Var2.R2();
                                                                        if (row != null) {
                                                                            gh9 gh9Var = ni9Var2.U3;
                                                                            if (gh9Var != null) {
                                                                                gh9Var.d();
                                                                            }
                                                                            ni9Var2.B4(row);
                                                                            gh9 gh9Var2 = ni9Var2.U3;
                                                                            if (gh9Var2 != null) {
                                                                                gh9Var2.h();
                                                                            }
                                                                            mi9 mi9Var = ni9Var2.s3;
                                                                            if (mi9Var != null) {
                                                                                mi9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = nl9Var3.L;
                                                                        if (nl9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    dlc dlcVar5 = (dlc) it12.next();
                                                                                    i45 = Math.min(i45, nl9Var3.J.b(dlcVar5));
                                                                                    i46 = Math.min(i46, nl9Var3.J.a(dlcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                lqe lqeVar2 = nl9Var3.J;
                                                                                kkc kkcVar2 = lqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        dlc dlcVar6 = (dlc) it13.next();
                                                                                        int b102 = lqeVar2.b(dlcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = lqeVar2.a(dlcVar6);
                                                                                        int n3 = lqe.n(dlcVar6);
                                                                                        int i51 = dlcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + n3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < lqeVar2.b && i53 < lqeVar2.c) {
                                                                                                    hashSet9.add(lqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new l01(lqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = lqe.g((dlc) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            dlc dlcVar7 = lqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            dlcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            dlcVar7.rowspan = i56;
                                                                                            int i57 = dlcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            dlcVar7.flags = i58;
                                                                                            dlcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            lqe.c(dlcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                dlc dlcVar8 = (dlc) it14.next();
                                                                                                if (dlcVar8 != dlcVar7 && (b62 = lqeVar2.b(dlcVar8)) >= 0 && b62 < kkcVar2.rows.size()) {
                                                                                                    kkcVar2.rows.get(b62).cells.remove(dlcVar8);
                                                                                                }
                                                                                            }
                                                                                            lqeVar2.i();
                                                                                            nl9Var3.x();
                                                                                            nl9Var3.w.invalidate();
                                                                                            nl9Var3.s(i45, i46);
                                                                                            nl9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            dlc dlcVar9 = (dlc) linkedHashSet4.iterator().next();
                                                                            if (lqe.m(dlcVar9) <= 1) {
                                                                                int i59 = dlcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = nl9Var3.J.b(dlcVar9);
                                                                            int a4 = nl9Var3.J.a(dlcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (nl9Var3.J.o(dlcVar9)) {
                                                                                nl9Var3.x();
                                                                                nl9Var3.w.invalidate();
                                                                                nl9Var3.s(b112, a4);
                                                                                nl9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(dlcVar9);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        nl9Var3.j(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        nl9Var3.j(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        nl9Var3.k(true);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        nl9Var3.k(false);
                                                                        ni9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = nl9Var3.L;
                                                                        if (nl9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = nl9Var3.J.a((dlc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            lqe lqeVar3 = nl9Var3.J;
                                                                            lqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[lqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < lqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[lqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < lqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    lqeVar3.a.rows.clear();
                                                                                    lqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = lqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        dlc dlcVar10 = (dlc) obj3;
                                                                                        int b122 = lqeVar3.b(dlcVar10);
                                                                                        int a6 = lqeVar3.a(dlcVar10);
                                                                                        int n4 = lqe.n(dlcVar10);
                                                                                        int i63 = dlcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < lqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(dlcVar10, new int[]{b122, iArr5[i66], n4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    lqeVar3.j(identityHashMap2, lqeVar3.b);
                                                                                    lqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            nl9Var3.x();
                                                                            if (z11) {
                                                                                nl9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ni9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        G.o(r9);
                                                        final byte b13 = 0;
                                                        G.h(new Runnable() { // from class: lh9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b14 = b13;
                                                                c8[] c8VarArr = r4;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                lqe lqeVar = model;
                                                                uv5 uv5Var2 = G;
                                                                switch (b14) {
                                                                    case 0:
                                                                        uv5Var2.J0 = true;
                                                                        boolean z10 = !lqeVar.a.bordered;
                                                                        lqe lqeVar2 = nl9Var3.J;
                                                                        if (lqeVar2 != null) {
                                                                            kkc kkcVar2 = lqeVar2.a;
                                                                            if (kkcVar2.bordered != z10) {
                                                                                kkcVar2.bordered = z10;
                                                                                nl9Var3.w.invalidate();
                                                                                yh9 yh9Var = nl9Var3.I;
                                                                                if (yh9Var != null && nl9Var3.a != null) {
                                                                                    yh9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        uv5Var2.J0 = true;
                                                                        boolean z11 = !lqeVar.a.compact;
                                                                        lqe lqeVar3 = nl9Var3.J;
                                                                        if (lqeVar3 != null) {
                                                                            kkc kkcVar3 = lqeVar3.a;
                                                                            if (kkcVar3.compact != z11) {
                                                                                kkcVar3.compact = z11;
                                                                                pl9 pl9Var = nl9Var3.w;
                                                                                if (pl9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < pl9Var.getChildCount(); i37++) {
                                                                                        View childAt = pl9Var.getChildAt(i37);
                                                                                        if (childAt instanceof ql9) {
                                                                                            ((ql9) childAt).setCompact(pl9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    pl9Var.requestLayout();
                                                                                    pl9Var.invalidate();
                                                                                }
                                                                                nl9Var3.x.requestLayout();
                                                                                nl9Var3.requestLayout();
                                                                                yh9 yh9Var2 = nl9Var3.I;
                                                                                if (yh9Var2 != null && nl9Var3.a != null) {
                                                                                    yh9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, md6.M0(2131753944, str2), kkcVar.bordered);
                                                        final byte b14 = 1;
                                                        nl9Var2 = nl9Var;
                                                        G.h(new Runnable() { // from class: lh9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b142 = b14;
                                                                c8[] c8VarArr = r4;
                                                                nl9 nl9Var3 = nl9Var2;
                                                                lqe lqeVar = model;
                                                                uv5 uv5Var2 = G;
                                                                switch (b142) {
                                                                    case 0:
                                                                        uv5Var2.J0 = true;
                                                                        boolean z10 = !lqeVar.a.bordered;
                                                                        lqe lqeVar2 = nl9Var3.J;
                                                                        if (lqeVar2 != null) {
                                                                            kkc kkcVar2 = lqeVar2.a;
                                                                            if (kkcVar2.bordered != z10) {
                                                                                kkcVar2.bordered = z10;
                                                                                nl9Var3.w.invalidate();
                                                                                yh9 yh9Var = nl9Var3.I;
                                                                                if (yh9Var != null && nl9Var3.a != null) {
                                                                                    yh9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        uv5Var2.J0 = true;
                                                                        boolean z11 = !lqeVar.a.compact;
                                                                        lqe lqeVar3 = nl9Var3.J;
                                                                        if (lqeVar3 != null) {
                                                                            kkc kkcVar3 = lqeVar3.a;
                                                                            if (kkcVar3.compact != z11) {
                                                                                kkcVar3.compact = z11;
                                                                                pl9 pl9Var = nl9Var3.w;
                                                                                if (pl9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < pl9Var.getChildCount(); i37++) {
                                                                                        View childAt = pl9Var.getChildAt(i37);
                                                                                        if (childAt instanceof ql9) {
                                                                                            ((ql9) childAt).setCompact(pl9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    pl9Var.requestLayout();
                                                                                    pl9Var.invalidate();
                                                                                }
                                                                                nl9Var3.x.requestLayout();
                                                                                nl9Var3.requestLayout();
                                                                                yh9 yh9Var2 = nl9Var3.I;
                                                                                if (yh9Var2 != null && nl9Var3.a != null) {
                                                                                    yh9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, md6.M0(2131753943, str2), kkcVar.compact);
                                                        final c8[] c8VarArr = {G.B(), G.B()};
                                                    }
                                                    G.p = new qv8(this, G, nl9Var2, (byte) 9);
                                                    this.u4 = G;
                                                    G.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                G.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                                                if (i8 == 0) {
                                                }
                                                if (i10 != 0) {
                                                }
                                                if (i6 != 0) {
                                                }
                                                if (i7 != 0) {
                                                }
                                                if (i9 == 0) {
                                                }
                                                if (i11 != 0) {
                                                }
                                                if (z5) {
                                                }
                                                G.p = new qv8(this, G, nl9Var2, (byte) 9);
                                                this.u4 = G;
                                                G.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        uv5Var = this.u4;
                                        i8 = i;
                                        if (uv5Var != null) {
                                        }
                                        M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout b522 = b5(nl9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        b522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                        }
                                        final uv5 G2 = this.s3.G(b5);
                                        G2.s = (short) 0;
                                        G2.t = false;
                                        G2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(pm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        vd4.v(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = eve.s6;
                                        ave aveVar2 = this.r3;
                                        fwe.X(textView2, i332, aveVar2);
                                        linearLayout3.addView(textView2, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, f2i.r(-2, -2, 17));
                                        yg9 yg9Var7 = new yg9(R.drawable.iv_align_horiz_left, aveVar2, getContext());
                                        yg9Var7.e = (byte) 4;
                                        yg9Var7.updateColors();
                                        yg9Var7.b();
                                        int i342 = eve.A8;
                                        yg9Var7.c(i342);
                                        linearLayout22.addView(yg9Var7, f2i.o(32, 32));
                                        yg9 yg9Var22 = new yg9(R.drawable.iv_align_horiz_middle, aveVar2, getContext());
                                        yg9Var22.e = (byte) 4;
                                        yg9Var22.updateColors();
                                        yg9Var22.b();
                                        yg9Var22.c(i342);
                                        linearLayout22.addView(yg9Var22, f2i.o(32, 32));
                                        yg9 yg9Var32 = new yg9(R.drawable.iv_align_horiz_right, aveVar2, getContext());
                                        yg9Var32.e = (byte) 4;
                                        yg9Var32.updateColors();
                                        yg9Var32.b();
                                        yg9Var32.c(i342);
                                        final yg9[] yg9VarArr3 = {yg9Var7, yg9Var22, yg9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(yg9Var32, f2i.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), f2i.o(8, 0));
                                        yg9 yg9Var42 = new yg9(R.drawable.iv_align_vert_top, aveVar2, getContext());
                                        yg9Var42.e = (byte) 4;
                                        yg9Var42.updateColors();
                                        yg9Var42.b();
                                        yg9Var42.c(i342);
                                        linearLayout22.addView(yg9Var42, f2i.o(32, 32));
                                        yg9 yg9Var52 = new yg9(R.drawable.iv_align_vert_middle, aveVar2, getContext());
                                        yg9Var52.e = (byte) 4;
                                        yg9Var52.updateColors();
                                        yg9Var52.b();
                                        yg9Var52.c(i342);
                                        linearLayout22.addView(yg9Var52, f2i.o(32, 32));
                                        yg9 yg9Var62 = new yg9(R.drawable.iv_align_vert_bottom, aveVar2, getContext());
                                        yg9Var62.e = (byte) 4;
                                        yg9Var62.updateColors();
                                        yg9Var62.b();
                                        yg9Var62.c(i342);
                                        final yg9[] yg9VarArr22 = {yg9Var42, yg9Var52, yg9Var62};
                                        linearLayout22.addView(yg9Var62, f2i.o(32, 32));
                                        G2.q(linearLayout3);
                                        it3 = linkedHashSet.iterator();
                                        int i352 = -1;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                            }
                                        }
                                        it4 = linkedHashSet.iterator();
                                        int i362 = -1;
                                        while (true) {
                                            if (!it4.hasNext()) {
                                            }
                                        }
                                        i13 = 0;
                                        while (i13 < 3) {
                                        }
                                        i15 = 0;
                                        while (i15 < 3) {
                                        }
                                        while (i16 < 3) {
                                        }
                                        i17 = 0;
                                        while (i17 < i14) {
                                        }
                                        G2.o(true);
                                        G2.j0 = jq7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        G2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                                        if (i8 == 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if (i6 != 0) {
                                        }
                                        if (i7 != 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if (i11 != 0) {
                                        }
                                        if (z5) {
                                        }
                                        G2.p = new qv8(this, G2, nl9Var2, (byte) 9);
                                        this.u4 = G2;
                                        G2.c0();
                                    }
                                }
                                i4 = 0;
                                if (z2) {
                                    hashSet3 = new HashSet();
                                    it5 = selectedCells.iterator();
                                    while (it5.hasNext()) {
                                    }
                                    if (hashSet3.size() < model.c) {
                                    }
                                }
                                i5 = 0;
                                if (z4) {
                                }
                                if (z4) {
                                }
                                uv5Var = this.u4;
                                i8 = i;
                                if (uv5Var != null) {
                                }
                                M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout b5222 = b5(nl9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                b5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                }
                                final uv5 G22 = this.s3.G(b5);
                                G22.s = (short) 0;
                                G22.t = false;
                                G22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(pm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                vd4.v(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = eve.s6;
                                ave aveVar22 = this.r3;
                                fwe.X(textView22, i3322, aveVar22);
                                linearLayout32.addView(textView22, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, f2i.r(-2, -2, 17));
                                yg9 yg9Var72 = new yg9(R.drawable.iv_align_horiz_left, aveVar22, getContext());
                                yg9Var72.e = (byte) 4;
                                yg9Var72.updateColors();
                                yg9Var72.b();
                                int i3422 = eve.A8;
                                yg9Var72.c(i3422);
                                linearLayout222.addView(yg9Var72, f2i.o(32, 32));
                                yg9 yg9Var222 = new yg9(R.drawable.iv_align_horiz_middle, aveVar22, getContext());
                                yg9Var222.e = (byte) 4;
                                yg9Var222.updateColors();
                                yg9Var222.b();
                                yg9Var222.c(i3422);
                                linearLayout222.addView(yg9Var222, f2i.o(32, 32));
                                yg9 yg9Var322 = new yg9(R.drawable.iv_align_horiz_right, aveVar22, getContext());
                                yg9Var322.e = (byte) 4;
                                yg9Var322.updateColors();
                                yg9Var322.b();
                                yg9Var322.c(i3422);
                                final yg9[] yg9VarArr32 = {yg9Var72, yg9Var222, yg9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(yg9Var322, f2i.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), f2i.o(8, 0));
                                yg9 yg9Var422 = new yg9(R.drawable.iv_align_vert_top, aveVar22, getContext());
                                yg9Var422.e = (byte) 4;
                                yg9Var422.updateColors();
                                yg9Var422.b();
                                yg9Var422.c(i3422);
                                linearLayout222.addView(yg9Var422, f2i.o(32, 32));
                                yg9 yg9Var522 = new yg9(R.drawable.iv_align_vert_middle, aveVar22, getContext());
                                yg9Var522.e = (byte) 4;
                                yg9Var522.updateColors();
                                yg9Var522.b();
                                yg9Var522.c(i3422);
                                linearLayout222.addView(yg9Var522, f2i.o(32, 32));
                                yg9 yg9Var622 = new yg9(R.drawable.iv_align_vert_bottom, aveVar22, getContext());
                                yg9Var622.e = (byte) 4;
                                yg9Var622.updateColors();
                                yg9Var622.b();
                                yg9Var622.c(i3422);
                                final yg9[] yg9VarArr222 = {yg9Var422, yg9Var522, yg9Var622};
                                linearLayout222.addView(yg9Var622, f2i.o(32, 32));
                                G22.q(linearLayout32);
                                it3 = linkedHashSet.iterator();
                                int i3522 = -1;
                                while (true) {
                                    if (!it3.hasNext()) {
                                    }
                                }
                                it4 = linkedHashSet.iterator();
                                int i3622 = -1;
                                while (true) {
                                    if (!it4.hasNext()) {
                                    }
                                }
                                i13 = 0;
                                while (i13 < 3) {
                                }
                                i15 = 0;
                                while (i15 < 3) {
                                }
                                while (i16 < 3) {
                                }
                                i17 = 0;
                                while (i17 < i14) {
                                }
                                G22.o(true);
                                G22.j0 = jq7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                G22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (z5) {
                                }
                                G22.p = new qv8(this, G22, nl9Var2, (byte) 9);
                                this.u4 = G22;
                                G22.c0();
                            }
                            z2 = false;
                            if (selectedCells.isEmpty()) {
                            }
                            z3 = false;
                            if (z3) {
                            }
                            if (z) {
                            }
                            i3 = 1;
                            i4 = 0;
                            if (z2) {
                            }
                            i5 = 0;
                            if (z4) {
                            }
                            if (z4) {
                            }
                            uv5Var = this.u4;
                            i8 = i;
                            if (uv5Var != null) {
                            }
                            M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout b52222 = b5(nl9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            b52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                            }
                            final uv5 G222 = this.s3.G(b5);
                            G222.s = (short) 0;
                            G222.t = false;
                            G222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(pm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            vd4.v(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = eve.s6;
                            ave aveVar222 = this.r3;
                            fwe.X(textView222, i33222, aveVar222);
                            linearLayout322.addView(textView222, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, f2i.r(-2, -2, 17));
                            yg9 yg9Var722 = new yg9(R.drawable.iv_align_horiz_left, aveVar222, getContext());
                            yg9Var722.e = (byte) 4;
                            yg9Var722.updateColors();
                            yg9Var722.b();
                            int i34222 = eve.A8;
                            yg9Var722.c(i34222);
                            linearLayout2222.addView(yg9Var722, f2i.o(32, 32));
                            yg9 yg9Var2222 = new yg9(R.drawable.iv_align_horiz_middle, aveVar222, getContext());
                            yg9Var2222.e = (byte) 4;
                            yg9Var2222.updateColors();
                            yg9Var2222.b();
                            yg9Var2222.c(i34222);
                            linearLayout2222.addView(yg9Var2222, f2i.o(32, 32));
                            yg9 yg9Var3222 = new yg9(R.drawable.iv_align_horiz_right, aveVar222, getContext());
                            yg9Var3222.e = (byte) 4;
                            yg9Var3222.updateColors();
                            yg9Var3222.b();
                            yg9Var3222.c(i34222);
                            final yg9[] yg9VarArr322 = {yg9Var722, yg9Var2222, yg9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(yg9Var3222, f2i.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), f2i.o(8, 0));
                            yg9 yg9Var4222 = new yg9(R.drawable.iv_align_vert_top, aveVar222, getContext());
                            yg9Var4222.e = (byte) 4;
                            yg9Var4222.updateColors();
                            yg9Var4222.b();
                            yg9Var4222.c(i34222);
                            linearLayout2222.addView(yg9Var4222, f2i.o(32, 32));
                            yg9 yg9Var5222 = new yg9(R.drawable.iv_align_vert_middle, aveVar222, getContext());
                            yg9Var5222.e = (byte) 4;
                            yg9Var5222.updateColors();
                            yg9Var5222.b();
                            yg9Var5222.c(i34222);
                            linearLayout2222.addView(yg9Var5222, f2i.o(32, 32));
                            yg9 yg9Var6222 = new yg9(R.drawable.iv_align_vert_bottom, aveVar222, getContext());
                            yg9Var6222.e = (byte) 4;
                            yg9Var6222.updateColors();
                            yg9Var6222.b();
                            yg9Var6222.c(i34222);
                            final yg9[] yg9VarArr2222 = {yg9Var4222, yg9Var5222, yg9Var6222};
                            linearLayout2222.addView(yg9Var6222, f2i.o(32, 32));
                            G222.q(linearLayout322);
                            it3 = linkedHashSet.iterator();
                            int i35222 = -1;
                            while (true) {
                                if (!it3.hasNext()) {
                                }
                            }
                            it4 = linkedHashSet.iterator();
                            int i36222 = -1;
                            while (true) {
                                if (!it4.hasNext()) {
                                }
                            }
                            i13 = 0;
                            while (i13 < 3) {
                            }
                            i15 = 0;
                            while (i15 < 3) {
                            }
                            while (i16 < 3) {
                            }
                            i17 = 0;
                            while (i17 < i14) {
                            }
                            G222.o(true);
                            G222.j0 = jq7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            G222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (z5) {
                            }
                            G222.p = new qv8(this, G222, nl9Var2, (byte) 9);
                            this.u4 = G222;
                            G222.c0();
                        }
                        z = false;
                        hashSet2 = new HashSet();
                        it2 = selectedCells.iterator();
                        while (it2.hasNext()) {
                        }
                        if (!hashSet2.isEmpty()) {
                        }
                        z2 = false;
                        if (selectedCells.isEmpty()) {
                        }
                        z3 = false;
                        if (z3) {
                        }
                        if (z) {
                        }
                        i3 = 1;
                        i4 = 0;
                        if (z2) {
                        }
                        i5 = 0;
                        if (z4) {
                        }
                        if (z4) {
                        }
                        uv5Var = this.u4;
                        i8 = i;
                        if (uv5Var != null) {
                        }
                        M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout b522222 = b5(nl9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        b522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                        }
                        final uv5 G2222 = this.s3.G(b5);
                        G2222.s = (short) 0;
                        G2222.t = false;
                        G2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(pm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        vd4.v(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = eve.s6;
                        ave aveVar2222 = this.r3;
                        fwe.X(textView2222, i332222, aveVar2222);
                        linearLayout3222.addView(textView2222, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, f2i.r(-2, -2, 17));
                        yg9 yg9Var7222 = new yg9(R.drawable.iv_align_horiz_left, aveVar2222, getContext());
                        yg9Var7222.e = (byte) 4;
                        yg9Var7222.updateColors();
                        yg9Var7222.b();
                        int i342222 = eve.A8;
                        yg9Var7222.c(i342222);
                        linearLayout22222.addView(yg9Var7222, f2i.o(32, 32));
                        yg9 yg9Var22222 = new yg9(R.drawable.iv_align_horiz_middle, aveVar2222, getContext());
                        yg9Var22222.e = (byte) 4;
                        yg9Var22222.updateColors();
                        yg9Var22222.b();
                        yg9Var22222.c(i342222);
                        linearLayout22222.addView(yg9Var22222, f2i.o(32, 32));
                        yg9 yg9Var32222 = new yg9(R.drawable.iv_align_horiz_right, aveVar2222, getContext());
                        yg9Var32222.e = (byte) 4;
                        yg9Var32222.updateColors();
                        yg9Var32222.b();
                        yg9Var32222.c(i342222);
                        final yg9[] yg9VarArr3222 = {yg9Var7222, yg9Var22222, yg9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(yg9Var32222, f2i.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), f2i.o(8, 0));
                        yg9 yg9Var42222 = new yg9(R.drawable.iv_align_vert_top, aveVar2222, getContext());
                        yg9Var42222.e = (byte) 4;
                        yg9Var42222.updateColors();
                        yg9Var42222.b();
                        yg9Var42222.c(i342222);
                        linearLayout22222.addView(yg9Var42222, f2i.o(32, 32));
                        yg9 yg9Var52222 = new yg9(R.drawable.iv_align_vert_middle, aveVar2222, getContext());
                        yg9Var52222.e = (byte) 4;
                        yg9Var52222.updateColors();
                        yg9Var52222.b();
                        yg9Var52222.c(i342222);
                        linearLayout22222.addView(yg9Var52222, f2i.o(32, 32));
                        yg9 yg9Var62222 = new yg9(R.drawable.iv_align_vert_bottom, aveVar2222, getContext());
                        yg9Var62222.e = (byte) 4;
                        yg9Var62222.updateColors();
                        yg9Var62222.b();
                        yg9Var62222.c(i342222);
                        final yg9[] yg9VarArr22222 = {yg9Var42222, yg9Var52222, yg9Var62222};
                        linearLayout22222.addView(yg9Var62222, f2i.o(32, 32));
                        G2222.q(linearLayout3222);
                        it3 = linkedHashSet.iterator();
                        int i352222 = -1;
                        while (true) {
                            if (!it3.hasNext()) {
                            }
                        }
                        it4 = linkedHashSet.iterator();
                        int i362222 = -1;
                        while (true) {
                            if (!it4.hasNext()) {
                            }
                        }
                        i13 = 0;
                        while (i13 < 3) {
                        }
                        i15 = 0;
                        while (i15 < 3) {
                        }
                        while (i16 < 3) {
                        }
                        i17 = 0;
                        while (i17 < i14) {
                        }
                        G2222.o(true);
                        G2222.j0 = jq7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        G2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (z5) {
                        }
                        G2222.p = new qv8(this, G2222, nl9Var2, (byte) 9);
                        this.u4 = G2222;
                        G2222.c0();
                    }
                    i2 = 0;
                    hashSet = new HashSet();
                    it = selectedCells.iterator();
                    while (it.hasNext()) {
                    }
                    if (!hashSet.isEmpty()) {
                    }
                    z = false;
                    hashSet2 = new HashSet();
                    it2 = selectedCells.iterator();
                    while (it2.hasNext()) {
                    }
                    if (!hashSet2.isEmpty()) {
                    }
                    z2 = false;
                    if (selectedCells.isEmpty()) {
                    }
                    z3 = false;
                    if (z3) {
                    }
                    if (z) {
                    }
                    i3 = 1;
                    i4 = 0;
                    if (z2) {
                    }
                    i5 = 0;
                    if (z4) {
                    }
                    if (z4) {
                    }
                    uv5Var = this.u4;
                    i8 = i;
                    if (uv5Var != null) {
                    }
                    M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout b5222222 = b5(nl9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    b5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                    }
                    final uv5 G22222 = this.s3.G(b5);
                    G22222.s = (short) 0;
                    G22222.t = false;
                    G22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(pm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    vd4.v(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = eve.s6;
                    ave aveVar22222 = this.r3;
                    fwe.X(textView22222, i3322222, aveVar22222);
                    linearLayout32222.addView(textView22222, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, f2i.r(-2, -2, 17));
                    yg9 yg9Var72222 = new yg9(R.drawable.iv_align_horiz_left, aveVar22222, getContext());
                    yg9Var72222.e = (byte) 4;
                    yg9Var72222.updateColors();
                    yg9Var72222.b();
                    int i3422222 = eve.A8;
                    yg9Var72222.c(i3422222);
                    linearLayout222222.addView(yg9Var72222, f2i.o(32, 32));
                    yg9 yg9Var222222 = new yg9(R.drawable.iv_align_horiz_middle, aveVar22222, getContext());
                    yg9Var222222.e = (byte) 4;
                    yg9Var222222.updateColors();
                    yg9Var222222.b();
                    yg9Var222222.c(i3422222);
                    linearLayout222222.addView(yg9Var222222, f2i.o(32, 32));
                    yg9 yg9Var322222 = new yg9(R.drawable.iv_align_horiz_right, aveVar22222, getContext());
                    yg9Var322222.e = (byte) 4;
                    yg9Var322222.updateColors();
                    yg9Var322222.b();
                    yg9Var322222.c(i3422222);
                    final yg9[] yg9VarArr32222 = {yg9Var72222, yg9Var222222, yg9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(yg9Var322222, f2i.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), f2i.o(8, 0));
                    yg9 yg9Var422222 = new yg9(R.drawable.iv_align_vert_top, aveVar22222, getContext());
                    yg9Var422222.e = (byte) 4;
                    yg9Var422222.updateColors();
                    yg9Var422222.b();
                    yg9Var422222.c(i3422222);
                    linearLayout222222.addView(yg9Var422222, f2i.o(32, 32));
                    yg9 yg9Var522222 = new yg9(R.drawable.iv_align_vert_middle, aveVar22222, getContext());
                    yg9Var522222.e = (byte) 4;
                    yg9Var522222.updateColors();
                    yg9Var522222.b();
                    yg9Var522222.c(i3422222);
                    linearLayout222222.addView(yg9Var522222, f2i.o(32, 32));
                    yg9 yg9Var622222 = new yg9(R.drawable.iv_align_vert_bottom, aveVar22222, getContext());
                    yg9Var622222.e = (byte) 4;
                    yg9Var622222.updateColors();
                    yg9Var622222.b();
                    yg9Var622222.c(i3422222);
                    final yg9[] yg9VarArr222222 = {yg9Var422222, yg9Var522222, yg9Var622222};
                    linearLayout222222.addView(yg9Var622222, f2i.o(32, 32));
                    G22222.q(linearLayout32222);
                    it3 = linkedHashSet.iterator();
                    int i3522222 = -1;
                    while (true) {
                        if (!it3.hasNext()) {
                        }
                    }
                    it4 = linkedHashSet.iterator();
                    int i3622222 = -1;
                    while (true) {
                        if (!it4.hasNext()) {
                        }
                    }
                    i13 = 0;
                    while (i13 < 3) {
                    }
                    i15 = 0;
                    while (i15 < 3) {
                    }
                    while (i16 < 3) {
                    }
                    i17 = 0;
                    while (i17 < i14) {
                    }
                    G22222.o(true);
                    G22222.j0 = jq7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    G22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (z5) {
                    }
                    G22222.p = new qv8(this, G22222, nl9Var2, (byte) 9);
                    this.u4 = G22222;
                    G22222.c0();
                }
            }
            i = 0;
            if (size == 1) {
            }
            i2 = 0;
            hashSet = new HashSet();
            it = selectedCells.iterator();
            while (it.hasNext()) {
            }
            if (!hashSet.isEmpty()) {
            }
            z = false;
            hashSet2 = new HashSet();
            it2 = selectedCells.iterator();
            while (it2.hasNext()) {
            }
            if (!hashSet2.isEmpty()) {
            }
            z2 = false;
            if (selectedCells.isEmpty()) {
            }
            z3 = false;
            if (z3) {
            }
            if (z) {
            }
            i3 = 1;
            i4 = 0;
            if (z2) {
            }
            i5 = 0;
            if (z4) {
            }
            if (z4) {
            }
            uv5Var = this.u4;
            i8 = i;
            if (uv5Var != null) {
            }
            M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout b52222222 = b5(nl9Var2, false);
            i9 = i5;
            iArr = new int[2];
            b52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
            }
            final uv5 G222222 = this.s3.G(b5);
            G222222.s = (short) 0;
            G222222.t = false;
            G222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(pm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            vd4.v(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = eve.s6;
            ave aveVar222222 = this.r3;
            fwe.X(textView222222, i33222222, aveVar222222);
            linearLayout322222.addView(textView222222, f2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, f2i.r(-2, -2, 17));
            yg9 yg9Var722222 = new yg9(R.drawable.iv_align_horiz_left, aveVar222222, getContext());
            yg9Var722222.e = (byte) 4;
            yg9Var722222.updateColors();
            yg9Var722222.b();
            int i34222222 = eve.A8;
            yg9Var722222.c(i34222222);
            linearLayout2222222.addView(yg9Var722222, f2i.o(32, 32));
            yg9 yg9Var2222222 = new yg9(R.drawable.iv_align_horiz_middle, aveVar222222, getContext());
            yg9Var2222222.e = (byte) 4;
            yg9Var2222222.updateColors();
            yg9Var2222222.b();
            yg9Var2222222.c(i34222222);
            linearLayout2222222.addView(yg9Var2222222, f2i.o(32, 32));
            yg9 yg9Var3222222 = new yg9(R.drawable.iv_align_horiz_right, aveVar222222, getContext());
            yg9Var3222222.e = (byte) 4;
            yg9Var3222222.updateColors();
            yg9Var3222222.b();
            yg9Var3222222.c(i34222222);
            final yg9[] yg9VarArr322222 = {yg9Var722222, yg9Var2222222, yg9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(yg9Var3222222, f2i.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), f2i.o(8, 0));
            yg9 yg9Var4222222 = new yg9(R.drawable.iv_align_vert_top, aveVar222222, getContext());
            yg9Var4222222.e = (byte) 4;
            yg9Var4222222.updateColors();
            yg9Var4222222.b();
            yg9Var4222222.c(i34222222);
            linearLayout2222222.addView(yg9Var4222222, f2i.o(32, 32));
            yg9 yg9Var5222222 = new yg9(R.drawable.iv_align_vert_middle, aveVar222222, getContext());
            yg9Var5222222.e = (byte) 4;
            yg9Var5222222.updateColors();
            yg9Var5222222.b();
            yg9Var5222222.c(i34222222);
            linearLayout2222222.addView(yg9Var5222222, f2i.o(32, 32));
            yg9 yg9Var6222222 = new yg9(R.drawable.iv_align_vert_bottom, aveVar222222, getContext());
            yg9Var6222222.e = (byte) 4;
            yg9Var6222222.updateColors();
            yg9Var6222222.b();
            yg9Var6222222.c(i34222222);
            final yg9[] yg9VarArr2222222 = {yg9Var4222222, yg9Var5222222, yg9Var6222222};
            linearLayout2222222.addView(yg9Var6222222, f2i.o(32, 32));
            G222222.q(linearLayout322222);
            it3 = linkedHashSet.iterator();
            int i35222222 = -1;
            while (true) {
                if (!it3.hasNext()) {
                }
            }
            it4 = linkedHashSet.iterator();
            int i36222222 = -1;
            while (true) {
                if (!it4.hasNext()) {
                }
            }
            i13 = 0;
            while (i13 < 3) {
            }
            i15 = 0;
            while (i15 < 3) {
            }
            while (i16 < 3) {
            }
            i17 = 0;
            while (i17 < i14) {
            }
            G222222.o(true);
            G222222.j0 = jq7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            G222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pq6((Object) this, (Object) nl9Var2, z6, (byte) 19), false);
            if (i8 == 0) {
            }
            if (i10 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if (i9 == 0) {
            }
            if (i11 != 0) {
            }
            if (z5) {
            }
            G222222.p = new qv8(this, G222222, nl9Var2, (byte) 9);
            this.u4 = G222222;
            G222222.c0();
        }
    }

    @Override // ogf
    public final void R1(z89 z89Var) {
        em0 em0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (em0Var == null) {
            if (z89Var != null) {
                View view = z89Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        B4(em0Var);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.onContentChanged();
        }
    }

    public final void R2() {
        if (this.M3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.M3 = false;
        this.N3 = false;
        this.O3 = null;
        this.P3 = null;
        uv5 uv5Var = this.u4;
        if (uv5Var != null) {
            this.u4 = null;
            uv5Var.v();
        }
        nl9 nl9Var = this.t4;
        if (nl9Var != null) {
            LinkedHashSet linkedHashSet = nl9Var.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                nl9Var.w.invalidate();
                nl9Var.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        us usVar = rd7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((em0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        b12 b12Var = new b12();
        b12Var.d = i2;
        b12Var.b = e3.size() + b12Var.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            b12.c((oic) e3.get(i3), 1, b12Var);
        }
        return b12Var.a <= usVar.n0.f() && b12Var.b <= usVar.o0.f() && b12Var.c <= usVar.p0.f() && b12Var.d <= usVar.q0.f() && b12Var.e <= usVar.r0.f();
    }

    public final wl9 R4() {
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w()) {
            return null;
        }
        int i = di9Var.p0;
        int i2 = di9Var.s0;
        em0 J4 = J4(i);
        if (i == i2 && J4 != null && F3(J4.b)) {
            return z2(i);
        }
        return null;
    }

    @Override // ogf
    public final void S1(z89 z89Var) {
        int b;
        zef G;
        em0 em0Var = null;
        if (z89Var != null && (b = z89Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof em0) {
                em0Var = (em0) obj;
            }
        }
        this.d4 = em0Var;
        this.e4 = false;
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.p();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (C3(J4(i))) {
            kg9 N2 = N2(i);
            if (N2 != null) {
                return N2.getText();
            }
            return null;
        }
        if (L3()) {
            kg9 t4 = t4(i);
            if (t4 != null) {
                return t4.getText();
            }
            return null;
        }
        em0 J4 = J4(i);
        if (J4 == null || !F3(J4.b)) {
            return null;
        }
        int m2 = m2(i);
        if (s98.x(i2, i4, m2, 0) >= s98.v(i2, i4, m2, 0)) {
            return null;
        }
        wl9 z2 = z2(i);
        return z2 != null ? z2.getEditText().getText() : wl9.z(J4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oic T4(em0 em0Var, int i, int i2) {
        oic akcVar;
        if (!F3(em0Var.b)) {
            return null;
        }
        Editable Y4 = Y4(em0Var);
        int length = Y4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(Math.min(max, length), Math.max(max, length)));
        oic oicVar = em0Var.b;
        if (oicVar != null) {
            try {
                Q2(oicVar);
                SerializedData serializedData = new SerializedData(oicVar.getObjectSize());
                oicVar.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                akcVar = oic.a(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        akcVar = new akc();
        akcVar.text = new fsc();
        wl9.b(akcVar, spannableStringBuilder);
        return akcVar;
    }

    public final kg9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof kg9) {
            return (kg9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wl9) {
                return ((wl9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] U3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Y3.size();
            ArrayList arrayList = this.Y3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, wl9.y(((em0) this.Y3.get(size2)).b).length()};
            }
            int length = wl9.y(((em0) arrayList.get(i2)).b).length();
            if (i <= i3 + length) {
                return new int[]{i2, i - i3};
            }
            i3 += length + 1;
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x001e, code lost:
    
        if (r12 > r13) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159 A[LOOP:2: B:70:0x0157->B:71:0x0159, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0166 A[LOOP:3: B:74:0x0160->B:76:0x0166, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        em0 em0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        gh9 gh9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        gh9 gh9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        em0 em0Var2 = (em0) arrayList3.get(i5);
                        if (!em0Var2.i && !C3(em0Var2) && !J3(em0Var2.b) && !q3(em0Var2.b) && !(em0Var2.b instanceof kkc)) {
                        }
                    }
                    em0Var = (em0) arrayList3.get(i);
                    em0 em0Var3 = (em0) arrayList3.get(i2);
                    z = wl9.z(em0Var.b);
                    z2 = i != i2 ? z : wl9.z(em0Var3.b);
                    if (z == null) {
                        z = "";
                    }
                    if (z2 == null) {
                        z2 = "";
                    }
                    int max = Math.max(0, Math.min(i3, z.length()));
                    int max2 = Math.max(0, Math.min(i4, z2.length()));
                    subSequence = z.subSequence(0, max);
                    subSequence2 = z2.subSequence(max2, z2.length());
                    gh9Var = this.U3;
                    if (gh9Var != null) {
                        gh9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !K3((em0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            oic Y3 = Y3(em0Var.b);
                            wl9.b(Y3, subSequence);
                            arrayList2.add(0, new em0(Y3, em0Var.c, em0Var.d));
                        }
                        em0Var = (em0) b50.g(1, arrayList);
                        if (em0Var != null) {
                            boolean C3 = C3(em0Var);
                            oic oicVar = em0Var.b;
                            if (C3) {
                                i6 = gqg.r(((ejc) oicVar).title, null, true).length();
                            } else if (((oicVar instanceof akc) || (oicVar instanceof dkc) || (oicVar instanceof vic) || (oicVar instanceof ekc) || H3(oicVar)) && (z3 = wl9.z(em0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                oic Y32 = Y3(em0Var3.b);
                                wl9.b(Y32, subSequence2);
                                arrayList2.add(new em0(Y32, em0Var3.c, em0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (em0) arrayList2.get(i7));
                            }
                        }
                        i6 = 0;
                        if (subSequence2.length() > 0) {
                        }
                        while (i2 >= i) {
                        }
                        while (i7 < arrayList2.size()) {
                        }
                    } else {
                        CharSequence z4 = wl9.z(((em0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        wl9.b(em0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    C4();
                    this.y3.e(false);
                    this.j3.O(false);
                    gh9Var2 = this.U3;
                    if (gh9Var2 != null) {
                        gh9Var2.h();
                    }
                    post(new oh9(this, em0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                em0Var = (em0) arrayList3.get(i);
                em0 em0Var32 = (em0) arrayList3.get(i2);
                z = wl9.z(em0Var.b);
                if (i != i2) {
                }
                if (z == null) {
                }
                if (z2 == null) {
                }
                int max3 = Math.max(0, Math.min(i3, z.length()));
                int max22 = Math.max(0, Math.min(i4, z2.length()));
                subSequence = z.subSequence(0, max3);
                subSequence2 = z2.subSequence(max22, z2.length());
                gh9Var = this.U3;
                if (gh9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                em0Var = (em0) b50.g(1, arrayList);
                if (em0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                C4();
                this.y3.e(false);
                this.j3.O(false);
                gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                }
                post(new oh9(this, em0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean V1(em0 em0Var, em0 em0Var2, int i) {
        if (F3(em0Var.b)) {
            oic oicVar = em0Var2.b;
            ArrayList arrayList = em0Var2.k;
            if (F3(oicVar)) {
                View L1 = L1(em0Var2);
                if (L1 instanceof wl9) {
                    kg9 editText = ((wl9) L1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = lw3.n(wl9.z(em0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, H3(em0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        wl9.b(em0Var.b, editText.getText());
                        em0Var2.b = em0Var.b;
                        em0Var2.c = em0Var.c;
                        em0Var2.d = em0Var.d;
                        em0Var2.e = em0Var.e;
                        em0Var2.f = em0Var.f;
                        arrayList.clear();
                        arrayList.addAll(em0Var.k);
                        this.w3.remove(i - 1);
                        C2();
                        C4();
                        l5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final em0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wl9) {
                wl9 wl9Var = (wl9) childAt;
                if (wl9Var.getEditText().isFocused() || (wl9Var.l() && wl9Var.h.isFocused())) {
                    return wl9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int V3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            em0 em0Var = (em0) arrayList.get(i3);
            if (C3(em0Var)) {
                i2++;
            } else if (em0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void V4(View view) {
        z89 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        di9 di9Var = this.y3;
        if (di9Var.w()) {
            di9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.k3.s(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(oic oicVar) {
        gh9 gh9Var;
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.d();
        }
        em0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (indexOf >= 0 && (V2.b instanceof vic)) {
            long a = xf9.a();
            qrc qrcVar = ((vic) V2.b).caption_text;
            if (qrcVar != null && !(qrcVar instanceof fsc)) {
                this.x3.put(Long.valueOf(a), qrcVar);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new akc();
        }
        boolean z = indexOf >= 0 && !V2.k.isEmpty();
        if (indexOf >= 0) {
            oic oicVar2 = V2.b;
            if ((oicVar2 instanceof akc) && V2.g == null && wl9.y(oicVar2).isEmpty()) {
                V2.b = oicVar;
                this.n4 = V2;
                if (q3(oicVar)) {
                    int indexOf2 = arrayList.indexOf(V2) + 1;
                    if (indexOf2 >= arrayList.size() || J3(((em0) arrayList.get(indexOf2)).b)) {
                        em0 em0Var = new em0(new akc(), 0, 0);
                        if (z) {
                            em0Var.k.addAll(V2.k);
                        }
                        arrayList.add(indexOf2, em0Var);
                        V2 = em0Var;
                    } else {
                        V2 = (em0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.h();
                }
                post(new mh9(this, V2, (byte) 12));
            }
        }
        em0 em0Var2 = new em0(oicVar, 0, 0);
        if (z) {
            em0Var2.k.addAll(V2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, em0Var2);
        } else {
            arrayList.add(em0Var2);
        }
        V2 = em0Var2;
        this.n4 = V2;
        if (q3(oicVar)) {
        }
        this.j3.O(false);
        gh9Var = this.U3;
        if (gh9Var != null) {
        }
        post(new mh9(this, V2, (byte) 12));
    }

    public final nl9 W2() {
        View findFocus = findFocus();
        if (findFocus instanceof kg9) {
            return Z2((kg9) findFocus);
        }
        return null;
    }

    public final void W4(em0 em0Var, x17 x17Var, vp6 vp6Var) {
        oj9 oj9Var = (oj9) this.k4.remove(x17Var);
        if (oj9Var != null) {
            oj9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        kj9 kj9Var = (kj9) identityHashMap.remove(x17Var);
        if (kj9Var != null) {
            kj9Var.a();
        }
        x17Var.a = (byte) 1;
        x17Var.f = 0.0f;
        kj9 kj9Var2 = new kj9(this.q3, vp6Var, new bi9(this, x17Var, em0Var));
        identityHashMap.put(x17Var, kj9Var2);
        if (kj9Var2.f || kj9Var2.h || kj9Var2.n) {
            return;
        }
        kj9Var2.f = true;
        int i = vp6Var.F;
        int i2 = vp6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(vp6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        bmf bmfVar = null;
        r8 = null;
        ArrayList arrayList = null;
        bmfVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = vp6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            bmf bmfVar2 = new bmf();
            bmfVar2.a = 0L;
            bmfVar2.d = 0.0f;
            long j = 3000;
            bmfVar2.b = Math.min(3000L, vp6Var.t);
            while (true) {
                long j2 = bmfVar2.b;
                if (j2 <= 0) {
                    bmfVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    bmfVar2.b = j2 << 1;
                }
            }
            bmfVar2.e = j;
            bmfVar2.f = 1;
            bmfVar2.g = 0;
            bmfVar2.o = vp6Var.I;
            bmfVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            bmfVar2.r = j;
            bmfVar2.n = 30;
            bmfVar2.w = j;
            bmfVar2.B = vp6Var.o;
            String str = vp6Var.k;
            if (str != null) {
                bmfVar2.C = str;
                ArrayList arrayList2 = vp6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = vp6Var.q;
                }
                bmfVar2.H = arrayList;
            } else {
                bmfVar2.C = vp6Var.j;
                bmfVar2.H = vp6Var.p;
            }
            bmfVar2.J = true;
            op6 op6Var = vp6Var.A;
            if (op6Var != null) {
                int i5 = op6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * op6Var.e);
                i2 = (int) (i2 * op6Var.f);
            }
            float f = i;
            float f2 = i2;
            float max = Math.max(f / 854.0f, f2 / 854.0f);
            if (max < 1.0f) {
                max = 1.0f;
            }
            int i7 = (int) (f / max);
            int i8 = (int) (f2 / max);
            if (i7 % 16 != 0) {
                i7 = dja.f(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = dja.f(i8, 16.0f, 1) << 4;
            }
            bmfVar2.k = i7;
            bmfVar2.h = i7;
            bmfVar2.l = i8;
            bmfVar2.i = i8;
            bmfVar2.m = -1;
            bmfVar2.u = true;
            bmfVar2.c = 0L;
            bmfVar = bmfVar2;
        }
        kj9Var2.d = bmfVar;
        if (bmfVar == null || !bmfVar.b()) {
            kj9Var2.b();
            return;
        }
        lgc lgcVar = new lgc();
        lgcVar.id = 1;
        String absolutePath = new File(sc4.B(4), "rich_anim_" + yda.p() + ".mp4").getAbsolutePath();
        kj9Var2.e = absolutePath;
        lgcVar.attachPath = absolutePath;
        n57 n57Var = new n57(kj9Var2.a, lgcVar, null, false, false);
        kj9Var2.c = n57Var;
        n57Var.r0 = kj9Var2.d;
        jq7 f3 = jq7.f(kj9Var2.a);
        f3.a(kj9Var2, jq7.c2);
        f3.a(kj9Var2, jq7.d2);
        f3.a(kj9Var2, jq7.e2);
        MediaController.x().e0(kj9Var2.c, false, false, false);
    }

    public final dsb X2(long j) {
        dsb dsbVar;
        ArrayList<dsb> arrayList;
        dsb dsbVar2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.w3.size(); i2++) {
            for (x17 x17Var : W3((em0) this.w3.get(i2))) {
                if (x17Var != null && (dsbVar2 = x17Var.h) != null && dsbVar2.id == j) {
                    return dsbVar2;
                }
            }
        }
        prc prcVar = this.v3;
        if (prcVar != null && (arrayList = prcVar.documents) != null) {
            int size = arrayList.size();
            while (i < size) {
                dsb dsbVar3 = arrayList.get(i);
                i++;
                dsb dsbVar4 = dsbVar3;
                if (dsbVar4 != null && dsbVar4.id == j) {
                    return dsbVar4;
                }
            }
        }
        HashMap hashMap = jj9.a;
        synchronized (jj9.class) {
            dsbVar = j != 0 ? (dsb) jj9.b.get(Long.valueOf(j)) : null;
        }
        return dsbVar;
    }

    public final void X4(em0 em0Var, x17 x17Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        oj9 oj9Var = (oj9) identityHashMap.remove(x17Var);
        if (oj9Var != null) {
            oj9Var.b();
        }
        oj9 oj9Var2 = new oj9(this.q3, str, z, i, i2, i3, new ci9(this, x17Var, em0Var));
        identityHashMap.put(x17Var, oj9Var2);
        oj9Var2.d();
    }

    public final void Y1(em0 em0Var, vp6 vp6Var) {
        ni9 ni9Var;
        if (em0Var == null || !I3(em0Var.b)) {
            return;
        }
        String str = vp6Var.h;
        if (str == null) {
            str = vp6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        x17 Z3 = Z3(vp6Var, str2);
        boolean c = kj9.c(vp6Var);
        oic okcVar = (vp6Var.b || c) ? new okc() : new bkc();
        if (G3(em0Var.b)) {
            l3(em0Var.b).add(okcVar);
            ArrayList arrayList = em0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                em0Var.h = arrayList;
            }
            arrayList.add(Z3);
        } else {
            x17 x17Var = em0Var.g;
            if (x17Var == null || x17Var.a == 0) {
                em0Var.b = okcVar;
                em0Var.g = Z3;
            } else {
                bjc bjcVar = new bjc();
                bjcVar.caption = em0Var.b.caption;
                mi4.y(bjcVar);
                ArrayList<oic> arrayList2 = new ArrayList<>();
                bjcVar.items = arrayList2;
                arrayList2.add(em0Var.b);
                bjcVar.items.add(okcVar);
                ArrayList arrayList3 = new ArrayList();
                em0Var.h = arrayList3;
                arrayList3.add(em0Var.g);
                em0Var.h.add(Z3);
                em0Var.g = null;
                em0Var.b = bjcVar;
            }
        }
        this.j3.O(false);
        x4(em0Var);
        if (c) {
            W4(em0Var, Z3, vp6Var);
            ni9Var = this;
        } else {
            ni9Var = this;
            ni9Var.X4(em0Var, Z3, str2, vp6Var.b, vp6Var.F, vp6Var.G, vp6Var.E);
        }
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        ni9Var.s3.onContentChanged();
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            em0 em0Var = (em0) arrayList.get(i);
            if (!em0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    em0 em0Var2 = (em0) arrayList.get(i5);
                    if (C3(em0Var2)) {
                        i4++;
                        if (i3 == -1 && !((ejc) em0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (em0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    oic oicVar = em0Var.b;
                    if (!J3(oicVar) || q3(oicVar) || (oicVar instanceof kkc)) {
                        return i;
                    }
                } else {
                    continue;
                }
            }
            i += i2;
        }
        return -1;
    }

    public final Editable Y4(em0 em0Var) {
        View L1 = L1(em0Var);
        return L1 instanceof wl9 ? ((wl9) L1).getEditText().getText() : wl9.z(em0Var.b);
    }

    public final void Z1(prc prcVar) {
        ArrayList<oic> arrayList;
        int indexOf;
        if (prcVar == null || (arrayList = prcVar.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        prc prcVar2 = this.v3;
        if (prcVar2 == null) {
            this.v3 = prcVar;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = prcVar.photos;
            if (arrayList2 != null) {
                prcVar2.photos.addAll(arrayList2);
            }
            ArrayList<dsb> arrayList3 = prcVar.documents;
            if (arrayList3 != null) {
                this.v3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        b3(arrayList4, prcVar.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            F4((em0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        em0 V2 = V2();
        if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
            oic oicVar = V2.b;
            if ((oicVar instanceof akc) && wl9.y(oicVar).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        b4();
        C4();
        this.j3.O(false);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        mi9 mi9Var = this.s3;
        if (mi9Var != null) {
            mi9Var.onContentChanged();
        }
    }

    public final kg9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (L4 instanceof nl9) {
            return ((nl9) L4).m(i2);
        }
        return null;
    }

    public final em0 a2(em0 em0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        em0 em0Var2 = (em0) arrayList.get(i2);
        if (em0Var2.t != 0) {
            return em0Var2;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof wl9) {
                wl9 wl9Var = (wl9) childAt;
                wl9Var.f.L();
                wl9Var.h.L();
            } else if (childAt instanceof tf9) {
                ((tf9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof zf9) {
                ((zf9) childAt).getEditText().L();
            }
        }
    }

    public final em0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            em0 em0Var = (em0) arrayList.get(i);
            if (!em0Var.i) {
                if (em0Var.t == 0) {
                    oic oicVar = em0Var.b;
                    if (J3(oicVar) && !q3(oicVar) && !(oicVar instanceof kkc)) {
                    }
                }
                return em0Var;
            }
            i += i2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022a  */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b2(int i, int i2, int i3, int i4, String[] strArr) {
        jgf jgfVar;
        String str;
        nl9 nl9Var;
        lqe model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        gh9 gh9Var;
        int i6 = i2;
        int i7 = i4;
        em0 J4 = J4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        em0 em0Var = (em0) arrayList.get(indexOf);
        em0 em0Var2 = (em0) arrayList.get(indexOf2);
        di9 di9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && C3(em0Var)) {
            View L1 = L1(em0Var);
            if (!(L1 instanceof zf9) || !(em0Var.b instanceof ejc)) {
                return true;
            }
            kg9 editText = ((zf9) L1).getEditText();
            gh9 gh9Var2 = this.U3;
            if (gh9Var2 != null) {
                gh9Var2.d();
            }
            StringBuilder sb = new StringBuilder();
            for (int i9 = 0; i9 < strArr.length; i9++) {
                if (i9 > 0) {
                    sb.append(' ');
                }
                sb.append(strArr[i9]);
            }
            String sb2 = sb.toString();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editText.getText());
            int length4 = spannableStringBuilder.length();
            int x = s98.x(i6, i7, length4, 0);
            spannableStringBuilder.replace(x, s98.v(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((ejc) em0Var.b).title = gqg.f(spannableStringBuilder);
            int length5 = sb2.length() + x;
            di9Var.e(false);
            gh9 gh9Var3 = this.U3;
            if (gh9Var3 != null) {
                gh9Var3.h();
            }
            post(new th9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            jgfVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                gh9 gh9Var4 = this.U3;
                if (gh9Var4 != null) {
                    gh9Var4.d();
                }
                oic oicVar = em0Var.b;
                boolean z2 = oicVar instanceof kkc;
                boolean z3 = em0Var2.b instanceof kkc;
                mi9 mi9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = di9Var.q0;
                        int i13 = di9Var.t0;
                        View L12 = L1(em0Var);
                        if ((L12 instanceof nl9) && (model = (nl9Var = (nl9) L12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                oic oicVar2 = em0Var.b;
                                if (oicVar2 instanceof kkc) {
                                    kkc kkcVar = (kkc) oicVar2;
                                    gh9 gh9Var5 = this.U3;
                                    if (gh9Var5 != null) {
                                        gh9Var5.d();
                                    }
                                    String l = gqg.l(kkcVar.title);
                                    int max2 = Math.max(0, Math.min(Math.min(i6, i7), l.length()));
                                    int max3 = Math.max(0, Math.min(Math.max(i6, i7), l.length()));
                                    StringBuilder sb3 = new StringBuilder();
                                    for (int i14 = 0; i14 < strArr.length; i14++) {
                                        if (i14 > 0) {
                                            sb3.append(' ');
                                        }
                                        sb3.append(strArr[i14]);
                                    }
                                    String sb4 = sb3.toString();
                                    String str2 = l.substring(0, max2) + sb4 + l.substring(max3);
                                    psc pscVar = new psc();
                                    pscVar.text_plain = str2;
                                    kkcVar.title = pscVar;
                                    kg9 titleEditText = nl9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    di9Var.e(false);
                                    gh9 gh9Var6 = this.U3;
                                    if (gh9Var6 != null) {
                                        gh9Var6.h();
                                    }
                                    mi9Var.onContentChanged();
                                    post(new th9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    gh9 gh9Var7 = this.U3;
                                    if (gh9Var7 != null) {
                                        gh9Var7.d();
                                    }
                                    if (i15 > i16 || (i15 == i16 && i6 > i7)) {
                                        i7 = i6;
                                        i6 = i7;
                                        i16 = i15;
                                        i15 = i16;
                                    }
                                    StringBuilder sb5 = new StringBuilder();
                                    for (int i17 = 0; i17 < strArr.length; i17++) {
                                        if (i17 > 0) {
                                            sb5.append('\n');
                                        }
                                        sb5.append(strArr[i17]);
                                    }
                                    String sb6 = sb5.toString();
                                    dlc dlcVar = (dlc) arrayList2.get(i15);
                                    dlc dlcVar2 = (dlc) arrayList2.get(i16);
                                    if (i15 == i16) {
                                        String g = lqe.g(dlcVar);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        lqe.c(dlcVar, str3);
                                        ql9 m = nl9Var.getGrid().m(dlcVar);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = lqe.g(dlcVar);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        lqe.c(dlcVar, concat);
                                        ql9 m2 = nl9Var.getGrid().m(dlcVar);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            dlc dlcVar3 = (dlc) arrayList2.get(i18);
                                            lqe.c(dlcVar3, "");
                                            ql9 m3 = nl9Var.getGrid().m(dlcVar3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = lqe.g(dlcVar2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        lqe.c(dlcVar2, substring);
                                        ql9 m4 = nl9Var.getGrid().m(dlcVar2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    di9Var.e(false);
                                    gh9 gh9Var8 = this.U3;
                                    if (gh9Var8 != null) {
                                        gh9Var8.h();
                                    }
                                    post(new ft8((Object) nl9Var, (Object) dlcVar, i19, (byte) 6));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean q3 = q3(oicVar);
                    boolean q32 = q3(em0Var2.b);
                    if (q3) {
                        if (q32 && indexOf == indexOf2) {
                            View L13 = L1(em0Var);
                            if (L13 instanceof tf9) {
                                tf9 tf9Var = (tf9) L13;
                                kg9 captionEditText = tf9Var.getCaptionEditText();
                                gh9 gh9Var9 = this.U3;
                                if (gh9Var9 != null) {
                                    gh9Var9.d();
                                }
                                StringBuilder sb7 = new StringBuilder();
                                for (int i20 = 0; i20 < strArr.length; i20++) {
                                    if (i20 > 0) {
                                        sb7.append(' ');
                                    }
                                    sb7.append(strArr[i20]);
                                }
                                String sb8 = sb7.toString();
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(captionEditText.getText());
                                int length7 = spannableStringBuilder2.length();
                                int x2 = s98.x(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(x2, s98.v(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                tf9Var.b();
                                int length8 = sb8.length() + x2;
                                di9Var.e(false);
                                gh9 gh9Var10 = this.U3;
                                if (gh9Var10 != null) {
                                    gh9Var10.h();
                                }
                                post(new th9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!q32) {
                        if (indexOf == indexOf2 && wl9.n(em0Var.b) && di9Var.q0 == i11 && di9Var.t0 == i11) {
                            View L14 = L1(em0Var);
                            if (L14 instanceof wl9) {
                                wl9 wl9Var = (wl9) L14;
                                kg9 authorEditText = wl9Var.getAuthorEditText();
                                gh9 gh9Var11 = this.U3;
                                if (gh9Var11 != null) {
                                    gh9Var11.d();
                                }
                                StringBuilder sb9 = new StringBuilder();
                                for (int i21 = 0; i21 < strArr.length; i21++) {
                                    if (i21 > 0) {
                                        sb9.append(' ');
                                    }
                                    sb9.append(strArr[i21]);
                                }
                                String sb10 = sb9.toString();
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(authorEditText.getText());
                                int length9 = spannableStringBuilder3.length();
                                int x3 = s98.x(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(x3, s98.v(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                wl9Var.v();
                                int length10 = sb10.length() + x3;
                                di9Var.e(false);
                                gh9 gh9Var12 = this.U3;
                                if (gh9Var12 != null) {
                                    gh9Var12.h();
                                }
                                mi9Var.onContentChanged();
                                post(new th9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = wl9.z(em0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : wl9.z(em0Var2.b);
                        if (z4 == null) {
                            z4 = "";
                        }
                        if (z5 == null) {
                            z5 = "";
                        }
                        int max4 = Math.max(0, Math.min(i6, z4.length()));
                        int max5 = Math.max(0, Math.min(i7, z5.length()));
                        CharSequence subSequence = z4.subSequence(0, max4);
                        CharSequence subSequence2 = z5.subSequence(max5, z5.length());
                        if (strArr.length <= 1) {
                            str = strArr.length != 0 ? strArr[0] : "";
                            wl9.b(em0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            wl9.b(em0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            for (int i22 = 1; i22 < strArr.length - 1; i22++) {
                                akc akcVar = new akc();
                                String str4 = strArr[i22];
                                psc pscVar2 = new psc();
                                pscVar2.text_plain = str4;
                                akcVar.text = pscVar2;
                                int i23 = indexOf + i22;
                                int i24 = em0Var.c;
                                int i25 = em0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new em0(akcVar, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            akc akcVar2 = new akc();
                            wl9.b(akcVar2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = em0Var.c;
                            int i27 = em0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new em0(akcVar2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        C4();
                        em0 em0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (em0) arrayList.get(indexOf);
                        byte b2 = 0;
                        di9Var.e(false);
                        jgfVar.O(false);
                        gh9 gh9Var13 = this.U3;
                        if (gh9Var13 != null) {
                            gh9Var13.h();
                        }
                        post(new oh9(this, em0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((em0) arrayList.get(i10)).i || C3((em0) arrayList.get(i10))) {
                break;
            }
            i10++;
            i8 = z ? 1 : 0;
        }
        int i28 = indexOf;
        while (i28 > 0 && M2(i28) > 0) {
            i28--;
        }
        int i29 = indexOf2;
        while (true) {
            i5 = i29 + 1;
            if (i5 >= arrayList.size() || M2(i5) <= 0) {
                break;
            }
            i29 = i5;
        }
        em0 em0Var4 = (em0) arrayList.get(indexOf);
        em0 em0Var5 = (em0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || C3(em0Var4) || em0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || C3(em0Var5) || em0Var5.i) ? z ? 1 : 0 : false;
        StringBuilder sb11 = new StringBuilder();
        boolean z8 = z6;
        boolean z9 = z7;
        for (int i30 = 0; i30 < strArr.length; i30++) {
            if (i30 > 0) {
                sb11.append(' ');
            }
            sb11.append(strArr[i30]);
        }
        String sb12 = sb11.toString();
        gh9 gh9Var14 = this.U3;
        if (gh9Var14 != null) {
            gh9Var14.d();
        }
        if (!z8) {
            String y = wl9.y(em0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = wl9.y(em0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            wl9.c(em0Var4.b, substring2 + sb12 + str);
            arrayList.subList(i28 + 1, i5).clear();
            length3 = sb12.length() + substring2.length();
        } else {
            if (z9) {
                arrayList.subList(i28, i5).clear();
                akc akcVar3 = new akc();
                psc pscVar3 = new psc();
                pscVar3.text_plain = sb12;
                akcVar3.text = pscVar3;
                r6 = 0;
                em0Var4 = new em0(akcVar3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), em0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    em0Var4 = new em0(new akc(), r6, r6);
                    arrayList.add(em0Var4);
                    length3 = r6;
                }
                C4();
                di9Var.e(r6);
                jgfVar.O(r6);
                gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.h();
                }
                post(new oh9(this, em0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = wl9.y(em0Var5.b);
            wl9.c(em0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            em0Var4 = em0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        C4();
        di9Var.e(r6);
        jgfVar.O(r6);
        gh9Var = this.U3;
        if (gh9Var != null) {
        }
        post(new oh9(this, em0Var4, length3, (byte) 3));
        return z;
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            em0 em0Var = (em0) arrayList.get(i);
            if (!em0Var.k.isEmpty() && wl9.n(em0Var.b)) {
                long a = xf9.a();
                qrc h = wl9.h(em0Var.b);
                if (h != null && !(h instanceof fsc)) {
                    this.x3.put(Long.valueOf(a), h);
                }
                em0Var.k.add(Long.valueOf(a));
                akc akcVar = new akc();
                akcVar.text = em0Var.b.text;
                em0Var.b = akcVar;
            }
            i++;
        }
    }

    public final void c2() {
        wl9 wl9Var;
        em0 em0Var;
        ai9 ai9Var;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof wl9) && (em0Var = (wl9Var = (wl9) childAt).y) != null && (ai9Var = wl9Var.H) != null) {
                wl9Var.d(em0Var, ai9Var, wl9Var.I);
            }
        }
    }

    public final void c4(em0 em0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf < 0) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        em0 em0Var2 = new em0(new akc(), 0, 0);
        em0Var2.k.addAll(em0Var.k);
        arrayList.add(indexOf + 1, em0Var2);
        C4();
        this.j3.O(false);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        post(new mh9(this, em0Var2, (byte) 24));
    }

    public final void c5() {
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i >= 0) {
                ArrayList arrayList = this.w3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                gh9 gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.d();
                }
                if (M3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        em0 em0Var = (em0) arrayList.get(i3);
                        boolean z = em0Var.i;
                        ArrayList arrayList2 = em0Var.k;
                        if (!z && !C3(em0Var)) {
                            if (wl9.n(em0Var.b)) {
                                akc akcVar = new akc();
                                akcVar.text = em0Var.b.text;
                                em0Var.b = akcVar;
                            } else if (!arrayList2.isEmpty()) {
                                vd4.w(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = xf9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        em0 em0Var2 = (em0) arrayList.get(i4);
                        boolean z2 = em0Var2.i;
                        ArrayList arrayList3 = em0Var2.k;
                        if (!z2 && !C3(em0Var2)) {
                            if (wl9.n(em0Var2.b)) {
                                long a2 = xf9.a();
                                qrc h = wl9.h(em0Var2.b);
                                if (h != null && !(h instanceof fsc)) {
                                    this.x3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                akc akcVar2 = new akc();
                                akcVar2.text = em0Var2.b.text;
                                em0Var2.b = akcVar2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                C2();
                b4();
                C4();
                di9 di9Var = this.y3;
                boolean z3 = di9Var != null && di9Var.w();
                em0 em0Var3 = (em0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                em0 em0Var4 = (em0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                gh9 gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                if (z3) {
                    post(new qv8(this, em0Var3, em0Var4, (byte) 10));
                } else {
                    post(new mh9(this, em0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        di9 di9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            em0 em0Var = (em0) this.Y3.get(U3[0]);
            if (U3[0] == U32[0] || max == max2) {
                View L1 = L1(em0Var);
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    wl9Var.A();
                    kg9 editText = wl9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(U3[1], length), Math.min(U32[1], length));
                }
            } else {
                View L12 = L1(em0Var);
                View L13 = L1(this.Y3.get(U32[0]));
                if ((L12 instanceof wl9) && (L13 instanceof wl9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        di9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        di9Var.W(i3, wl9.y(((em0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    wl9 wl9Var2 = (wl9) L12;
                    int length2 = wl9Var2.getEditText().length();
                    if (U3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!di9Var.i0(wl9Var2, 0, U3[1], length2)) {
                        wl9Var2.A();
                        return true;
                    }
                    di9Var.a0(0, U32[1], (wl9) L13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList d3(int i, int i2, int i3, boolean z) {
        wic wicVar;
        boolean z2;
        ni9 ni9Var;
        int i4;
        int i5;
        ni9 ni9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            em0 em0Var = (em0) arrayList2.get(i6);
            boolean z3 = em0Var.i;
            ArrayList arrayList3 = em0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    em0 em0Var2 = (em0) arrayList2.get(i7);
                    if (em0Var2.k.size() <= i3 || ((Long) em0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<oic> d3 = this.d3(i6, i7, i3 + 1, true);
                if (d3.isEmpty()) {
                    wicVar = null;
                } else {
                    qrc qrcVar = (qrc) this.x3.get(l);
                    if (qrcVar == null) {
                        qrcVar = new fsc();
                    }
                    if (d3.size() == 1 && (d3.get(0) instanceof akc)) {
                        vic vicVar = new vic();
                        vicVar.text = d3.get(0).text != null ? d3.get(0).text : new fsc();
                        vicVar.caption_text = qrcVar;
                        wicVar = vicVar;
                    } else {
                        wicVar = new wic();
                        wicVar.blocks = d3;
                        wicVar.caption_text = qrcVar;
                    }
                }
                if (wicVar != null) {
                    arrayList.add(wicVar);
                }
                i6 = i7;
            } else if (C3(em0Var)) {
                ejc ejcVar = (ejc) em0Var.b;
                if (ejcVar.title == null) {
                    ejcVar.title = new fsc();
                }
                int V3 = this.V3(i6);
                ejcVar.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(ejcVar);
                i6 = V3 + 1;
            } else {
                int i8 = em0Var.c;
                if (i8 <= 0) {
                    O2(em0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    ni9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (em0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        ni9Var = this;
                    } else {
                        z2 = false;
                        ni9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    oic o2 = ni9Var.o2(i6, i8, i4, i5, z2, iArr);
                    ni9Var2 = ni9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = ni9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((oic) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((oic) b50.g(1, arrayList))) {
                vd4.w(1, arrayList);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (((java.lang.Long) r5.k.get(r11)).longValue() == r12) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0109, code lost:
    
        if (((java.lang.Long) r5.k.get(r11)).longValue() == r12) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d4(em0 em0Var, boolean z) {
        int i;
        boolean z2;
        kg9 editText;
        Editable text;
        int i2;
        gh9 gh9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf >= 0) {
            oic oicVar = em0Var.b;
            ArrayList arrayList2 = em0Var.k;
            byte b = 1;
            if (H3(oicVar) || (oicVar instanceof dkc) || (oicVar instanceof vic)) {
                g5(em0Var, new akc(), 0, 0, false, false);
                return true;
            }
            int i3 = em0Var.c;
            byte b2 = 2;
            int i4 = -1;
            jgf jgfVar = this.j3;
            if (i3 > 0) {
                gh9 gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                    gh9Var2.d();
                }
                View L1 = L1(em0Var);
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    if (wl9Var.getEditText().isFocused()) {
                        i4 = wl9Var.getEditText().getSelectionEnd();
                    }
                }
                y2(indexOf);
                C4();
                if (!(findFocus() instanceof kg9)) {
                    jgfVar.O(false);
                    gh9 gh9Var3 = this.U3;
                    if (gh9Var3 != null) {
                        gh9Var3.h();
                    }
                    post(new vh9(this, em0Var, b));
                    return true;
                }
                c2();
                gh9 gh9Var4 = this.U3;
                if (gh9Var4 != null) {
                    gh9Var4.h();
                }
                if (i4 >= 0) {
                    post(new oh9(this, em0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((em0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            em0 em0Var2 = (em0) arrayList.get(indexOf - 1);
                            if (em0Var2.k.size() > size) {
                            }
                        }
                        gh9Var = this.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        C2();
                        C4();
                        if (findFocus() instanceof kg9) {
                            jgfVar.O(false);
                            gh9 gh9Var5 = this.U3;
                            if (gh9Var5 != null) {
                                gh9Var5.h();
                            }
                            post(new vh9(this, em0Var, b2));
                            return true;
                        }
                        l5();
                        gh9 gh9Var6 = this.U3;
                        if (gh9Var6 != null) {
                            gh9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((em0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            em0 em0Var3 = (em0) arrayList.get(i5);
                            if (em0Var3.k.size() > size2) {
                            }
                        }
                    }
                    gh9Var = this.U3;
                    if (gh9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    C2();
                    C4();
                    if (findFocus() instanceof kg9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    em0 em0Var4 = (em0) arrayList.get(i6);
                    if (em0Var4.i && F3(em0Var.b)) {
                        View L12 = L1(em0Var);
                        if ((L12 instanceof wl9) && ((wl9) L12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                em0 em0Var5 = (em0) arrayList.get(i8);
                                if (!em0Var5.i) {
                                    if (C3(em0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                gh9 gh9Var7 = this.U3;
                                if (gh9Var7 != null) {
                                    gh9Var7.d();
                                }
                                ((ejc) ((em0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, em0Var);
                                em0 em0Var6 = (em0) arrayList.get(indexOf - 2);
                                if (C3(em0Var6) || em0Var6.i || !V1(em0Var6, em0Var, i6)) {
                                    C4();
                                    l5();
                                }
                                gh9 gh9Var8 = this.U3;
                                if (gh9Var8 != null) {
                                    gh9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (C3(em0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((em0) arrayList.get(i2)).i && F3(em0Var.b)) {
                        View L13 = L1(em0Var);
                        if ((L13 instanceof wl9) && ((wl9) L13).getEditText().isFocused()) {
                            gh9 gh9Var9 = this.U3;
                            if (gh9Var9 != null) {
                                gh9Var9.d();
                            }
                            kg9 editText2 = ((wl9) L1(em0Var)).getEditText();
                            CharSequence m = lw3.m(gqg.r(((ejc) em0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            wl9.b(em0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            C4();
                            l5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            gh9 gh9Var10 = this.U3;
                            if (gh9Var10 != null) {
                                gh9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (C3(em0Var4) || em0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (C3(em0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((em0) arrayList.get(i)).i)) {
                            return true;
                        }
                        gh9 gh9Var11 = this.U3;
                        if (gh9Var11 != null) {
                            gh9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        C4();
                        jgfVar.O(false);
                        gh9 gh9Var12 = this.U3;
                        if (gh9Var12 != null) {
                            gh9Var12.h();
                        }
                        post(new vh9(this, em0Var4, (byte) 3));
                        return true;
                    }
                    boolean J3 = J3(em0Var4.b);
                    gh9 gh9Var13 = this.U3;
                    byte b3 = 4;
                    if (J3) {
                        if (gh9Var13 != null) {
                            gh9Var13.d();
                        }
                        arrayList.remove(i6);
                        C4();
                        if (!(findFocus() instanceof kg9)) {
                            jgfVar.O(false);
                            gh9 gh9Var14 = this.U3;
                            if (gh9Var14 != null) {
                                gh9Var14.h();
                            }
                            post(new vh9(this, em0Var, b3));
                            return true;
                        }
                        l5();
                        gh9 gh9Var15 = this.U3;
                        if (gh9Var15 != null) {
                            gh9Var15.h();
                            return true;
                        }
                    } else {
                        if (gh9Var13 != null) {
                            gh9Var13.d();
                        }
                        if (!V1(em0Var4, em0Var, indexOf)) {
                            View L14 = L1(em0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(em0Var);
                            if (!(L14 instanceof wl9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = wl9.z(em0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) wl9.z(em0Var.b));
                                wl9.b(em0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                C2();
                                C4();
                                jgfVar.O(false);
                                gh9 gh9Var16 = this.U3;
                                if (gh9Var16 != null) {
                                    gh9Var16.h();
                                }
                                post(new oh9(this, em0Var4, length2, (byte) 5));
                                return true;
                            }
                            wl9 wl9Var2 = (wl9) L14;
                            kg9 editText3 = wl9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = wl9.z(em0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            wl9.b(em0Var4.b, editText3.getText());
                            View L15 = L1(em0Var);
                            if (!(L15 instanceof wl9) || (text = (editText = ((wl9) L15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            wl9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean C2 = C2();
                            C4();
                            if (C2) {
                                jgfVar.O(false);
                                gh9 gh9Var17 = this.U3;
                                if (gh9Var17 != null) {
                                    gh9Var17.h();
                                }
                                post(new oh9(this, em0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            jgfVar.T();
                            z4(indexOf);
                            i89 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            jgfVar.s(indexOf2);
                            if ((em0Var4.d > 0 || em0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                jgfVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new nh9(this, itemAnimator, (byte) 2));
                            gh9 gh9Var18 = this.U3;
                            if (gh9Var18 == null) {
                                return z2;
                            }
                            gh9Var18.h();
                            return z2;
                        }
                        gh9 gh9Var19 = this.U3;
                        if (gh9Var19 != null) {
                            gh9Var19.h();
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d5(em0 em0Var, oic oicVar, int i, int i2, boolean z, boolean z2) {
        em0 em0Var2;
        gh9 gh9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf >= 0) {
            gh9 gh9Var2 = this.U3;
            if (gh9Var2 != null) {
                gh9Var2.d();
            }
            em0Var.b = oicVar;
            em0Var.c = i;
            em0Var.d = i2;
            em0Var.e = z;
            em0Var.f = z2;
            C4();
            boolean z3 = oicVar instanceof kkc;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || J3(((em0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new em0(new akc(), 0, 0));
                }
            } else if (J3(oicVar)) {
                if (I3(oicVar) && em0Var.g == null) {
                    em0Var.g = new x17();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || J3(((em0) arrayList.get(i4)).b)) {
                    em0Var2 = new em0(new akc(), 0, 0);
                    arrayList.add(i4, em0Var2);
                } else {
                    em0Var2 = (em0) arrayList.get(i4);
                }
                if (em0Var2 == em0Var || z3 || J3(oicVar) || !(findFocus() instanceof kg9)) {
                    this.j3.O(false);
                    gh9Var = this.U3;
                    if (gh9Var != null) {
                        gh9Var.h();
                    }
                    post(new mh9(this, em0Var2, (byte) 20));
                }
                c2();
                gh9 gh9Var3 = this.U3;
                if (gh9Var3 != null) {
                    gh9Var3.h();
                }
                View L1 = L1(em0Var);
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    wl9Var.A();
                    wl9Var.getEditText().setSelection(wl9Var.getEditText().length());
                    return;
                }
                return;
            }
            em0Var2 = em0Var;
            if (em0Var2 == em0Var) {
            }
            this.j3.O(false);
            gh9Var = this.U3;
            if (gh9Var != null) {
            }
            post(new mh9(this, em0Var2, (byte) 20));
        }
    }

    @Override // ogf, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        em0 em0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        em0 em0Var2;
        em0 em0Var3;
        float f;
        em0 em0Var4;
        boolean z;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.A4;
                if (i4 >= childCount) {
                    break;
                }
                int U = RecyclerView.U(getChildAt(i4));
                em0 em0Var5 = (U < 0 || U >= arrayList.size()) ? null : (em0) arrayList.get(U);
                if (em0Var5 != null) {
                    ArrayList arrayList3 = em0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    wb9 wb9Var = new wb9(this);
                    this.B4 = wb9Var;
                    wb9Var.a(null, null, null, this.r3, 1);
                    e8i.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    em0 em0Var6 = null;
                    em0 em0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            em0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (em0) arrayList.get(U2);
                            if (em0Var != null) {
                                ArrayList arrayList4 = em0Var.k;
                                if (i6 < arrayList4.size()) {
                                    l = (Long) arrayList4.get(i6);
                                    i = childCount;
                                    view = childAt;
                                }
                            }
                            i = childCount;
                            view = childAt;
                            l = null;
                        } else {
                            i = childCount;
                            l = null;
                            em0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            em0Var2 = em0Var6;
                            em0Var3 = em0Var7;
                            f = f3;
                        } else {
                            int u4 = u4(i6, em0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, em0Var7, false);
                            if (f4 - f2 <= pm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = pm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = pm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int B = tm6.B(16.0f, getWidth(), M);
                                if (B - M2 > pm.M(8.0f)) {
                                    float floor = (float) Math.floor(yda.U0 / 3.0f);
                                    RectF rectF = pm.P;
                                    rectF.set(M2, u4 + f2, B, f4 - u42);
                                    em0Var2 = em0Var6;
                                    em0Var3 = em0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            em0Var2 = em0Var6;
                            em0Var3 = em0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            em0Var7 = em0Var3;
                            f3 = f;
                            em0Var4 = em0Var2;
                        } else {
                            if (z2) {
                                em0Var4 = em0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                em0Var4 = em0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (em0Var == null || em0Var != this.d4) {
                                float y = view.getY();
                                float height = view.getHeight() + y;
                                if (y < f2) {
                                    f2 = y;
                                }
                                if (height > f4) {
                                    f4 = height;
                                }
                                f3 = Math.min(f, view.getAlpha());
                                z2 = z;
                            } else {
                                z2 = z;
                                f3 = f;
                            }
                            em0Var7 = em0Var;
                        }
                        i7++;
                        em0Var6 = em0Var4;
                        childCount = i;
                        i6 = i2;
                        i5 = i3;
                        arrayList = arrayList2;
                    }
                    i6++;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e2() {
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList6 = this.w3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            em0 em0Var = (em0) arrayList6.get(i6);
            ArrayList arrayList7 = em0Var.j;
            ArrayList arrayList8 = em0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (em0Var.i) {
                if (!arrayList.isEmpty()) {
                    vd4.w(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new xf9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((xf9) arrayList.get(i9));
                }
                int max = Math.max(i5, em0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = em0Var.d > 0 ? 1 : i5;
                    while (arrayList2.size() > max) {
                        arrayList2.remove(arrayList2.size() - 1);
                        arrayList3.remove(arrayList3.size() - 1);
                        arrayList4.remove(arrayList4.size() - 1);
                        arrayList5.remove(arrayList5.size() - 1);
                    }
                    int i11 = 1;
                    while (i11 <= max) {
                        int i12 = i11 - 1;
                        if (i11 == max) {
                            i2 = i5;
                            i = i7;
                        } else {
                            i = i5;
                            i2 = i;
                        }
                        int i13 = i12 < arrayList2.size() ? i7 : i2;
                        if (i13 == 0 || i == 0) {
                            i3 = i7;
                        } else {
                            i3 = i7;
                            if (((Boolean) arrayList3.get(i12)).booleanValue() != i10) {
                                i13 = i2;
                            }
                        }
                        if (i13 == 0) {
                            while (arrayList2.size() > i12) {
                                arrayList2.remove(arrayList2.size() - 1);
                                arrayList3.remove(arrayList3.size() - 1);
                                arrayList4.remove(arrayList4.size() - 1);
                                arrayList5.remove(arrayList5.size() - 1);
                            }
                            arrayList2.add(Long.valueOf(xf9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !J3(em0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(em0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new xf9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new xf9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (C3(em0Var)) {
                    boolean z = ((ejc) em0Var.b).open;
                    xf9.a();
                    arrayList.add(new xf9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (wl9.n(em0Var.b)) {
                    xf9.a();
                    arrayList7.add(new xf9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList e3() {
        return d3(0, this.w3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e4(em0 em0Var, boolean z) {
        int i;
        gh9 gh9Var;
        int indexOf = this.w3.indexOf(em0Var);
        if (indexOf >= 0) {
            View L1 = L1(em0Var);
            if (L1 instanceof wl9) {
                wl9 wl9Var = (wl9) L1;
                if (wl9Var.getEditText().isFocused()) {
                    i = wl9Var.getEditText().getSelectionEnd();
                    gh9Var = this.U3;
                    if (gh9Var != null) {
                        gh9Var.d();
                    }
                    if (v3(indexOf, z, false)) {
                        C4();
                        if (findFocus() instanceof kg9) {
                            c2();
                        } else {
                            this.j3.O(false);
                        }
                        gh9 gh9Var2 = this.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new oh9(this, em0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            gh9Var = this.U3;
            if (gh9Var != null) {
            }
            if (v3(indexOf, z, false)) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
    
        if (r2 != false) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e5() {
        nl9 nl9Var;
        int[] n5;
        int[] n52;
        ArrayList arrayList;
        boolean z;
        int length;
        tf9 tf9Var;
        wl9 wl9Var;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        di9 di9Var = this.y3;
        boolean w = di9Var.w();
        SparseIntArray sparseIntArray = di9Var.y0;
        x7b x7bVar = di9Var.m0;
        ete eteVar = null;
        if (w) {
            int i = di9Var.p0;
            if (i == di9Var.s0) {
                View L4 = L4(i);
                if ((L4 instanceof nl9) && (((n5 = n5((nl9Var = (nl9) L4))) == null || di9Var.q0 != 0 || di9Var.r0 != 0 || di9Var.t0 != n5[0] || di9Var.u0 != n5[1]) && (n52 = n5(nl9Var)) != null)) {
                    int i2 = n52[0];
                    int i3 = n52[1];
                    ArrayList arrayList2 = di9Var.A0;
                    int c0 = di9Var.c0(nl9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        di9Var.W = nl9Var;
                        di9Var.s0 = c0;
                        di9Var.p0 = c0;
                        di9Var.q0 = 0;
                        di9Var.t0 = i2;
                        di9Var.r0 = 0;
                        di9Var.u0 = i3;
                        di9Var.u = 0;
                        di9Var.v = i3;
                        di9Var.B0 = c0;
                        di9Var.D0 = 0;
                        di9Var.C0 = 0;
                        di9Var.g0(nl9Var, c0);
                        arrayList2.clear();
                        nl9Var.i(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            di9Var.a = ((ote) arrayList2.get(0)).getX();
                            di9Var.b = ((ote) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            di9Var.a = ((ote) arrayList2.get(0)).getX();
                            di9Var.b = ((ote) arrayList2.get(0)).getY();
                        }
                        pte pteVar = di9Var.C;
                        if (pteVar != null) {
                            pteVar.setVisibility(0);
                        }
                        di9Var.S();
                        di9Var.v();
                        di9Var.t();
                        pm.r(x7bVar);
                        pm.h3(x7bVar);
                        xdi xdiVar = di9Var.D;
                        if (xdiVar != null) {
                            xdiVar.a(true);
                        }
                        nl9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            kg9 U2 = U2();
            if (U2 != 0 && U2.getText() != null && (length = U2.getText().length()) > 0) {
                nl9 Z2 = Z2(U2);
                if (Z2 != null) {
                    if (U2 == Z2.getTitleEditText()) {
                        l = 0;
                    } else {
                        ql9 q = Z2.q(U2);
                        l = q != null ? Z2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = di9Var.i0(Z2, l, 0, length);
                    }
                } else {
                    if (!(U2 instanceof tf9)) {
                        ViewParent parent = U2.getParent();
                        while (true) {
                            if (parent == null) {
                                tf9Var = null;
                                break;
                            }
                            if (parent instanceof tf9) {
                                tf9Var = (tf9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        tf9Var = (tf9) U2;
                    }
                    if (tf9Var instanceof ete) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = di9Var.i0((ete) tf9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = U2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                wl9Var = null;
                                break;
                            }
                            if (parent2 instanceof wl9) {
                                wl9Var = (wl9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (wl9Var != null) {
                            int i4 = U2 == wl9Var.getAuthorEditText() ? 1 : 0;
                            U2.setSelection(U2.getSelectionEnd());
                            z = di9Var.i0(wl9Var, i4, 0, length);
                        }
                    }
                }
            }
            z = false;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.A4;
            if (i5 >= arrayList.size()) {
                break;
            }
            em0 em0Var = (em0) arrayList.get(i5);
            long j = em0Var.t;
            if (j != 0) {
                di9Var.W(i5, gqg.l((qrc) this.x3.get(Long.valueOf(j))));
            } else {
                di9Var.W(i5, wl9.y(em0Var.b));
                if (wl9.n(em0Var.b)) {
                    String l2 = gqg.l(wl9.h(em0Var.b));
                    if (!l2.isEmpty()) {
                        di9Var.w0.put(65536 + i5, fte.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        em0 em0Var2 = (em0) arrayList.get(size);
        String l3 = (em0Var2.t == 0 && wl9.n(em0Var2.b)) ? gqg.l(wl9.h(em0Var2.b)) : "";
        if (l3.isEmpty()) {
            di9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (di9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= di9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = di9Var.F.getChildAt(i6);
                    if (childAt instanceof ete) {
                        ete eteVar2 = (ete) childAt;
                        if (di9Var.c0(eteVar2) == size) {
                            eteVar = eteVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            di9Var.W = eteVar;
            di9Var.u = 0;
            di9Var.v = length2;
            di9Var.p0 = 0;
            di9Var.s0 = size;
            di9Var.q0 = 0;
            di9Var.t0 = 1;
            di9Var.r0 = 0;
            di9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            di9Var.B0 = 0;
            di9Var.D0 = 0;
            di9Var.C0 = 0;
            pte pteVar2 = di9Var.C;
            if (pteVar2 != null) {
                pteVar2.setVisibility(0);
            }
            di9Var.S();
            di9Var.v();
            di9Var.t();
            pm.r(x7bVar);
            pm.h3(x7bVar);
            xdi xdiVar2 = di9Var.D;
            if (xdiVar2 != null) {
                xdiVar2.a(true);
            }
        }
        return true;
    }

    public final void f2(n57 n57Var) {
        dsb I0;
        if (n57Var == null || (I0 = n57Var.I0()) == null) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        ric ricVar = new ric();
        em0 em0Var = new em0(ricVar, 0, 0);
        x17 x17Var = new x17();
        em0Var.g = x17Var;
        x17Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            a9c a9cVar = n57Var.k;
            String str = a9cVar != null ? a9cVar.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            x17 x17Var2 = em0Var.g;
            x17Var2.i = I0;
            x17Var2.e = str;
            x17Var2.a = (byte) 1;
            x17Var2.f = 0.0f;
        } else {
            x17Var.h = I0;
            x17Var.i = I0;
            x17Var.a = (byte) 2;
            ricVar.audio_id = j;
        }
        z3(em0Var);
        if (z) {
            x17 x17Var3 = em0Var.g;
            String str2 = x17Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            oj9 oj9Var = (oj9) identityHashMap.remove(x17Var3);
            if (oj9Var != null) {
                oj9Var.b();
            }
            oj9 oj9Var2 = new oj9(this.q3, str2, I0, new bi9(this, x17Var3, em0Var));
            identityHashMap.put(x17Var3, oj9Var2);
            oj9Var2.d();
        }
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean f3() {
        ArrayList arrayList = this.w3;
        em0 em0Var = arrayList.isEmpty() ? null : (em0) b50.g(1, arrayList);
        if (em0Var != null && !J3(em0Var.b) && !em0Var.i && !C3(em0Var) && !P2(em0Var.b)) {
            if (!(L1(em0Var) instanceof wl9)) {
                return false;
            }
            j3(em0Var);
            return true;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        em0 em0Var2 = new em0(new akc(), 0, 0);
        arrayList.add(em0Var2);
        this.j3.O(false);
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        post(new mh9(this, em0Var2, (byte) 19));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.h();
        }
        this.s3.l();
        y4();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00eb, code lost:
    
        if (r3 <= r12) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0130, code lost:
    
        r1.j0(r10, r11, r9);
        r1.k0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0136, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r4 <= r3.getLineRight(r12)) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f5(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        ql9 m;
        int lineForVertical3;
        if (view != 0) {
            di9 di9Var = this.y3;
            if (!di9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof wl9) {
                    wl9 wl9Var = (wl9) view;
                    kg9 kg9Var = wl9Var.h;
                    kg9 kg9Var2 = wl9Var.f;
                    LinearLayout linearLayout = wl9Var.b;
                    if (wl9.x(kg9Var2, kg9Var2.getLeft() + linearLayout.getLeft(), kg9Var2.getTop() + linearLayout.getTop(), left, top) || (kg9Var.getVisibility() == 0 && wl9.x(kg9Var, kg9Var.getLeft(), kg9Var.getTop(), left, top))) {
                        di9Var.j0(wl9Var, left, top);
                        di9Var.k0();
                        return true;
                    }
                } else if (view instanceof nl9) {
                    nl9 nl9Var = (nl9) view;
                    ml9 ml9Var = nl9Var.x;
                    ri9 ri9Var = nl9Var.s;
                    pl9 pl9Var = nl9Var.w;
                    dlc n = nl9Var.n(left, top);
                    if (n != null && (m = pl9Var.m(n)) != null) {
                        kg9 kg9Var3 = m.a;
                        int scrollX = ri9Var.getScrollX() + (((left - ri9Var.getLeft()) - ml9Var.getLeft()) - pl9Var.getLeft());
                        int top2 = ((top - ri9Var.getTop()) - ml9Var.getTop()) - pl9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - kg9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - kg9Var3.getTop();
                        Layout layout = kg9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - kg9Var3.getPaddingTop();
                            int paddingLeft = left2 - kg9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    kg9 kg9Var4 = nl9Var.r;
                    Layout layout2 = kg9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (kg9Var4.getPaddingLeft() + kg9Var4.getLeft());
                        int paddingTop2 = top - (kg9Var4.getPaddingTop() + kg9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof tf9) {
                    if (((tf9) view).a(left, top)) {
                        di9Var.j0(view, left, top);
                        di9Var.k0();
                        return true;
                    }
                } else if (view instanceof zf9) {
                    zf9 zf9Var = (zf9) view;
                    kg9 kg9Var5 = zf9Var.d;
                    Layout layout3 = kg9Var5.getLayout();
                    if (layout3 != null && kg9Var5.length() != 0) {
                        int paddingLeft3 = left - (kg9Var5.getPaddingLeft() + kg9Var5.getLeft());
                        int paddingTop3 = top - (kg9Var5.getPaddingTop() + kg9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = pm.M(24.0f);
                            int max = Math.max(0, (kg9Var5.getWidth() - kg9Var5.getPaddingLeft()) - kg9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                di9Var.j0(zf9Var, left, top);
                                di9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof ej9) {
                    ej9 ej9Var = (ej9) view;
                    if (ej9Var.x != null) {
                        int[] iArr = new int[4];
                        ej9Var.j(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            di9Var.j0(view, left, top);
                            di9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void g2(dsb dsbVar, String str) {
        ni9 ni9Var;
        if (dsbVar != null) {
            gh9 gh9Var = this.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            gjc gjcVar = new gjc();
            em0 em0Var = new em0(gjcVar, 0, 0);
            x17 x17Var = new x17();
            em0Var.g = x17Var;
            x17Var.d = true;
            long j = dsbVar.id;
            boolean z = j == 0 || dsbVar.dc_id == 0 || dsbVar.access_hash == 0;
            if (!z) {
                x17Var.h = dsbVar;
                x17Var.a = (byte) 2;
                gjcVar.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !op1.u(str)) {
                    return;
                }
                x17 x17Var2 = em0Var.g;
                x17Var2.h = dsbVar;
                x17Var2.e = str;
                x17Var2.a = (byte) 1;
                x17Var2.f = 0.0f;
            }
            z3(em0Var);
            if (z) {
                x17 x17Var3 = em0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                oj9 oj9Var = (oj9) identityHashMap.remove(x17Var3);
                if (oj9Var != null) {
                    oj9Var.b();
                }
                ni9Var = this;
                oj9 oj9Var2 = new oj9(ni9Var.q3, str, dsbVar, new m7g(ni9Var, x17Var3, em0Var, str, false, (byte) 17));
                identityHashMap.put(x17Var3, oj9Var2);
                oj9Var2.d();
            } else {
                ni9Var = this;
            }
            gh9 gh9Var2 = ni9Var.U3;
            if (gh9Var2 != null) {
                gh9Var2.h();
            }
            ni9Var.s3.onContentChanged();
        }
    }

    public final void g3(em0 em0Var, boolean z) {
        View L1 = L1(em0Var);
        if (!(L1 instanceof hl9)) {
            h3(em0Var, z);
            return;
        }
        kg9 kg9Var = ((hl9) L1).r;
        kg9Var.P();
        kg9Var.setSelection(z ? kg9Var.length() : 0);
    }

    public final void g4() {
        int length;
        int x;
        int v;
        int length2;
        int x2;
        int v2;
        int length3;
        int x3;
        int v3;
        int length4;
        int x4;
        int v4;
        kg9 Z4;
        int length5;
        int x5;
        int v5;
        boolean Q3 = Q3();
        di9 di9Var = this.y3;
        if (Q3) {
            int i = di9Var.p0;
            int i2 = di9Var.q0;
            if (i2 != di9Var.t0 || (Z4 = Z4(i, i2)) == null || (x5 = s98.x(di9Var.r0, di9Var.u0, (length5 = Z4.length()), 0)) >= (v5 = s98.v(di9Var.r0, di9Var.u0, length5, 0))) {
                return;
            }
            gh9 gh9Var = this.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            if (gqg.h(Z4.getText(), x5, v5)) {
                gqg.n(Z4.getText(), x5, v5);
                Z4.f();
                p4(i, i2);
                gh9 gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                y4();
            }
            Z4.Y1 = x5;
            Z4.Z1 = v5;
            Z4.D();
            return;
        }
        if (D3()) {
            int i3 = di9Var.p0;
            kg9 N2 = N2(i3);
            if (N2 == null || (x4 = s98.x(di9Var.r0, di9Var.u0, (length4 = N2.length()), 0)) >= (v4 = s98.v(di9Var.r0, di9Var.u0, length4, 0))) {
                return;
            }
            gh9 gh9Var3 = this.U3;
            if (gh9Var3 != null) {
                gh9Var3.d();
            }
            if (gqg.h(N2.getText(), x4, v4)) {
                gqg.n(N2.getText(), x4, v4);
                N2.f();
                n4(i3);
                gh9 gh9Var4 = this.U3;
                if (gh9Var4 != null) {
                    gh9Var4.h();
                }
                y4();
            }
            N2.Y1 = x4;
            N2.Z1 = v4;
            N2.D();
            return;
        }
        if (B3()) {
            int i4 = di9Var.p0;
            kg9 x22 = x2(i4);
            if (x22 == null || (x3 = s98.x(di9Var.r0, di9Var.u0, (length3 = x22.length()), 0)) >= (v3 = s98.v(di9Var.r0, di9Var.u0, length3, 0))) {
                return;
            }
            gh9 gh9Var5 = this.U3;
            if (gh9Var5 != null) {
                gh9Var5.d();
            }
            if (gqg.h(x22.getText(), x3, v3)) {
                gqg.n(x22.getText(), x3, v3);
                x22.f();
                m4(i4);
                gh9 gh9Var6 = this.U3;
                if (gh9Var6 != null) {
                    gh9Var6.h();
                }
                y4();
            }
            x22.Y1 = x3;
            x22.Z1 = v3;
            x22.D();
            return;
        }
        if (L3()) {
            int i5 = di9Var.p0;
            kg9 t4 = t4(i5);
            if (t4 == null || (x2 = s98.x(di9Var.r0, di9Var.u0, (length2 = t4.length()), 0)) >= (v2 = s98.v(di9Var.r0, di9Var.u0, length2, 0))) {
                return;
            }
            gh9 gh9Var7 = this.U3;
            if (gh9Var7 != null) {
                gh9Var7.d();
            }
            if (gqg.h(t4.getText(), x2, v2)) {
                gqg.n(t4.getText(), x2, v2);
                t4.f();
                o4(i5);
                gh9 gh9Var8 = this.U3;
                if (gh9Var8 != null) {
                    gh9Var8.h();
                }
                y4();
            }
            t4.Y1 = x2;
            t4.Z1 = v2;
            t4.D();
            return;
        }
        wl9 R4 = R4();
        if (R4 == null || (x = s98.x(di9Var.r0, di9Var.u0, (length = R4.getEditText().length()), 0)) >= (v = s98.v(di9Var.r0, di9Var.u0, length, 0))) {
            return;
        }
        gh9 gh9Var9 = this.U3;
        if (gh9Var9 != null) {
            gh9Var9.d();
        }
        if (gqg.h(R4.getEditText().getText(), x, v)) {
            gqg.n(R4.getEditText().getText(), x, v);
            R4.getEditText().f();
            R4.w();
            gh9 gh9Var10 = this.U3;
            if (gh9Var10 != null) {
                gh9Var10.h();
            }
            y4();
        }
        kg9 editText = R4.getEditText();
        editText.Y1 = x;
        editText.Z1 = v;
        R4.getEditText().D();
    }

    public final void g5(em0 em0Var, oic oicVar, int i, int i2, boolean z, boolean z2) {
        if (em0Var == null) {
            em0Var = j5();
        }
        em0 em0Var2 = em0Var;
        if (em0Var2 == null || oicVar == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(em0Var2) < 0 || C3(em0Var2) || em0Var2.i) {
            return;
        }
        oic oicVar2 = em0Var2.b;
        if (oicVar != oicVar2 && F3(oicVar2) && F3(oicVar)) {
            wl9 z22 = z2(arrayList.indexOf(em0Var2));
            wl9.b(oicVar, z22 != null ? z22.getEditText().getText() : wl9.z(em0Var2.b));
            qrc h = wl9.h(em0Var2.b);
            if (h != null && wl9.h(oicVar) != null) {
                if (oicVar instanceof vic) {
                    ((vic) oicVar).caption_text = h;
                } else if (oicVar instanceof ekc) {
                    ((ekc) oicVar).caption_text = h;
                }
            }
        }
        d5(em0Var2, oicVar, i, i2, z, z2);
    }

    public kg9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof kg9) {
            return (kg9) findFocus;
        }
        return null;
    }

    public aj9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public fte getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            rsb rsbVar = new rsb();
            rsbVar.id = 0L;
            rsbVar.dc_id = 0;
            rsbVar.size = file.length();
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            String mimeTypeFromExtension = (lastIndexOf < 0 || (i = lastIndexOf + 1) >= name.length()) ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(i).toLowerCase());
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                mimeTypeFromExtension = "application/octet-stream";
            }
            rsbVar.mime_type = mimeTypeFromExtension;
            jsb jsbVar = new jsb();
            jsbVar.file_name = name;
            rsbVar.attributes.add(jsbVar);
            g2(rsbVar, str);
        }
    }

    public final void h3(em0 em0Var, boolean z) {
        View L1 = L1(em0Var);
        if (!(L1 instanceof nl9)) {
            if (z && (L1 instanceof wl9)) {
                wl9 wl9Var = (wl9) L1;
                if (wl9Var.l()) {
                    wl9Var.f();
                    return;
                }
            }
            kg9 X3 = X3(L1);
            if (X3 == null) {
                i3(em0Var);
                return;
            }
            X3.P();
            if (z) {
                X3.setSelection(X3.length());
                return;
            }
            return;
        }
        nl9 nl9Var = (nl9) L1;
        kg9 kg9Var = nl9Var.r;
        lqe lqeVar = nl9Var.J;
        if (lqeVar != null) {
            if (!z) {
                kg9Var.P();
                kg9Var.setSelection(0);
            } else {
                if (lqeVar.g.isEmpty()) {
                    return;
                }
                ql9 m = nl9Var.w.m((dlc) b50.g(1, nl9Var.J.g));
                if (m != null) {
                    kg9 kg9Var2 = m.a;
                    kg9Var2.P();
                    kg9Var2.setSelection(kg9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h4(int i) {
        gh9 gh9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int x;
        int v;
        int length2;
        int x2;
        int v2;
        int length3;
        int x3;
        int v3;
        gh9 gh9Var2;
        int i4;
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w()) {
            return;
        }
        boolean Q3 = Q3();
        mi9 mi9Var = this.s3;
        int i5 = 0;
        if (Q3) {
            int i6 = di9Var.p0;
            int i7 = di9Var.q0;
            int i8 = di9Var.t0;
            int i9 = di9Var.r0;
            int i10 = di9Var.u0;
            boolean P3 = P3(i, i6, i7, i9, i8, i10);
            int B2 = !P3 ? B2(i) : 0;
            gh9 gh9Var3 = this.U3;
            if (gh9Var3 != null) {
                gh9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                kg9 Z4 = Z4(i6, i11);
                if (Z4 == null) {
                    i4 = i7;
                } else {
                    int length4 = Z4.length();
                    int i12 = i11 == i7 ? i9 : 0;
                    int i13 = i11 == i8 ? i10 : length4;
                    if (i7 == i8) {
                        i12 = Math.min(i9, i10);
                        i13 = Math.max(i9, i10);
                    }
                    int i14 = i12;
                    i4 = i7;
                    int max = Math.max(0, Math.min(i14, length4));
                    int max2 = Math.max(0, Math.min(i13, length4));
                    if (max < max2) {
                        if (P3) {
                            Z4.b(i, max, max2);
                        } else {
                            if (B2 != 0) {
                                Z4.b(B2, max, max2);
                            }
                            Z4.a(i, max, max2);
                        }
                        Z4.f();
                        Z4.requestLayout();
                        p4(i6, i11);
                        z2 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.T3 = false;
            if (z2 && (gh9Var2 = this.U3) != null) {
                gh9Var2.h();
            }
            mi9Var.l();
            if (z2) {
                y4();
                return;
            }
            return;
        }
        if (D3()) {
            int i15 = di9Var.p0;
            kg9 N2 = N2(i15);
            if (N2 == null || (x3 = s98.x(di9Var.r0, di9Var.u0, (length3 = N2.length()), 0)) >= (v3 = s98.v(di9Var.r0, di9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (N2.c(x3, v3) & i) == 0;
            gh9 gh9Var4 = this.U3;
            if (gh9Var4 != null) {
                gh9Var4.d();
            }
            this.T3 = true;
            if (z3) {
                int B22 = B2(i);
                if (B22 != 0) {
                    N2.b(B22, x3, v3);
                }
                N2.a(i, x3, v3);
            } else {
                N2.b(i, x3, v3);
            }
            this.T3 = false;
            n4(i15);
            N2.f();
            N2.requestLayout();
            gh9 gh9Var5 = this.U3;
            if (gh9Var5 != null) {
                gh9Var5.h();
            }
            mi9Var.l();
            y4();
            return;
        }
        if (B3()) {
            int i16 = di9Var.p0;
            kg9 x22 = x2(i16);
            if (x22 == null || (x2 = s98.x(di9Var.r0, di9Var.u0, (length2 = x22.length()), 0)) >= (v2 = s98.v(di9Var.r0, di9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (x22.c(x2, v2) & i) == 0;
            int B23 = z4 ? B2(i) : 0;
            gh9 gh9Var6 = this.U3;
            if (gh9Var6 != null) {
                gh9Var6.d();
            }
            this.T3 = true;
            if (z4) {
                if (B23 != 0) {
                    x22.b(B23, x2, v2);
                }
                x22.a(i, x2, v2);
            } else {
                x22.b(i, x2, v2);
            }
            x22.f();
            x22.requestLayout();
            m4(i16);
            this.T3 = false;
            gh9 gh9Var7 = this.U3;
            if (gh9Var7 != null) {
                gh9Var7.h();
            }
            mi9Var.l();
            y4();
            return;
        }
        boolean L3 = L3();
        int i17 = di9Var.p0;
        if (L3) {
            kg9 t4 = t4(i17);
            if (t4 == null || (x = s98.x(di9Var.r0, di9Var.u0, (length = t4.length()), 0)) >= (v = s98.v(di9Var.r0, di9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (t4.c(x, v) & i) == 0;
            int B24 = z5 ? B2(i) : 0;
            gh9 gh9Var8 = this.U3;
            if (gh9Var8 != null) {
                gh9Var8.d();
            }
            this.T3 = true;
            if (z5) {
                if (B24 != 0) {
                    t4.b(B24, x, v);
                }
                t4.a(i, x, v);
            } else {
                t4.b(i, x, v);
            }
            t4.f();
            t4.requestLayout();
            o4(i17);
            this.T3 = false;
            gh9 gh9Var9 = this.U3;
            if (gh9Var9 != null) {
                gh9Var9.h();
            }
            mi9Var.l();
            y4();
            return;
        }
        int i18 = di9Var.s0;
        int i19 = di9Var.r0;
        int i20 = di9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean O3 = O3(i21, i17, i19, i18, i20);
        boolean z6 = !O3;
        int B25 = !O3 ? B2(i21) : 0;
        gh9 gh9Var10 = this.U3;
        if (gh9Var10 != null) {
            gh9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            em0 J4 = J4(i22);
            if (J4 != null) {
                oic oicVar = J4.b;
                if (F3(oicVar) && !(oicVar instanceof dkc)) {
                    int m2 = m2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z7;
                    int i24 = i22 == i18 ? i20 : m2;
                    int max3 = Math.max(i5, Math.min(i23, m2));
                    int max4 = Math.max(i5, Math.min(i24, m2));
                    if (max3 >= max4) {
                        i2 = B25;
                        z7 = z;
                        i22++;
                        i21 = i;
                        B25 = i2;
                        i5 = 0;
                    } else {
                        wl9 z22 = z2(i22);
                        if (z22 != null) {
                            xm4 styleDelegate = z22.getStyleDelegate();
                            if (O3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (B25 != 0) {
                                    styleDelegate.b(B25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            z22.getEditText().f();
                            z22.getEditText().requestLayout();
                            z22.w();
                            i2 = B25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wl9.z(J4.b));
                            if (O3 || B25 == 0) {
                                i2 = B25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = B25;
                                i3 = max3;
                                gqg.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            gqg.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            wl9.b(J4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        B25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = B25;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            B25 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.T3 = i5;
        if (z8 && (gh9Var = this.U3) != null) {
            gh9Var.h();
        }
        mi9Var.l();
        if (z8) {
            y4();
        }
    }

    public final void h5(em0 em0Var, oic oicVar) {
        if (em0Var == null) {
            em0Var = j5();
        }
        em0 em0Var2 = em0Var;
        if (em0Var2 == null) {
            return;
        }
        g5(em0Var2, oicVar, em0Var2.c, em0Var2.d, em0Var2.e, em0Var2.f);
    }

    public final void i2(Uri uri) {
        if (uri != null) {
            em0 em0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new n55(this, uri, startsWith, str2, i, em0Var));
        }
    }

    public final void i3(em0 em0Var) {
        View L1 = L1(em0Var);
        if (L1 instanceof wl9) {
            ((wl9) L1).A();
        } else if (L1 instanceof zf9) {
            ((zf9) L1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(View view) {
        ni9 ni9Var;
        kg9 editText;
        kg9 kg9Var;
        u76 u76Var = null;
        if (p2()) {
            boolean Q3 = Q3();
            di9 di9Var = this.y3;
            if (Q3) {
                int i = di9Var.p0;
                int i2 = di9Var.q0;
                if (i2 == di9Var.t0) {
                    editText = Z4(i, i2);
                    kg9Var = editText;
                    if (kg9Var != null) {
                        int length = kg9Var.length();
                        ni9Var = this;
                        u76Var = new u76(ni9Var, kg9Var, s98.x(di9Var.r0, di9Var.u0, length, 0), s98.v(di9Var.r0, di9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(di9Var.p0);
                } else if (B3()) {
                    editText = x2(di9Var.p0);
                } else if (L3()) {
                    editText = t4(di9Var.p0);
                } else {
                    wl9 R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                kg9Var = editText;
                if (kg9Var != null) {
                }
            }
            if (u76Var == null) {
                ni9Var.t3(false);
                ni9Var.s3.j(u76Var, view);
                return;
            }
            return;
        }
        ni9Var = this;
        if (u76Var == null) {
        }
    }

    public final void i5(em0 em0Var, int i) {
        if (em0Var == null) {
            em0Var = j5();
        }
        em0 em0Var2 = em0Var;
        if (em0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(em0Var2, em0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, em0Var2.c);
        int max2 = i == 2 ? Math.max(1, em0Var2.d) : 0;
        boolean z = i == 3;
        oic oicVar = em0Var2.b;
        if (!(oicVar instanceof akc)) {
            oicVar = new akc();
        }
        g5(em0Var2, oicVar, max, max2, z, z && em0Var2.f);
    }

    public final void j2(vp6 vp6Var) {
        ni9 ni9Var;
        String str = vp6Var.h;
        if (str == null) {
            str = vp6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        boolean c = kj9.c(vp6Var);
        em0 em0Var = new em0((vp6Var.b || c) ? new okc() : new bkc(), 0, 0);
        em0Var.g = Z3(vp6Var, str2);
        z3(em0Var);
        x17 x17Var = em0Var.g;
        if (c) {
            W4(em0Var, x17Var, vp6Var);
            ni9Var = this;
        } else {
            ni9Var = this;
            ni9Var.X4(em0Var, x17Var, str2, vp6Var.b, vp6Var.F, vp6Var.G, vp6Var.E);
        }
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        ni9Var.s3.onContentChanged();
    }

    public final void j3(em0 em0Var) {
        View L1 = L1(em0Var);
        if (L1 instanceof wl9) {
            wl9 wl9Var = (wl9) L1;
            wl9Var.A();
            kg9 editText = wl9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (L1 instanceof zf9) {
            zf9 zf9Var = (zf9) L1;
            zf9Var.d.P();
            kg9 editText2 = zf9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void j4() {
        int length;
        int x;
        int v;
        int length2;
        int x2;
        int v2;
        int length3;
        int x3;
        int v3;
        int length4;
        int x4;
        int v4;
        kg9 Z4;
        int length5;
        int x5;
        int v5;
        boolean Q3 = Q3();
        mi9 mi9Var = this.s3;
        di9 di9Var = this.y3;
        if (Q3) {
            int i = di9Var.p0;
            int i2 = di9Var.q0;
            if (i2 != di9Var.t0 || (Z4 = Z4(i, i2)) == null || (x5 = s98.x(di9Var.r0, di9Var.u0, (length5 = Z4.length()), 0)) >= (v5 = s98.v(di9Var.r0, di9Var.u0, length5, 0))) {
                return;
            }
            boolean h = gqg.h(Z4.getText(), x5, v5);
            gh9 gh9Var = this.U3;
            if (h) {
                if (gh9Var != null) {
                    gh9Var.d();
                }
                gqg.n(Z4.getText(), x5, v5);
                Z4.f();
                p4(i, i2);
                gh9 gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                mi9Var.l();
                y4();
                return;
            }
            if (gh9Var != null) {
                gh9Var.d();
            }
            if (gqg.g(Z4.getText(), x5, v5)) {
                gqg.m(Z4.getText(), x5, v5);
                Z4.f();
                p4(i, i2);
                gh9 gh9Var3 = this.U3;
                if (gh9Var3 != null) {
                    gh9Var3.h();
                }
                y4();
            }
            Z4.Y1 = x5;
            Z4.Z1 = v5;
            t3(false);
            P4(Z4);
            return;
        }
        if (D3()) {
            int i3 = di9Var.p0;
            kg9 N2 = N2(i3);
            if (N2 == null || (x4 = s98.x(di9Var.r0, di9Var.u0, (length4 = N2.length()), 0)) >= (v4 = s98.v(di9Var.r0, di9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = gqg.h(N2.getText(), x4, v4);
            gh9 gh9Var4 = this.U3;
            if (h2) {
                if (gh9Var4 != null) {
                    gh9Var4.d();
                }
                gqg.n(N2.getText(), x4, v4);
                N2.f();
                n4(i3);
                gh9 gh9Var5 = this.U3;
                if (gh9Var5 != null) {
                    gh9Var5.h();
                }
                mi9Var.l();
                y4();
                return;
            }
            if (gh9Var4 != null) {
                gh9Var4.d();
            }
            if (gqg.g(N2.getText(), x4, v4)) {
                gqg.m(N2.getText(), x4, v4);
                N2.f();
                n4(i3);
                gh9 gh9Var6 = this.U3;
                if (gh9Var6 != null) {
                    gh9Var6.h();
                }
                y4();
            }
            N2.Y1 = x4;
            N2.Z1 = v4;
            t3(false);
            P4(N2);
            return;
        }
        if (B3()) {
            int i4 = di9Var.p0;
            kg9 x22 = x2(i4);
            if (x22 == null || (x3 = s98.x(di9Var.r0, di9Var.u0, (length3 = x22.length()), 0)) >= (v3 = s98.v(di9Var.r0, di9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = gqg.h(x22.getText(), x3, v3);
            gh9 gh9Var7 = this.U3;
            if (h3) {
                if (gh9Var7 != null) {
                    gh9Var7.d();
                }
                gqg.n(x22.getText(), x3, v3);
                x22.f();
                m4(i4);
                gh9 gh9Var8 = this.U3;
                if (gh9Var8 != null) {
                    gh9Var8.h();
                }
                mi9Var.l();
                y4();
                return;
            }
            if (gh9Var7 != null) {
                gh9Var7.d();
            }
            if (gqg.g(x22.getText(), x3, v3)) {
                gqg.m(x22.getText(), x3, v3);
                x22.f();
                m4(i4);
                gh9 gh9Var9 = this.U3;
                if (gh9Var9 != null) {
                    gh9Var9.h();
                }
                y4();
            }
            x22.Y1 = x3;
            x22.Z1 = v3;
            t3(false);
            P4(x22);
            return;
        }
        if (L3()) {
            int i5 = di9Var.p0;
            kg9 t4 = t4(i5);
            if (t4 == null || (x2 = s98.x(di9Var.r0, di9Var.u0, (length2 = t4.length()), 0)) >= (v2 = s98.v(di9Var.r0, di9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = gqg.h(t4.getText(), x2, v2);
            gh9 gh9Var10 = this.U3;
            if (h4) {
                if (gh9Var10 != null) {
                    gh9Var10.d();
                }
                gqg.n(t4.getText(), x2, v2);
                t4.f();
                o4(i5);
                gh9 gh9Var11 = this.U3;
                if (gh9Var11 != null) {
                    gh9Var11.h();
                }
                mi9Var.l();
                y4();
                return;
            }
            if (gh9Var10 != null) {
                gh9Var10.d();
            }
            if (gqg.g(t4.getText(), x2, v2)) {
                gqg.m(t4.getText(), x2, v2);
                t4.f();
                o4(i5);
                gh9 gh9Var12 = this.U3;
                if (gh9Var12 != null) {
                    gh9Var12.h();
                }
                y4();
            }
            t4.Y1 = x2;
            t4.Z1 = v2;
            t3(false);
            P4(t4);
            return;
        }
        wl9 R4 = R4();
        if (R4 == null || (x = s98.x(di9Var.r0, di9Var.u0, (length = R4.getEditText().length()), 0)) >= (v = s98.v(di9Var.r0, di9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = gqg.h(R4.getEditText().getText(), x, v);
        gh9 gh9Var13 = this.U3;
        if (h5) {
            if (gh9Var13 != null) {
                gh9Var13.d();
            }
            gqg.n(R4.getEditText().getText(), x, v);
            R4.getEditText().f();
            R4.w();
            gh9 gh9Var14 = this.U3;
            if (gh9Var14 != null) {
                gh9Var14.h();
            }
            mi9Var.l();
            y4();
            return;
        }
        if (gh9Var13 != null) {
            gh9Var13.d();
        }
        if (gqg.g(R4.getEditText().getText(), x, v)) {
            gqg.m(R4.getEditText().getText(), x, v);
            R4.getEditText().f();
            R4.w();
            gh9 gh9Var15 = this.U3;
            if (gh9Var15 != null) {
                gh9Var15.h();
            }
            y4();
        }
        kg9 editText = R4.getEditText();
        editText.Y1 = x;
        editText.Z1 = v;
        t3(false);
        P4(R4.getEditText());
    }

    public final em0 j5() {
        di9 di9Var;
        int i;
        em0 V2 = V2();
        return (V2 == null && (di9Var = this.y3) != null && di9Var.w() && (i = di9Var.p0) == di9Var.s0) ? J4(i) : V2;
    }

    public final void k2(nl9 nl9Var) {
        nl9 nl9Var2 = this.t4;
        if (nl9Var2 != null && nl9Var2 != nl9Var) {
            LinkedHashSet linkedHashSet = nl9Var2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                nl9Var2.w.invalidate();
                nl9Var2.v();
            }
        }
        this.t4 = nl9Var;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        nl9Var.setCellSelectionListener(this.x4);
        di9 di9Var = this.y3;
        if (di9Var != null && di9Var.w()) {
            di9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(em0 em0Var) {
        View L1 = L1(em0Var);
        if (L1 instanceof wl9) {
            wl9 wl9Var = (wl9) L1;
            wl9Var.A();
            wl9Var.getEditText().setSelection(0);
        } else if (L1 instanceof zf9) {
            zf9 zf9Var = (zf9) L1;
            zf9Var.d.P();
            zf9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        kg9 editText;
        Runnable ih9Var;
        int length;
        final int x;
        final int v;
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (Q3()) {
            int i = di9Var.p0;
            int i2 = di9Var.q0;
            if (i2 != di9Var.t0) {
                return;
            }
            editText = Z4(i, i2);
            ih9Var = new ph9(this, i, i2, (byte) 1);
        } else if (D3()) {
            int i3 = di9Var.p0;
            editText = N2(i3);
            ih9Var = new hh9(this, i3, b2);
        } else if (B3()) {
            int i4 = di9Var.p0;
            editText = x2(i4);
            ih9Var = new hh9(this, i4, b);
        } else if (L3()) {
            int i5 = di9Var.p0;
            editText = t4(i5);
            ih9Var = new hh9(this, i5, (byte) 2);
        } else {
            wl9 R4 = R4();
            if (R4 == null) {
                return;
            }
            editText = R4.getEditText();
            ih9Var = new ih9(R4, b2);
        }
        final kg9 kg9Var = editText;
        final Runnable runnable = ih9Var;
        if (kg9Var == null || (x = s98.x(di9Var.r0, di9Var.u0, (length = kg9Var.length()), 0)) > (v = s98.v(di9Var.r0, di9Var.u0, length, 0))) {
            return;
        }
        Editable text = kg9Var.getText();
        int i6 = nn6.h;
        String str = null;
        if (text != null) {
            nn6[] nn6VarArr = (nn6[]) text.getSpans(x, v, nn6.class);
            if (nn6VarArr.length > 0) {
                str = nn6VarArr[0].a;
            }
        }
        if (str == null) {
            str = kg9Var.getText().subSequence(x, v).toString();
        }
        final float M = pm.M(yda.S0 + 4);
        int i7 = eve.A6;
        ave aveVar = this.r3;
        final int u0 = eve.u0(i7, aveVar);
        k72.p0(getContext(), str, new xjf() { // from class: uh9
            @Override // xjf
            public final void a(Object obj) {
                nn6 a;
                String str2 = (String) obj;
                ni9 ni9Var = ni9.this;
                ni9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = nn6.a(str2, u0, M)) == null) {
                    return;
                }
                gh9 gh9Var = ni9Var.U3;
                if (gh9Var != null) {
                    gh9Var.d();
                }
                di9 di9Var2 = ni9Var.y3;
                if (di9Var2 != null) {
                    di9Var2.e(false);
                }
                kg9 kg9Var2 = kg9Var;
                kg9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = kg9Var2.getText();
                int max = Math.max(0, Math.min(x, text2.length()));
                text2.replace(max, Math.max(max, Math.min(v, text2.length())), spannableString);
                runnable.run();
                gh9 gh9Var2 = ni9Var.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
                ni9Var.s3.onContentChanged();
                int min = Math.min(max + 1, kg9Var2.length());
                kg9Var2.P();
                ni9Var.post(new th9(kg9Var2, min, (byte) 3));
            }
        }, aveVar);
    }

    public final void k5(float f, float f2) {
        dlc n;
        nl9 nl9Var = this.t4;
        if (!this.M3 || nl9Var == null || this.I3 != nl9Var || (n = nl9Var.n((int) ((f - nl9Var.getLeft()) - getLeft()), (int) ((f2 - nl9Var.getTop()) - getTop()))) == null || n == this.P3) {
            return;
        }
        this.P3 = n;
        nl9Var.y(this.O3, n);
    }

    public final gi9 l2() {
        int i;
        int i2;
        di9 di9Var = this.y3;
        if (di9Var == null || !di9Var.w() || L3()) {
            return null;
        }
        em0 J4 = J4(di9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(di9Var.s0));
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            i2 = indexOf;
            i = indexOf2;
        } else {
            i = indexOf;
            i2 = indexOf2;
        }
        for (int i3 = i; i3 <= i2; i3++) {
            em0 em0Var = (em0) arrayList.get(i3);
            if (em0Var.i || C3(em0Var)) {
                return null;
            }
        }
        return new gi9(this, i, i2, di9Var.r0, di9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        ni9 ni9Var;
        HashMap hashMap;
        ArrayList G4;
        CharSequence coerceToText;
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() == 0) {
            return;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        if (primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
            try {
                str = itemAt.getHtmlText();
            } catch (Exception unused) {
            }
            isEmpty = TextUtils.isEmpty(str);
            di9 di9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    G4 = G4(j8i.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    ni9Var = this;
                }
                if (!G4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    ni9Var = this;
                    try {
                        if (ni9Var.U4(arrayList.indexOf(J4(di9Var.p0)), arrayList.indexOf(J4(di9Var.s0)), di9Var.r0, di9Var.u0, G4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ni9Var.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        xc4.g(e, true);
                        coerceToText = itemAt.coerceToText(ni9Var.getContext());
                        if (coerceToText == null) {
                        }
                        ni9Var.b2(di9Var.p0, di9Var.r0, di9Var.s0, di9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(ni9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    ni9Var.b2(di9Var.p0, di9Var.r0, di9Var.s0, di9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            ni9Var = this;
            coerceToText = itemAt.coerceToText(ni9Var.getContext());
            if (coerceToText == null) {
            }
            ni9Var.b2(di9Var.p0, di9Var.r0, di9Var.s0, di9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        di9 di9Var2 = this.y3;
        if (!isEmpty) {
        }
        ni9Var = this;
        coerceToText = itemAt.coerceToText(ni9Var.getContext());
        if (coerceToText == null) {
        }
        ni9Var.b2(di9Var2.p0, di9Var2.r0, di9Var2.s0, di9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void l5() {
        wl9 wl9Var;
        em0 em0Var;
        ai9 ai9Var;
        i89 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof wl9) && (em0Var = (wl9Var = (wl9) childAt).y) != null && (ai9Var = wl9Var.H) != null) {
                wl9Var.d(em0Var, ai9Var, wl9Var.I);
            }
        }
        post(new nh9(this, itemAnimator, b));
    }

    public final int m2(int i) {
        kg9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        wl9 z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        em0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return wl9.y(J4.b).length();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r0.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0555, code lost:
    
        if (r0 == false) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r7 == 53) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0683, code lost:
    
        if (r3 < (r0 - 1)) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0776, code lost:
    
        if (r0.getLineForOffset(r6.getEditText().getSelectionEnd()) >= (r0.getLineCount() - 1)) goto L515;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x02af, code lost:
    
        if (r3 < r0.size()) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x046e, code lost:
    
        if (r3 < r0.size()) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x050e, code lost:
    
        if (r2 < r0.size()) goto L351;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:611:0x0504. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0167 A[LOOP:0: B:129:0x0161->B:131:0x0167, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0561 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08bb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:517:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        nl9 Z2;
        int i2;
        nl9 nl9Var;
        hl9 hl9Var;
        em0 em0Var;
        int indexOf;
        boolean z2;
        int i3;
        kg9 X3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        wl9 wl9Var;
        em0 a4;
        int i5;
        boolean z3;
        int i6;
        int s4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Layout layout3;
        int i14;
        int length;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        em0 V2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        gh9 gh9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        di9 di9Var = this.y3;
        boolean w = di9Var.w();
        if (isCtrlPressed && !isAltPressed && (gh9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    gh9Var.k();
                    return true;
                }
            }
        }
        if (isCtrlPressed && !isAltPressed) {
            if (isShiftPressed) {
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            z5 = false;
                            i23 = 8;
                            if (z5) {
                            }
                        }
                        i23 = 0;
                        z5 = false;
                        if (z5) {
                        }
                    } else {
                        i23 = 256;
                        z5 = false;
                        if (z5) {
                        }
                    }
                }
                z5 = false;
                i23 = 4;
                if (z5) {
                }
            } else {
                if (keyCode != 30) {
                    if (keyCode != 33) {
                        if (keyCode == 37) {
                            z5 = false;
                            i23 = 2;
                        } else if (keyCode != 39) {
                            if (keyCode == 49) {
                                i23 = 16;
                                z5 = false;
                            }
                            i23 = 0;
                            z5 = false;
                        } else {
                            i23 = 0;
                            z5 = true;
                        }
                    }
                    z5 = false;
                    i23 = 4;
                } else {
                    z5 = false;
                    i23 = 1;
                }
                if (z5) {
                    j4();
                    return true;
                }
                if (i23 != 0) {
                    h4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            di9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = di9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                o5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = di9Var.q();
                if (q2 != null && q2.length() > 0) {
                    o5(q2);
                }
                J2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                l4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                J2();
                return true;
            }
            if (keyCode == 66) {
                D4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                D4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.w3;
        if (!w && isShiftPressed && A3(keyCode) && (V2 = V2()) != null && (indexOf2 = arrayList2.indexOf(V2)) >= 0) {
            View L1 = L1(V2);
            if (L1 instanceof wl9) {
                wl9 wl9Var2 = (wl9) L1;
                kg9 editText = wl9Var2.getEditText();
                if (editText.getLayout() != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    int length2 = editText.length();
                    switch (keyCode) {
                        case 19:
                        case 21:
                            if (selectionEnd <= 0) {
                                z4 = false;
                                i21 = !z4 ? indexOf2 + 1 : indexOf2 - 1;
                                if (i21 >= 0 && i21 < arrayList2.size()) {
                                    em0 em0Var2 = (em0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        di9Var.W(i22, wl9.y(((em0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (di9Var.i0(wl9Var2, 0, max, length2)) {
                                                KeyEvent.Callback L12 = L1(em0Var2);
                                                if (L12 instanceof ete) {
                                                    di9Var.a0(0, 0, (ete) L12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new mh9(this, em0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (di9Var.i0(wl9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback L13 = L1(em0Var2);
                                            if (L13 instanceof ete) {
                                                di9Var.a0(0, L13 instanceof wl9 ? ((wl9) L13).getEditText().length() : 0, (ete) L13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new mh9(this, em0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && A3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = di9Var.B0;
                                        int i26 = di9Var.D0;
                                        int i27 = di9Var.C0;
                                        int i28 = di9Var.p0;
                                        int i29 = di9Var.q0;
                                        int i30 = di9Var.r0;
                                        int i31 = di9Var.s0;
                                        int i32 = di9Var.t0;
                                        int i33 = di9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View L4 = L4(i28);
                                        if (L4 != null) {
                                            if (L4 instanceof nl9) {
                                                nl9 nl9Var2 = (nl9) L4;
                                                lqe model = nl9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        kg9 m = nl9Var2.m(i34);
                                                        if (m != null) {
                                                            Layout layout4 = m.getLayout();
                                                            i13 = i24;
                                                            layout3 = layout4;
                                                        } else {
                                                            i13 = i24;
                                                            layout3 = null;
                                                        }
                                                        if (layout3 != null) {
                                                            CharSequence text = layout3.getText();
                                                            z = isCtrlPressed;
                                                            int length3 = text.length();
                                                            switch (keyCode) {
                                                                case 19:
                                                                    int lineForOffset = layout3.getLineForOffset(i33) - i;
                                                                    if (lineForOffset >= 0) {
                                                                        i16 = layout3.getOffsetForHorizontal(lineForOffset, layout3.getPrimaryHorizontal(i33));
                                                                    } else if (i34 == 0) {
                                                                        i17 = i28 - 1;
                                                                        if (i17 >= 0) {
                                                                            i16 = s4(i17);
                                                                            i29 = 0;
                                                                            break;
                                                                        }
                                                                        i17 = i28;
                                                                        i16 = 0;
                                                                        break;
                                                                    } else {
                                                                        int i35 = i34 - 1;
                                                                        if (i35 >= 0 && i35 < arrayList3.size()) {
                                                                            dlc dlcVar = (dlc) arrayList3.get(i35);
                                                                            int b3 = model.b(dlcVar);
                                                                            int a = model.a(dlcVar);
                                                                            int i36 = b3 - 1;
                                                                            if (i36 >= 0) {
                                                                                i14 = arrayList3.indexOf(model.d[i36][Math.min(a, model.c - 1)]);
                                                                                if (i14 < 0) {
                                                                                    i15 = i14 + 1;
                                                                                    kg9 m2 = nl9Var2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = nl9Var2.getTitleEditText().length();
                                                                                    i15 = 0;
                                                                                }
                                                                                i29 = i15;
                                                                                i16 = length;
                                                                            }
                                                                        }
                                                                        i14 = -1;
                                                                        if (i14 < 0) {
                                                                        }
                                                                        i29 = i15;
                                                                        i16 = length;
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                case 20:
                                                                    int lineForOffset2 = layout3.getLineForOffset(i33) + 1;
                                                                    int i37 = length3;
                                                                    if (lineForOffset2 < layout3.getLineCount()) {
                                                                        i16 = layout3.getOffsetForHorizontal(lineForOffset2, layout3.getPrimaryHorizontal(i33));
                                                                        i17 = i28;
                                                                        break;
                                                                    } else {
                                                                        if (i34 == 0) {
                                                                            if (size > i) {
                                                                                i17 = i28;
                                                                                i16 = 0;
                                                                                i29 = 1;
                                                                                break;
                                                                            } else {
                                                                                i17 = i28 + 1;
                                                                                if (i17 >= arrayList2.size()) {
                                                                                    i17 = i28;
                                                                                }
                                                                                i16 = 0;
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            int i38 = i34 - 1;
                                                                            if (i38 < 0 || i38 >= arrayList3.size()) {
                                                                                i18 = 1;
                                                                            } else {
                                                                                dlc dlcVar2 = (dlc) arrayList3.get(i38);
                                                                                int b4 = model.b(dlcVar2);
                                                                                int a2 = model.a(dlcVar2);
                                                                                i18 = 1;
                                                                                int max2 = Math.max(1, lqe.n(dlcVar2)) + b4;
                                                                                if (max2 < model.b) {
                                                                                    i19 = arrayList3.indexOf(model.d[max2][Math.min(a2, model.c - 1)]);
                                                                                    if (i19 < 0) {
                                                                                        i20 = i19 + i18;
                                                                                        i17 = i28;
                                                                                    } else {
                                                                                        int i39 = i28 + 1;
                                                                                        if (i39 < arrayList2.size()) {
                                                                                            i17 = i39;
                                                                                            i20 = 0;
                                                                                        } else {
                                                                                            i17 = i28;
                                                                                            i20 = i29;
                                                                                            i29 = i20;
                                                                                        }
                                                                                    }
                                                                                    i37 = 0;
                                                                                    i29 = i20;
                                                                                }
                                                                            }
                                                                            i19 = -1;
                                                                            if (i19 < 0) {
                                                                            }
                                                                            i37 = 0;
                                                                            i29 = i20;
                                                                        }
                                                                        i16 = i37;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 21:
                                                                    if (i13 != 0) {
                                                                        BreakIterator wordInstance = BreakIterator.getWordInstance();
                                                                        wordInstance.setText(text.toString());
                                                                        int preceding = wordInstance.preceding(Math.max(0, Math.min(i33, text.length())));
                                                                        i16 = preceding == -1 ? 0 : preceding;
                                                                    } else {
                                                                        i16 = Math.max(0, i33 - 1);
                                                                    }
                                                                    if (i16 == i33 && i33 <= 0) {
                                                                        int i40 = i34 - 1;
                                                                        if (i40 < 0) {
                                                                            i17 = i28 - 1;
                                                                            if (i17 >= 0) {
                                                                                i16 = s4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            kg9 m3 = nl9Var2.m(i40);
                                                                            Layout layout6 = m3 != null ? m3.getLayout() : null;
                                                                            i16 = layout6 != null ? layout6.getText().length() : 0;
                                                                            i29 = i40;
                                                                        }
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                case 22:
                                                                    if (i13 != 0) {
                                                                        BreakIterator wordInstance2 = BreakIterator.getWordInstance();
                                                                        wordInstance2.setText(text.toString());
                                                                        i16 = wordInstance2.following(Math.min(i33, text.length()));
                                                                        if (i16 == -1) {
                                                                            i16 = text.length();
                                                                        }
                                                                    } else {
                                                                        i16 = Math.min(length3, i33 + 1);
                                                                    }
                                                                    if (i16 == i33 && i33 >= length3) {
                                                                        int i41 = i34 + 1;
                                                                        if (i41 < size) {
                                                                            i29 = i41;
                                                                            i17 = i28;
                                                                            i16 = 0;
                                                                            break;
                                                                        } else {
                                                                            i17 = i28 + 1;
                                                                            break;
                                                                        }
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                default:
                                                                    i16 = i33;
                                                                    i17 = i28;
                                                                    break;
                                                            }
                                                            i10 = i16;
                                                            i11 = i17;
                                                            i12 = i29;
                                                            i29 = i34;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i42 = i24;
                                                z = isCtrlPressed;
                                                if (L4 instanceof wl9) {
                                                    Layout layout7 = ((wl9) L4).getEditText().getLayout();
                                                    if (layout7 != null) {
                                                        CharSequence text2 = layout7.getText();
                                                        int length4 = text2.length();
                                                        switch (keyCode) {
                                                            case 19:
                                                                int lineForOffset3 = layout7.getLineForOffset(i33) - 1;
                                                                if (lineForOffset3 >= 0) {
                                                                    i8 = layout7.getOffsetForHorizontal(lineForOffset3, layout7.getPrimaryHorizontal(i33));
                                                                    i9 = i28;
                                                                    break;
                                                                } else {
                                                                    i6 = i28 - 1;
                                                                    if (i6 >= 0) {
                                                                        s4 = s4(i6);
                                                                        int i43 = s4;
                                                                        i9 = i6;
                                                                        i8 = i43;
                                                                        break;
                                                                    } else {
                                                                        i9 = i28;
                                                                        i8 = 0;
                                                                        break;
                                                                    }
                                                                }
                                                            case 20:
                                                                int lineForOffset4 = layout7.getLineForOffset(i33) + 1;
                                                                if (lineForOffset4 >= layout7.getLineCount()) {
                                                                    i7 = i28 + 1;
                                                                    if (i7 >= arrayList2.size()) {
                                                                        i8 = length4;
                                                                    }
                                                                    i9 = i7;
                                                                    i8 = 0;
                                                                    break;
                                                                } else {
                                                                    i8 = layout7.getOffsetForHorizontal(lineForOffset4, layout7.getPrimaryHorizontal(i33));
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            case 21:
                                                                if (i42 != 0) {
                                                                    BreakIterator wordInstance3 = BreakIterator.getWordInstance();
                                                                    wordInstance3.setText(text2.toString());
                                                                    int preceding2 = wordInstance3.preceding(Math.max(0, Math.min(i33, text2.length())));
                                                                    i8 = preceding2 == -1 ? 0 : preceding2;
                                                                } else {
                                                                    i8 = Math.max(0, i33 - 1);
                                                                }
                                                                if (i8 == i33 && i33 <= 0 && i28 - 1 >= 0) {
                                                                    i8 = s4(i9);
                                                                    break;
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            case 22:
                                                                if (i42 != 0) {
                                                                    BreakIterator wordInstance4 = BreakIterator.getWordInstance();
                                                                    wordInstance4.setText(text2.toString());
                                                                    i8 = wordInstance4.following(Math.min(i33, text2.length()));
                                                                    if (i8 == -1) {
                                                                        i8 = text2.length();
                                                                    }
                                                                } else {
                                                                    i8 = Math.min(length4, i33 + 1);
                                                                }
                                                                if (i8 == i33) {
                                                                    if (i33 >= length4) {
                                                                        i9 = i28 + 1;
                                                                        break;
                                                                    }
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            default:
                                                                i8 = i33;
                                                                i9 = i28;
                                                                break;
                                                        }
                                                        i10 = i8;
                                                        i11 = i9;
                                                        i12 = i29;
                                                    }
                                                    arrayList = arrayList2;
                                                    z3 = false;
                                                    b = 4;
                                                    break;
                                                } else {
                                                    if ((L4 instanceof dg9) || (L4 instanceof ij9) || (L4 instanceof kf9) || (L4 instanceof cj9) || (L4 instanceof ej9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    s4 = s4(i6);
                                                                    int i432 = s4;
                                                                    i9 = i6;
                                                                    i8 = i432;
                                                                    break;
                                                                }
                                                                i8 = i33;
                                                                i9 = i28;
                                                                break;
                                                            case 20:
                                                            case 22:
                                                                i7 = i28 + 1;
                                                                break;
                                                        }
                                                        i10 = i8;
                                                        i11 = i9;
                                                        i12 = i29;
                                                    }
                                                    arrayList = arrayList2;
                                                    z3 = false;
                                                    b = 4;
                                                }
                                            }
                                            if (i11 != i28 || i12 != i29 || i10 != i33) {
                                                if (i11 != i28) {
                                                    B0(i11);
                                                }
                                                KeyEvent.Callback L42 = L4(i11);
                                                if (L42 instanceof ete) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = di9Var.a0(i12, i10, (ete) L42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new tk2(this, i11, i12, i10, (byte) 2));
                                                    z3 = true;
                                                    break;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                                z3 = true;
                                                b = 4;
                                            }
                                        }
                                        z = isCtrlPressed;
                                        arrayList = arrayList2;
                                        z3 = false;
                                        b = 4;
                                    } else {
                                        z = isCtrlPressed;
                                        b = 4;
                                        arrayList = arrayList2;
                                    }
                                    if (!w && !isShiftPressed && !z && !isAltPressed && A3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.A3 = z6 ? di9Var.s0 : di9Var.p0;
                                        this.B3 = z6 ? di9Var.u0 : di9Var.r0;
                                        this.C3 = z6 ? di9Var.t0 : di9Var.q0;
                                        di9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!di9Var.Z() && !e5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof nl9) {
                                                        nl9Var = (nl9) childAt;
                                                        if (!nl9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    nl9Var = null;
                                                }
                                            }
                                            jgf jgfVar = this.j3;
                                            if (nl9Var == null) {
                                                int indexOf3 = arrayList.indexOf(nl9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!nl9Var.t()) {
                                                            byte b5 = 1;
                                                            int Y2 = Y2(indexOf3 + 1, 1);
                                                            if (Y2 < 0) {
                                                                em0 em0Var3 = new em0(new akc(), 0, 0);
                                                                arrayList.add(em0Var3);
                                                                jgfVar.O(false);
                                                                post(new mh9(this, em0Var3, b5));
                                                                break;
                                                            } else {
                                                                post(new mh9(this, (em0) arrayList.get(Y2), (byte) 3));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int Y22 = Y2(indexOf3 - 1, -1);
                                                        if (Y22 >= 0) {
                                                            post(new mh9(this, (em0) arrayList.get(Y22), b));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof hl9) {
                                                            hl9Var = (hl9) childAt2;
                                                            if (!hl9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        hl9Var = null;
                                                    }
                                                }
                                                if (hl9Var != null) {
                                                    kg9 kg9Var = hl9Var.r;
                                                    int indexOf4 = this.A4.indexOf(hl9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = kg9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(kg9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            em0 a42 = a4(indexOf4 + i5, i5);
                                                            if (a42 == null) {
                                                                em0 em0Var4 = new em0(new akc(), 0, 0);
                                                                arrayList.add(em0Var4);
                                                                jgfVar.O(false);
                                                                post(new mh9(this, em0Var4, (byte) 5));
                                                                break;
                                                            } else {
                                                                post(new mh9(this, a42, (byte) 6));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (a4 = a4(indexOf4 - 1, -1)) != null) {
                                                            post(new mh9(this, a4, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof wl9) {
                                                                wl9Var = (wl9) childAt3;
                                                                if (wl9Var.getEditText().isFocused() || (wl9Var.l() && wl9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof tf9) {
                                                                tf9 tf9Var = (tf9) childAt3;
                                                                if (tf9Var.getCaptionEditText().isFocused()) {
                                                                    em0Var = tf9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof zf9) {
                                                                    zf9 zf9Var = (zf9) childAt3;
                                                                    if (zf9Var.getEditText().isFocused()) {
                                                                        em0Var = zf9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            em0Var = null;
                                                        }
                                                    }
                                                    em0Var = wl9Var.getRow();
                                                    if (em0Var != null && (indexOf = arrayList.indexOf(em0Var)) >= 0) {
                                                        View L14 = L1(em0Var);
                                                        boolean z8 = L14 instanceof wl9;
                                                        if (z8) {
                                                            final wl9 wl9Var3 = (wl9) L14;
                                                            kg9 kg9Var2 = wl9Var3.f;
                                                            kg9 kg9Var3 = wl9Var3.h;
                                                            if (wl9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!kg9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = wl9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = kg9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(kg9Var2.getSelectionEnd(), kg9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (kg9Var3.getVisibility() != 0) {
                                                                            kg9Var3.setVisibility(i4);
                                                                            wl9Var3.requestLayout();
                                                                        }
                                                                        kg9Var3.P();
                                                                        final byte b6 = 1;
                                                                        kg9Var3.post(new Runnable() { // from class: rl9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b7 = b6;
                                                                                float f3 = f2;
                                                                                wl9 wl9Var4 = wl9Var3;
                                                                                switch (b7) {
                                                                                    case 0:
                                                                                        kg9 kg9Var4 = wl9Var4.f;
                                                                                        Layout layout11 = kg9Var4.getLayout();
                                                                                        int length5 = kg9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        kg9Var4.setSelection(Math.max(0, Math.min(length5, kg9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        kg9 kg9Var5 = wl9Var4.h;
                                                                                        Layout layout12 = kg9Var5.getLayout();
                                                                                        int length6 = kg9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        kg9Var5.setSelection(Math.max(0, Math.min(length6, kg9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (kg9Var3.isFocused() && ((layout2 = wl9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(wl9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = kg9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(kg9Var3.getSelectionEnd(), kg9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        kg9Var2.P();
                                                                        kg9Var2.post(new Runnable() { // from class: rl9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b7 = b2;
                                                                                float f32 = f3;
                                                                                wl9 wl9Var4 = wl9Var3;
                                                                                switch (b7) {
                                                                                    case 0:
                                                                                        kg9 kg9Var4 = wl9Var4.f;
                                                                                        Layout layout112 = kg9Var4.getLayout();
                                                                                        int length5 = kg9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        kg9Var4.setSelection(Math.max(0, Math.min(length5, kg9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        kg9 kg9Var5 = wl9Var4.h;
                                                                                        Layout layout12 = kg9Var5.getLayout();
                                                                                        int length6 = kg9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        kg9Var5.setSelection(Math.max(0, Math.min(length6, kg9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    X3 = X3(L14);
                                                                } else {
                                                                    wl9 wl9Var4 = (wl9) L14;
                                                                    X3 = (wl9Var4.l() && wl9Var4.h.isFocused()) ? wl9Var4.getAuthorEditText() : wl9Var4.getEditText();
                                                                }
                                                                if (X3 != null && (layout = X3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(X3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            em0 a22 = a2(em0Var, -1);
                                                                            if (a22 != null) {
                                                                                post(new mh9(this, a22, (byte) 11));
                                                                                break;
                                                                            } else {
                                                                                int Y23 = Y2(i3 - 1, -1);
                                                                                if (Y23 >= 0) {
                                                                                    post(new mh9(this, (em0) arrayList.get(Y23), (byte) 2));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        em0 a23 = a2(em0Var, 1);
                                                                        if (a23 != null) {
                                                                            post(new mh9(this, a23, (byte) 8));
                                                                            break;
                                                                        } else {
                                                                            int Y24 = Y2(i3 + 1, 1);
                                                                            if (Y24 < 0) {
                                                                                em0 em0Var5 = new em0(new akc(), 0, 0);
                                                                                arrayList.add(em0Var5);
                                                                                jgfVar.O(false);
                                                                                post(new mh9(this, em0Var5, (byte) 9));
                                                                                break;
                                                                            } else {
                                                                                post(new mh9(this, (em0) arrayList.get(Y24), (byte) 10));
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z2 = z7;
                                                        i3 = indexOf;
                                                        if (z8) {
                                                        }
                                                        if (X3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(X3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof kg9) {
                                                if ((Z2 = Z2((r3 = (kg9) findFocus))) != null) {
                                                    if (findFocus != Z2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = di9Var.p0;
                                            int i47 = di9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    em0 J4 = J4(i46);
                                                    if (J4 != null) {
                                                        e4(J4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(J4(i46));
                                                    int indexOf6 = arrayList.indexOf(J4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        w4(indexOf5, indexOf6, isShiftPressed);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        case 20:
                        case 22:
                            if (selectionEnd >= length2) {
                                z4 = true;
                                if (!z4) {
                                }
                                if (i21 >= 0) {
                                    em0 em0Var22 = (em0) arrayList2.get(i21);
                                    i = 1;
                                    while (i22 < arrayList2.size()) {
                                    }
                                    if (length2 != 0) {
                                    }
                                    if (!w) {
                                    }
                                    z = isCtrlPressed;
                                    b = 4;
                                    arrayList = arrayList2;
                                    if (!w) {
                                    }
                                    if (z) {
                                        break;
                                    }
                                    if (!w) {
                                        if (keyCode != 20) {
                                        }
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= getChildCount()) {
                                            }
                                            i2++;
                                        }
                                        jgf jgfVar2 = this.j3;
                                        if (nl9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof kg9) && (Z2 = Z2((r3 = (kg9) findFocus))) != null) {
                                        }
                                    }
                                    if (keyCode != 61) {
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                    return true;
                }
            }
        }
        i = 1;
        if (!w) {
        }
        z = isCtrlPressed;
        b = 4;
        arrayList = arrayList2;
        if (!w) {
        }
        if (z) {
        }
        if (!w) {
        }
        if (!w) {
        }
        if (keyCode != 61) {
        }
        return false;
    }

    public final void m4(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof tf9) {
            ((tf9) L4).b();
        }
    }

    public final void m5(em0 em0Var, String str) {
        em0 em0Var2;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if (oicVar instanceof dkc) {
                dkc dkcVar = (dkc) oicVar;
                if (TextUtils.equals(dkcVar.language, str)) {
                    return;
                }
                gh9 gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.d();
                }
                dkcVar.language = str;
                wl9 z2 = z2(this.w3.indexOf(em0Var));
                if (z2 != null && (em0Var2 = z2.y) != null) {
                    z2.J(em0Var2.b, true);
                    z2.L = null;
                    z2.B();
                }
                gh9 gh9Var2 = this.U3;
                if (gh9Var2 != null) {
                    gh9Var2.h();
                }
            }
        }
    }

    public final prc n2() {
        if (!p3()) {
            return null;
        }
        ArrayList<oic> e3 = e3();
        if (e3.isEmpty()) {
            return null;
        }
        prc prcVar = new prc();
        prcVar.blocks = e3;
        prcVar.photos = G2();
        prcVar.documents = D2();
        return prcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n3(MotionEvent motionEvent) {
        boolean z;
        em0 row;
        int i;
        nl9 nl9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        di9 di9Var = this.y3;
        View view = null;
        if (action != 0) {
            byte b2 = 3;
            if (action == 1) {
                Runnable runnable = this.J3;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.J3 = null;
                }
                if (this.M3) {
                    k5(motionEvent.getX(), motionEvent.getY());
                    nl9 nl9Var2 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = nl9Var2 != null && nl9Var2.getSelectedCells().size() > 1;
                    if (nl9Var2 != null && !nl9Var2.L.isEmpty()) {
                        Q4(nl9Var2);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof nl9) {
                        if (o3((nl9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (nl9Var = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == nl9Var) {
                        nl9 nl9Var3 = (nl9) view3;
                        dlc n = nl9Var3.n((int) ((motionEvent.getX() - nl9Var3.getLeft()) - getLeft()), (int) ((motionEvent.getY() - nl9Var3.getTop()) - getTop()));
                        if (n != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                R2();
                            } else {
                                LinkedHashSet linkedHashSet = nl9Var3.L;
                                if (!linkedHashSet.remove(n)) {
                                    linkedHashSet.add(n);
                                }
                                nl9Var3.w.invalidate();
                                nl9Var3.v();
                            }
                        }
                    } else if (view3 != null) {
                        R2();
                    }
                }
                boolean z2 = this.K3;
                jgf jgfVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !di9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i2 = 0; i2 < getChildCount(); i2++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i2).getBottom() + getTop());
                        }
                        int B = tm6.B(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y >= paddingTop && y <= B) {
                            em0 em0Var = arrayList.isEmpty() ? null : (em0) b50.g(1, arrayList);
                            if (em0Var == null || !em0Var.k.isEmpty() || J3(em0Var.b) || em0Var.i || C3(em0Var) || P2(em0Var.b)) {
                                gh9 gh9Var = this.U3;
                                if (gh9Var != null) {
                                    gh9Var.d();
                                }
                                em0 em0Var2 = new em0(new akc(), 0, 0);
                                arrayList.add(em0Var2);
                                jgfVar.O(false);
                                gh9 gh9Var2 = this.U3;
                                if (gh9Var2 != null) {
                                    gh9Var2.h();
                                }
                                post(new mh9(this, em0Var2, (byte) 17));
                            } else {
                                j3(em0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !di9Var.w() && this.t4 == null) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    if (this.c4 && x2 >= getLeft() && x2 <= getRight()) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= getChildCount()) {
                                i = Integer.MAX_VALUE;
                                break;
                            }
                            View childAt = getChildAt(i3);
                            if (RecyclerView.U(childAt) == 0) {
                                i = childAt.getTop() + getTop();
                                break;
                            }
                            i3++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y2 >= pm.M(60.0f) + getTop() && y2 <= i) {
                                em0 em0Var3 = arrayList.isEmpty() ? null : (em0) arrayList.get(0);
                                if (em0Var3 == null || J3(em0Var3.b) || em0Var3.i || C3(em0Var3) || P2(em0Var3.b)) {
                                    gh9 gh9Var3 = this.U3;
                                    if (gh9Var3 != null) {
                                        gh9Var3.d();
                                    }
                                    em0 em0Var4 = new em0(new akc(), 0, 0);
                                    arrayList.add(0, em0Var4);
                                    jgfVar.O(false);
                                    gh9 gh9Var4 = this.U3;
                                    if (gh9Var4 != null) {
                                        gh9Var4.h();
                                    }
                                    post(new mh9(this, em0Var4, (byte) 15));
                                } else {
                                    k3(em0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof ej9) && !di9Var.w() && this.t4 == null && (row = ((ej9) this.I3).getRow()) != null) {
                    oic oicVar = row.b;
                    if (oicVar instanceof xjc) {
                        xjc xjcVar = (xjc) oicVar;
                        k72.p0(getContext(), TextUtils.isEmpty(xjcVar.source) ? "" : xjcVar.source, new qe9(this, xjcVar, b2), this.r3);
                    }
                }
                this.I3 = null;
                this.L3 = false;
                return false;
            }
            if (action == 2) {
                if (this.M3 && this.I3 == this.t4) {
                    k5(motionEvent.getX(), motionEvent.getY());
                    this.K3 = true;
                    return true;
                }
                float x3 = motionEvent.getX() - this.G3;
                float y3 = motionEvent.getY() - this.H3;
                if ((y3 * y3) + (x3 * x3) > pm.M(8.0f) * pm.M(8.0f)) {
                    this.K3 = true;
                    Runnable runnable2 = this.J3;
                    if (runnable2 != null) {
                        removeCallbacks(runnable2);
                        this.J3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable3 = this.J3;
                if (runnable3 != null) {
                    removeCallbacks(runnable3);
                    this.J3 = null;
                }
                if (this.M3) {
                    R2();
                }
                this.I3 = null;
                this.L3 = false;
                return false;
            }
        } else {
            this.G3 = motionEvent.getX();
            float y4 = motionEvent.getY();
            this.H3 = y4;
            this.K3 = false;
            this.L3 = false;
            int i4 = (int) this.G3;
            int top = ((int) y4) - getTop();
            nl9 nl9Var4 = this.t4;
            if (nl9Var4 == null) {
                nl9Var4 = W2();
            }
            if (nl9Var4 != null && nl9Var4.getParent() == this) {
                int left = i4 - nl9Var4.getLeft();
                int top2 = top - nl9Var4.getTop();
                if (nl9Var4.r(left, top2) >= 0 || nl9Var4.p(left, top2) >= 0) {
                    view = nl9Var4;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = di9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) pm.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) pm.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && f5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        x7b x7bVar = di9Var.m0;
                        if (!di9Var.w()) {
                            return true;
                        }
                        di9Var.i = false;
                        di9Var.R = false;
                        di9Var.k = false;
                        pte pteVar = di9Var.C;
                        if (pteVar != null) {
                            pteVar.invalidate();
                        }
                        pm.r(x7bVar);
                        pm.h3(x7bVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable4 = this.J3;
                        if (runnable4 != null) {
                            removeCallbacks(runnable4);
                        }
                        f72 f72Var = new f72(this, b);
                        this.J3 = f72Var;
                        postDelayed(f72Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i5);
                if (top >= childAt2.getTop() && top < childAt2.getBottom() && i4 >= childAt2.getLeft() && i4 < childAt2.getRight()) {
                    view = childAt2;
                    break;
                }
                i5++;
            }
            this.I3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (di9Var.w()) {
            }
            this.Q3 = eventTime2;
            float f3 = this.G3;
            this.R3 = f3;
            float f22 = this.H3;
            this.S3 = f22;
            if (!z) {
            }
            if (this.I3 != null) {
            }
        }
        return false;
    }

    public final void n4(int i) {
        em0 J4 = J4(i);
        kg9 N2 = N2(i);
        if (!C3(J4) || N2 == null) {
            return;
        }
        ((ejc) J4.b).title = gqg.f(N2.getText());
    }

    public final oic o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        vjc vjcVar;
        yjc yjcVar;
        int i5;
        qrc qrcVar;
        int i6;
        em0 em0Var;
        qrc qrcVar2;
        ArrayList arrayList;
        boolean z2;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            yjcVar = new yjc();
            vjcVar = null;
        } else {
            vjcVar = new vjc();
            yjcVar = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            ni9 ni9Var = this;
            ArrayList arrayList2 = ni9Var.w3;
            em0 em0Var2 = (em0) arrayList2.get(i9);
            if (em0Var2.k.size() > i8 || (i5 = em0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((em0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean J3 = J3(em0Var2.b);
            if (J3) {
                qrcVar = null;
            } else {
                oic oicVar = em0Var2.b;
                qrcVar = oicVar == null ? null : oicVar.text;
                if (qrcVar == null) {
                    qrcVar = new fsc();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(em0Var2, arrayList3);
            }
            while (i11 < i7) {
                em0 em0Var3 = (em0) arrayList2.get(i11);
                if (em0Var3.k.size() > i8) {
                    break;
                }
                em0Var = em0Var2;
                int i12 = em0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (em0Var3.d > 0) {
                            qrcVar2 = qrcVar;
                            z2 = true;
                        } else {
                            qrcVar2 = qrcVar;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        ni9 ni9Var2 = ni9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        oic o2 = ni9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        ni9Var = this;
                        i7 = i3;
                        i8 = i4;
                        qrcVar = qrcVar2;
                        em0Var2 = em0Var;
                        arrayList3 = arrayList;
                    } else if (J3(em0Var3.b)) {
                        O2(em0Var3, arrayList3);
                        i11++;
                        em0Var2 = em0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            em0Var = em0Var2;
            qrcVar2 = qrcVar;
            arrayList = arrayList3;
            if (J3 || !arrayList.isEmpty()) {
                ArrayList<oic> arrayList5 = new ArrayList<>();
                if (!J3) {
                    akc akcVar = new akc();
                    akcVar.text = qrcVar2;
                    arrayList5.add(akcVar);
                }
                arrayList5.addAll(arrayList);
                if (arrayList5.isEmpty()) {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                } else if (z) {
                    ykc ykcVar = new ykc();
                    ykcVar.num = op1.o(i10, ".");
                    ykcVar.blocks = arrayList5;
                    ykcVar.checkbox = em0Var.e;
                    ykcVar.checked = em0Var.f;
                    yjcVar.items.add(ykcVar);
                } else {
                    tkc tkcVar = new tkc();
                    tkcVar.blocks = arrayList5;
                    tkcVar.checkbox = em0Var.e;
                    tkcVar.checked = em0Var.f;
                    vjcVar.items.add(tkcVar);
                }
            } else if (z) {
                alc alcVar = new alc();
                alcVar.num = op1.o(i10, ".");
                alcVar.text = qrcVar2;
                alcVar.checkbox = em0Var.e;
                alcVar.checked = em0Var.f;
                yjcVar.items.add(alcVar);
            } else {
                vkc vkcVar = new vkc();
                vkcVar.text = qrcVar2;
                vkcVar.checkbox = em0Var.e;
                vkcVar.checked = em0Var.f;
                vjcVar.items.add(vkcVar);
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!yjcVar.items.isEmpty()) {
                return yjcVar;
            }
        } else if (!vjcVar.items.isEmpty()) {
            return vjcVar;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d1, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o3(nl9 nl9Var, int i, int i2) {
        lqe lqeVar;
        lqe lqeVar2;
        int r = nl9Var.r(i, i2);
        LinkedHashSet linkedHashSet = nl9Var.L;
        pl9 pl9Var = nl9Var.w;
        if (r >= 0) {
            int r2 = (pl9Var.v() && r == pl9Var.k()) ? pl9Var.r() : r;
            if (nl9Var == this.t4 && (lqeVar2 = nl9Var.J) != null && r >= 0 && r2 >= r && r2 < lqeVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        lqe lqeVar3 = nl9Var.J;
                        if (i4 < lqeVar3.c) {
                            if (!linkedHashSet.contains(lqeVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                Q4(nl9Var);
                return true;
            }
            k2(nl9Var);
            lqe lqeVar4 = nl9Var.J;
            if (lqeVar4 != null && r >= 0 && r2 >= r && r2 < lqeVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        lqe lqeVar5 = nl9Var.J;
                        if (i6 < lqeVar5.c) {
                            dlc dlcVar = lqeVar5.d[i5][i6];
                            if (dlcVar != null) {
                                linkedHashSet.add(dlcVar);
                            }
                            i6++;
                        }
                    }
                }
                pl9Var.invalidate();
                nl9Var.v();
            }
            this.v4 = r;
            return true;
        }
        int p = nl9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (pl9Var.u() && p == pl9Var.j()) ? pl9Var.q() : p;
        if (nl9Var == this.t4 && (lqeVar = nl9Var.J) != null && p >= 0 && q >= p && q < lqeVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    lqe lqeVar6 = nl9Var.J;
                    if (i8 < lqeVar6.b) {
                        if (!linkedHashSet.contains(lqeVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            Q4(nl9Var);
            return true;
        }
        k2(nl9Var);
        lqe lqeVar7 = nl9Var.J;
        if (lqeVar7 != null && p >= 0 && q >= p && q < lqeVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    lqe lqeVar8 = nl9Var.J;
                    if (i10 < lqeVar8.b) {
                        dlc dlcVar2 = lqeVar8.d[i10][i9];
                        if (dlcVar2 != null) {
                            linkedHashSet.add(dlcVar2);
                        }
                        i10++;
                    }
                }
            }
            pl9Var.invalidate();
            nl9Var.v();
        }
        this.w4 = p;
        return true;
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof wl9) {
            ((wl9) L4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        xc4.g(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e A[Catch: Exception -> 0x007a, TRY_LEAVE, TryCatch #1 {Exception -> 0x007a, blocks: (B:15:0x005e, B:17:0x006e), top: B:14:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        di9 di9Var = this.y3;
        em0 J4 = J4(di9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(di9Var.s0));
        int i4 = di9Var.r0;
        int i5 = di9Var.u0;
        try {
            if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
                z = true;
            } else {
                if (indexOf > indexOf2) {
                    i3 = i5;
                    i2 = indexOf2;
                } else if (indexOf != indexOf2 || i4 <= i5) {
                    i = i5;
                    i2 = indexOf;
                    indexOf = indexOf2;
                    i3 = i4;
                    HashMap hashMap = this.x3;
                    StringBuilder sb = new StringBuilder();
                    dh2 dh2Var = new dh2((byte) 3);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    j8i.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, dh2Var, false, 0, hashMap);
                    dh2Var.g(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        jj9.a(F2(i2, i7), E2(i2, i7));
                        clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(str != null ? ClipData.newHtmlText("label", charSequence, str) : ClipData.newPlainText("label", charSequence));
                            return;
                        }
                        return;
                    }
                } else {
                    i3 = i5;
                    i2 = indexOf;
                    indexOf = indexOf2;
                }
                i = i4;
                HashMap hashMap2 = this.x3;
                StringBuilder sb2 = new StringBuilder();
                dh2 dh2Var2 = new dh2((byte) 3);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                j8i.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, dh2Var2, false, 0, hashMap2);
                dh2Var2.g(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            xc4.g(e, z);
            return;
        }
        str = null;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.V3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (pm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new hh9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        kg9 editText;
        int length;
        int x;
        int v;
        Editable text;
        di9 di9Var = this.y3;
        if (di9Var != null && di9Var.w() && di9Var.p0 == di9Var.s0) {
            if (Q3()) {
                int i = di9Var.p0;
                int i2 = di9Var.q0;
                if (i2 == di9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (x = s98.x(di9Var.r0, di9Var.u0, (length = editText.length()), 0)) < (v = s98.v(di9Var.r0, di9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && x < v) {
                            for (zi9 zi9Var : (zi9[]) text.getSpans(x, v, zi9.class)) {
                                if (text.getSpanStart(zi9Var) >= v || text.getSpanEnd(zi9Var) <= x) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(di9Var.p0);
                } else if (B3()) {
                    editText = x2(di9Var.p0);
                } else if (L3()) {
                    editText = t4(di9Var.p0);
                } else {
                    wl9 R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                if (editText != null) {
                    text = editText.getText();
                    return text == null ? true : true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if ((r3 instanceof gjc) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            em0 em0Var = (em0) arrayList.get(i);
            if (!wl9.y(em0Var.b).isEmpty()) {
                break;
            }
            if (!I3(em0Var.b)) {
                oic oicVar = em0Var.b;
                if (!(oicVar instanceof ric)) {
                }
            }
            for (x17 x17Var : W3(em0Var)) {
                if (x17Var.b() || x17Var.a()) {
                    break loop0;
                }
            }
            oic oicVar2 = em0Var.b;
            if ((oicVar2 instanceof xjc) && !TextUtils.isEmpty(((xjc) oicVar2).source)) {
                break;
            }
            oic oicVar3 = em0Var.b;
            if (oicVar3 instanceof wjc) {
                int i2 = cj9.Q;
                if (((wjc) oicVar3).geo instanceof fwb) {
                    return true;
                }
            }
            if ((oicVar3 instanceof kkc) && a5((kkc) oicVar3)) {
                break;
            }
            oic oicVar4 = em0Var.b;
            if ((oicVar4 instanceof zic) && !((zic) oicVar4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void p4(int i, int i2) {
        ql9 m;
        View L4 = L4(i);
        if (L4 instanceof nl9) {
            nl9 nl9Var = (nl9) L4;
            if (i2 == 0) {
                nl9Var.w();
                return;
            }
            dlc h = nl9Var.h(i2);
            if (h == null || (m = nl9Var.getGrid().m(h)) == null) {
                return;
            }
            lqe.d(h, m.a.getText());
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((em0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(em0 em0Var) {
        ArrayList arrayList;
        int indexOf;
        if (em0Var == null || (indexOf = (arrayList = this.w3).indexOf(em0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        em0 em0Var2 = (em0) arrayList.get(indexOf);
        if (em0Var2.c == 0) {
            oic oicVar = em0Var2.b;
            if (!(oicVar instanceof akc) && !H3(oicVar) && !(oicVar instanceof dkc) && !(oicVar instanceof ljc) && !s2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((em0) arrayList.get(indexOf - 1)).c < em0Var2.c) {
            return false;
        }
        return u3(indexOf);
    }

    public final boolean r3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = W3((em0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((x17) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(kg9 kg9Var) {
        if (kg9Var == null) {
            return;
        }
        kg9Var.g2 = this.u3;
        kg9Var.setInlineButtonContext(this.q3);
        kg9Var.setInlineButtonClickListener(new rh9(this));
    }

    public final boolean s2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && J3(((em0) arrayList.get(i)).b) && ((em0) arrayList.get(i - 1)).c >= 1;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof wl9) {
                wl9 wl9Var = (wl9) childAt;
                wl9Var.f.m();
                wl9Var.h.m();
            } else if (childAt instanceof nl9) {
                nl9 nl9Var = (nl9) childAt;
                pl9 pl9Var = nl9Var.w;
                nl9Var.r.m();
                for (int i2 = 0; i2 < pl9Var.getChildCount(); i2++) {
                    View childAt2 = pl9Var.getChildAt(i2);
                    if (childAt2 instanceof ql9) {
                        ((ql9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof tf9) {
                ((tf9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof zf9) {
                ((zf9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof wl9) || (layout = ((wl9) L4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.u3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.c4 = z;
    }

    public void setFileRefParentObject(n57 n57Var) {
        this.t3 = n57Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, n8i.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((em0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((em0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        di9 di9Var = this.y3;
        if (di9Var != null) {
            if (z) {
                di9Var.e(false);
            } else {
                pm.r(di9Var.m0);
                di9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final kg9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof wl9) {
            return ((wl9) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(em0 em0Var) {
        ArrayList arrayList;
        int indexOf;
        return em0Var != null && (indexOf = (arrayList = this.w3).indexOf(em0Var)) >= 0 && em0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((em0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean u3(int i) {
        return ((em0) this.w3.get(i)).c + 1 <= rd7.w1(this.q3).r4.p0.f() + (-6);
    }

    public final boolean v2() {
        gh9 gh9Var = this.U3;
        if (gh9Var != null) {
            return gh9Var.e || !gh9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                em0 em0Var = (em0) arrayList.get(i);
                if (z) {
                    if (em0Var.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (em0Var.c == 0) {
                    oic oicVar = em0Var.b;
                    boolean z3 = (oicVar instanceof akc) || H3(oicVar) || (oicVar instanceof dkc) || (oicVar instanceof ljc);
                    if ((z3 || s2(i)) && u3(i)) {
                        em0 em0Var2 = i > 0 ? (em0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            em0Var.c = em0Var2.c;
                            em0Var.d = em0Var2.d > 0 ? 1 : 0;
                            em0Var.e = false;
                            em0Var.f = false;
                            return true;
                        }
                        em0Var.c = 1;
                        if (em0Var2 != null && em0Var2.d > 0) {
                            i2 = 1;
                        }
                        em0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((em0) arrayList.get(i - 1)).c >= em0Var.c)) && u3(i)) {
                    em0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(em0 em0Var, x17 x17Var) {
        mi9 mi9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (x17Var != null) {
            oj9 oj9Var = (oj9) identityHashMap2.remove(x17Var);
            if (oj9Var != null) {
                oj9Var.b();
            }
            kj9 kj9Var = (kj9) identityHashMap.remove(x17Var);
            if (kj9Var != null) {
                kj9Var.a();
            }
            gh9 gh9Var = this.U3;
            if (gh9Var != null) {
                gh9Var.d();
            }
            A4(em0Var, x17Var);
            gh9 gh9Var2 = this.U3;
            if (gh9Var2 != null) {
                gh9Var2.h();
            }
            mi9Var.onContentChanged();
            return;
        }
        for (x17 x17Var2 : W3(em0Var)) {
            oj9 oj9Var2 = (oj9) identityHashMap2.remove(x17Var2);
            if (oj9Var2 != null) {
                oj9Var2.b();
            }
            kj9 kj9Var2 = (kj9) identityHashMap.remove(x17Var2);
            if (kj9Var2 != null) {
                kj9Var2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(em0Var);
        if (indexOf >= 0) {
            gh9 gh9Var3 = this.U3;
            if (gh9Var3 != null) {
                gh9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            gh9 gh9Var4 = this.U3;
            if (gh9Var4 != null) {
                gh9Var4.h();
            }
        }
        mi9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        em0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i != i2) {
                w4(i, i2, z);
                return;
            }
            I2 = (em0) this.w3.get(i);
        } else {
            I2 = I2();
        }
        if (I2 != null) {
            e4(I2, z);
        }
    }

    public final boolean w4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size()) {
                gh9 gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (v3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    em0 em0Var = (em0) arrayList.get(i);
                    if (em0Var.c >= 1 && (i == 0 || ((em0) arrayList.get(i - 1)).c < em0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (v3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    C4();
                    if (findFocus() instanceof kg9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    gh9 gh9Var2 = this.U3;
                    if (gh9Var2 != null) {
                        gh9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final kg9 x2(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof tf9) {
            return ((tf9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(em0 em0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = em0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.x3.containsKey(l))) {
                em0 em0Var2 = new em0(new akc(), 0, 0);
                em0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    em0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = gl9.b;
                zef M = zef.M(gl9.class);
                M.H = em0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(em0Var2);
            }
        }
    }

    public final void x4(em0 em0Var) {
        View L1 = L1(em0Var);
        if (L1 instanceof ij9) {
            ij9 ij9Var = (ij9) L1;
            ArrayList arrayList = ij9Var.H;
            if (ij9Var.a != null) {
                ij9Var.p();
                if (ij9Var.d0 >= arrayList.size()) {
                    ij9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                ij9Var.q(false);
                ij9Var.requestLayout();
                ij9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        em0 em0Var;
        int i2;
        ArrayList arrayList = this.w3;
        em0 em0Var2 = (em0) arrayList.get(i);
        int i3 = em0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        em0Var2.c = i4;
        if (i4 == 0) {
            em0Var2.d = 0;
            em0Var2.e = false;
            em0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (em0Var = (em0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                em0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3() {
        gh9 gh9Var;
        gh9 gh9Var2 = this.U3;
        if (gh9Var2 != null) {
            gh9Var2.d();
        }
        ejc ejcVar = new ejc();
        ejcVar.open = true;
        ejcVar.title = new fsc();
        em0 em0Var = new em0(ejcVar, 0, 0);
        em0 em0Var2 = new em0(new akc(), 0, 0);
        em0 em0Var3 = new em0(new akc(), 0, 0);
        em0Var3.i = true;
        em0 V2 = V2();
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (V2 != null) {
            oic oicVar = V2.b;
            if ((oicVar instanceof akc) && V2.g == null && !V2.i && wl9.y(oicVar).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, em0Var3);
                arrayList.add(indexOf, em0Var2);
                arrayList.add(indexOf, em0Var);
                this.j3.O(false);
                gh9Var = this.U3;
                if (gh9Var != null) {
                    gh9Var.h();
                }
                post(new mh9(this, em0Var, (byte) 18));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, em0Var3);
        arrayList.add(indexOf, em0Var2);
        arrayList.add(indexOf, em0Var);
        this.j3.O(false);
        gh9Var = this.U3;
        if (gh9Var != null) {
        }
        post(new mh9(this, em0Var, (byte) 18));
    }

    public final void y4() {
        post(new f72(this, (byte) 3));
    }

    public final wl9 z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof wl9) {
            return (wl9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z3(em0 em0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = em0Var.k;
        em0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = V2 != null ? arrayList2.indexOf(V2) : -1;
        if (indexOf3 < 0 || !(V2.b instanceof vic)) {
            z = false;
        } else {
            long a = xf9.a();
            qrc qrcVar = ((vic) V2.b).caption_text;
            if (qrcVar != null && !(qrcVar instanceof fsc)) {
                this.x3.put(Long.valueOf(a), qrcVar);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new akc();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !V2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(V2.k);
        }
        if (indexOf3 >= 0) {
            oic oicVar = V2.b;
            if ((oicVar instanceof akc) && V2.g == null && wl9.y(oicVar).isEmpty()) {
                arrayList2.set(indexOf3, em0Var);
                this.n4 = em0Var;
                indexOf = arrayList2.indexOf(em0Var);
                if (indexOf < arrayList2.size() - 1 || J3(((em0) arrayList2.get(indexOf + 1)).b)) {
                    em0 em0Var2 = new em0(new akc(), 0, 0);
                    if (z2) {
                        em0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, em0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(em0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || J3(((em0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new mh9(this, (em0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, em0Var);
        } else {
            arrayList2.add(em0Var);
        }
        this.n4 = em0Var;
        indexOf = arrayList2.indexOf(em0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        em0 em0Var22 = new em0(new akc(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, em0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(em0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            em0 em0Var = (em0) arrayList.get(max);
            if (em0Var.c > 0) {
                View L1 = L1(em0Var);
                if (L1 instanceof wl9) {
                    ((wl9) L1).F();
                }
            }
        }
    }
}
