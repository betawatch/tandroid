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
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class om9 extends pgf {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public pf9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public v72 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public kmc O3;
    public kmc P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public dl9 U3;
    public int V3;
    public gk9 W3;
    public final x72 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public hm0 d4;
    public boolean e4;
    public final gm9 f4;
    public final ol9 g4;
    public final hm9 h4;
    public final im9 i4;
    public final jm9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public hm0 m4;
    public hm0 n4;
    public final km9 o4;
    public final ul9 p4;
    public final int q3;
    public final vl9 q4;
    public final wue r3;
    public final wl9 r4;
    public final mm9 s3;
    public final xl9 s4;
    public z77 t3;
    public tp9 t4;
    public boolean u3;
    public wx5 u4;
    public trc v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final pl9 x4;
    public final cm9 y3;
    public final yl9 y4;
    public final lte z3;
    public final g88 z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public om9(Context context, int i, wue wueVar, mm9 mm9Var) {
        super(context, i, 0, false, new un8(r2, (byte) 14), new s09(r2, r12), null, wueVar);
        byte b = 13;
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new x72(this, (byte) 3);
        this.c4 = true;
        this.f4 = new gm9(this);
        this.g4 = new ol9(this);
        this.h4 = new hm9(this);
        this.i4 = new im9(this);
        this.j4 = new jm9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new km9(this);
        this.p4 = new ul9(this);
        this.q4 = new vl9(this);
        this.r4 = new wl9(this);
        this.s4 = new xl9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new pl9(this);
        this.y4 = new yl9(this);
        g88 g88Var = new g88(this, (byte) 16);
        this.z4 = g88Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        om9[] om9VarArr = {this};
        this.q3 = i;
        this.r3 = wueVar;
        this.s3 = mm9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new un8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        cm9 cm9Var = new cm9(this, mm9Var);
        this.y3 = cm9Var;
        cm9Var.Q(this);
        cm9Var.z0 = this.i3;
        lte m = cm9Var.m(context);
        this.z3 = m;
        pm.F2(m);
        cm9Var.D = new em9(this, mm9Var);
        l(new ak1(this, mm9Var, b));
        this.U3 = new dl9(g88Var);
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

    public static boolean C3(hm0 hm0Var) {
        return hm0Var != null && (hm0Var.b instanceof mkc);
    }

    public static boolean E3(wjc wjcVar) {
        return ((wjcVar instanceof dkc) || (wjcVar instanceof ekc) || (wjcVar instanceof mlc) || J3(wjcVar) || (wjcVar instanceof mkc) || !cq9.y(wjcVar).isEmpty()) ? false : true;
    }

    public static boolean F3(wjc wjcVar) {
        return (J3(wjcVar) || (wjcVar instanceof mkc)) ? false : true;
    }

    public static boolean G3(wjc wjcVar) {
        return (wjcVar instanceof jkc) || (wjcVar instanceof olc);
    }

    public static boolean H3(wjc wjcVar) {
        return (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc);
    }

    public static boolean I3(wjc wjcVar) {
        return (wjcVar instanceof jlc) || (wjcVar instanceof wlc) || G3(wjcVar);
    }

    public static boolean J3(wjc wjcVar) {
        return (wjcVar instanceof nkc) || (wjcVar instanceof jlc) || (wjcVar instanceof wlc) || (wjcVar instanceof jkc) || (wjcVar instanceof olc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc) || (wjcVar instanceof flc) || (wjcVar instanceof elc) || (wjcVar instanceof slc) || (wjcVar instanceof hkc) || (wjcVar instanceof dlc) || (wjcVar instanceof glc);
    }

    public static boolean K3(hm0 hm0Var) {
        return hm0Var != null && !hm0Var.i && !C3(hm0Var) && (hm0Var.b instanceof ilc) && hm0Var.c == 0 && hm0Var.d == 0 && !hm0Var.e && hm0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O2(hm0 hm0Var, ArrayList arrayList) {
        TLRPC.Document document;
        jkc jkcVar;
        wjc wjcVar = hm0Var.b;
        if (wjcVar instanceof nkc) {
            arrayList.add(wjcVar);
            return;
        }
        if (wjcVar instanceof jlc) {
            f47 f47Var = hm0Var.g;
            if (f47Var == null || !f47Var.b()) {
                return;
            }
            wjc wjcVar2 = hm0Var.b;
            if (((jlc) wjcVar2).photo_id != 0) {
                if (wjcVar2.caption == null) {
                    wjcVar2.caption = new ylc();
                    hm0Var.b.caption.text = new isc();
                    hm0Var.b.caption.credit = new isc();
                }
                arrayList.add(hm0Var.b);
                return;
            }
            return;
        }
        if (wjcVar instanceof wlc) {
            f47 f47Var2 = hm0Var.g;
            if (f47Var2 == null || !f47Var2.b()) {
                return;
            }
            wjc wjcVar3 = hm0Var.b;
            if (((wlc) wjcVar3).video_id != 0) {
                if (wjcVar3.caption == null) {
                    wjcVar3.caption = new ylc();
                    hm0Var.b.caption.text = new isc();
                    hm0Var.b.caption.credit = new isc();
                }
                arrayList.add(hm0Var.b);
                return;
            }
            return;
        }
        boolean G3 = G3(wjcVar);
        wjc wjcVar4 = hm0Var.b;
        if (G3) {
            ArrayList l3 = l3(wjcVar4);
            List W3 = W3(hm0Var);
            ArrayList<wjc> arrayList2 = new ArrayList<>();
            for (int i = 0; l3 != null && i < l3.size() && i < W3.size(); i++) {
                wjc wjcVar5 = (wjc) l3.get(i);
                if (((f47) W3.get(i)).b()) {
                    if ((wjcVar5 instanceof jlc ? ((jlc) wjcVar5).photo_id : wjcVar5 instanceof wlc ? ((wlc) wjcVar5).video_id : 0L) != 0) {
                        gk4.p(wjcVar5);
                        arrayList2.add(wjcVar5);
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
            if (hm0Var.b instanceof olc) {
                olc olcVar = new olc();
                olcVar.items = arrayList2;
                olcVar.caption = hm0Var.b.caption;
                jkcVar = olcVar;
            } else {
                jkc jkcVar2 = new jkc();
                jkcVar2.items = arrayList2;
                jkcVar2.caption = hm0Var.b.caption;
                jkcVar = jkcVar2;
            }
            gk4.p(jkcVar);
            arrayList.add(jkcVar);
            return;
        }
        if (wjcVar4 instanceof zjc) {
            f47 f47Var3 = hm0Var.g;
            if (f47Var3 == null || !f47Var3.b()) {
                return;
            }
            wjc wjcVar6 = hm0Var.b;
            if (((zjc) wjcVar6).audio_id != 0) {
                if (wjcVar6.caption == null) {
                    wjcVar6.caption = new ylc();
                    hm0Var.b.caption.text = new isc();
                    hm0Var.b.caption.credit = new isc();
                }
                arrayList.add(hm0Var.b);
                return;
            }
            return;
        }
        if (wjcVar4 instanceof okc) {
            f47 f47Var4 = hm0Var.g;
            if (f47Var4 != null && (document = f47Var4.h) != null) {
                ((okc) wjcVar4).document_id = document.id;
            }
            if (f47Var4 == null || !f47Var4.b()) {
                return;
            }
            wjc wjcVar7 = hm0Var.b;
            if (((okc) wjcVar7).document_id != 0) {
                gk4.p(wjcVar7);
                arrayList.add(hm0Var.b);
                return;
            }
            return;
        }
        if (wjcVar4 instanceof elc) {
            elc elcVar = (elc) wjcVar4;
            int i2 = fn9.Q;
            if (elcVar.geo instanceof nyb) {
                if (elcVar.caption == null) {
                    ylc ylcVar = new ylc();
                    elcVar.caption = ylcVar;
                    ylcVar.text = new isc();
                    elcVar.caption.credit = new isc();
                }
                arrayList.add(elcVar);
                return;
            }
            return;
        }
        if (wjcVar4 instanceof flc) {
            if (TextUtils.isEmpty(((flc) wjcVar4).source)) {
                return;
            }
            arrayList.add(hm0Var.b);
            return;
        }
        if (!(wjcVar4 instanceof slc)) {
            if (!(wjcVar4 instanceof hkc)) {
                arrayList.add(wjcVar4);
                return;
            }
            hkc hkcVar = (hkc) wjcVar4;
            ArrayList<TL_keyboard.PageButton> arrayList3 = hkcVar.buttons;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                return;
            }
            arrayList.add(hkcVar);
            return;
        }
        slc slcVar = (slc) wjcVar4;
        if (slcVar.title == null) {
            slcVar.title = new isc();
        }
        if (slcVar.rows != null) {
            for (int i3 = 0; i3 < slcVar.rows.size(); i3++) {
                lmc lmcVar = slcVar.rows.get(i3);
                if (lmcVar.cells != null) {
                    for (int i4 = 0; i4 < lmcVar.cells.size(); i4++) {
                        kmc kmcVar = lmcVar.cells.get(i4);
                        if (kmcVar.text == null) {
                            gqe.c(kmcVar, "");
                        } else {
                            kmcVar.flags |= 128;
                        }
                        int i5 = kmcVar.colspan;
                        int i6 = kmcVar.flags;
                        int i7 = i5 > 1 ? i6 | 2 : i6 & (-3);
                        kmcVar.flags = i7;
                        kmcVar.flags = kmcVar.rowspan > 1 ? i7 | 4 : i7 & (-5);
                    }
                }
            }
        }
        if (a5(slcVar)) {
            arrayList.add(slcVar);
        }
    }

    public static boolean P2(wjc wjcVar) {
        return (wjcVar instanceof llc) || (wjcVar instanceof dkc) || (wjcVar instanceof mlc);
    }

    public static void Q2(wjc wjcVar) {
        if (wjcVar != null) {
            if (wjcVar.text == null) {
                wjcVar.text = new isc();
            }
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (llcVar.language == null) {
                    llcVar.language = "";
                    return;
                }
            }
            if (wjcVar instanceof dkc) {
                dkc dkcVar = (dkc) wjcVar;
                if (dkcVar.caption_text == null) {
                    dkcVar.caption_text = new isc();
                    return;
                }
            }
            if (wjcVar instanceof mlc) {
                mlc mlcVar = (mlc) wjcVar;
                if (mlcVar.caption_text == null) {
                    mlcVar.caption_text = new isc();
                }
            }
        }
    }

    public static void S2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                wjc wjcVar = (wjc) arrayList2.get(i3);
                if ((wjcVar instanceof dlc) || (wjcVar instanceof glc)) {
                    if (!z4) {
                        X1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    T2(arrayList, wjcVar, i + 1);
                } else if (z4) {
                    arrayList.add(new hm0(wjcVar, i, z ? 1 : 0));
                } else {
                    if (wjcVar instanceof ilc) {
                        X1(arrayList, ((ilc) wjcVar).text, i, i2, z2, z3);
                    } else {
                        hm0 hm0Var = new hm0(wjcVar, i, i2);
                        hm0Var.e = z2;
                        hm0Var.f = z3;
                        arrayList.add(hm0Var);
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

    public static wjc S3(hm0 hm0Var, f47 f47Var) {
        boolean G3 = G3(hm0Var.b);
        wjc wjcVar = hm0Var.b;
        if (!G3) {
            return wjcVar;
        }
        ArrayList l3 = l3(wjcVar);
        ArrayList arrayList = hm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(f47Var) : -1;
        if (indexOf < 0 || l3 == null || indexOf >= l3.size()) {
            return null;
        }
        return (wjc) l3.get(indexOf);
    }

    public static void T2(ArrayList arrayList, wjc wjcVar, int i) {
        int i2 = 0;
        if (!(wjcVar instanceof glc)) {
            ArrayList<zlc> arrayList2 = ((dlc) wjcVar).items;
            int size = arrayList2.size();
            while (i2 < size) {
                zlc zlcVar = arrayList2.get(i2);
                i2++;
                zlc zlcVar2 = zlcVar;
                if (zlcVar2 instanceof cmc) {
                    X1(arrayList, ((cmc) zlcVar2).text, i, 0, zlcVar2.checkbox, zlcVar2.checked);
                } else if (zlcVar2 instanceof amc) {
                    S2(arrayList, ((amc) zlcVar2).blocks, i, false, 0, zlcVar2.checkbox, zlcVar2.checked);
                }
            }
            return;
        }
        ArrayList<emc> arrayList3 = ((glc) wjcVar).items;
        int size2 = arrayList3.size();
        int i3 = 1;
        while (i2 < size2) {
            emc emcVar = arrayList3.get(i2);
            i2++;
            emc emcVar2 = emcVar;
            if (emcVar2 instanceof hmc) {
                X1(arrayList, ((hmc) emcVar2).text, i, i3, emcVar2.checkbox, emcVar2.checked);
            } else if (emcVar2 instanceof fmc) {
                int i4 = i3;
                S2(arrayList, ((fmc) emcVar2).blocks, i, true, i4, emcVar2.checkbox, emcVar2.checked);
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
    public static void T3(om9[] om9VarArr, ArrayList arrayList, kgf kgfVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        om9 om9Var = om9VarArr[0];
        if (om9Var != null) {
            ArrayList arrayList3 = om9Var.w3;
            om9Var.e2();
            ArrayList arrayList4 = om9Var.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                hm0 hm0Var = (hm0) arrayList3.get(i4);
                boolean z3 = hm0Var.i;
                ArrayList arrayList5 = hm0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new f11((byte) 1));
                    }
                    if (hm0Var.b instanceof ilc) {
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
            hm0 hm0Var2 = null;
            while (i8 < arrayList3.size()) {
                hm0 hm0Var3 = (hm0) arrayList3.get(i8);
                boolean z5 = hm0Var3.i;
                ArrayList arrayList7 = hm0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        of4.w(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                kgfVar.L();
                                i9 = 0;
                            }
                            int i12 = wj9.b;
                            aff M = aff.M(wj9.class);
                            M.H = hm0Var3;
                            arrayList.add(M);
                            arrayList4.add(hm0Var3);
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
                    if (C3(hm0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((mkc) hm0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    kgfVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                kgfVar.M();
                                i9 = i;
                            }
                            xl9 xl9Var = om9Var.s4;
                            int i14 = uj9.b;
                            aff M2 = aff.M(uj9.class);
                            M2.H = hm0Var3;
                            M2.I = xl9Var;
                            arrayList.add(M2);
                            arrayList4.add(hm0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(hm0Var3);
                    } else if (i13 == 0) {
                        if (hm0Var2 != null) {
                            ArrayList arrayList8 = hm0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || om9Var.x3.containsKey(l)) {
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
                        if (hm0Var2 != null) {
                            om9Var.x3(hm0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                kgfVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            kgfVar.L();
                            i9 = 0;
                        }
                        wjc wjcVar = hm0Var3.b;
                        if (wjcVar instanceof nkc) {
                            ol9 ol9Var = om9Var.g4;
                            int i17 = yj9.b;
                            aff M3 = aff.M(yj9.class);
                            M3.H = hm0Var3;
                            M3.I = ol9Var;
                            arrayList.add(M3);
                        } else if (I3(wjcVar)) {
                            hm9 hm9Var = om9Var.h4;
                            int i18 = kn9.b;
                            aff M4 = aff.M(kn9.class);
                            M4.d = (int) hm0Var3.a;
                            M4.H = hm0Var3;
                            M4.I = hm9Var;
                            arrayList.add(M4);
                        } else {
                            wjc wjcVar2 = hm0Var3.b;
                            if (wjcVar2 instanceof zjc) {
                                im9 im9Var = om9Var.i4;
                                int i19 = ej9.b;
                                aff M5 = aff.M(ej9.class);
                                M5.H = hm0Var3;
                                M5.I = im9Var;
                                arrayList.add(M5);
                            } else if (wjcVar2 instanceof okc) {
                                jm9 jm9Var = om9Var.j4;
                                int i20 = ak9.b;
                                aff M6 = aff.M(ak9.class);
                                M6.H = hm0Var3;
                                M6.I = jm9Var;
                                arrayList.add(M6);
                            } else if (wjcVar2 instanceof elc) {
                                km9 km9Var = om9Var.o4;
                                int i21 = en9.b;
                                aff M7 = aff.M(en9.class);
                                M7.H = hm0Var3;
                                M7.I = km9Var;
                                arrayList.add(M7);
                            } else if (wjcVar2 instanceof flc) {
                                ul9 ul9Var = om9Var.p4;
                                int i22 = gn9.b;
                                aff M8 = aff.M(gn9.class);
                                M8.H = hm0Var3;
                                M8.I = ul9Var;
                                arrayList.add(M8);
                            } else if (wjcVar2 instanceof slc) {
                                wl9 wl9Var = om9Var.r4;
                                int i23 = rp9.b;
                                aff M9 = aff.M(rp9.class);
                                M9.H = hm0Var3;
                                M9.I = wl9Var;
                                arrayList.add(M9);
                            } else if (wjcVar2 instanceof hkc) {
                                gm9 gm9Var = om9Var.f4;
                                int i24 = mj9.b;
                                aff M10 = aff.M(mj9.class);
                                M10.H = hm0Var3;
                                M10.I = gm9Var;
                                arrayList.add(M10);
                            } else {
                                hm0Var3.p = i8 == 0;
                                hm0Var3.q = z && (wjcVar2 instanceof ilc);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (hm0Var3.b instanceof ilc) && (((hm0) arrayList3.get(0)).b instanceof wkc)) {
                                        z2 = true;
                                        yl9 yl9Var = om9Var.y4;
                                        int i25 = bq9.b;
                                        aff M11 = aff.M(bq9.class);
                                        M11.H = hm0Var3;
                                        M11.I = yl9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(hm0Var3);
                                        hm0Var2 = hm0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                yl9 yl9Var2 = om9Var.y4;
                                int i252 = bq9.b;
                                aff M112 = aff.M(bq9.class);
                                M112.H = hm0Var3;
                                M112.I = yl9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(hm0Var3);
                                hm0Var2 = hm0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(hm0Var3);
                        hm0Var2 = hm0Var3;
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
                kgfVar.L();
            }
            if (hm0Var2 != null) {
                om9Var.x3(hm0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                hm0 hm0Var4 = (hm0) arrayList4.get(i27);
                hm0Var4.n = false;
                hm0Var4.o = false;
                hm0Var4.l = 0;
                hm0Var4.m = 0;
                int size2 = hm0Var4.k.size();
                if (size2 != 0) {
                    hm0 hm0Var5 = i27 > 0 ? (hm0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    hm0 hm0Var6 = i28 < arrayList4.size() ? (hm0) arrayList4.get(i28) : null;
                    hm0Var4.l = size2 - v4(hm0Var4, hm0Var5);
                    int v4 = size2 - v4(hm0Var4, hm0Var6);
                    hm0Var4.m = v4;
                    hm0Var4.n = hm0Var4.l > 0 ? i26 : 0;
                    hm0Var4.o = v4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List W3(hm0 hm0Var) {
        if (hm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(hm0Var.b)) {
            ArrayList arrayList = hm0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        f47 f47Var = hm0Var.g;
        return f47Var != null ? Collections.singletonList(f47Var) : Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, urc urcVar, int i, int i2, boolean z, boolean z2) {
        ilc ilcVar = new ilc();
        if (urcVar == null) {
            urcVar = new isc();
        }
        ilcVar.text = urcVar;
        hm0 hm0Var = new hm0(ilcVar, i, i2);
        hm0Var.e = z;
        hm0Var.f = z2;
        arrayList.add(hm0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gk9 X3(View view) {
        if (view instanceof cq9) {
            return ((cq9) view).getEditText();
        }
        if (view instanceof qj9) {
            return ((qj9) view).getCaptionEditText();
        }
        if (view instanceof vj9) {
            return ((vj9) view).getEditText();
        }
        return null;
    }

    public static wjc Y3(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return new wkc();
        }
        if (wjcVar instanceof xkc) {
            return new xkc();
        }
        if (wjcVar instanceof ykc) {
            return new ykc();
        }
        if (wjcVar instanceof zkc) {
            return new zkc();
        }
        if (wjcVar instanceof alc) {
            return new alc();
        }
        if (wjcVar instanceof blc) {
            return new blc();
        }
        if (wjcVar instanceof dkc) {
            return new dkc();
        }
        if (wjcVar instanceof mlc) {
            return new mlc();
        }
        if (!(wjcVar instanceof llc)) {
            return wjcVar instanceof tkc ? new tkc() : new ilc();
        }
        llc llcVar = new llc();
        llcVar.language = ((llc) wjcVar).language;
        return llcVar;
    }

    public static tp9 Z2(gk9 gk9Var) {
        for (ViewParent parent = gk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tp9) {
                return (tp9) parent;
            }
        }
        return null;
    }

    public static f47 Z3(ds6 ds6Var, String str) {
        f47 f47Var = new f47();
        f47Var.b = ds6Var.b;
        f47Var.e = str;
        f47Var.j = ds6Var.F;
        f47Var.k = ds6Var.G;
        String str2 = ds6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        f47Var.l = z ? 0 : ds6Var.J;
        f47Var.m = z ? 0 : ds6Var.K;
        f47Var.a = (byte) 1;
        f47Var.f = 0.0f;
        return f47Var;
    }

    public static boolean a5(slc slcVar) {
        urc urcVar = slcVar.title;
        if (urcVar != null && !TextUtils.isEmpty(eq9.l(urcVar))) {
            return true;
        }
        if (slcVar.rows == null) {
            return false;
        }
        for (int i = 0; i < slcVar.rows.size(); i++) {
            lmc lmcVar = slcVar.rows.get(i);
            for (int i2 = 0; i2 < lmcVar.cells.size(); i2++) {
                if (!gqe.g(lmcVar.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b3(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        urc urcVar;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if ((wjcVar instanceof dlc) || (wjcVar instanceof glc)) {
                    T2(arrayList, wjcVar, 1);
                } else if (wjcVar instanceof mkc) {
                    mkc mkcVar = (mkc) wjcVar;
                    if (mkcVar.title == null) {
                        mkcVar.title = new isc();
                    }
                    arrayList.add(new hm0(mkcVar, 0, 0));
                    int size2 = arrayList.size();
                    b3(arrayList, mkcVar.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new hm0(new ilc(), 0, 0));
                    }
                    hm0 hm0Var = new hm0(new ilc(), 0, 0);
                    hm0Var.i = true;
                    arrayList.add(hm0Var);
                } else if (wjcVar instanceof ekc) {
                    ekc ekcVar = (ekc) wjcVar;
                    long a = tj9.a();
                    b3(arrayList, ekcVar.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((hm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (urcVar = ekcVar.caption_text) != null && !(urcVar instanceof isc)) {
                        map.put(Long.valueOf(a), ekcVar.caption_text);
                    }
                } else {
                    arrayList.add(new hm0(wjcVar, 0, 0));
                }
            }
        }
    }

    public static FrameLayout b5(tp9 tp9Var, boolean z) {
        wp9 m;
        gqe model = tp9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            kmc kmcVar = null;
            for (kmc kmcVar2 : tp9Var.getSelectedCells()) {
                int a = model.a(kmcVar2);
                int o = z ? (gqe.o(kmcVar2) + model.b(kmcVar2)) - 1 : model.b(kmcVar2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    kmcVar = kmcVar2;
                    i = a;
                    i2 = o;
                }
            }
            if (kmcVar != null && (m = tp9Var.getGrid().m(kmcVar)) != null) {
                return m;
            }
        }
        return tp9Var;
    }

    public static ArrayList c3(trc trcVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, trcVar.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList l3(wjc wjcVar) {
        if (wjcVar instanceof jkc) {
            return ((jkc) wjcVar).items;
        }
        if (wjcVar instanceof olc) {
            return ((olc) wjcVar).items;
        }
        return null;
    }

    public static int[] n5(tp9 tp9Var) {
        gqe gqeVar = tp9Var.J;
        for (int size = gqeVar != null ? gqeVar.g.size() : 0; size >= 0; size--) {
            gk9 n = tp9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean q3(wjc wjcVar) {
        return (wjcVar instanceof elc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc) || I3(wjcVar);
    }

    public static boolean q4(gk9 gk9Var, float f, float f2) {
        if (gk9Var != null && gk9Var.getVisibility() == 0) {
            gk9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= gk9Var.getWidth() && f4 <= gk9Var.getHeight()) {
                int offsetForPosition = gk9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                gk9Var.Q();
                gk9Var.setSelection(Math.max(0, Math.min(offsetForPosition, gk9Var.length())));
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
            if (childAt instanceof cq9) {
                ((cq9) childAt).setLocked(z);
            } else if (childAt instanceof tp9) {
                ((tp9) childAt).setLocked(z);
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).setLocked(z);
            } else if (childAt instanceof zj9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, hm0 hm0Var, boolean z) {
        if (hm0Var == null) {
            return pm.M(2.0f);
        }
        return dd8.x(16.0f, Math.max(0, i - (hm0Var.k.size() - (z ? hm0Var.l : hm0Var.m))), pm.M(2.0f));
    }

    public static int v4(hm0 hm0Var, hm0 hm0Var2) {
        ArrayList arrayList = hm0Var.k;
        int i = 0;
        if (hm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = hm0Var2.k;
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
        this.U3 = new dl9(this.z4);
        K4();
        this.U3.j();
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.d0();
        }
    }

    public final void A4(hm0 hm0Var, f47 f47Var) {
        if (hm0Var == null) {
            return;
        }
        if (!G3(hm0Var.b)) {
            B4(hm0Var);
            return;
        }
        ArrayList l3 = l3(hm0Var.b);
        ArrayList arrayList = hm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(f47Var) : -1;
        if (indexOf >= 0) {
            hm0Var.h.remove(indexOf);
            if (l3 != null && indexOf < l3.size()) {
                l3.remove(indexOf);
            }
        }
        if (hm0Var.h.isEmpty()) {
            B4(hm0Var);
            return;
        }
        int size = hm0Var.h.size();
        kgf kgfVar = this.j3;
        if (size != 1) {
            kgfVar.O(true);
            x4(hm0Var);
            return;
        }
        ylc ylcVar = hm0Var.b.caption;
        wjc wjcVar = (wjc) l3.get(0);
        hm0Var.b = wjcVar;
        wjcVar.caption = ylcVar;
        hm0Var.g = (f47) hm0Var.h.get(0);
        hm0Var.h = null;
        kgfVar.O(true);
        x4(hm0Var);
    }

    public final boolean B3() {
        int i;
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w() || (i = cm9Var.p0) != cm9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return L4(i) instanceof qj9;
    }

    public final void B4(hm0 hm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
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
            hm0 hm0Var = (hm0) arrayList.get(i);
            boolean z = hm0Var.i;
            ArrayList arrayList2 = hm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new f11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            hm0 hm0Var2 = (hm0) arrayList.get(i3);
            ArrayList arrayList3 = hm0Var2.k;
            if (arrayList3.size() == 1 && (hm0Var2.b instanceof ilc)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    dkc dkcVar = new dkc();
                    urc urcVar = hm0Var2.b.text;
                    if (urcVar == null) {
                        urcVar = new isc();
                    }
                    dkcVar.text = urcVar;
                    urc urcVar2 = (urc) this.x3.remove(l);
                    if (urcVar2 == null) {
                        urcVar2 = new isc();
                    }
                    dkcVar.caption_text = urcVar2;
                    hm0Var2.b = dkcVar;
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
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (hm0Var.c > 0 && hm0Var.d > 0 && !J3(hm0Var.b)) {
                int i2 = hm0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    hm0 hm0Var2 = (hm0) arrayList.get(i4);
                    int i5 = hm0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !J3(hm0Var2.b)) {
                        if (hm0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                hm0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        f47 f47Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            hm0 hm0Var = (hm0) arrayList2.get(i);
            if ((hm0Var.b instanceof okc) && (f47Var = hm0Var.g) != null && f47Var.b() && (document2 = hm0Var.g.h) != null) {
                ((okc) hm0Var.b).document_id = document2.id;
            }
            for (f47 f47Var2 : W3(hm0Var)) {
                if (f47Var2.b() && (document = f47Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(f47Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean D3() {
        int i;
        cm9 cm9Var = this.y3;
        return cm9Var != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0 && C3(J4(i));
    }

    public final void D4(String str) {
        cm9 cm9Var = this.y3;
        b2(cm9Var.p0, cm9Var.r0, cm9Var.s0, cm9Var.u0, str.split("\n", -1));
    }

    public final ArrayList E2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                if (f47Var.b() && (document = f47Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(f47Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final f47 E4(wjc wjcVar) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (wjcVar instanceof zjc) {
            TLRPC.Document X2 = X2(((zjc) wjcVar).audio_id);
            if (X2 != null) {
                f47 f47Var = new f47();
                f47Var.c = true;
                f47Var.a = (byte) 2;
                f47Var.h = X2;
                f47Var.i = X2;
                return f47Var;
            }
        } else if (wjcVar instanceof okc) {
            TLRPC.Document X22 = X2(((okc) wjcVar).document_id);
            if (X22 != null) {
                f47 f47Var2 = new f47();
                f47Var2.d = true;
                f47Var2.a = (byte) 2;
                f47Var2.h = X22;
                return f47Var2;
            }
        } else {
            if (wjcVar instanceof wlc) {
                wlc wlcVar = (wlc) wjcVar;
                TLRPC.Document X23 = X2(wlcVar.video_id);
                if (X23 != null) {
                    f47 f47Var3 = new f47();
                    f47Var3.b = true;
                    f47Var3.a = (byte) 2;
                    f47Var3.h = X23;
                    f47Var3.n = wlcVar.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof qvb) {
                            qvb qvbVar = (qvb) X23.attributes.get(i);
                            f47Var3.j = qvbVar.w;
                            f47Var3.k = qvbVar.h;
                            return f47Var3;
                        }
                    }
                    return f47Var3;
                }
            } else if (wjcVar instanceof jlc) {
                jlc jlcVar = (jlc) wjcVar;
                long j = jlcVar.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.w3.size()) {
                            for (f47 f47Var4 : W3((hm0) this.w3.get(i2))) {
                                if (f47Var4 != null && (photo = f47Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            trc trcVar = this.v3;
                            if (trcVar != null && (arrayList = trcVar.photos) != null) {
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
                            HashMap hashMap = mn9.a;
                            synchronized (mn9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) mn9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    f47 f47Var5 = new f47();
                    f47Var5.a = (byte) 2;
                    f47Var5.g = photo;
                    f47Var5.n = jlcVar.spoiler;
                    TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                    if (y != null) {
                        f47Var5.j = y.w;
                        f47Var5.k = y.h;
                    }
                    return f47Var5;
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
            for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                if (f47Var.b() && (photo = f47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(f47Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(hm0 hm0Var) {
        wjc wjcVar;
        if (this.v3 == null || hm0Var == null || (wjcVar = hm0Var.b) == null) {
            return;
        }
        boolean G3 = G3(wjcVar);
        wjc wjcVar2 = hm0Var.b;
        if (!G3) {
            f47 E4 = E4(wjcVar2);
            if (E4 != null) {
                hm0Var.g = E4;
                return;
            }
            return;
        }
        ArrayList l3 = l3(wjcVar2);
        hm0Var.h = new ArrayList();
        if (l3 != null) {
            for (int i = 0; i < l3.size(); i++) {
                f47 E42 = E4((wjc) l3.get(i));
                ArrayList arrayList = hm0Var.h;
                if (E42 == null) {
                    E42 = new f47();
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
            for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                if (f47Var.b() && (photo = f47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(f47Var.g);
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
            hm0 hm0Var = (hm0) obj;
            boolean G3 = G3(hm0Var.b);
            wjc wjcVar = hm0Var.b;
            if (G3) {
                ArrayList l3 = l3(wjcVar);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (l3 != null) {
                    int size2 = l3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = l3.get(i2);
                        i2++;
                        wjc wjcVar2 = (wjc) obj2;
                        f47 E4 = E4(wjcVar2);
                        if (E4 != null) {
                            arrayList3.add(wjcVar2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    hm0Var.h = arrayList4;
                    arrayList2.add(hm0Var);
                }
            } else if ((wjcVar instanceof jlc) || (wjcVar instanceof wlc) || (wjcVar instanceof zjc) || (wjcVar instanceof okc)) {
                f47 E42 = E4(wjcVar);
                if (E42 != null) {
                    hm0Var.g = E42;
                    arrayList2.add(hm0Var);
                }
            } else {
                arrayList2.add(hm0Var);
            }
        }
        return arrayList2;
    }

    public final void H2() {
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = tn9.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, tn9.b(g), hashMap);
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.onContentChanged();
            mm9Var.d0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof cq9) {
                cq9 cq9Var = (cq9) m;
                gk9 authorEditText = (i2 == 1 && cq9Var.l()) ? cq9Var.getAuthorEditText() : cq9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof tp9)) {
                if (m instanceof qj9) {
                    gk9 captionEditText = ((qj9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            tp9 tp9Var = (tp9) m;
            gk9 n = tp9Var.n(i2);
            if (n == null) {
                n = tp9Var.n(0);
            }
            if (n != null) {
                n.Q();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final hm0 I2() {
        int i;
        hm0 J4;
        hm0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        cm9 cm9Var = this.y3;
        if (cm9Var == null || (i = cm9Var.p0) < 0 || (J4 = J4(i)) == null) {
            return null;
        }
        return J4;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof gj9) {
                gj9 gj9Var = (gj9) childAt;
                gj9Var.b.a(gj9Var.a, new s09((Object) gj9Var, (byte) 10));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        cm9 cm9Var = this.y3;
        int i = cm9Var.p0;
        int i2 = cm9Var.r0;
        int i3 = cm9Var.s0;
        if (b2(i, i2, i3, cm9Var.u0, new String[]{""})) {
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
            hm0 hm0Var = (hm0) arrayList3.get(max);
            if (hm0Var.t == 0 && arrayList.indexOf(hm0Var) >= 0) {
                arrayList2.add(hm0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new hm0(new ilc(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((hm0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        C2();
        b4();
        C4();
        cm9Var.e(false);
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        post(new kl9(this, (hm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final hm0 J4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (hm0) arrayList.get(i);
        }
        return null;
    }

    public final boolean K2() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            cm9Var.e(false);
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
        arrayList.add(new hm0(new wkc(), 0, 0));
        arrayList.add(new hm0(new ilc(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null) {
            cm9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((rn9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((nn9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        hm0 J4;
        cm9 cm9Var = this.y3;
        return cm9Var != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0 && i >= 0 && i < this.A4.size() && cm9Var.q0 == 1 && cm9Var.t0 == 1 && (J4 = J4(i)) != null && cq9.n(J4.b);
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // pgf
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
            if (C3((hm0) arrayList.get(i3))) {
                i2++;
            } else if (((hm0) arrayList.get(i3)).i) {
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
                    hm0 hm0Var = (hm0) arrayList.get(i);
                    if (!hm0Var.i && !C3(hm0Var)) {
                        if (!hm0Var.k.isEmpty() || cq9.n(hm0Var.b)) {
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
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w()) {
            hm0 V2 = V2();
            int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(J4(cm9Var.p0));
        int indexOf3 = arrayList.indexOf(J4(cm9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final gk9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (L4 instanceof vj9) {
            return ((vj9) L4).getEditText();
        }
        return null;
    }

    public final boolean N3() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            int i = cm9Var.p0;
            int i2 = cm9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    hm0 J4 = J4(i);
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
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            if (Q3()) {
                int i = cm9Var.p0;
                int i2 = cm9Var.q0;
                int i3 = cm9Var.t0;
                int i4 = cm9Var.r0;
                int i5 = cm9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    gk9 Z4 = Z4(i, i6);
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
                gk9 N2 = N2(cm9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(cm9Var.r0, cm9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(cm9Var.r0, cm9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                gk9 x2 = x2(cm9Var.p0);
                if (x2 != null) {
                    int i9 = cm9Var.r0;
                    int i10 = cm9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), x2.length())) < Math.max(0, Math.min(Math.max(i9, i10), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i11 = cm9Var.p0;
                if (L3) {
                    gk9 t4 = t4(i11);
                    if (t4 != null) {
                        int i12 = cm9Var.r0;
                        int i13 = cm9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), t4.length())) < Math.max(0, Math.min(Math.max(i12, i13), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = cm9Var.s0;
                    int i15 = cm9Var.r0;
                    int i16 = cm9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            hm0 J4 = J4(i17);
                            if (J4 != null) {
                                if (J4.t == 0) {
                                    wjc wjcVar = J4.b;
                                    if (!F3(wjcVar)) {
                                        continue;
                                    } else if (wjcVar instanceof llc) {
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

    @Override // pgf
    public final void O1() {
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int y;
        int w;
        int max;
        int max2;
        if (D3()) {
            gk9 N2 = N2(i2);
            return (N2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), N2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), N2.length()))) || (N2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!L3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                hm0 J4 = J4(i6);
                if (J4 != null) {
                    wjc wjcVar = J4.b;
                    if (F3(wjcVar) && !(wjcVar instanceof llc)) {
                        int m2 = m2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : m2;
                        int max3 = Math.max(0, Math.min(i7, m2));
                        int max4 = Math.max(0, Math.min(i8, m2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            cq9 z2 = z2(i6);
                            if (z2 != null ? (z2.getStyleDelegate().c(max3, max4) & i) != 0 : eq9.i(max3, max4, i, cq9.z(J4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        gk9 t4 = t4(i2);
        if (t4 == null || (y = dd8.y(i3, i5, (length = t4.length()), 0)) >= (w = dd8.w(i3, i5, length, 0)) || (t4.c(y, w) & i) == 0) {
        }
    }

    public final int[] O4() {
        cm9 cm9Var = this.y3;
        if (cm9Var == null) {
            return null;
        }
        int i = cm9Var.p0;
        int i2 = cm9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        hm0 J4 = J4(i);
        hm0 J42 = J4(i2);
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

    @Override // pgf
    public final void P1() {
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.Y();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            gk9 Z4 = Z4(i2, i7);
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

    public final void P4(gk9 gk9Var) {
        gk9Var.g2 = this.u3;
        gk9Var.E(new v72(this, (byte) 4));
    }

    @Override // pgf
    public final void Q1(rc9 rc9Var) {
        mm9 mm9Var = this.s3;
        if (mm9Var == null || rc9Var == null) {
            return;
        }
        View view = rc9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = mm9Var.i(view.getHeight() + r1[1]);
    }

    public final boolean Q3() {
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w()) {
            return false;
        }
        int i = cm9Var.p0;
        int i2 = cm9Var.s0;
        hm0 J4 = J4(i);
        return i == i2 && J4 != null && (J4.b instanceof slc);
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
    public final void Q4(tp9 tp9Var) {
        int i;
        int i2;
        HashSet hashSet;
        Iterator<kmc> it;
        boolean z;
        HashSet hashSet2;
        Iterator<kmc> it2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        wx5 wx5Var;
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
        Iterator<kmc> it5;
        boolean equals;
        final tp9 tp9Var2 = tp9Var;
        final gqe model = tp9Var2.getModel();
        LinkedHashSet linkedHashSet = tp9Var2.L;
        if (model != null) {
            slc slcVar = model.a;
            Set<kmc> selectedCells = tp9Var2.getSelectedCells();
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
                for (kmc kmcVar : selectedCells) {
                    int b = model.b(kmcVar);
                    int a = model.a(kmcVar);
                    int o = gqe.o(kmcVar);
                    int i26 = kmcVar.colspan;
                    if (i26 == 0) {
                        i26 = 1;
                    }
                    i22 = Math.min(i22, b);
                    i23 = Math.min(i23, a);
                    i24 = Math.max(i24, (b + o) - 1);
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
                        kmc next = selectedCells.iterator().next();
                        if (gqe.n(next) <= 1) {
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
                                    Iterator<kmc> it8 = selectedCells.iterator();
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
                                                i6 = (z4 || !z2 || model.c >= gg7.w1(this.q3).r4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                wx5Var = this.u4;
                                                i8 = i;
                                                if (wx5Var != null) {
                                                    this.u4 = null;
                                                    wx5Var.v();
                                                }
                                                M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout b52 = b5(tp9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                b52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                                    b5 = b52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    b5 = b5(tp9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final wx5 Z = this.s3.Z(b5);
                                                Z.s = (short) 0;
                                                Z.t = false;
                                                Z.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(pm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                of4.v(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = ave.s6;
                                                wue wueVar = this.r3;
                                                bwe.X(textView, i33, wueVar);
                                                linearLayout.addView(textView, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, g2i.r(-2, -2, 17));
                                                vk9 vk9Var = new vk9(R.drawable.iv_align_horiz_left, wueVar, getContext());
                                                vk9Var.e = (byte) 4;
                                                vk9Var.updateColors();
                                                vk9Var.b();
                                                int i34 = ave.A8;
                                                vk9Var.c(i34);
                                                linearLayout2.addView(vk9Var, g2i.o(32, 32));
                                                vk9 vk9Var2 = new vk9(R.drawable.iv_align_horiz_middle, wueVar, getContext());
                                                vk9Var2.e = (byte) 4;
                                                vk9Var2.updateColors();
                                                vk9Var2.b();
                                                vk9Var2.c(i34);
                                                linearLayout2.addView(vk9Var2, g2i.o(32, 32));
                                                vk9 vk9Var3 = new vk9(R.drawable.iv_align_horiz_right, wueVar, getContext());
                                                vk9Var3.e = (byte) 4;
                                                vk9Var3.updateColors();
                                                vk9Var3.b();
                                                vk9Var3.c(i34);
                                                final vk9[] vk9VarArr = {vk9Var, vk9Var2, vk9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(vk9Var3, g2i.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), g2i.o(8, 0));
                                                vk9 vk9Var4 = new vk9(R.drawable.iv_align_vert_top, wueVar, getContext());
                                                vk9Var4.e = (byte) 4;
                                                vk9Var4.updateColors();
                                                vk9Var4.b();
                                                vk9Var4.c(i34);
                                                linearLayout2.addView(vk9Var4, g2i.o(32, 32));
                                                vk9 vk9Var5 = new vk9(R.drawable.iv_align_vert_middle, wueVar, getContext());
                                                vk9Var5.e = (byte) 4;
                                                vk9Var5.updateColors();
                                                vk9Var5.b();
                                                vk9Var5.c(i34);
                                                linearLayout2.addView(vk9Var5, g2i.o(32, 32));
                                                vk9 vk9Var6 = new vk9(R.drawable.iv_align_vert_bottom, wueVar, getContext());
                                                vk9Var6.e = (byte) 4;
                                                vk9Var6.updateColors();
                                                vk9Var6.b();
                                                vk9Var6.c(i34);
                                                final vk9[] vk9VarArr2 = {vk9Var4, vk9Var5, vk9Var6};
                                                linearLayout2.addView(vk9Var6, g2i.o(32, 32));
                                                Z.q(linearLayout);
                                                it3 = linkedHashSet.iterator();
                                                int i35 = -1;
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    }
                                                    kmc kmcVar2 = (kmc) it3.next();
                                                    if (kmcVar2 != null) {
                                                        if (kmcVar2.align_right) {
                                                            i20 = 2;
                                                        } else if (kmcVar2.align_center) {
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
                                                    kmc kmcVar3 = (kmc) it4.next();
                                                    if (kmcVar3 != null) {
                                                        if (kmcVar3.valign_bottom) {
                                                            i19 = 2;
                                                        } else if (kmcVar3.valign_middle) {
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
                                                    vk9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    vk9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    vk9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: hl9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            vk9[] vk9VarArr3 = vk9VarArr;
                                                            int i37 = i16;
                                                            tp9 tp9Var3 = tp9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    vp9 vp9Var = tp9Var3.w;
                                                                    Iterator it9 = tp9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        kmc kmcVar4 = (kmc) it9.next();
                                                                        gqe.k(kmcVar4, i37);
                                                                        wp9 m = vp9Var.m(kmcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    vp9Var.invalidate();
                                                                    wl9 wl9Var = tp9Var3.I;
                                                                    if (wl9Var != null && tp9Var3.a != null) {
                                                                        wl9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        vk9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    vp9 vp9Var2 = tp9Var3.w;
                                                                    Iterator it10 = tp9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        kmc kmcVar5 = (kmc) it10.next();
                                                                        gqe.m(kmcVar5, i37);
                                                                        wp9 m2 = vp9Var2.m(kmcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    vp9Var2.invalidate();
                                                                    wl9 wl9Var2 = tp9Var3.I;
                                                                    if (wl9Var2 != null && tp9Var3.a != null) {
                                                                        wl9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        vk9VarArr3[i39].setSelected(i39 == i37);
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
                                                    vk9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: hl9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            vk9[] vk9VarArr3 = vk9VarArr2;
                                                            int i37 = i17;
                                                            tp9 tp9Var3 = tp9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    vp9 vp9Var = tp9Var3.w;
                                                                    Iterator it9 = tp9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        kmc kmcVar4 = (kmc) it9.next();
                                                                        gqe.k(kmcVar4, i37);
                                                                        wp9 m = vp9Var.m(kmcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    vp9Var.invalidate();
                                                                    wl9 wl9Var = tp9Var3.I;
                                                                    if (wl9Var != null && tp9Var3.a != null) {
                                                                        wl9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        vk9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    vp9 vp9Var2 = tp9Var3.w;
                                                                    Iterator it10 = tp9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        kmc kmcVar5 = (kmc) it10.next();
                                                                        gqe.m(kmcVar5, i37);
                                                                        wp9 m2 = vp9Var2.m(kmcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    vp9Var2.invalidate();
                                                                    wl9 wl9Var2 = tp9Var3.I;
                                                                    if (wl9Var2 != null && tp9Var3.a != null) {
                                                                        wl9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        vk9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                Z.o(true);
                                                Z.j0 = ws7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((kmc) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = rf6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = rf6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = rf6.M0(i18, str);
                                                    }
                                                    Z.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        Z.b(R.drawable.iv_table_merge, rf6.M0(2131753953, null), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b9 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b10 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b6 = gqeVar2.b(kmcVar8)) >= 0 && b6 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b6).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        Z.b(R.drawable.iv_table_unmerge, rf6.M0(2131753945, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b9 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b10 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        Z.b(R.drawable.iv_table_insert_left, rf6.M0(2131753963, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b9 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b10 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        Z.b(R.drawable.iv_table_insert_right, rf6.M0(2131753962, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b9 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b10 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b9 = 6;
                                                        Z.b(R.drawable.iv_table_insert_top, rf6.M0(2131753965, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b92 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b10 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b10);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b10 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b10 = 7;
                                                        Z.b(R.drawable.iv_table_insert_bottom, rf6.M0(2131753964, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b92 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b102 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b11, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = rf6.M0(2131753992, str2);
                                                        final byte b11 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b92 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b102 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b112, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b12 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        Z.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b12 = 0;
                                                        Z.b(R.drawable.iv_table_remove, rf6.M0(2131753988, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b12;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b92 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b102 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b112, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b122 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        Z.b(R.drawable.iv_table_remove, rf6.M0(2131753987, str2), new Runnable(this) { // from class: il9
                                                            public final /* synthetic */ om9 b;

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
                                                                om9 om9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                om9 om9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = tp9Var3.L;
                                                                        if (tp9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            om9Var = om9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = tp9Var3.J.b((kmc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            gqe gqeVar = tp9Var3.J;
                                                                            gqeVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                om9Var = om9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[gqeVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < gqeVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[gqeVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < gqeVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    gqeVar.a.rows.clear();
                                                                                    gqeVar.i();
                                                                                    om9Var = om9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = gqeVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        kmc kmcVar4 = (kmc) obj;
                                                                                        int b92 = gqeVar.b(kmcVar4);
                                                                                        int a2 = gqeVar.a(kmcVar4);
                                                                                        int o2 = gqe.o(kmcVar4);
                                                                                        int i41 = kmcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        om9 om9Var3 = om9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < gqeVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(kmcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        om9Var2 = om9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    om9Var = om9Var2;
                                                                                    gqeVar.j(identityHashMap, i38);
                                                                                    gqeVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z10) {
                                                                                tp9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        om9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        hm0 row = tp9Var3.getRow();
                                                                        om9Var2.R2();
                                                                        if (row != null) {
                                                                            dl9 dl9Var = om9Var2.U3;
                                                                            if (dl9Var != null) {
                                                                                dl9Var.d();
                                                                            }
                                                                            om9Var2.B4(row);
                                                                            dl9 dl9Var2 = om9Var2.U3;
                                                                            if (dl9Var2 != null) {
                                                                                dl9Var2.h();
                                                                            }
                                                                            mm9 mm9Var = om9Var2.s3;
                                                                            if (mm9Var != null) {
                                                                                mm9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = tp9Var3.L;
                                                                        if (tp9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    kmc kmcVar5 = (kmc) it12.next();
                                                                                    i45 = Math.min(i45, tp9Var3.J.b(kmcVar5));
                                                                                    i46 = Math.min(i46, tp9Var3.J.a(kmcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                gqe gqeVar2 = tp9Var3.J;
                                                                                slc slcVar2 = gqeVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        kmc kmcVar6 = (kmc) it13.next();
                                                                                        int b102 = gqeVar2.b(kmcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = gqeVar2.a(kmcVar6);
                                                                                        int o3 = gqe.o(kmcVar6);
                                                                                        int i51 = kmcVar6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b102);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b102 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < gqeVar2.b && i53 < gqeVar2.c) {
                                                                                                    hashSet9.add(gqeVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new q01(gqeVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = gqe.g((kmc) obj2);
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
                                                                                            kmc kmcVar7 = gqeVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            kmcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            kmcVar7.rowspan = i56;
                                                                                            int i57 = kmcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            kmcVar7.flags = i58;
                                                                                            kmcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            gqe.c(kmcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                kmc kmcVar8 = (kmc) it14.next();
                                                                                                if (kmcVar8 != kmcVar7 && (b62 = gqeVar2.b(kmcVar8)) >= 0 && b62 < slcVar2.rows.size()) {
                                                                                                    slcVar2.rows.get(b62).cells.remove(kmcVar8);
                                                                                                }
                                                                                            }
                                                                                            gqeVar2.i();
                                                                                            tp9Var3.x();
                                                                                            tp9Var3.w.invalidate();
                                                                                            tp9Var3.s(i45, i46);
                                                                                            tp9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            kmc kmcVar9 = (kmc) linkedHashSet4.iterator().next();
                                                                            if (gqe.n(kmcVar9) <= 1) {
                                                                                int i59 = kmcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = tp9Var3.J.b(kmcVar9);
                                                                            int a4 = tp9Var3.J.a(kmcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (tp9Var3.J.p(kmcVar9)) {
                                                                                tp9Var3.x();
                                                                                tp9Var3.w.invalidate();
                                                                                tp9Var3.s(b112, a4);
                                                                                tp9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(kmcVar9);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        tp9Var3.j(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        tp9Var3.j(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        tp9Var3.k(true);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        tp9Var3.k(false);
                                                                        om9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = tp9Var3.L;
                                                                        if (tp9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = tp9Var3.J.a((kmc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            gqe gqeVar3 = tp9Var3.J;
                                                                            gqeVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[gqeVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < gqeVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[gqeVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < gqeVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    gqeVar3.a.rows.clear();
                                                                                    gqeVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = gqeVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        kmc kmcVar10 = (kmc) obj3;
                                                                                        int b122 = gqeVar3.b(kmcVar10);
                                                                                        int a6 = gqeVar3.a(kmcVar10);
                                                                                        int o4 = gqe.o(kmcVar10);
                                                                                        int i63 = kmcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < gqeVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(kmcVar10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    gqeVar3.j(identityHashMap2, gqeVar3.b);
                                                                                    gqeVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            tp9Var3.x();
                                                                            if (z11) {
                                                                                tp9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        om9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        Z.o(r9);
                                                        final byte b13 = 0;
                                                        Z.h(new Runnable() { // from class: jl9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b14 = b13;
                                                                c8[] c8VarArr = r4;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                gqe gqeVar = model;
                                                                wx5 wx5Var2 = Z;
                                                                switch (b14) {
                                                                    case 0:
                                                                        wx5Var2.J0 = true;
                                                                        boolean z10 = !gqeVar.a.bordered;
                                                                        gqe gqeVar2 = tp9Var3.J;
                                                                        if (gqeVar2 != null) {
                                                                            slc slcVar2 = gqeVar2.a;
                                                                            if (slcVar2.bordered != z10) {
                                                                                slcVar2.bordered = z10;
                                                                                tp9Var3.w.invalidate();
                                                                                wl9 wl9Var = tp9Var3.I;
                                                                                if (wl9Var != null && tp9Var3.a != null) {
                                                                                    wl9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        wx5Var2.J0 = true;
                                                                        boolean z11 = !gqeVar.a.compact;
                                                                        gqe gqeVar3 = tp9Var3.J;
                                                                        if (gqeVar3 != null) {
                                                                            slc slcVar3 = gqeVar3.a;
                                                                            if (slcVar3.compact != z11) {
                                                                                slcVar3.compact = z11;
                                                                                vp9 vp9Var = tp9Var3.w;
                                                                                if (vp9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < vp9Var.getChildCount(); i37++) {
                                                                                        View childAt = vp9Var.getChildAt(i37);
                                                                                        if (childAt instanceof wp9) {
                                                                                            ((wp9) childAt).setCompact(vp9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    vp9Var.requestLayout();
                                                                                    vp9Var.invalidate();
                                                                                }
                                                                                tp9Var3.x.requestLayout();
                                                                                tp9Var3.requestLayout();
                                                                                wl9 wl9Var2 = tp9Var3.I;
                                                                                if (wl9Var2 != null && tp9Var3.a != null) {
                                                                                    wl9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, rf6.M0(2131753944, str2), slcVar.bordered);
                                                        final byte b14 = 1;
                                                        tp9Var2 = tp9Var;
                                                        Z.h(new Runnable() { // from class: jl9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b142 = b14;
                                                                c8[] c8VarArr = r4;
                                                                tp9 tp9Var3 = tp9Var2;
                                                                gqe gqeVar = model;
                                                                wx5 wx5Var2 = Z;
                                                                switch (b142) {
                                                                    case 0:
                                                                        wx5Var2.J0 = true;
                                                                        boolean z10 = !gqeVar.a.bordered;
                                                                        gqe gqeVar2 = tp9Var3.J;
                                                                        if (gqeVar2 != null) {
                                                                            slc slcVar2 = gqeVar2.a;
                                                                            if (slcVar2.bordered != z10) {
                                                                                slcVar2.bordered = z10;
                                                                                tp9Var3.w.invalidate();
                                                                                wl9 wl9Var = tp9Var3.I;
                                                                                if (wl9Var != null && tp9Var3.a != null) {
                                                                                    wl9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        wx5Var2.J0 = true;
                                                                        boolean z11 = !gqeVar.a.compact;
                                                                        gqe gqeVar3 = tp9Var3.J;
                                                                        if (gqeVar3 != null) {
                                                                            slc slcVar3 = gqeVar3.a;
                                                                            if (slcVar3.compact != z11) {
                                                                                slcVar3.compact = z11;
                                                                                vp9 vp9Var = tp9Var3.w;
                                                                                if (vp9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < vp9Var.getChildCount(); i37++) {
                                                                                        View childAt = vp9Var.getChildAt(i37);
                                                                                        if (childAt instanceof wp9) {
                                                                                            ((wp9) childAt).setCompact(vp9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    vp9Var.requestLayout();
                                                                                    vp9Var.invalidate();
                                                                                }
                                                                                tp9Var3.x.requestLayout();
                                                                                tp9Var3.requestLayout();
                                                                                wl9 wl9Var2 = tp9Var3.I;
                                                                                if (wl9Var2 != null && tp9Var3.a != null) {
                                                                                    wl9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, rf6.M0(2131753943, str2), slcVar.compact);
                                                        final c8[] c8VarArr = {Z.B(), Z.B()};
                                                    }
                                                    Z.p = new yy8(this, Z, tp9Var2, (byte) 9);
                                                    this.u4 = Z;
                                                    Z.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                Z.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                                                Z.p = new yy8(this, Z, tp9Var2, (byte) 9);
                                                this.u4 = Z;
                                                Z.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        wx5Var = this.u4;
                                        i8 = i;
                                        if (wx5Var != null) {
                                        }
                                        M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout b522 = b5(tp9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        b522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                        }
                                        final wx5 Z2 = this.s3.Z(b5);
                                        Z2.s = (short) 0;
                                        Z2.t = false;
                                        Z2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(pm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        of4.v(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = ave.s6;
                                        wue wueVar2 = this.r3;
                                        bwe.X(textView2, i332, wueVar2);
                                        linearLayout3.addView(textView2, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, g2i.r(-2, -2, 17));
                                        vk9 vk9Var7 = new vk9(R.drawable.iv_align_horiz_left, wueVar2, getContext());
                                        vk9Var7.e = (byte) 4;
                                        vk9Var7.updateColors();
                                        vk9Var7.b();
                                        int i342 = ave.A8;
                                        vk9Var7.c(i342);
                                        linearLayout22.addView(vk9Var7, g2i.o(32, 32));
                                        vk9 vk9Var22 = new vk9(R.drawable.iv_align_horiz_middle, wueVar2, getContext());
                                        vk9Var22.e = (byte) 4;
                                        vk9Var22.updateColors();
                                        vk9Var22.b();
                                        vk9Var22.c(i342);
                                        linearLayout22.addView(vk9Var22, g2i.o(32, 32));
                                        vk9 vk9Var32 = new vk9(R.drawable.iv_align_horiz_right, wueVar2, getContext());
                                        vk9Var32.e = (byte) 4;
                                        vk9Var32.updateColors();
                                        vk9Var32.b();
                                        vk9Var32.c(i342);
                                        final vk9[] vk9VarArr3 = {vk9Var7, vk9Var22, vk9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(vk9Var32, g2i.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), g2i.o(8, 0));
                                        vk9 vk9Var42 = new vk9(R.drawable.iv_align_vert_top, wueVar2, getContext());
                                        vk9Var42.e = (byte) 4;
                                        vk9Var42.updateColors();
                                        vk9Var42.b();
                                        vk9Var42.c(i342);
                                        linearLayout22.addView(vk9Var42, g2i.o(32, 32));
                                        vk9 vk9Var52 = new vk9(R.drawable.iv_align_vert_middle, wueVar2, getContext());
                                        vk9Var52.e = (byte) 4;
                                        vk9Var52.updateColors();
                                        vk9Var52.b();
                                        vk9Var52.c(i342);
                                        linearLayout22.addView(vk9Var52, g2i.o(32, 32));
                                        vk9 vk9Var62 = new vk9(R.drawable.iv_align_vert_bottom, wueVar2, getContext());
                                        vk9Var62.e = (byte) 4;
                                        vk9Var62.updateColors();
                                        vk9Var62.b();
                                        vk9Var62.c(i342);
                                        final vk9[] vk9VarArr22 = {vk9Var42, vk9Var52, vk9Var62};
                                        linearLayout22.addView(vk9Var62, g2i.o(32, 32));
                                        Z2.q(linearLayout3);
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
                                        Z2.o(true);
                                        Z2.j0 = ws7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        Z2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                                        Z2.p = new yy8(this, Z2, tp9Var2, (byte) 9);
                                        this.u4 = Z2;
                                        Z2.c0();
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
                                wx5Var = this.u4;
                                i8 = i;
                                if (wx5Var != null) {
                                }
                                M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout b5222 = b5(tp9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                b5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                                }
                                final wx5 Z22 = this.s3.Z(b5);
                                Z22.s = (short) 0;
                                Z22.t = false;
                                Z22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(pm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                of4.v(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = ave.s6;
                                wue wueVar22 = this.r3;
                                bwe.X(textView22, i3322, wueVar22);
                                linearLayout32.addView(textView22, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, g2i.r(-2, -2, 17));
                                vk9 vk9Var72 = new vk9(R.drawable.iv_align_horiz_left, wueVar22, getContext());
                                vk9Var72.e = (byte) 4;
                                vk9Var72.updateColors();
                                vk9Var72.b();
                                int i3422 = ave.A8;
                                vk9Var72.c(i3422);
                                linearLayout222.addView(vk9Var72, g2i.o(32, 32));
                                vk9 vk9Var222 = new vk9(R.drawable.iv_align_horiz_middle, wueVar22, getContext());
                                vk9Var222.e = (byte) 4;
                                vk9Var222.updateColors();
                                vk9Var222.b();
                                vk9Var222.c(i3422);
                                linearLayout222.addView(vk9Var222, g2i.o(32, 32));
                                vk9 vk9Var322 = new vk9(R.drawable.iv_align_horiz_right, wueVar22, getContext());
                                vk9Var322.e = (byte) 4;
                                vk9Var322.updateColors();
                                vk9Var322.b();
                                vk9Var322.c(i3422);
                                final vk9[] vk9VarArr32 = {vk9Var72, vk9Var222, vk9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(vk9Var322, g2i.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), g2i.o(8, 0));
                                vk9 vk9Var422 = new vk9(R.drawable.iv_align_vert_top, wueVar22, getContext());
                                vk9Var422.e = (byte) 4;
                                vk9Var422.updateColors();
                                vk9Var422.b();
                                vk9Var422.c(i3422);
                                linearLayout222.addView(vk9Var422, g2i.o(32, 32));
                                vk9 vk9Var522 = new vk9(R.drawable.iv_align_vert_middle, wueVar22, getContext());
                                vk9Var522.e = (byte) 4;
                                vk9Var522.updateColors();
                                vk9Var522.b();
                                vk9Var522.c(i3422);
                                linearLayout222.addView(vk9Var522, g2i.o(32, 32));
                                vk9 vk9Var622 = new vk9(R.drawable.iv_align_vert_bottom, wueVar22, getContext());
                                vk9Var622.e = (byte) 4;
                                vk9Var622.updateColors();
                                vk9Var622.b();
                                vk9Var622.c(i3422);
                                final vk9[] vk9VarArr222 = {vk9Var422, vk9Var522, vk9Var622};
                                linearLayout222.addView(vk9Var622, g2i.o(32, 32));
                                Z22.q(linearLayout32);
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
                                Z22.o(true);
                                Z22.j0 = ws7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                Z22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                                Z22.p = new yy8(this, Z22, tp9Var2, (byte) 9);
                                this.u4 = Z22;
                                Z22.c0();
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
                            wx5Var = this.u4;
                            i8 = i;
                            if (wx5Var != null) {
                            }
                            M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout b52222 = b5(tp9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            b52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                            }
                            final wx5 Z222 = this.s3.Z(b5);
                            Z222.s = (short) 0;
                            Z222.t = false;
                            Z222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(pm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            of4.v(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = ave.s6;
                            wue wueVar222 = this.r3;
                            bwe.X(textView222, i33222, wueVar222);
                            linearLayout322.addView(textView222, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, g2i.r(-2, -2, 17));
                            vk9 vk9Var722 = new vk9(R.drawable.iv_align_horiz_left, wueVar222, getContext());
                            vk9Var722.e = (byte) 4;
                            vk9Var722.updateColors();
                            vk9Var722.b();
                            int i34222 = ave.A8;
                            vk9Var722.c(i34222);
                            linearLayout2222.addView(vk9Var722, g2i.o(32, 32));
                            vk9 vk9Var2222 = new vk9(R.drawable.iv_align_horiz_middle, wueVar222, getContext());
                            vk9Var2222.e = (byte) 4;
                            vk9Var2222.updateColors();
                            vk9Var2222.b();
                            vk9Var2222.c(i34222);
                            linearLayout2222.addView(vk9Var2222, g2i.o(32, 32));
                            vk9 vk9Var3222 = new vk9(R.drawable.iv_align_horiz_right, wueVar222, getContext());
                            vk9Var3222.e = (byte) 4;
                            vk9Var3222.updateColors();
                            vk9Var3222.b();
                            vk9Var3222.c(i34222);
                            final vk9[] vk9VarArr322 = {vk9Var722, vk9Var2222, vk9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(vk9Var3222, g2i.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), g2i.o(8, 0));
                            vk9 vk9Var4222 = new vk9(R.drawable.iv_align_vert_top, wueVar222, getContext());
                            vk9Var4222.e = (byte) 4;
                            vk9Var4222.updateColors();
                            vk9Var4222.b();
                            vk9Var4222.c(i34222);
                            linearLayout2222.addView(vk9Var4222, g2i.o(32, 32));
                            vk9 vk9Var5222 = new vk9(R.drawable.iv_align_vert_middle, wueVar222, getContext());
                            vk9Var5222.e = (byte) 4;
                            vk9Var5222.updateColors();
                            vk9Var5222.b();
                            vk9Var5222.c(i34222);
                            linearLayout2222.addView(vk9Var5222, g2i.o(32, 32));
                            vk9 vk9Var6222 = new vk9(R.drawable.iv_align_vert_bottom, wueVar222, getContext());
                            vk9Var6222.e = (byte) 4;
                            vk9Var6222.updateColors();
                            vk9Var6222.b();
                            vk9Var6222.c(i34222);
                            final vk9[] vk9VarArr2222 = {vk9Var4222, vk9Var5222, vk9Var6222};
                            linearLayout2222.addView(vk9Var6222, g2i.o(32, 32));
                            Z222.q(linearLayout322);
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
                            Z222.o(true);
                            Z222.j0 = ws7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            Z222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                            Z222.p = new yy8(this, Z222, tp9Var2, (byte) 9);
                            this.u4 = Z222;
                            Z222.c0();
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
                        wx5Var = this.u4;
                        i8 = i;
                        if (wx5Var != null) {
                        }
                        M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout b522222 = b5(tp9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        b522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                        }
                        final wx5 Z2222 = this.s3.Z(b5);
                        Z2222.s = (short) 0;
                        Z2222.t = false;
                        Z2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(pm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        of4.v(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = ave.s6;
                        wue wueVar2222 = this.r3;
                        bwe.X(textView2222, i332222, wueVar2222);
                        linearLayout3222.addView(textView2222, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, g2i.r(-2, -2, 17));
                        vk9 vk9Var7222 = new vk9(R.drawable.iv_align_horiz_left, wueVar2222, getContext());
                        vk9Var7222.e = (byte) 4;
                        vk9Var7222.updateColors();
                        vk9Var7222.b();
                        int i342222 = ave.A8;
                        vk9Var7222.c(i342222);
                        linearLayout22222.addView(vk9Var7222, g2i.o(32, 32));
                        vk9 vk9Var22222 = new vk9(R.drawable.iv_align_horiz_middle, wueVar2222, getContext());
                        vk9Var22222.e = (byte) 4;
                        vk9Var22222.updateColors();
                        vk9Var22222.b();
                        vk9Var22222.c(i342222);
                        linearLayout22222.addView(vk9Var22222, g2i.o(32, 32));
                        vk9 vk9Var32222 = new vk9(R.drawable.iv_align_horiz_right, wueVar2222, getContext());
                        vk9Var32222.e = (byte) 4;
                        vk9Var32222.updateColors();
                        vk9Var32222.b();
                        vk9Var32222.c(i342222);
                        final vk9[] vk9VarArr3222 = {vk9Var7222, vk9Var22222, vk9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(vk9Var32222, g2i.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), g2i.o(8, 0));
                        vk9 vk9Var42222 = new vk9(R.drawable.iv_align_vert_top, wueVar2222, getContext());
                        vk9Var42222.e = (byte) 4;
                        vk9Var42222.updateColors();
                        vk9Var42222.b();
                        vk9Var42222.c(i342222);
                        linearLayout22222.addView(vk9Var42222, g2i.o(32, 32));
                        vk9 vk9Var52222 = new vk9(R.drawable.iv_align_vert_middle, wueVar2222, getContext());
                        vk9Var52222.e = (byte) 4;
                        vk9Var52222.updateColors();
                        vk9Var52222.b();
                        vk9Var52222.c(i342222);
                        linearLayout22222.addView(vk9Var52222, g2i.o(32, 32));
                        vk9 vk9Var62222 = new vk9(R.drawable.iv_align_vert_bottom, wueVar2222, getContext());
                        vk9Var62222.e = (byte) 4;
                        vk9Var62222.updateColors();
                        vk9Var62222.b();
                        vk9Var62222.c(i342222);
                        final vk9[] vk9VarArr22222 = {vk9Var42222, vk9Var52222, vk9Var62222};
                        linearLayout22222.addView(vk9Var62222, g2i.o(32, 32));
                        Z2222.q(linearLayout3222);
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
                        Z2222.o(true);
                        Z2222.j0 = ws7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        Z2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                        Z2222.p = new yy8(this, Z2222, tp9Var2, (byte) 9);
                        this.u4 = Z2222;
                        Z2222.c0();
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
                    wx5Var = this.u4;
                    i8 = i;
                    if (wx5Var != null) {
                    }
                    M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout b5222222 = b5(tp9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    b5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
                    }
                    final wx5 Z22222 = this.s3.Z(b5);
                    Z22222.s = (short) 0;
                    Z22222.t = false;
                    Z22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(pm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    of4.v(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = ave.s6;
                    wue wueVar22222 = this.r3;
                    bwe.X(textView22222, i3322222, wueVar22222);
                    linearLayout32222.addView(textView22222, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, g2i.r(-2, -2, 17));
                    vk9 vk9Var72222 = new vk9(R.drawable.iv_align_horiz_left, wueVar22222, getContext());
                    vk9Var72222.e = (byte) 4;
                    vk9Var72222.updateColors();
                    vk9Var72222.b();
                    int i3422222 = ave.A8;
                    vk9Var72222.c(i3422222);
                    linearLayout222222.addView(vk9Var72222, g2i.o(32, 32));
                    vk9 vk9Var222222 = new vk9(R.drawable.iv_align_horiz_middle, wueVar22222, getContext());
                    vk9Var222222.e = (byte) 4;
                    vk9Var222222.updateColors();
                    vk9Var222222.b();
                    vk9Var222222.c(i3422222);
                    linearLayout222222.addView(vk9Var222222, g2i.o(32, 32));
                    vk9 vk9Var322222 = new vk9(R.drawable.iv_align_horiz_right, wueVar22222, getContext());
                    vk9Var322222.e = (byte) 4;
                    vk9Var322222.updateColors();
                    vk9Var322222.b();
                    vk9Var322222.c(i3422222);
                    final vk9[] vk9VarArr32222 = {vk9Var72222, vk9Var222222, vk9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(vk9Var322222, g2i.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), g2i.o(8, 0));
                    vk9 vk9Var422222 = new vk9(R.drawable.iv_align_vert_top, wueVar22222, getContext());
                    vk9Var422222.e = (byte) 4;
                    vk9Var422222.updateColors();
                    vk9Var422222.b();
                    vk9Var422222.c(i3422222);
                    linearLayout222222.addView(vk9Var422222, g2i.o(32, 32));
                    vk9 vk9Var522222 = new vk9(R.drawable.iv_align_vert_middle, wueVar22222, getContext());
                    vk9Var522222.e = (byte) 4;
                    vk9Var522222.updateColors();
                    vk9Var522222.b();
                    vk9Var522222.c(i3422222);
                    linearLayout222222.addView(vk9Var522222, g2i.o(32, 32));
                    vk9 vk9Var622222 = new vk9(R.drawable.iv_align_vert_bottom, wueVar22222, getContext());
                    vk9Var622222.e = (byte) 4;
                    vk9Var622222.updateColors();
                    vk9Var622222.b();
                    vk9Var622222.c(i3422222);
                    final vk9[] vk9VarArr222222 = {vk9Var422222, vk9Var522222, vk9Var622222};
                    linearLayout222222.addView(vk9Var622222, g2i.o(32, 32));
                    Z22222.q(linearLayout32222);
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
                    Z22222.o(true);
                    Z22222.j0 = ws7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    Z22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
                    Z22222.p = new yy8(this, Z22222, tp9Var2, (byte) 9);
                    this.u4 = Z22222;
                    Z22222.c0();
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
            wx5Var = this.u4;
            i8 = i;
            if (wx5Var != null) {
            }
            M = pm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout b52222222 = b5(tp9Var2, false);
            i9 = i5;
            iArr = new int[2];
            b52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - pm.M(8.0f) >= pm.M(8.0f) + pm.m) {
            }
            final wx5 Z222222 = this.s3.Z(b5);
            Z222222.s = (short) 0;
            Z222222.t = false;
            Z222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(pm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            of4.v(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = ave.s6;
            wue wueVar222222 = this.r3;
            bwe.X(textView222222, i33222222, wueVar222222);
            linearLayout322222.addView(textView222222, g2i.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, g2i.r(-2, -2, 17));
            vk9 vk9Var722222 = new vk9(R.drawable.iv_align_horiz_left, wueVar222222, getContext());
            vk9Var722222.e = (byte) 4;
            vk9Var722222.updateColors();
            vk9Var722222.b();
            int i34222222 = ave.A8;
            vk9Var722222.c(i34222222);
            linearLayout2222222.addView(vk9Var722222, g2i.o(32, 32));
            vk9 vk9Var2222222 = new vk9(R.drawable.iv_align_horiz_middle, wueVar222222, getContext());
            vk9Var2222222.e = (byte) 4;
            vk9Var2222222.updateColors();
            vk9Var2222222.b();
            vk9Var2222222.c(i34222222);
            linearLayout2222222.addView(vk9Var2222222, g2i.o(32, 32));
            vk9 vk9Var3222222 = new vk9(R.drawable.iv_align_horiz_right, wueVar222222, getContext());
            vk9Var3222222.e = (byte) 4;
            vk9Var3222222.updateColors();
            vk9Var3222222.b();
            vk9Var3222222.c(i34222222);
            final vk9[] vk9VarArr322222 = {vk9Var722222, vk9Var2222222, vk9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(vk9Var3222222, g2i.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), g2i.o(8, 0));
            vk9 vk9Var4222222 = new vk9(R.drawable.iv_align_vert_top, wueVar222222, getContext());
            vk9Var4222222.e = (byte) 4;
            vk9Var4222222.updateColors();
            vk9Var4222222.b();
            vk9Var4222222.c(i34222222);
            linearLayout2222222.addView(vk9Var4222222, g2i.o(32, 32));
            vk9 vk9Var5222222 = new vk9(R.drawable.iv_align_vert_middle, wueVar222222, getContext());
            vk9Var5222222.e = (byte) 4;
            vk9Var5222222.updateColors();
            vk9Var5222222.b();
            vk9Var5222222.c(i34222222);
            linearLayout2222222.addView(vk9Var5222222, g2i.o(32, 32));
            vk9 vk9Var6222222 = new vk9(R.drawable.iv_align_vert_bottom, wueVar222222, getContext());
            vk9Var6222222.e = (byte) 4;
            vk9Var6222222.updateColors();
            vk9Var6222222.b();
            vk9Var6222222.c(i34222222);
            final vk9[] vk9VarArr2222222 = {vk9Var4222222, vk9Var5222222, vk9Var6222222};
            linearLayout2222222.addView(vk9Var6222222, g2i.o(32, 32));
            Z222222.q(linearLayout322222);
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
            Z222222.o(true);
            Z222222.j0 = ws7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            Z222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new pv6((Object) this, (Object) tp9Var2, z6, (byte) 19), false);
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
            Z222222.p = new yy8(this, Z222222, tp9Var2, (byte) 9);
            this.u4 = Z222222;
            Z222222.c0();
        }
    }

    @Override // pgf
    public final void R1(rc9 rc9Var) {
        hm0 hm0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (hm0Var == null) {
            if (rc9Var != null) {
                View view = rc9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        B4(hm0Var);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.onContentChanged();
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
        wx5 wx5Var = this.u4;
        if (wx5Var != null) {
            this.u4 = null;
            wx5Var.v();
        }
        tp9 tp9Var = this.t4;
        if (tp9Var != null) {
            LinkedHashSet linkedHashSet = tp9Var.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                tp9Var.w.invalidate();
                tp9Var.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        us usVar = gg7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((hm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        el9 el9Var = new el9();
        el9Var.d = i2;
        el9Var.b = e3.size() + el9Var.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            el9.b((wjc) e3.get(i3), 1, el9Var);
        }
        return el9Var.a <= usVar.n0.f() && el9Var.b <= usVar.o0.f() && el9Var.c <= usVar.p0.f() && el9Var.d <= usVar.q0.f() && el9Var.e <= usVar.r0.f();
    }

    public final cq9 R4() {
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w()) {
            return null;
        }
        int i = cm9Var.p0;
        int i2 = cm9Var.s0;
        hm0 J4 = J4(i);
        if (i == i2 && J4 != null && F3(J4.b)) {
            return z2(i);
        }
        return null;
    }

    @Override // pgf
    public final void S1(rc9 rc9Var) {
        int b;
        aff G;
        hm0 hm0Var = null;
        if (rc9Var != null && (b = rc9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof hm0) {
                hm0Var = (hm0) obj;
            }
        }
        this.d4 = hm0Var;
        this.e4 = false;
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.B();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (C3(J4(i))) {
            gk9 N2 = N2(i);
            if (N2 != null) {
                return N2.getText();
            }
            return null;
        }
        if (L3()) {
            gk9 t4 = t4(i);
            if (t4 != null) {
                return t4.getText();
            }
            return null;
        }
        hm0 J4 = J4(i);
        if (J4 == null || !F3(J4.b)) {
            return null;
        }
        int m2 = m2(i);
        if (dd8.y(i2, i4, m2, 0) >= dd8.w(i2, i4, m2, 0)) {
            return null;
        }
        cq9 z2 = z2(i);
        return z2 != null ? z2.getEditText().getText() : cq9.z(J4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wjc T4(hm0 hm0Var, int i, int i2) {
        wjc ilcVar;
        if (!F3(hm0Var.b)) {
            return null;
        }
        Editable Y4 = Y4(hm0Var);
        int length = Y4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(Math.min(max, length), Math.max(max, length)));
        wjc wjcVar = hm0Var.b;
        if (wjcVar != null) {
            try {
                Q2(wjcVar);
                SerializedData serializedData = new SerializedData(wjcVar.getObjectSize());
                wjcVar.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                ilcVar = wjc.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        ilcVar = new ilc();
        ilcVar.text = new isc();
        cq9.b(ilcVar, spannableStringBuilder);
        return ilcVar;
    }

    public final gk9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return (gk9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                return ((cq9) childAt).getEditText();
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
                return new int[]{size2, cq9.y(((hm0) this.Y3.get(size2)).b).length()};
            }
            int length = cq9.y(((hm0) arrayList.get(i2)).b).length();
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
        hm0 hm0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        dl9 dl9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        dl9 dl9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        hm0 hm0Var2 = (hm0) arrayList3.get(i5);
                        if (!hm0Var2.i && !C3(hm0Var2) && !J3(hm0Var2.b) && !q3(hm0Var2.b) && !(hm0Var2.b instanceof slc)) {
                        }
                    }
                    hm0Var = (hm0) arrayList3.get(i);
                    hm0 hm0Var3 = (hm0) arrayList3.get(i2);
                    z = cq9.z(hm0Var.b);
                    z2 = i != i2 ? z : cq9.z(hm0Var3.b);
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
                    dl9Var = this.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !K3((hm0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            wjc Y3 = Y3(hm0Var.b);
                            cq9.b(Y3, subSequence);
                            arrayList2.add(0, new hm0(Y3, hm0Var.c, hm0Var.d));
                        }
                        hm0Var = (hm0) c50.g(1, arrayList);
                        if (hm0Var != null) {
                            boolean C3 = C3(hm0Var);
                            wjc wjcVar = hm0Var.b;
                            if (C3) {
                                i6 = eq9.r(((mkc) wjcVar).title, null, true).length();
                            } else if (((wjcVar instanceof ilc) || (wjcVar instanceof llc) || (wjcVar instanceof dkc) || (wjcVar instanceof mlc) || H3(wjcVar)) && (z3 = cq9.z(hm0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                wjc Y32 = Y3(hm0Var3.b);
                                cq9.b(Y32, subSequence2);
                                arrayList2.add(new hm0(Y32, hm0Var3.c, hm0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (hm0) arrayList2.get(i7));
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
                        CharSequence z4 = cq9.z(((hm0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        cq9.b(hm0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    C4();
                    this.y3.e(false);
                    this.j3.O(false);
                    dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    post(new ml9(this, hm0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                hm0Var = (hm0) arrayList3.get(i);
                hm0 hm0Var32 = (hm0) arrayList3.get(i2);
                z = cq9.z(hm0Var.b);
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
                dl9Var = this.U3;
                if (dl9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                hm0Var = (hm0) c50.g(1, arrayList);
                if (hm0Var != null) {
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
                dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                }
                post(new ml9(this, hm0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean V1(hm0 hm0Var, hm0 hm0Var2, int i) {
        if (F3(hm0Var.b)) {
            wjc wjcVar = hm0Var2.b;
            ArrayList arrayList = hm0Var2.k;
            if (F3(wjcVar)) {
                View L1 = L1(hm0Var2);
                if (L1 instanceof cq9) {
                    gk9 editText = ((cq9) L1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = wx3.n(cq9.z(hm0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, H3(hm0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        cq9.b(hm0Var.b, editText.getText());
                        hm0Var2.b = hm0Var.b;
                        hm0Var2.c = hm0Var.c;
                        hm0Var2.d = hm0Var.d;
                        hm0Var2.e = hm0Var.e;
                        hm0Var2.f = hm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(hm0Var.k);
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

    public final hm0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                if (cq9Var.getEditText().isFocused() || (cq9Var.l() && cq9Var.h.isFocused())) {
                    return cq9Var.getRow();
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
            hm0 hm0Var = (hm0) arrayList.get(i3);
            if (C3(hm0Var)) {
                i2++;
            } else if (hm0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void V4(View view) {
        rc9 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        cm9 cm9Var = this.y3;
        if (cm9Var.w()) {
            cm9Var.e(false);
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
    public final void W1(wjc wjcVar) {
        dl9 dl9Var;
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.d();
        }
        hm0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (indexOf >= 0 && (V2.b instanceof dkc)) {
            long a = tj9.a();
            urc urcVar = ((dkc) V2.b).caption_text;
            if (urcVar != null && !(urcVar instanceof isc)) {
                this.x3.put(Long.valueOf(a), urcVar);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new ilc();
        }
        boolean z = indexOf >= 0 && !V2.k.isEmpty();
        if (indexOf >= 0) {
            wjc wjcVar2 = V2.b;
            if ((wjcVar2 instanceof ilc) && V2.g == null && cq9.y(wjcVar2).isEmpty()) {
                V2.b = wjcVar;
                this.n4 = V2;
                if (q3(wjcVar)) {
                    int indexOf2 = arrayList.indexOf(V2) + 1;
                    if (indexOf2 >= arrayList.size() || J3(((hm0) arrayList.get(indexOf2)).b)) {
                        hm0 hm0Var = new hm0(new ilc(), 0, 0);
                        if (z) {
                            hm0Var.k.addAll(V2.k);
                        }
                        arrayList.add(indexOf2, hm0Var);
                        V2 = hm0Var;
                    } else {
                        V2 = (hm0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.h();
                }
                post(new kl9(this, V2, (byte) 12));
            }
        }
        hm0 hm0Var2 = new hm0(wjcVar, 0, 0);
        if (z) {
            hm0Var2.k.addAll(V2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, hm0Var2);
        } else {
            arrayList.add(hm0Var2);
        }
        V2 = hm0Var2;
        this.n4 = V2;
        if (q3(wjcVar)) {
        }
        this.j3.O(false);
        dl9Var = this.U3;
        if (dl9Var != null) {
        }
        post(new kl9(this, V2, (byte) 12));
    }

    public final tp9 W2() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return Z2((gk9) findFocus);
        }
        return null;
    }

    public final void W4(hm0 hm0Var, f47 f47Var, ds6 ds6Var) {
        rn9 rn9Var = (rn9) this.k4.remove(f47Var);
        if (rn9Var != null) {
            rn9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        nn9 nn9Var = (nn9) identityHashMap.remove(f47Var);
        if (nn9Var != null) {
            nn9Var.a();
        }
        f47Var.a = (byte) 1;
        f47Var.f = 0.0f;
        nn9 nn9Var2 = new nn9(this.q3, ds6Var, new c27((Object) this, (Object) f47Var, (Object) hm0Var, (byte) 13));
        identityHashMap.put(f47Var, nn9Var2);
        if (nn9Var2.f || nn9Var2.h || nn9Var2.n) {
            return;
        }
        nn9Var2.f = true;
        int i = ds6Var.F;
        int i2 = ds6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(ds6Var.I, options);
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
            int i3 = ds6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            bmf bmfVar2 = new bmf();
            bmfVar2.a = 0L;
            bmfVar2.d = 0.0f;
            long j = 3000;
            bmfVar2.b = Math.min(3000L, ds6Var.t);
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
            bmfVar2.o = ds6Var.I;
            bmfVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            bmfVar2.r = j;
            bmfVar2.n = 30;
            bmfVar2.w = j;
            bmfVar2.B = ds6Var.o;
            String str = ds6Var.k;
            if (str != null) {
                bmfVar2.C = str;
                ArrayList arrayList2 = ds6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = ds6Var.q;
                }
                bmfVar2.H = arrayList;
            } else {
                bmfVar2.C = ds6Var.j;
                bmfVar2.H = ds6Var.p;
            }
            bmfVar2.J = true;
            wr6 wr6Var = ds6Var.A;
            if (wr6Var != null) {
                int i5 = wr6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * wr6Var.e);
                i2 = (int) (i2 * wr6Var.f);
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
                i7 = loa.h(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = loa.h(i8, 16.0f, 1) << 4;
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
        nn9Var2.d = bmfVar;
        if (bmfVar == null || !bmfVar.b()) {
            nn9Var2.b();
            return;
        }
        thc thcVar = new thc();
        thcVar.id = 1;
        String absolutePath = new File(le4.B(4), "rich_anim_" + oia.p() + ".mp4").getAbsolutePath();
        nn9Var2.e = absolutePath;
        thcVar.attachPath = absolutePath;
        z77 z77Var = new z77(nn9Var2.a, thcVar, null, false, false);
        nn9Var2.c = z77Var;
        z77Var.r0 = nn9Var2.d;
        ws7 f3 = ws7.f(nn9Var2.a);
        f3.a(nn9Var2, ws7.c2);
        f3.a(nn9Var2, ws7.d2);
        f3.a(nn9Var2, ws7.e2);
        MediaController.x().e0(nn9Var2.c, false, false, false);
    }

    public final TLRPC.Document X2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.w3.size(); i2++) {
            for (f47 f47Var : W3((hm0) this.w3.get(i2))) {
                if (f47Var != null && (document2 = f47Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        trc trcVar = this.v3;
        if (trcVar != null && (arrayList = trcVar.documents) != null) {
            int size = arrayList.size();
            while (i < size) {
                TLRPC.Document document3 = arrayList.get(i);
                i++;
                TLRPC.Document document4 = document3;
                if (document4 != null && document4.id == j) {
                    return document4;
                }
            }
        }
        HashMap hashMap = mn9.a;
        synchronized (mn9.class) {
            document = j != 0 ? (TLRPC.Document) mn9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void X4(hm0 hm0Var, f47 f47Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        rn9 rn9Var = (rn9) identityHashMap.remove(f47Var);
        if (rn9Var != null) {
            rn9Var.b();
        }
        rn9 rn9Var2 = new rn9(this.q3, str, z, i, i2, i3, new bm9(this, f47Var, hm0Var));
        identityHashMap.put(f47Var, rn9Var2);
        rn9Var2.d();
    }

    public final void Y1(hm0 hm0Var, ds6 ds6Var) {
        om9 om9Var;
        if (hm0Var == null || !I3(hm0Var.b)) {
            return;
        }
        String str = ds6Var.h;
        if (str == null) {
            str = ds6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        f47 Z3 = Z3(ds6Var, str2);
        boolean c = nn9.c(ds6Var);
        wjc wlcVar = (ds6Var.b || c) ? new wlc() : new jlc();
        if (G3(hm0Var.b)) {
            l3(hm0Var.b).add(wlcVar);
            ArrayList arrayList = hm0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                hm0Var.h = arrayList;
            }
            arrayList.add(Z3);
        } else {
            f47 f47Var = hm0Var.g;
            if (f47Var == null || f47Var.a == 0) {
                hm0Var.b = wlcVar;
                hm0Var.g = Z3;
            } else {
                jkc jkcVar = new jkc();
                jkcVar.caption = hm0Var.b.caption;
                gk4.p(jkcVar);
                ArrayList<wjc> arrayList2 = new ArrayList<>();
                jkcVar.items = arrayList2;
                arrayList2.add(hm0Var.b);
                jkcVar.items.add(wlcVar);
                ArrayList arrayList3 = new ArrayList();
                hm0Var.h = arrayList3;
                arrayList3.add(hm0Var.g);
                hm0Var.h.add(Z3);
                hm0Var.g = null;
                hm0Var.b = jkcVar;
            }
        }
        this.j3.O(false);
        x4(hm0Var);
        if (c) {
            W4(hm0Var, Z3, ds6Var);
            om9Var = this;
        } else {
            om9Var = this;
            om9Var.X4(hm0Var, Z3, str2, ds6Var.b, ds6Var.F, ds6Var.G, ds6Var.E);
        }
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        om9Var.s3.onContentChanged();
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!hm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    hm0 hm0Var2 = (hm0) arrayList.get(i5);
                    if (C3(hm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((mkc) hm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (hm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    wjc wjcVar = hm0Var.b;
                    if (!J3(wjcVar) || q3(wjcVar) || (wjcVar instanceof slc)) {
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

    public final Editable Y4(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        return L1 instanceof cq9 ? ((cq9) L1).getEditText().getText() : cq9.z(hm0Var.b);
    }

    public final void Z1(trc trcVar) {
        ArrayList<wjc> arrayList;
        int indexOf;
        if (trcVar == null || (arrayList = trcVar.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        trc trcVar2 = this.v3;
        if (trcVar2 == null) {
            this.v3 = trcVar;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
            if (arrayList2 != null) {
                trcVar2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = trcVar.documents;
            if (arrayList3 != null) {
                this.v3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        b3(arrayList4, trcVar.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            F4((hm0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        hm0 V2 = V2();
        if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
            wjc wjcVar = V2.b;
            if ((wjcVar instanceof ilc) && cq9.y(wjcVar).isEmpty()) {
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
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.onContentChanged();
        }
    }

    public final gk9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (L4 instanceof tp9) {
            return ((tp9) L4).n(i2);
        }
        return null;
    }

    public final hm0 a2(hm0 hm0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        hm0 hm0Var2 = (hm0) arrayList.get(i2);
        if (hm0Var2.t != 0) {
            return hm0Var2;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                cq9Var.f.L();
                cq9Var.h.L();
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).getEditText().L();
            }
        }
    }

    public final hm0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!hm0Var.i) {
                if (hm0Var.t == 0) {
                    wjc wjcVar = hm0Var.b;
                    if (J3(wjcVar) && !q3(wjcVar) && !(wjcVar instanceof slc)) {
                    }
                }
                return hm0Var;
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
        kgf kgfVar;
        String str;
        tp9 tp9Var;
        gqe model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        dl9 dl9Var;
        int i6 = i2;
        int i7 = i4;
        hm0 J4 = J4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        hm0 hm0Var = (hm0) arrayList.get(indexOf);
        hm0 hm0Var2 = (hm0) arrayList.get(indexOf2);
        cm9 cm9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && C3(hm0Var)) {
            View L1 = L1(hm0Var);
            if (!(L1 instanceof vj9) || !(hm0Var.b instanceof mkc)) {
                return true;
            }
            gk9 editText = ((vj9) L1).getEditText();
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.d();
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
            int y = dd8.y(i6, i7, length4, 0);
            spannableStringBuilder.replace(y, dd8.w(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((mkc) hm0Var.b).title = eq9.f(spannableStringBuilder);
            int length5 = sb2.length() + y;
            cm9Var.e(false);
            dl9 dl9Var3 = this.U3;
            if (dl9Var3 != null) {
                dl9Var3.h();
            }
            post(new rl9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            kgfVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                dl9 dl9Var4 = this.U3;
                if (dl9Var4 != null) {
                    dl9Var4.d();
                }
                wjc wjcVar = hm0Var.b;
                boolean z2 = wjcVar instanceof slc;
                boolean z3 = hm0Var2.b instanceof slc;
                mm9 mm9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = cm9Var.q0;
                        int i13 = cm9Var.t0;
                        View L12 = L1(hm0Var);
                        if ((L12 instanceof tp9) && (model = (tp9Var = (tp9) L12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                wjc wjcVar2 = hm0Var.b;
                                if (wjcVar2 instanceof slc) {
                                    slc slcVar = (slc) wjcVar2;
                                    dl9 dl9Var5 = this.U3;
                                    if (dl9Var5 != null) {
                                        dl9Var5.d();
                                    }
                                    String l = eq9.l(slcVar.title);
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
                                    ssc sscVar = new ssc();
                                    sscVar.text_plain = str2;
                                    slcVar.title = sscVar;
                                    gk9 titleEditText = tp9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    cm9Var.e(false);
                                    dl9 dl9Var6 = this.U3;
                                    if (dl9Var6 != null) {
                                        dl9Var6.h();
                                    }
                                    mm9Var.onContentChanged();
                                    post(new rl9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    dl9 dl9Var7 = this.U3;
                                    if (dl9Var7 != null) {
                                        dl9Var7.d();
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
                                    kmc kmcVar = (kmc) arrayList2.get(i15);
                                    kmc kmcVar2 = (kmc) arrayList2.get(i16);
                                    if (i15 == i16) {
                                        String g = gqe.g(kmcVar);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        gqe.c(kmcVar, str3);
                                        wp9 m = tp9Var.getGrid().m(kmcVar);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = gqe.g(kmcVar);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        gqe.c(kmcVar, concat);
                                        wp9 m2 = tp9Var.getGrid().m(kmcVar);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            kmc kmcVar3 = (kmc) arrayList2.get(i18);
                                            gqe.c(kmcVar3, "");
                                            wp9 m3 = tp9Var.getGrid().m(kmcVar3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = gqe.g(kmcVar2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        gqe.c(kmcVar2, substring);
                                        wp9 m4 = tp9Var.getGrid().m(kmcVar2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    cm9Var.e(false);
                                    dl9 dl9Var8 = this.U3;
                                    if (dl9Var8 != null) {
                                        dl9Var8.h();
                                    }
                                    post(new lw8((Object) tp9Var, (Object) kmcVar, i19, (byte) 6));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean q3 = q3(wjcVar);
                    boolean q32 = q3(hm0Var2.b);
                    if (q3) {
                        if (q32 && indexOf == indexOf2) {
                            View L13 = L1(hm0Var);
                            if (L13 instanceof qj9) {
                                qj9 qj9Var = (qj9) L13;
                                gk9 captionEditText = qj9Var.getCaptionEditText();
                                dl9 dl9Var9 = this.U3;
                                if (dl9Var9 != null) {
                                    dl9Var9.d();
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
                                int y2 = dd8.y(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(y2, dd8.w(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                qj9Var.b();
                                int length8 = sb8.length() + y2;
                                cm9Var.e(false);
                                dl9 dl9Var10 = this.U3;
                                if (dl9Var10 != null) {
                                    dl9Var10.h();
                                }
                                post(new rl9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!q32) {
                        if (indexOf == indexOf2 && cq9.n(hm0Var.b) && cm9Var.q0 == i11 && cm9Var.t0 == i11) {
                            View L14 = L1(hm0Var);
                            if (L14 instanceof cq9) {
                                cq9 cq9Var = (cq9) L14;
                                gk9 authorEditText = cq9Var.getAuthorEditText();
                                dl9 dl9Var11 = this.U3;
                                if (dl9Var11 != null) {
                                    dl9Var11.d();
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
                                int y3 = dd8.y(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(y3, dd8.w(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                cq9Var.v();
                                int length10 = sb10.length() + y3;
                                cm9Var.e(false);
                                dl9 dl9Var12 = this.U3;
                                if (dl9Var12 != null) {
                                    dl9Var12.h();
                                }
                                mm9Var.onContentChanged();
                                post(new rl9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = cq9.z(hm0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : cq9.z(hm0Var2.b);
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
                            cq9.b(hm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            cq9.b(hm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            for (int i22 = 1; i22 < strArr.length - 1; i22++) {
                                ilc ilcVar = new ilc();
                                String str4 = strArr[i22];
                                ssc sscVar2 = new ssc();
                                sscVar2.text_plain = str4;
                                ilcVar.text = sscVar2;
                                int i23 = indexOf + i22;
                                int i24 = hm0Var.c;
                                int i25 = hm0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new hm0(ilcVar, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            ilc ilcVar2 = new ilc();
                            cq9.b(ilcVar2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = hm0Var.c;
                            int i27 = hm0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new hm0(ilcVar2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        C4();
                        hm0 hm0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (hm0) arrayList.get(indexOf);
                        byte b2 = 0;
                        cm9Var.e(false);
                        kgfVar.O(false);
                        dl9 dl9Var13 = this.U3;
                        if (dl9Var13 != null) {
                            dl9Var13.h();
                        }
                        post(new ml9(this, hm0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((hm0) arrayList.get(i10)).i || C3((hm0) arrayList.get(i10))) {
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
        hm0 hm0Var4 = (hm0) arrayList.get(indexOf);
        hm0 hm0Var5 = (hm0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || C3(hm0Var4) || hm0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || C3(hm0Var5) || hm0Var5.i) ? z ? 1 : 0 : false;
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
        dl9 dl9Var14 = this.U3;
        if (dl9Var14 != null) {
            dl9Var14.d();
        }
        if (!z8) {
            String y4 = cq9.y(hm0Var4.b);
            String substring2 = y4.substring(0, Math.max(0, Math.min(i6, y4.length())));
            if (!z9) {
                String y5 = cq9.y(hm0Var5.b);
                str = y5.substring(Math.max(0, Math.min(i7, y5.length())));
            }
            cq9.c(hm0Var4.b, substring2 + sb12 + str);
            arrayList.subList(i28 + 1, i5).clear();
            length3 = sb12.length() + substring2.length();
        } else {
            if (z9) {
                arrayList.subList(i28, i5).clear();
                ilc ilcVar3 = new ilc();
                ssc sscVar3 = new ssc();
                sscVar3.text_plain = sb12;
                ilcVar3.text = sscVar3;
                r6 = 0;
                hm0Var4 = new hm0(ilcVar3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), hm0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    hm0Var4 = new hm0(new ilc(), r6, r6);
                    arrayList.add(hm0Var4);
                    length3 = r6;
                }
                C4();
                cm9Var.e(r6);
                kgfVar.O(r6);
                dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.h();
                }
                post(new ml9(this, hm0Var4, length3, (byte) 3));
                return z;
            }
            String y6 = cq9.y(hm0Var5.b);
            cq9.c(hm0Var5.b, sb12.concat(y6.substring(Math.max(0, Math.min(i7, y6.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            hm0Var4 = hm0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        C4();
        cm9Var.e(r6);
        kgfVar.O(r6);
        dl9Var = this.U3;
        if (dl9Var != null) {
        }
        post(new ml9(this, hm0Var4, length3, (byte) 3));
        return z;
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!hm0Var.k.isEmpty() && cq9.n(hm0Var.b)) {
                long a = tj9.a();
                urc i2 = cq9.i(hm0Var.b);
                if (i2 != null && !(i2 instanceof isc)) {
                    this.x3.put(Long.valueOf(a), i2);
                }
                hm0Var.k.add(Long.valueOf(a));
                ilc ilcVar = new ilc();
                ilcVar.text = hm0Var.b.text;
                hm0Var.b = ilcVar;
            }
            i++;
        }
    }

    public final void c2() {
        cq9 cq9Var;
        hm0 hm0Var;
        yl9 yl9Var;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cq9) && (hm0Var = (cq9Var = (cq9) childAt).y) != null && (yl9Var = cq9Var.H) != null) {
                cq9Var.d(hm0Var, yl9Var, cq9Var.I);
            }
        }
    }

    public final void c4(hm0 hm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf < 0) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
        hm0Var2.k.addAll(hm0Var.k);
        arrayList.add(indexOf + 1, hm0Var2);
        C4();
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        post(new kl9(this, hm0Var2, (byte) 24));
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
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                if (M3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        hm0 hm0Var = (hm0) arrayList.get(i3);
                        boolean z = hm0Var.i;
                        ArrayList arrayList2 = hm0Var.k;
                        if (!z && !C3(hm0Var)) {
                            if (cq9.n(hm0Var.b)) {
                                ilc ilcVar = new ilc();
                                ilcVar.text = hm0Var.b.text;
                                hm0Var.b = ilcVar;
                            } else if (!arrayList2.isEmpty()) {
                                of4.w(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = tj9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        hm0 hm0Var2 = (hm0) arrayList.get(i4);
                        boolean z2 = hm0Var2.i;
                        ArrayList arrayList3 = hm0Var2.k;
                        if (!z2 && !C3(hm0Var2)) {
                            if (cq9.n(hm0Var2.b)) {
                                long a2 = tj9.a();
                                urc i5 = cq9.i(hm0Var2.b);
                                if (i5 != null && !(i5 instanceof isc)) {
                                    this.x3.put(Long.valueOf(a2), i5);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                ilc ilcVar2 = new ilc();
                                ilcVar2.text = hm0Var2.b.text;
                                hm0Var2.b = ilcVar2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                C2();
                b4();
                C4();
                cm9 cm9Var = this.y3;
                boolean z3 = cm9Var != null && cm9Var.w();
                hm0 hm0Var3 = (hm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                hm0 hm0Var4 = (hm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                if (z3) {
                    post(new yy8(this, hm0Var3, hm0Var4, (byte) 10));
                } else {
                    post(new kl9(this, hm0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        cm9 cm9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            hm0 hm0Var = (hm0) this.Y3.get(U3[0]);
            if (U3[0] == U32[0] || max == max2) {
                View L1 = L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    gk9 editText = cq9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(U3[1], length), Math.min(U32[1], length));
                }
            } else {
                View L12 = L1(hm0Var);
                View L13 = L1(this.Y3.get(U32[0]));
                if ((L12 instanceof cq9) && (L13 instanceof cq9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        cm9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        cm9Var.W(i3, cq9.y(((hm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    cq9 cq9Var2 = (cq9) L12;
                    int length2 = cq9Var2.getEditText().length();
                    if (U3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!cm9Var.i0(cq9Var2, 0, U3[1], length2)) {
                        cq9Var2.A();
                        return true;
                    }
                    cm9Var.a0(0, U32[1], (cq9) L13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList d3(int i, int i2, int i3, boolean z) {
        ekc ekcVar;
        boolean z2;
        om9 om9Var;
        int i4;
        int i5;
        om9 om9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            hm0 hm0Var = (hm0) arrayList2.get(i6);
            boolean z3 = hm0Var.i;
            ArrayList arrayList3 = hm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    hm0 hm0Var2 = (hm0) arrayList2.get(i7);
                    if (hm0Var2.k.size() <= i3 || ((Long) hm0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<wjc> d3 = this.d3(i6, i7, i3 + 1, true);
                if (d3.isEmpty()) {
                    ekcVar = null;
                } else {
                    urc urcVar = (urc) this.x3.get(l);
                    if (urcVar == null) {
                        urcVar = new isc();
                    }
                    if (d3.size() == 1 && (d3.get(0) instanceof ilc)) {
                        dkc dkcVar = new dkc();
                        dkcVar.text = d3.get(0).text != null ? d3.get(0).text : new isc();
                        dkcVar.caption_text = urcVar;
                        ekcVar = dkcVar;
                    } else {
                        ekcVar = new ekc();
                        ekcVar.blocks = d3;
                        ekcVar.caption_text = urcVar;
                    }
                }
                if (ekcVar != null) {
                    arrayList.add(ekcVar);
                }
                i6 = i7;
            } else if (C3(hm0Var)) {
                mkc mkcVar = (mkc) hm0Var.b;
                if (mkcVar.title == null) {
                    mkcVar.title = new isc();
                }
                int V3 = this.V3(i6);
                mkcVar.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(mkcVar);
                i6 = V3 + 1;
            } else {
                int i8 = hm0Var.c;
                if (i8 <= 0) {
                    O2(hm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    om9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (hm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        om9Var = this;
                    } else {
                        z2 = false;
                        om9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    wjc o2 = om9Var.o2(i6, i8, i4, i5, z2, iArr);
                    om9Var2 = om9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = om9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((wjc) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((wjc) c50.g(1, arrayList))) {
                of4.w(1, arrayList);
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
    public final boolean d4(hm0 hm0Var, boolean z) {
        int i;
        boolean z2;
        gk9 editText;
        Editable text;
        int i2;
        dl9 dl9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf >= 0) {
            wjc wjcVar = hm0Var.b;
            ArrayList arrayList2 = hm0Var.k;
            byte b = 1;
            if (H3(wjcVar) || (wjcVar instanceof llc) || (wjcVar instanceof dkc)) {
                g5(hm0Var, new ilc(), 0, 0, false, false);
                return true;
            }
            int i3 = hm0Var.c;
            byte b2 = 2;
            int i4 = -1;
            kgf kgfVar = this.j3;
            if (i3 > 0) {
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.d();
                }
                View L1 = L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    if (cq9Var.getEditText().isFocused()) {
                        i4 = cq9Var.getEditText().getSelectionEnd();
                    }
                }
                y2(indexOf);
                C4();
                if (!(findFocus() instanceof gk9)) {
                    kgfVar.O(false);
                    dl9 dl9Var3 = this.U3;
                    if (dl9Var3 != null) {
                        dl9Var3.h();
                    }
                    post(new tl9(this, hm0Var, b));
                    return true;
                }
                c2();
                dl9 dl9Var4 = this.U3;
                if (dl9Var4 != null) {
                    dl9Var4.h();
                }
                if (i4 >= 0) {
                    post(new ml9(this, hm0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((hm0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            hm0 hm0Var2 = (hm0) arrayList.get(indexOf - 1);
                            if (hm0Var2.k.size() > size) {
                            }
                        }
                        dl9Var = this.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        C2();
                        C4();
                        if (findFocus() instanceof gk9) {
                            kgfVar.O(false);
                            dl9 dl9Var5 = this.U3;
                            if (dl9Var5 != null) {
                                dl9Var5.h();
                            }
                            post(new tl9(this, hm0Var, b2));
                            return true;
                        }
                        l5();
                        dl9 dl9Var6 = this.U3;
                        if (dl9Var6 != null) {
                            dl9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((hm0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            hm0 hm0Var3 = (hm0) arrayList.get(i5);
                            if (hm0Var3.k.size() > size2) {
                            }
                        }
                    }
                    dl9Var = this.U3;
                    if (dl9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    C2();
                    C4();
                    if (findFocus() instanceof gk9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    hm0 hm0Var4 = (hm0) arrayList.get(i6);
                    if (hm0Var4.i && F3(hm0Var.b)) {
                        View L12 = L1(hm0Var);
                        if ((L12 instanceof cq9) && ((cq9) L12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                hm0 hm0Var5 = (hm0) arrayList.get(i8);
                                if (!hm0Var5.i) {
                                    if (C3(hm0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                dl9 dl9Var7 = this.U3;
                                if (dl9Var7 != null) {
                                    dl9Var7.d();
                                }
                                ((mkc) ((hm0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, hm0Var);
                                hm0 hm0Var6 = (hm0) arrayList.get(indexOf - 2);
                                if (C3(hm0Var6) || hm0Var6.i || !V1(hm0Var6, hm0Var, i6)) {
                                    C4();
                                    l5();
                                }
                                dl9 dl9Var8 = this.U3;
                                if (dl9Var8 != null) {
                                    dl9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (C3(hm0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((hm0) arrayList.get(i2)).i && F3(hm0Var.b)) {
                        View L13 = L1(hm0Var);
                        if ((L13 instanceof cq9) && ((cq9) L13).getEditText().isFocused()) {
                            dl9 dl9Var9 = this.U3;
                            if (dl9Var9 != null) {
                                dl9Var9.d();
                            }
                            gk9 editText2 = ((cq9) L1(hm0Var)).getEditText();
                            CharSequence m = wx3.m(eq9.r(((mkc) hm0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            cq9.b(hm0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            C4();
                            l5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            dl9 dl9Var10 = this.U3;
                            if (dl9Var10 != null) {
                                dl9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (C3(hm0Var4) || hm0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (C3(hm0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((hm0) arrayList.get(i)).i)) {
                            return true;
                        }
                        dl9 dl9Var11 = this.U3;
                        if (dl9Var11 != null) {
                            dl9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        C4();
                        kgfVar.O(false);
                        dl9 dl9Var12 = this.U3;
                        if (dl9Var12 != null) {
                            dl9Var12.h();
                        }
                        post(new tl9(this, hm0Var4, (byte) 3));
                        return true;
                    }
                    boolean J3 = J3(hm0Var4.b);
                    dl9 dl9Var13 = this.U3;
                    byte b3 = 4;
                    if (J3) {
                        if (dl9Var13 != null) {
                            dl9Var13.d();
                        }
                        arrayList.remove(i6);
                        C4();
                        if (!(findFocus() instanceof gk9)) {
                            kgfVar.O(false);
                            dl9 dl9Var14 = this.U3;
                            if (dl9Var14 != null) {
                                dl9Var14.h();
                            }
                            post(new tl9(this, hm0Var, b3));
                            return true;
                        }
                        l5();
                        dl9 dl9Var15 = this.U3;
                        if (dl9Var15 != null) {
                            dl9Var15.h();
                            return true;
                        }
                    } else {
                        if (dl9Var13 != null) {
                            dl9Var13.d();
                        }
                        if (!V1(hm0Var4, hm0Var, indexOf)) {
                            View L14 = L1(hm0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(hm0Var);
                            if (!(L14 instanceof cq9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = cq9.z(hm0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) cq9.z(hm0Var.b));
                                cq9.b(hm0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                C2();
                                C4();
                                kgfVar.O(false);
                                dl9 dl9Var16 = this.U3;
                                if (dl9Var16 != null) {
                                    dl9Var16.h();
                                }
                                post(new ml9(this, hm0Var4, length2, (byte) 5));
                                return true;
                            }
                            cq9 cq9Var2 = (cq9) L14;
                            gk9 editText3 = cq9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = cq9.z(hm0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            cq9.b(hm0Var4.b, editText3.getText());
                            View L15 = L1(hm0Var);
                            if (!(L15 instanceof cq9) || (text = (editText = ((cq9) L15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            cq9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean C2 = C2();
                            C4();
                            if (C2) {
                                kgfVar.O(false);
                                dl9 dl9Var17 = this.U3;
                                if (dl9Var17 != null) {
                                    dl9Var17.h();
                                }
                                post(new ml9(this, hm0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            kgfVar.T();
                            z4(indexOf);
                            ac9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            kgfVar.s(indexOf2);
                            if ((hm0Var4.d > 0 || hm0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                kgfVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new ll9(this, itemAnimator, (byte) 2));
                            dl9 dl9Var18 = this.U3;
                            if (dl9Var18 == null) {
                                return z2;
                            }
                            dl9Var18.h();
                            return z2;
                        }
                        dl9 dl9Var19 = this.U3;
                        if (dl9Var19 != null) {
                            dl9Var19.h();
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
    public final void d5(hm0 hm0Var, wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        hm0 hm0Var2;
        dl9 dl9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf >= 0) {
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.d();
            }
            hm0Var.b = wjcVar;
            hm0Var.c = i;
            hm0Var.d = i2;
            hm0Var.e = z;
            hm0Var.f = z2;
            C4();
            boolean z3 = wjcVar instanceof slc;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || J3(((hm0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new hm0(new ilc(), 0, 0));
                }
            } else if (J3(wjcVar)) {
                if (I3(wjcVar) && hm0Var.g == null) {
                    hm0Var.g = new f47();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || J3(((hm0) arrayList.get(i4)).b)) {
                    hm0Var2 = new hm0(new ilc(), 0, 0);
                    arrayList.add(i4, hm0Var2);
                } else {
                    hm0Var2 = (hm0) arrayList.get(i4);
                }
                if (hm0Var2 == hm0Var || z3 || J3(wjcVar) || !(findFocus() instanceof gk9)) {
                    this.j3.O(false);
                    dl9Var = this.U3;
                    if (dl9Var != null) {
                        dl9Var.h();
                    }
                    post(new kl9(this, hm0Var2, (byte) 20));
                }
                c2();
                dl9 dl9Var3 = this.U3;
                if (dl9Var3 != null) {
                    dl9Var3.h();
                }
                View L1 = L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(cq9Var.getEditText().length());
                    return;
                }
                return;
            }
            hm0Var2 = hm0Var;
            if (hm0Var2 == hm0Var) {
            }
            this.j3.O(false);
            dl9Var = this.U3;
            if (dl9Var != null) {
            }
            post(new kl9(this, hm0Var2, (byte) 20));
        }
    }

    @Override // pgf, rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        hm0 hm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        hm0 hm0Var2;
        hm0 hm0Var3;
        float f;
        hm0 hm0Var4;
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
                hm0 hm0Var5 = (U < 0 || U >= arrayList.size()) ? null : (hm0) arrayList.get(U);
                if (hm0Var5 != null) {
                    ArrayList arrayList3 = hm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    pf9 pf9Var = new pf9(this);
                    this.B4 = pf9Var;
                    pf9Var.a(null, null, null, this.r3, 1);
                    a8i.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    hm0 hm0Var6 = null;
                    hm0 hm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            hm0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (hm0) arrayList.get(U2);
                            if (hm0Var != null) {
                                ArrayList arrayList4 = hm0Var.k;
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
                            hm0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            hm0Var2 = hm0Var6;
                            hm0Var3 = hm0Var7;
                            f = f3;
                        } else {
                            int u4 = u4(i6, hm0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, hm0Var7, false);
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
                                int A = zo6.A(16.0f, getWidth(), M);
                                if (A - M2 > pm.M(8.0f)) {
                                    float floor = (float) Math.floor(oia.U0 / 3.0f);
                                    RectF rectF = pm.P;
                                    rectF.set(M2, u4 + f2, A, f4 - u42);
                                    hm0Var2 = hm0Var6;
                                    hm0Var3 = hm0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            hm0Var2 = hm0Var6;
                            hm0Var3 = hm0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            hm0Var7 = hm0Var3;
                            f3 = f;
                            hm0Var4 = hm0Var2;
                        } else {
                            if (z2) {
                                hm0Var4 = hm0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                hm0Var4 = hm0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (hm0Var == null || hm0Var != this.d4) {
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
                            hm0Var7 = hm0Var;
                        }
                        i7++;
                        hm0Var6 = hm0Var4;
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
            hm0 hm0Var = (hm0) arrayList6.get(i6);
            ArrayList arrayList7 = hm0Var.j;
            ArrayList arrayList8 = hm0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (hm0Var.i) {
                if (!arrayList.isEmpty()) {
                    of4.w(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new tj9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((tj9) arrayList.get(i9));
                }
                int max = Math.max(i5, hm0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = hm0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(tj9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !J3(hm0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(hm0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new tj9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new tj9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (C3(hm0Var)) {
                    boolean z = ((mkc) hm0Var.b).open;
                    tj9.a();
                    arrayList.add(new tj9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (cq9.n(hm0Var.b)) {
                    tj9.a();
                    arrayList7.add(new tj9());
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
    public final boolean e4(hm0 hm0Var, boolean z) {
        int i;
        dl9 dl9Var;
        int indexOf = this.w3.indexOf(hm0Var);
        if (indexOf >= 0) {
            View L1 = L1(hm0Var);
            if (L1 instanceof cq9) {
                cq9 cq9Var = (cq9) L1;
                if (cq9Var.getEditText().isFocused()) {
                    i = cq9Var.getEditText().getSelectionEnd();
                    dl9Var = this.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    if (v3(indexOf, z, false)) {
                        C4();
                        if (findFocus() instanceof gk9) {
                            c2();
                        } else {
                            this.j3.O(false);
                        }
                        dl9 dl9Var2 = this.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new ml9(this, hm0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            dl9Var = this.U3;
            if (dl9Var != null) {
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
        tp9 tp9Var;
        int[] n5;
        int[] n52;
        ArrayList arrayList;
        boolean z;
        int length;
        qj9 qj9Var;
        cq9 cq9Var;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        cm9 cm9Var = this.y3;
        boolean w = cm9Var.w();
        SparseIntArray sparseIntArray = cm9Var.y0;
        ocb ocbVar = cm9Var.m0;
        zse zseVar = null;
        if (w) {
            int i = cm9Var.p0;
            if (i == cm9Var.s0) {
                View L4 = L4(i);
                if ((L4 instanceof tp9) && (((n5 = n5((tp9Var = (tp9) L4))) == null || cm9Var.q0 != 0 || cm9Var.r0 != 0 || cm9Var.t0 != n5[0] || cm9Var.u0 != n5[1]) && (n52 = n5(tp9Var)) != null)) {
                    int i2 = n52[0];
                    int i3 = n52[1];
                    ArrayList arrayList2 = cm9Var.A0;
                    int c0 = cm9Var.c0(tp9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        cm9Var.W = tp9Var;
                        cm9Var.s0 = c0;
                        cm9Var.p0 = c0;
                        cm9Var.q0 = 0;
                        cm9Var.t0 = i2;
                        cm9Var.r0 = 0;
                        cm9Var.u0 = i3;
                        cm9Var.u = 0;
                        cm9Var.v = i3;
                        cm9Var.B0 = c0;
                        cm9Var.D0 = 0;
                        cm9Var.C0 = 0;
                        cm9Var.g0(tp9Var, c0);
                        arrayList2.clear();
                        tp9Var.f(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            cm9Var.a = ((kte) arrayList2.get(0)).getX();
                            cm9Var.b = ((kte) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            cm9Var.a = ((kte) arrayList2.get(0)).getX();
                            cm9Var.b = ((kte) arrayList2.get(0)).getY();
                        }
                        lte lteVar = cm9Var.C;
                        if (lteVar != null) {
                            lteVar.setVisibility(0);
                        }
                        cm9Var.S();
                        cm9Var.v();
                        cm9Var.t();
                        pm.r(ocbVar);
                        pm.h3(ocbVar);
                        oci ociVar = cm9Var.D;
                        if (ociVar != null) {
                            ociVar.a(true);
                        }
                        tp9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            gk9 U2 = U2();
            if (U2 != 0 && U2.getText() != null && (length = U2.getText().length()) > 0) {
                tp9 Z2 = Z2(U2);
                if (Z2 != null) {
                    if (U2 == Z2.getTitleEditText()) {
                        l = 0;
                    } else {
                        wp9 q = Z2.q(U2);
                        l = q != null ? Z2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = cm9Var.i0(Z2, l, 0, length);
                    }
                } else {
                    if (!(U2 instanceof qj9)) {
                        ViewParent parent = U2.getParent();
                        while (true) {
                            if (parent == null) {
                                qj9Var = null;
                                break;
                            }
                            if (parent instanceof qj9) {
                                qj9Var = (qj9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        qj9Var = (qj9) U2;
                    }
                    if (qj9Var instanceof zse) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = cm9Var.i0((zse) qj9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = U2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                cq9Var = null;
                                break;
                            }
                            if (parent2 instanceof cq9) {
                                cq9Var = (cq9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (cq9Var != null) {
                            int i4 = U2 == cq9Var.getAuthorEditText() ? 1 : 0;
                            U2.setSelection(U2.getSelectionEnd());
                            z = cm9Var.i0(cq9Var, i4, 0, length);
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
            hm0 hm0Var = (hm0) arrayList.get(i5);
            long j = hm0Var.t;
            if (j != 0) {
                cm9Var.W(i5, eq9.l((urc) this.x3.get(Long.valueOf(j))));
            } else {
                cm9Var.W(i5, cq9.y(hm0Var.b));
                if (cq9.n(hm0Var.b)) {
                    String l2 = eq9.l(cq9.i(hm0Var.b));
                    if (!l2.isEmpty()) {
                        cm9Var.w0.put(65536 + i5, ate.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        hm0 hm0Var2 = (hm0) arrayList.get(size);
        String l3 = (hm0Var2.t == 0 && cq9.n(hm0Var2.b)) ? eq9.l(cq9.i(hm0Var2.b)) : "";
        if (l3.isEmpty()) {
            cm9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (cm9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= cm9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = cm9Var.F.getChildAt(i6);
                    if (childAt instanceof zse) {
                        zse zseVar2 = (zse) childAt;
                        if (cm9Var.c0(zseVar2) == size) {
                            zseVar = zseVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            cm9Var.W = zseVar;
            cm9Var.u = 0;
            cm9Var.v = length2;
            cm9Var.p0 = 0;
            cm9Var.s0 = size;
            cm9Var.q0 = 0;
            cm9Var.t0 = 1;
            cm9Var.r0 = 0;
            cm9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            cm9Var.B0 = 0;
            cm9Var.D0 = 0;
            cm9Var.C0 = 0;
            lte lteVar2 = cm9Var.C;
            if (lteVar2 != null) {
                lteVar2.setVisibility(0);
            }
            cm9Var.S();
            cm9Var.v();
            cm9Var.t();
            pm.r(ocbVar);
            pm.h3(ocbVar);
            oci ociVar2 = cm9Var.D;
            if (ociVar2 != null) {
                ociVar2.a(true);
            }
        }
        return true;
    }

    public final void f2(z77 z77Var) {
        TLRPC.Document I0;
        if (z77Var == null || (I0 = z77Var.I0()) == null) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        zjc zjcVar = new zjc();
        hm0 hm0Var = new hm0(zjcVar, 0, 0);
        f47 f47Var = new f47();
        hm0Var.g = f47Var;
        f47Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            fac facVar = z77Var.k;
            String str = facVar != null ? facVar.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f47 f47Var2 = hm0Var.g;
            f47Var2.i = I0;
            f47Var2.e = str;
            f47Var2.a = (byte) 1;
            f47Var2.f = 0.0f;
        } else {
            f47Var.h = I0;
            f47Var.i = I0;
            f47Var.a = (byte) 2;
            zjcVar.audio_id = j;
        }
        z3(hm0Var);
        if (z) {
            f47 f47Var3 = hm0Var.g;
            String str2 = f47Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            rn9 rn9Var = (rn9) identityHashMap.remove(f47Var3);
            if (rn9Var != null) {
                rn9Var.b();
            }
            rn9 rn9Var2 = new rn9(this.q3, str2, I0, new am9(this, f47Var3, hm0Var));
            identityHashMap.put(f47Var3, rn9Var2);
            rn9Var2.d();
        }
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean f3() {
        ArrayList arrayList = this.w3;
        hm0 hm0Var = arrayList.isEmpty() ? null : (hm0) c50.g(1, arrayList);
        if (hm0Var != null && !J3(hm0Var.b) && !hm0Var.i && !C3(hm0Var) && !P2(hm0Var.b)) {
            if (!(L1(hm0Var) instanceof cq9)) {
                return false;
            }
            j3(hm0Var);
            return true;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
        arrayList.add(hm0Var2);
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        post(new kl9(this, hm0Var2, (byte) 19));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.h();
        }
        this.s3.w();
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
        wp9 m;
        int lineForVertical3;
        if (view != 0) {
            cm9 cm9Var = this.y3;
            if (!cm9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof cq9) {
                    cq9 cq9Var = (cq9) view;
                    gk9 gk9Var = cq9Var.h;
                    gk9 gk9Var2 = cq9Var.f;
                    LinearLayout linearLayout = cq9Var.b;
                    if (cq9.x(gk9Var2, gk9Var2.getLeft() + linearLayout.getLeft(), gk9Var2.getTop() + linearLayout.getTop(), left, top) || (gk9Var.getVisibility() == 0 && cq9.x(gk9Var, gk9Var.getLeft(), gk9Var.getTop(), left, top))) {
                        cm9Var.j0(cq9Var, left, top);
                        cm9Var.k0();
                        return true;
                    }
                } else if (view instanceof tp9) {
                    tp9 tp9Var = (tp9) view;
                    sp9 sp9Var = tp9Var.x;
                    sm9 sm9Var = tp9Var.s;
                    vp9 vp9Var = tp9Var.w;
                    kmc o = tp9Var.o(left, top);
                    if (o != null && (m = vp9Var.m(o)) != null) {
                        gk9 gk9Var3 = m.a;
                        int scrollX = sm9Var.getScrollX() + (((left - sm9Var.getLeft()) - sp9Var.getLeft()) - vp9Var.getLeft());
                        int top2 = ((top - sm9Var.getTop()) - sp9Var.getTop()) - vp9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - gk9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - gk9Var3.getTop();
                        Layout layout = gk9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - gk9Var3.getPaddingTop();
                            int paddingLeft = left2 - gk9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    gk9 gk9Var4 = tp9Var.r;
                    Layout layout2 = gk9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (gk9Var4.getPaddingLeft() + gk9Var4.getLeft());
                        int paddingTop2 = top - (gk9Var4.getPaddingTop() + gk9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof qj9) {
                    if (((qj9) view).a(left, top)) {
                        cm9Var.j0(view, left, top);
                        cm9Var.k0();
                        return true;
                    }
                } else if (view instanceof vj9) {
                    vj9 vj9Var = (vj9) view;
                    gk9 gk9Var5 = vj9Var.d;
                    Layout layout3 = gk9Var5.getLayout();
                    if (layout3 != null && gk9Var5.length() != 0) {
                        int paddingLeft3 = left - (gk9Var5.getPaddingLeft() + gk9Var5.getLeft());
                        int paddingTop3 = top - (gk9Var5.getPaddingTop() + gk9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = pm.M(24.0f);
                            int max = Math.max(0, (gk9Var5.getWidth() - gk9Var5.getPaddingLeft()) - gk9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                cm9Var.j0(vj9Var, left, top);
                                cm9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof hn9) {
                    hn9 hn9Var = (hn9) view;
                    if (hn9Var.x != null) {
                        int[] iArr = new int[4];
                        hn9Var.j(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            cm9Var.j0(view, left, top);
                            cm9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void g2(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            TLRPC.TL_document tL_document = new TLRPC.TL_document();
            tL_document.id = 0L;
            tL_document.dc_id = 0;
            tL_document.size = file.length();
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            String mimeTypeFromExtension = (lastIndexOf < 0 || (i = lastIndexOf + 1) >= name.length()) ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(i).toLowerCase());
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                mimeTypeFromExtension = "application/octet-stream";
            }
            tL_document.mime_type = mimeTypeFromExtension;
            mvb mvbVar = new mvb();
            mvbVar.file_name = name;
            tL_document.attributes.add(mvbVar);
            h2(tL_document, str);
        }
    }

    public final void g3(hm0 hm0Var, boolean z) {
        View L1 = L1(hm0Var);
        if (!(L1 instanceof np9)) {
            h3(hm0Var, z);
            return;
        }
        gk9 gk9Var = ((np9) L1).r;
        gk9Var.P();
        gk9Var.setSelection(z ? gk9Var.length() : 0);
    }

    public final void g4() {
        int length;
        int y;
        int w;
        int length2;
        int y2;
        int w2;
        int length3;
        int y3;
        int w3;
        int length4;
        int y4;
        int w4;
        gk9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        cm9 cm9Var = this.y3;
        if (Q3) {
            int i = cm9Var.p0;
            int i2 = cm9Var.q0;
            if (i2 != cm9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = dd8.y(cm9Var.r0, cm9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = dd8.w(cm9Var.r0, cm9Var.u0, length5, 0))) {
                return;
            }
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            if (eq9.h(Z4.getText(), y5, w5)) {
                eq9.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                y4();
            }
            Z4.Y1 = y5;
            Z4.Z1 = w5;
            Z4.D();
            return;
        }
        if (D3()) {
            int i3 = cm9Var.p0;
            gk9 N2 = N2(i3);
            if (N2 == null || (y4 = dd8.y(cm9Var.r0, cm9Var.u0, (length4 = N2.length()), 0)) >= (w4 = dd8.w(cm9Var.r0, cm9Var.u0, length4, 0))) {
                return;
            }
            dl9 dl9Var3 = this.U3;
            if (dl9Var3 != null) {
                dl9Var3.d();
            }
            if (eq9.h(N2.getText(), y4, w4)) {
                eq9.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                dl9 dl9Var4 = this.U3;
                if (dl9Var4 != null) {
                    dl9Var4.h();
                }
                y4();
            }
            N2.Y1 = y4;
            N2.Z1 = w4;
            N2.D();
            return;
        }
        if (B3()) {
            int i4 = cm9Var.p0;
            gk9 x2 = x2(i4);
            if (x2 == null || (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = x2.length()), 0)) >= (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                return;
            }
            dl9 dl9Var5 = this.U3;
            if (dl9Var5 != null) {
                dl9Var5.d();
            }
            if (eq9.h(x2.getText(), y3, w3)) {
                eq9.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                dl9 dl9Var6 = this.U3;
                if (dl9Var6 != null) {
                    dl9Var6.h();
                }
                y4();
            }
            x2.Y1 = y3;
            x2.Z1 = w3;
            x2.D();
            return;
        }
        if (L3()) {
            int i5 = cm9Var.p0;
            gk9 t4 = t4(i5);
            if (t4 == null || (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = t4.length()), 0)) >= (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
                return;
            }
            dl9 dl9Var7 = this.U3;
            if (dl9Var7 != null) {
                dl9Var7.d();
            }
            if (eq9.h(t4.getText(), y2, w2)) {
                eq9.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                dl9 dl9Var8 = this.U3;
                if (dl9Var8 != null) {
                    dl9Var8.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t4.D();
            return;
        }
        cq9 R4 = R4();
        if (R4 == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
            return;
        }
        dl9 dl9Var9 = this.U3;
        if (dl9Var9 != null) {
            dl9Var9.d();
        }
        if (eq9.h(R4.getEditText().getText(), y, w)) {
            eq9.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            dl9 dl9Var10 = this.U3;
            if (dl9Var10 != null) {
                dl9Var10.h();
            }
            y4();
        }
        gk9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        R4.getEditText().D();
    }

    public final void g5(hm0 hm0Var, wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 == null || wjcVar == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(hm0Var2) < 0 || C3(hm0Var2) || hm0Var2.i) {
            return;
        }
        wjc wjcVar2 = hm0Var2.b;
        if (wjcVar != wjcVar2 && F3(wjcVar2) && F3(wjcVar)) {
            cq9 z22 = z2(arrayList.indexOf(hm0Var2));
            cq9.b(wjcVar, z22 != null ? z22.getEditText().getText() : cq9.z(hm0Var2.b));
            urc i3 = cq9.i(hm0Var2.b);
            if (i3 != null && cq9.i(wjcVar) != null) {
                if (wjcVar instanceof dkc) {
                    ((dkc) wjcVar).caption_text = i3;
                } else if (wjcVar instanceof mlc) {
                    ((mlc) wjcVar).caption_text = i3;
                }
            }
        }
        d5(hm0Var2, wjcVar, i, i2, z, z2);
    }

    public gk9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return (gk9) findFocus;
        }
        return null;
    }

    public dn9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public ate getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            okc okcVar = new okc();
            hm0 hm0Var = new hm0(okcVar, 0, 0);
            f47 f47Var = new f47();
            hm0Var.g = f47Var;
            f47Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                f47Var.h = document;
                f47Var.a = (byte) 2;
                okcVar.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !vp1.u(str)) {
                    return;
                }
                f47 f47Var2 = hm0Var.g;
                f47Var2.h = document;
                f47Var2.e = str;
                f47Var2.a = (byte) 1;
                f47Var2.f = 0.0f;
            }
            z3(hm0Var);
            if (z) {
                f47 f47Var3 = hm0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                rn9 rn9Var = (rn9) identityHashMap.remove(f47Var3);
                if (rn9Var != null) {
                    rn9Var.b();
                }
                rn9 rn9Var2 = new rn9(this.q3, str, document, new zl9(this, f47Var3, hm0Var, str));
                identityHashMap.put(f47Var3, rn9Var2);
                rn9Var2.d();
            }
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(hm0 hm0Var, boolean z) {
        View L1 = L1(hm0Var);
        if (!(L1 instanceof tp9)) {
            if (z && (L1 instanceof cq9)) {
                cq9 cq9Var = (cq9) L1;
                if (cq9Var.l()) {
                    cq9Var.g();
                    return;
                }
            }
            gk9 X3 = X3(L1);
            if (X3 == null) {
                i3(hm0Var);
                return;
            }
            X3.P();
            if (z) {
                X3.setSelection(X3.length());
                return;
            }
            return;
        }
        tp9 tp9Var = (tp9) L1;
        gk9 gk9Var = tp9Var.r;
        gqe gqeVar = tp9Var.J;
        if (gqeVar != null) {
            if (!z) {
                gk9Var.P();
                gk9Var.setSelection(0);
            } else {
                if (gqeVar.g.isEmpty()) {
                    return;
                }
                wp9 m = tp9Var.w.m((kmc) c50.g(1, tp9Var.J.g));
                if (m != null) {
                    gk9 gk9Var2 = m.a;
                    gk9Var2.P();
                    gk9Var2.setSelection(gk9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h4(int i) {
        dl9 dl9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int y;
        int w;
        int length2;
        int y2;
        int w2;
        int length3;
        int y3;
        int w3;
        dl9 dl9Var2;
        int i4;
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w()) {
            return;
        }
        boolean Q3 = Q3();
        mm9 mm9Var = this.s3;
        int i5 = 0;
        if (Q3) {
            int i6 = cm9Var.p0;
            int i7 = cm9Var.q0;
            int i8 = cm9Var.t0;
            int i9 = cm9Var.r0;
            int i10 = cm9Var.u0;
            boolean P3 = P3(i, i6, i7, i9, i8, i10);
            int B2 = !P3 ? B2(i) : 0;
            dl9 dl9Var3 = this.U3;
            if (dl9Var3 != null) {
                dl9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                gk9 Z4 = Z4(i6, i11);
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
            if (z2 && (dl9Var2 = this.U3) != null) {
                dl9Var2.h();
            }
            mm9Var.w();
            if (z2) {
                y4();
                return;
            }
            return;
        }
        if (D3()) {
            int i15 = cm9Var.p0;
            gk9 N2 = N2(i15);
            if (N2 == null || (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = N2.length()), 0)) >= (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (N2.c(y3, w3) & i) == 0;
            dl9 dl9Var4 = this.U3;
            if (dl9Var4 != null) {
                dl9Var4.d();
            }
            this.T3 = true;
            if (z3) {
                int B22 = B2(i);
                if (B22 != 0) {
                    N2.b(B22, y3, w3);
                }
                N2.a(i, y3, w3);
            } else {
                N2.b(i, y3, w3);
            }
            this.T3 = false;
            n4(i15);
            N2.f();
            N2.requestLayout();
            dl9 dl9Var5 = this.U3;
            if (dl9Var5 != null) {
                dl9Var5.h();
            }
            mm9Var.w();
            y4();
            return;
        }
        if (B3()) {
            int i16 = cm9Var.p0;
            gk9 x2 = x2(i16);
            if (x2 == null || (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = x2.length()), 0)) >= (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (x2.c(y2, w2) & i) == 0;
            int B23 = z4 ? B2(i) : 0;
            dl9 dl9Var6 = this.U3;
            if (dl9Var6 != null) {
                dl9Var6.d();
            }
            this.T3 = true;
            if (z4) {
                if (B23 != 0) {
                    x2.b(B23, y2, w2);
                }
                x2.a(i, y2, w2);
            } else {
                x2.b(i, y2, w2);
            }
            x2.f();
            x2.requestLayout();
            m4(i16);
            this.T3 = false;
            dl9 dl9Var7 = this.U3;
            if (dl9Var7 != null) {
                dl9Var7.h();
            }
            mm9Var.w();
            y4();
            return;
        }
        boolean L3 = L3();
        int i17 = cm9Var.p0;
        if (L3) {
            gk9 t4 = t4(i17);
            if (t4 == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = t4.length()), 0)) >= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (t4.c(y, w) & i) == 0;
            int B24 = z5 ? B2(i) : 0;
            dl9 dl9Var8 = this.U3;
            if (dl9Var8 != null) {
                dl9Var8.d();
            }
            this.T3 = true;
            if (z5) {
                if (B24 != 0) {
                    t4.b(B24, y, w);
                }
                t4.a(i, y, w);
            } else {
                t4.b(i, y, w);
            }
            t4.f();
            t4.requestLayout();
            o4(i17);
            this.T3 = false;
            dl9 dl9Var9 = this.U3;
            if (dl9Var9 != null) {
                dl9Var9.h();
            }
            mm9Var.w();
            y4();
            return;
        }
        int i18 = cm9Var.s0;
        int i19 = cm9Var.r0;
        int i20 = cm9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean O3 = O3(i21, i17, i19, i18, i20);
        boolean z6 = !O3;
        int B25 = !O3 ? B2(i21) : 0;
        dl9 dl9Var10 = this.U3;
        if (dl9Var10 != null) {
            dl9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            hm0 J4 = J4(i22);
            if (J4 != null) {
                wjc wjcVar = J4.b;
                if (F3(wjcVar) && !(wjcVar instanceof llc)) {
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
                        cq9 z22 = z2(i22);
                        if (z22 != null) {
                            ro4 styleDelegate = z22.getStyleDelegate();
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
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(cq9.z(J4.b));
                            if (O3 || B25 == 0) {
                                i2 = B25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = B25;
                                i3 = max3;
                                eq9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            eq9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            cq9.b(J4.b, spannableStringBuilder);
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
        if (z8 && (dl9Var = this.U3) != null) {
            dl9Var.h();
        }
        mm9Var.w();
        if (z8) {
            y4();
        }
    }

    public final void h5(hm0 hm0Var, wjc wjcVar) {
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 == null) {
            return;
        }
        g5(hm0Var2, wjcVar, hm0Var2.c, hm0Var2.d, hm0Var2.e, hm0Var2.f);
    }

    public final void i2(Uri uri) {
        if (uri != null) {
            hm0 hm0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new j75(this, uri, startsWith, str2, i, hm0Var));
        }
    }

    public final void i3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            ((cq9) L1).A();
        } else if (L1 instanceof vj9) {
            ((vj9) L1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(View view) {
        om9 om9Var;
        gk9 editText;
        gk9 gk9Var;
        nm9 nm9Var = null;
        if (p2()) {
            boolean Q3 = Q3();
            cm9 cm9Var = this.y3;
            if (Q3) {
                int i = cm9Var.p0;
                int i2 = cm9Var.q0;
                if (i2 == cm9Var.t0) {
                    editText = Z4(i, i2);
                    gk9Var = editText;
                    if (gk9Var != null) {
                        int length = gk9Var.length();
                        om9Var = this;
                        nm9Var = new nm9(om9Var, gk9Var, dd8.y(cm9Var.r0, cm9Var.u0, length, 0), dd8.w(cm9Var.r0, cm9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(cm9Var.p0);
                } else if (B3()) {
                    editText = x2(cm9Var.p0);
                } else if (L3()) {
                    editText = t4(cm9Var.p0);
                } else {
                    cq9 R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                gk9Var = editText;
                if (gk9Var != null) {
                }
            }
            if (nm9Var == null) {
                om9Var.t3(false);
                om9Var.s3.R(nm9Var, view);
                return;
            }
            return;
        }
        om9Var = this;
        if (nm9Var == null) {
        }
    }

    public final void i5(hm0 hm0Var, int i) {
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(hm0Var2, hm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, hm0Var2.c);
        int max2 = i == 2 ? Math.max(1, hm0Var2.d) : 0;
        boolean z = i == 3;
        wjc wjcVar = hm0Var2.b;
        if (!(wjcVar instanceof ilc)) {
            wjcVar = new ilc();
        }
        g5(hm0Var2, wjcVar, max, max2, z, z && hm0Var2.f);
    }

    public final void j2(ds6 ds6Var) {
        om9 om9Var;
        String str = ds6Var.h;
        if (str == null) {
            str = ds6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        boolean c = nn9.c(ds6Var);
        hm0 hm0Var = new hm0((ds6Var.b || c) ? new wlc() : new jlc(), 0, 0);
        hm0Var.g = Z3(ds6Var, str2);
        z3(hm0Var);
        f47 f47Var = hm0Var.g;
        if (c) {
            W4(hm0Var, f47Var, ds6Var);
            om9Var = this;
        } else {
            om9Var = this;
            om9Var.X4(hm0Var, f47Var, str2, ds6Var.b, ds6Var.F, ds6Var.G, ds6Var.E);
        }
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        om9Var.s3.onContentChanged();
    }

    public final void j3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            cq9 cq9Var = (cq9) L1;
            cq9Var.A();
            gk9 editText = cq9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (L1 instanceof vj9) {
            vj9 vj9Var = (vj9) L1;
            vj9Var.d.P();
            gk9 editText2 = vj9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void j4() {
        int length;
        int y;
        int w;
        int length2;
        int y2;
        int w2;
        int length3;
        int y3;
        int w3;
        int length4;
        int y4;
        int w4;
        gk9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        mm9 mm9Var = this.s3;
        cm9 cm9Var = this.y3;
        if (Q3) {
            int i = cm9Var.p0;
            int i2 = cm9Var.q0;
            if (i2 != cm9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = dd8.y(cm9Var.r0, cm9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = dd8.w(cm9Var.r0, cm9Var.u0, length5, 0))) {
                return;
            }
            boolean h = eq9.h(Z4.getText(), y5, w5);
            dl9 dl9Var = this.U3;
            if (h) {
                if (dl9Var != null) {
                    dl9Var.d();
                }
                eq9.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                mm9Var.w();
                y4();
                return;
            }
            if (dl9Var != null) {
                dl9Var.d();
            }
            if (eq9.g(Z4.getText(), y5, w5)) {
                eq9.m(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                dl9 dl9Var3 = this.U3;
                if (dl9Var3 != null) {
                    dl9Var3.h();
                }
                y4();
            }
            Z4.Y1 = y5;
            Z4.Z1 = w5;
            t3(false);
            P4(Z4);
            return;
        }
        if (D3()) {
            int i3 = cm9Var.p0;
            gk9 N2 = N2(i3);
            if (N2 == null || (y4 = dd8.y(cm9Var.r0, cm9Var.u0, (length4 = N2.length()), 0)) >= (w4 = dd8.w(cm9Var.r0, cm9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = eq9.h(N2.getText(), y4, w4);
            dl9 dl9Var4 = this.U3;
            if (h2) {
                if (dl9Var4 != null) {
                    dl9Var4.d();
                }
                eq9.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                dl9 dl9Var5 = this.U3;
                if (dl9Var5 != null) {
                    dl9Var5.h();
                }
                mm9Var.w();
                y4();
                return;
            }
            if (dl9Var4 != null) {
                dl9Var4.d();
            }
            if (eq9.g(N2.getText(), y4, w4)) {
                eq9.m(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                dl9 dl9Var6 = this.U3;
                if (dl9Var6 != null) {
                    dl9Var6.h();
                }
                y4();
            }
            N2.Y1 = y4;
            N2.Z1 = w4;
            t3(false);
            P4(N2);
            return;
        }
        if (B3()) {
            int i4 = cm9Var.p0;
            gk9 x2 = x2(i4);
            if (x2 == null || (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = x2.length()), 0)) >= (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = eq9.h(x2.getText(), y3, w3);
            dl9 dl9Var7 = this.U3;
            if (h3) {
                if (dl9Var7 != null) {
                    dl9Var7.d();
                }
                eq9.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                dl9 dl9Var8 = this.U3;
                if (dl9Var8 != null) {
                    dl9Var8.h();
                }
                mm9Var.w();
                y4();
                return;
            }
            if (dl9Var7 != null) {
                dl9Var7.d();
            }
            if (eq9.g(x2.getText(), y3, w3)) {
                eq9.m(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                dl9 dl9Var9 = this.U3;
                if (dl9Var9 != null) {
                    dl9Var9.h();
                }
                y4();
            }
            x2.Y1 = y3;
            x2.Z1 = w3;
            t3(false);
            P4(x2);
            return;
        }
        if (L3()) {
            int i5 = cm9Var.p0;
            gk9 t4 = t4(i5);
            if (t4 == null || (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = t4.length()), 0)) >= (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = eq9.h(t4.getText(), y2, w2);
            dl9 dl9Var10 = this.U3;
            if (h4) {
                if (dl9Var10 != null) {
                    dl9Var10.d();
                }
                eq9.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                dl9 dl9Var11 = this.U3;
                if (dl9Var11 != null) {
                    dl9Var11.h();
                }
                mm9Var.w();
                y4();
                return;
            }
            if (dl9Var10 != null) {
                dl9Var10.d();
            }
            if (eq9.g(t4.getText(), y2, w2)) {
                eq9.m(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                dl9 dl9Var12 = this.U3;
                if (dl9Var12 != null) {
                    dl9Var12.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t3(false);
            P4(t4);
            return;
        }
        cq9 R4 = R4();
        if (R4 == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = eq9.h(R4.getEditText().getText(), y, w);
        dl9 dl9Var13 = this.U3;
        if (h5) {
            if (dl9Var13 != null) {
                dl9Var13.d();
            }
            eq9.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            dl9 dl9Var14 = this.U3;
            if (dl9Var14 != null) {
                dl9Var14.h();
            }
            mm9Var.w();
            y4();
            return;
        }
        if (dl9Var13 != null) {
            dl9Var13.d();
        }
        if (eq9.g(R4.getEditText().getText(), y, w)) {
            eq9.m(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            dl9 dl9Var15 = this.U3;
            if (dl9Var15 != null) {
                dl9Var15.h();
            }
            y4();
        }
        gk9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        t3(false);
        P4(R4.getEditText());
    }

    public final hm0 j5() {
        cm9 cm9Var;
        int i;
        hm0 V2 = V2();
        return (V2 == null && (cm9Var = this.y3) != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0) ? J4(i) : V2;
    }

    public final void k2(tp9 tp9Var) {
        tp9 tp9Var2 = this.t4;
        if (tp9Var2 != null && tp9Var2 != tp9Var) {
            LinkedHashSet linkedHashSet = tp9Var2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                tp9Var2.w.invalidate();
                tp9Var2.v();
            }
        }
        this.t4 = tp9Var;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        tp9Var.setCellSelectionListener(this.x4);
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            cm9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            cq9 cq9Var = (cq9) L1;
            cq9Var.A();
            cq9Var.getEditText().setSelection(0);
        } else if (L1 instanceof vj9) {
            vj9 vj9Var = (vj9) L1;
            vj9Var.d.P();
            vj9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        gk9 editText;
        Runnable gl9Var;
        int length;
        final int y;
        final int w;
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (Q3()) {
            int i = cm9Var.p0;
            int i2 = cm9Var.q0;
            if (i2 != cm9Var.t0) {
                return;
            }
            editText = Z4(i, i2);
            gl9Var = new nl9(this, i, i2, (byte) 1);
        } else if (D3()) {
            int i3 = cm9Var.p0;
            editText = N2(i3);
            gl9Var = new fl9(this, i3, b2);
        } else if (B3()) {
            int i4 = cm9Var.p0;
            editText = x2(i4);
            gl9Var = new fl9(this, i4, b);
        } else if (L3()) {
            int i5 = cm9Var.p0;
            editText = t4(i5);
            gl9Var = new fl9(this, i5, (byte) 2);
        } else {
            cq9 R4 = R4();
            if (R4 == null) {
                return;
            }
            editText = R4.getEditText();
            gl9Var = new gl9(R4, b2);
        }
        final gk9 gk9Var = editText;
        final Runnable runnable = gl9Var;
        if (gk9Var == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = gk9Var.length()), 0)) > (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
            return;
        }
        Editable text = gk9Var.getText();
        int i6 = tp6.h;
        String str = null;
        if (text != null) {
            tp6[] tp6VarArr = (tp6[]) text.getSpans(y, w, tp6.class);
            if (tp6VarArr.length > 0) {
                str = tp6VarArr[0].a;
            }
        }
        if (str == null) {
            str = gk9Var.getText().subSequence(y, w).toString();
        }
        final float M = pm.M(oia.S0 + 4);
        int i7 = ave.A6;
        wue wueVar = this.r3;
        final int u0 = ave.u0(i7, wueVar);
        b82.o0(getContext(), str, new yjf() { // from class: sl9
            @Override // yjf
            public final void a(Object obj) {
                tp6 a;
                String str2 = (String) obj;
                om9 om9Var = om9.this;
                om9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = tp6.a(str2, u0, M)) == null) {
                    return;
                }
                dl9 dl9Var = om9Var.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                cm9 cm9Var2 = om9Var.y3;
                if (cm9Var2 != null) {
                    cm9Var2.e(false);
                }
                gk9 gk9Var2 = gk9Var;
                gk9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = gk9Var2.getText();
                int max = Math.max(0, Math.min(y, text2.length()));
                text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                runnable.run();
                dl9 dl9Var2 = om9Var.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                om9Var.s3.onContentChanged();
                int min = Math.min(max + 1, gk9Var2.length());
                gk9Var2.P();
                om9Var.post(new rl9(gk9Var2, min, (byte) 3));
            }
        }, wueVar);
    }

    public final void k5(float f, float f2) {
        kmc o;
        tp9 tp9Var = this.t4;
        if (!this.M3 || tp9Var == null || this.I3 != tp9Var || (o = tp9Var.o((int) ((f - tp9Var.getLeft()) - getLeft()), (int) ((f2 - tp9Var.getTop()) - getTop()))) == null || o == this.P3) {
            return;
        }
        this.P3 = o;
        tp9Var.y(this.O3, o);
    }

    public final fm9 l2() {
        int i;
        int i2;
        cm9 cm9Var = this.y3;
        if (cm9Var == null || !cm9Var.w() || L3()) {
            return null;
        }
        hm0 J4 = J4(cm9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(cm9Var.s0));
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
            hm0 hm0Var = (hm0) arrayList.get(i3);
            if (hm0Var.i || C3(hm0Var)) {
                return null;
            }
        }
        return new fm9(this, i, i2, cm9Var.r0, cm9Var.u0);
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
        om9 om9Var;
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
            cm9 cm9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    G4 = G4(vm9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    om9Var = this;
                }
                if (!G4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    om9Var = this;
                    try {
                        if (om9Var.U4(arrayList.indexOf(J4(cm9Var.p0)), arrayList.indexOf(J4(cm9Var.s0)), cm9Var.r0, cm9Var.u0, G4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            om9Var.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        qe4.g(e, true);
                        coerceToText = itemAt.coerceToText(om9Var.getContext());
                        if (coerceToText == null) {
                        }
                        om9Var.b2(cm9Var.p0, cm9Var.r0, cm9Var.s0, cm9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(om9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    om9Var.b2(cm9Var.p0, cm9Var.r0, cm9Var.s0, cm9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            om9Var = this;
            coerceToText = itemAt.coerceToText(om9Var.getContext());
            if (coerceToText == null) {
            }
            om9Var.b2(cm9Var.p0, cm9Var.r0, cm9Var.s0, cm9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        cm9 cm9Var2 = this.y3;
        if (!isEmpty) {
        }
        om9Var = this;
        coerceToText = itemAt.coerceToText(om9Var.getContext());
        if (coerceToText == null) {
        }
        om9Var.b2(cm9Var2.p0, cm9Var2.r0, cm9Var2.s0, cm9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void l5() {
        cq9 cq9Var;
        hm0 hm0Var;
        yl9 yl9Var;
        ac9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cq9) && (hm0Var = (cq9Var = (cq9) childAt).y) != null && (yl9Var = cq9Var.H) != null) {
                cq9Var.d(hm0Var, yl9Var, cq9Var.I);
            }
        }
        post(new ll9(this, itemAnimator, b));
    }

    public final int m2(int i) {
        gk9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        cq9 z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        hm0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return cq9.y(J4.b).length();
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
        tp9 Z2;
        int i2;
        tp9 tp9Var;
        np9 np9Var;
        hm0 hm0Var;
        int indexOf;
        boolean z2;
        int i3;
        gk9 X3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        cq9 cq9Var;
        hm0 a4;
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
        hm0 V2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        dl9 dl9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        cm9 cm9Var = this.y3;
        boolean w = cm9Var.w();
        if (isCtrlPressed && !isAltPressed && (dl9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    dl9Var.k();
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
            cm9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = cm9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                o5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = cm9Var.q();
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
            if (L1 instanceof cq9) {
                cq9 cq9Var2 = (cq9) L1;
                gk9 editText = cq9Var2.getEditText();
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
                                    hm0 hm0Var2 = (hm0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        cm9Var.W(i22, cq9.y(((hm0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (cm9Var.i0(cq9Var2, 0, max, length2)) {
                                                KeyEvent.Callback L12 = L1(hm0Var2);
                                                if (L12 instanceof zse) {
                                                    cm9Var.a0(0, 0, (zse) L12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new kl9(this, hm0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (cm9Var.i0(cq9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback L13 = L1(hm0Var2);
                                            if (L13 instanceof zse) {
                                                cm9Var.a0(0, L13 instanceof cq9 ? ((cq9) L13).getEditText().length() : 0, (zse) L13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new kl9(this, hm0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && A3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = cm9Var.B0;
                                        int i26 = cm9Var.D0;
                                        int i27 = cm9Var.C0;
                                        int i28 = cm9Var.p0;
                                        int i29 = cm9Var.q0;
                                        int i30 = cm9Var.r0;
                                        int i31 = cm9Var.s0;
                                        int i32 = cm9Var.t0;
                                        int i33 = cm9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View L4 = L4(i28);
                                        if (L4 != null) {
                                            if (L4 instanceof tp9) {
                                                tp9 tp9Var2 = (tp9) L4;
                                                gqe model = tp9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        gk9 n = tp9Var2.n(i34);
                                                        if (n != null) {
                                                            Layout layout4 = n.getLayout();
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
                                                                            kmc kmcVar = (kmc) arrayList3.get(i35);
                                                                            int b3 = model.b(kmcVar);
                                                                            int a = model.a(kmcVar);
                                                                            int i36 = b3 - 1;
                                                                            if (i36 >= 0) {
                                                                                i14 = arrayList3.indexOf(model.d[i36][Math.min(a, model.c - 1)]);
                                                                                if (i14 < 0) {
                                                                                    i15 = i14 + 1;
                                                                                    gk9 n2 = tp9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = tp9Var2.getTitleEditText().length();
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
                                                                                kmc kmcVar2 = (kmc) arrayList3.get(i38);
                                                                                int b4 = model.b(kmcVar2);
                                                                                int a2 = model.a(kmcVar2);
                                                                                i18 = 1;
                                                                                int max2 = Math.max(1, gqe.o(kmcVar2)) + b4;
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
                                                                            gk9 n3 = tp9Var2.n(i40);
                                                                            Layout layout6 = n3 != null ? n3.getLayout() : null;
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
                                                if (L4 instanceof cq9) {
                                                    Layout layout7 = ((cq9) L4).getEditText().getLayout();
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
                                                    if ((L4 instanceof zj9) || (L4 instanceof ln9) || (L4 instanceof fj9) || (L4 instanceof fn9) || (L4 instanceof hn9)) {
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
                                                if (L42 instanceof zse) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = cm9Var.a0(i12, i10, (zse) L42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new pl2(this, i11, i12, i10, (byte) 2));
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
                                        this.A3 = z6 ? cm9Var.s0 : cm9Var.p0;
                                        this.B3 = z6 ? cm9Var.u0 : cm9Var.r0;
                                        this.C3 = z6 ? cm9Var.t0 : cm9Var.q0;
                                        cm9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!cm9Var.Z() && !e5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof tp9) {
                                                        tp9Var = (tp9) childAt;
                                                        if (!tp9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    tp9Var = null;
                                                }
                                            }
                                            kgf kgfVar = this.j3;
                                            if (tp9Var == null) {
                                                int indexOf3 = arrayList.indexOf(tp9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!tp9Var.t()) {
                                                            byte b5 = 1;
                                                            int Y2 = Y2(indexOf3 + 1, 1);
                                                            if (Y2 < 0) {
                                                                hm0 hm0Var3 = new hm0(new ilc(), 0, 0);
                                                                arrayList.add(hm0Var3);
                                                                kgfVar.O(false);
                                                                post(new kl9(this, hm0Var3, b5));
                                                                break;
                                                            } else {
                                                                post(new kl9(this, (hm0) arrayList.get(Y2), (byte) 3));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int Y22 = Y2(indexOf3 - 1, -1);
                                                        if (Y22 >= 0) {
                                                            post(new kl9(this, (hm0) arrayList.get(Y22), b));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof np9) {
                                                            np9Var = (np9) childAt2;
                                                            if (!np9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        np9Var = null;
                                                    }
                                                }
                                                if (np9Var != null) {
                                                    gk9 gk9Var = np9Var.r;
                                                    int indexOf4 = this.A4.indexOf(np9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = gk9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(gk9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            hm0 a42 = a4(indexOf4 + i5, i5);
                                                            if (a42 == null) {
                                                                hm0 hm0Var4 = new hm0(new ilc(), 0, 0);
                                                                arrayList.add(hm0Var4);
                                                                kgfVar.O(false);
                                                                post(new kl9(this, hm0Var4, (byte) 5));
                                                                break;
                                                            } else {
                                                                post(new kl9(this, a42, (byte) 6));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (a4 = a4(indexOf4 - 1, -1)) != null) {
                                                            post(new kl9(this, a4, (byte) 7));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof cq9) {
                                                                cq9Var = (cq9) childAt3;
                                                                if (cq9Var.getEditText().isFocused() || (cq9Var.l() && cq9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof qj9) {
                                                                qj9 qj9Var = (qj9) childAt3;
                                                                if (qj9Var.getCaptionEditText().isFocused()) {
                                                                    hm0Var = qj9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof vj9) {
                                                                    vj9 vj9Var = (vj9) childAt3;
                                                                    if (vj9Var.getEditText().isFocused()) {
                                                                        hm0Var = vj9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            hm0Var = null;
                                                        }
                                                    }
                                                    hm0Var = cq9Var.getRow();
                                                    if (hm0Var != null && (indexOf = arrayList.indexOf(hm0Var)) >= 0) {
                                                        View L14 = L1(hm0Var);
                                                        boolean z8 = L14 instanceof cq9;
                                                        if (z8) {
                                                            final cq9 cq9Var3 = (cq9) L14;
                                                            gk9 gk9Var2 = cq9Var3.f;
                                                            gk9 gk9Var3 = cq9Var3.h;
                                                            if (cq9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!gk9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = cq9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = gk9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(gk9Var2.getSelectionEnd(), gk9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (gk9Var3.getVisibility() != 0) {
                                                                            gk9Var3.setVisibility(i4);
                                                                            cq9Var3.requestLayout();
                                                                        }
                                                                        gk9Var3.P();
                                                                        final byte b6 = 1;
                                                                        gk9Var3.post(new Runnable() { // from class: xp9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b7 = b6;
                                                                                float f3 = f2;
                                                                                cq9 cq9Var4 = cq9Var3;
                                                                                switch (b7) {
                                                                                    case 0:
                                                                                        gk9 gk9Var4 = cq9Var4.f;
                                                                                        Layout layout11 = gk9Var4.getLayout();
                                                                                        int length5 = gk9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        gk9Var4.setSelection(Math.max(0, Math.min(length5, gk9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        gk9 gk9Var5 = cq9Var4.h;
                                                                                        Layout layout12 = gk9Var5.getLayout();
                                                                                        int length6 = gk9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        gk9Var5.setSelection(Math.max(0, Math.min(length6, gk9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (gk9Var3.isFocused() && ((layout2 = cq9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(cq9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = gk9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(gk9Var3.getSelectionEnd(), gk9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        gk9Var2.P();
                                                                        gk9Var2.post(new Runnable() { // from class: xp9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b7 = b2;
                                                                                float f32 = f3;
                                                                                cq9 cq9Var4 = cq9Var3;
                                                                                switch (b7) {
                                                                                    case 0:
                                                                                        gk9 gk9Var4 = cq9Var4.f;
                                                                                        Layout layout112 = gk9Var4.getLayout();
                                                                                        int length5 = gk9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        gk9Var4.setSelection(Math.max(0, Math.min(length5, gk9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        gk9 gk9Var5 = cq9Var4.h;
                                                                                        Layout layout12 = gk9Var5.getLayout();
                                                                                        int length6 = gk9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        gk9Var5.setSelection(Math.max(0, Math.min(length6, gk9Var5.length())));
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
                                                                    cq9 cq9Var4 = (cq9) L14;
                                                                    X3 = (cq9Var4.l() && cq9Var4.h.isFocused()) ? cq9Var4.getAuthorEditText() : cq9Var4.getEditText();
                                                                }
                                                                if (X3 != null && (layout = X3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(X3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            hm0 a22 = a2(hm0Var, -1);
                                                                            if (a22 != null) {
                                                                                post(new kl9(this, a22, (byte) 11));
                                                                                break;
                                                                            } else {
                                                                                int Y23 = Y2(i3 - 1, -1);
                                                                                if (Y23 >= 0) {
                                                                                    post(new kl9(this, (hm0) arrayList.get(Y23), (byte) 2));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        hm0 a23 = a2(hm0Var, 1);
                                                                        if (a23 != null) {
                                                                            post(new kl9(this, a23, (byte) 8));
                                                                            break;
                                                                        } else {
                                                                            int Y24 = Y2(i3 + 1, 1);
                                                                            if (Y24 < 0) {
                                                                                hm0 hm0Var5 = new hm0(new ilc(), 0, 0);
                                                                                arrayList.add(hm0Var5);
                                                                                kgfVar.O(false);
                                                                                post(new kl9(this, hm0Var5, (byte) 9));
                                                                                break;
                                                                            } else {
                                                                                post(new kl9(this, (hm0) arrayList.get(Y24), (byte) 10));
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
                                            if (findFocus instanceof gk9) {
                                                if ((Z2 = Z2((r3 = (gk9) findFocus))) != null) {
                                                    if (findFocus != Z2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = cm9Var.p0;
                                            int i47 = cm9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    hm0 J4 = J4(i46);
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
                                    hm0 hm0Var22 = (hm0) arrayList2.get(i21);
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
                                        kgf kgfVar2 = this.j3;
                                        if (tp9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof gk9) && (Z2 = Z2((r3 = (gk9) findFocus))) != null) {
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
        if (L4 instanceof qj9) {
            ((qj9) L4).b();
        }
    }

    public final void m5(hm0 hm0Var, String str) {
        hm0 hm0Var2;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (TextUtils.equals(llcVar.language, str)) {
                    return;
                }
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                llcVar.language = str;
                cq9 z2 = z2(this.w3.indexOf(hm0Var));
                if (z2 != null && (hm0Var2 = z2.y) != null) {
                    z2.J(hm0Var2.b, true);
                    z2.L = null;
                    z2.B();
                }
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
            }
        }
    }

    public final trc n2() {
        if (!p3()) {
            return null;
        }
        ArrayList<wjc> e3 = e3();
        if (e3.isEmpty()) {
            return null;
        }
        trc trcVar = new trc();
        trcVar.blocks = e3;
        trcVar.photos = G2();
        trcVar.documents = D2();
        return trcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n3(MotionEvent motionEvent) {
        boolean z;
        hm0 row;
        int i;
        tp9 tp9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        cm9 cm9Var = this.y3;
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
                    tp9 tp9Var2 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = tp9Var2 != null && tp9Var2.getSelectedCells().size() > 1;
                    if (tp9Var2 != null && !tp9Var2.L.isEmpty()) {
                        Q4(tp9Var2);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof tp9) {
                        if (o3((tp9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (tp9Var = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == tp9Var) {
                        tp9 tp9Var3 = (tp9) view3;
                        kmc o = tp9Var3.o((int) ((motionEvent.getX() - tp9Var3.getLeft()) - getLeft()), (int) ((motionEvent.getY() - tp9Var3.getTop()) - getTop()));
                        if (o != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                R2();
                            } else {
                                LinkedHashSet linkedHashSet = tp9Var3.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                tp9Var3.w.invalidate();
                                tp9Var3.v();
                            }
                        }
                    } else if (view3 != null) {
                        R2();
                    }
                }
                boolean z2 = this.K3;
                kgf kgfVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !cm9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i2 = 0; i2 < getChildCount(); i2++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i2).getBottom() + getTop());
                        }
                        int A = zo6.A(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y >= paddingTop && y <= A) {
                            hm0 hm0Var = arrayList.isEmpty() ? null : (hm0) c50.g(1, arrayList);
                            if (hm0Var == null || !hm0Var.k.isEmpty() || J3(hm0Var.b) || hm0Var.i || C3(hm0Var) || P2(hm0Var.b)) {
                                dl9 dl9Var = this.U3;
                                if (dl9Var != null) {
                                    dl9Var.d();
                                }
                                hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
                                arrayList.add(hm0Var2);
                                kgfVar.O(false);
                                dl9 dl9Var2 = this.U3;
                                if (dl9Var2 != null) {
                                    dl9Var2.h();
                                }
                                post(new kl9(this, hm0Var2, (byte) 17));
                            } else {
                                j3(hm0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !cm9Var.w() && this.t4 == null) {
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
                                hm0 hm0Var3 = arrayList.isEmpty() ? null : (hm0) arrayList.get(0);
                                if (hm0Var3 == null || J3(hm0Var3.b) || hm0Var3.i || C3(hm0Var3) || P2(hm0Var3.b)) {
                                    dl9 dl9Var3 = this.U3;
                                    if (dl9Var3 != null) {
                                        dl9Var3.d();
                                    }
                                    hm0 hm0Var4 = new hm0(new ilc(), 0, 0);
                                    arrayList.add(0, hm0Var4);
                                    kgfVar.O(false);
                                    dl9 dl9Var4 = this.U3;
                                    if (dl9Var4 != null) {
                                        dl9Var4.h();
                                    }
                                    post(new kl9(this, hm0Var4, (byte) 15));
                                } else {
                                    k3(hm0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof hn9) && !cm9Var.w() && this.t4 == null && (row = ((hn9) this.I3).getRow()) != null) {
                    wjc wjcVar = row.b;
                    if (wjcVar instanceof flc) {
                        flc flcVar = (flc) wjcVar;
                        b82.o0(getContext(), TextUtils.isEmpty(flcVar.source) ? "" : flcVar.source, new li9(this, flcVar, b2), this.r3);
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
            tp9 tp9Var4 = this.t4;
            if (tp9Var4 == null) {
                tp9Var4 = W2();
            }
            if (tp9Var4 != null && tp9Var4.getParent() == this) {
                int left = i4 - tp9Var4.getLeft();
                int top2 = top - tp9Var4.getTop();
                if (tp9Var4.r(left, top2) >= 0 || tp9Var4.p(left, top2) >= 0) {
                    view = tp9Var4;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = cm9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) pm.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) pm.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && f5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        ocb ocbVar = cm9Var.m0;
                        if (!cm9Var.w()) {
                            return true;
                        }
                        cm9Var.i = false;
                        cm9Var.R = false;
                        cm9Var.k = false;
                        lte lteVar = cm9Var.C;
                        if (lteVar != null) {
                            lteVar.invalidate();
                        }
                        pm.r(ocbVar);
                        pm.h3(ocbVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable4 = this.J3;
                        if (runnable4 != null) {
                            removeCallbacks(runnable4);
                        }
                        v72 v72Var = new v72(this, b);
                        this.J3 = v72Var;
                        postDelayed(v72Var, ViewConfiguration.getLongPressTimeout());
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
            if (cm9Var.w()) {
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
        hm0 J4 = J4(i);
        gk9 N2 = N2(i);
        if (!C3(J4) || N2 == null) {
            return;
        }
        ((mkc) J4.b).title = eq9.f(N2.getText());
    }

    public final wjc o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        dlc dlcVar;
        glc glcVar;
        int i5;
        urc urcVar;
        int i6;
        hm0 hm0Var;
        urc urcVar2;
        ArrayList arrayList;
        boolean z2;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            glcVar = new glc();
            dlcVar = null;
        } else {
            dlcVar = new dlc();
            glcVar = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            om9 om9Var = this;
            ArrayList arrayList2 = om9Var.w3;
            hm0 hm0Var2 = (hm0) arrayList2.get(i9);
            if (hm0Var2.k.size() > i8 || (i5 = hm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((hm0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean J3 = J3(hm0Var2.b);
            if (J3) {
                urcVar = null;
            } else {
                wjc wjcVar = hm0Var2.b;
                urcVar = wjcVar == null ? null : wjcVar.text;
                if (urcVar == null) {
                    urcVar = new isc();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(hm0Var2, arrayList3);
            }
            while (i11 < i7) {
                hm0 hm0Var3 = (hm0) arrayList2.get(i11);
                if (hm0Var3.k.size() > i8) {
                    break;
                }
                hm0Var = hm0Var2;
                int i12 = hm0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (hm0Var3.d > 0) {
                            urcVar2 = urcVar;
                            z2 = true;
                        } else {
                            urcVar2 = urcVar;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        om9 om9Var2 = om9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        wjc o2 = om9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        om9Var = this;
                        i7 = i3;
                        i8 = i4;
                        urcVar = urcVar2;
                        hm0Var2 = hm0Var;
                        arrayList3 = arrayList;
                    } else if (J3(hm0Var3.b)) {
                        O2(hm0Var3, arrayList3);
                        i11++;
                        hm0Var2 = hm0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            hm0Var = hm0Var2;
            urcVar2 = urcVar;
            arrayList = arrayList3;
            if (J3 || !arrayList.isEmpty()) {
                ArrayList<wjc> arrayList5 = new ArrayList<>();
                if (!J3) {
                    ilc ilcVar = new ilc();
                    ilcVar.text = urcVar2;
                    arrayList5.add(ilcVar);
                }
                arrayList5.addAll(arrayList);
                if (arrayList5.isEmpty()) {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                } else if (z) {
                    fmc fmcVar = new fmc();
                    fmcVar.num = vp1.o(i10, ".");
                    fmcVar.blocks = arrayList5;
                    fmcVar.checkbox = hm0Var.e;
                    fmcVar.checked = hm0Var.f;
                    glcVar.items.add(fmcVar);
                } else {
                    amc amcVar = new amc();
                    amcVar.blocks = arrayList5;
                    amcVar.checkbox = hm0Var.e;
                    amcVar.checked = hm0Var.f;
                    dlcVar.items.add(amcVar);
                }
            } else if (z) {
                hmc hmcVar = new hmc();
                hmcVar.num = vp1.o(i10, ".");
                hmcVar.text = urcVar2;
                hmcVar.checkbox = hm0Var.e;
                hmcVar.checked = hm0Var.f;
                glcVar.items.add(hmcVar);
            } else {
                cmc cmcVar = new cmc();
                cmcVar.text = urcVar2;
                cmcVar.checkbox = hm0Var.e;
                cmcVar.checked = hm0Var.f;
                dlcVar.items.add(cmcVar);
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!glcVar.items.isEmpty()) {
                return glcVar;
            }
        } else if (!dlcVar.items.isEmpty()) {
            return dlcVar;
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
    public final boolean o3(tp9 tp9Var, int i, int i2) {
        gqe gqeVar;
        gqe gqeVar2;
        int r = tp9Var.r(i, i2);
        LinkedHashSet linkedHashSet = tp9Var.L;
        vp9 vp9Var = tp9Var.w;
        if (r >= 0) {
            int r2 = (vp9Var.v() && r == vp9Var.k()) ? vp9Var.r() : r;
            if (tp9Var == this.t4 && (gqeVar2 = tp9Var.J) != null && r >= 0 && r2 >= r && r2 < gqeVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        gqe gqeVar3 = tp9Var.J;
                        if (i4 < gqeVar3.c) {
                            if (!linkedHashSet.contains(gqeVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                Q4(tp9Var);
                return true;
            }
            k2(tp9Var);
            gqe gqeVar4 = tp9Var.J;
            if (gqeVar4 != null && r >= 0 && r2 >= r && r2 < gqeVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        gqe gqeVar5 = tp9Var.J;
                        if (i6 < gqeVar5.c) {
                            kmc kmcVar = gqeVar5.d[i5][i6];
                            if (kmcVar != null) {
                                linkedHashSet.add(kmcVar);
                            }
                            i6++;
                        }
                    }
                }
                vp9Var.invalidate();
                tp9Var.v();
            }
            this.v4 = r;
            return true;
        }
        int p = tp9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (vp9Var.u() && p == vp9Var.j()) ? vp9Var.q() : p;
        if (tp9Var == this.t4 && (gqeVar = tp9Var.J) != null && p >= 0 && q >= p && q < gqeVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    gqe gqeVar6 = tp9Var.J;
                    if (i8 < gqeVar6.b) {
                        if (!linkedHashSet.contains(gqeVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            Q4(tp9Var);
            return true;
        }
        k2(tp9Var);
        gqe gqeVar7 = tp9Var.J;
        if (gqeVar7 != null && p >= 0 && q >= p && q < gqeVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    gqe gqeVar8 = tp9Var.J;
                    if (i10 < gqeVar8.b) {
                        kmc kmcVar2 = gqeVar8.d[i10][i9];
                        if (kmcVar2 != null) {
                            linkedHashSet.add(kmcVar2);
                        }
                        i10++;
                    }
                }
            }
            vp9Var.invalidate();
            tp9Var.v();
        }
        this.w4 = p;
        return true;
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof cq9) {
            ((cq9) L4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        qe4.g(r0, r3);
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
        cm9 cm9Var = this.y3;
        hm0 J4 = J4(cm9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(cm9Var.s0));
        int i4 = cm9Var.r0;
        int i5 = cm9Var.u0;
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
                    wc4 wc4Var = new wc4((byte) 2);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    vm9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, wc4Var, false, 0, hashMap);
                    wc4Var.d(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        mn9.a(F2(i2, i7), E2(i2, i7));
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
                wc4 wc4Var2 = new wc4((byte) 2);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                vm9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, wc4Var2, false, 0, hashMap2);
                wc4Var2.d(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            qe4.g(e, z);
            return;
        }
        str = null;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                    post(new fl9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        gk9 editText;
        int length;
        int y;
        int w;
        Editable text;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && cm9Var.p0 == cm9Var.s0) {
            if (Q3()) {
                int i = cm9Var.p0;
                int i2 = cm9Var.q0;
                if (i2 == cm9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = editText.length()), 0)) < (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (cn9 cn9Var : (cn9[]) text.getSpans(y, w, cn9.class)) {
                                if (text.getSpanStart(cn9Var) >= w || text.getSpanEnd(cn9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(cm9Var.p0);
                } else if (B3()) {
                    editText = x2(cm9Var.p0);
                } else if (L3()) {
                    editText = t4(cm9Var.p0);
                } else {
                    cq9 R4 = R4();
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
    
        if ((r3 instanceof okc) == false) goto L21;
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
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!cq9.y(hm0Var.b).isEmpty()) {
                break;
            }
            if (!I3(hm0Var.b)) {
                wjc wjcVar = hm0Var.b;
                if (!(wjcVar instanceof zjc)) {
                }
            }
            for (f47 f47Var : W3(hm0Var)) {
                if (f47Var.b() || f47Var.a()) {
                    break loop0;
                }
            }
            wjc wjcVar2 = hm0Var.b;
            if ((wjcVar2 instanceof flc) && !TextUtils.isEmpty(((flc) wjcVar2).source)) {
                break;
            }
            wjc wjcVar3 = hm0Var.b;
            if (wjcVar3 instanceof elc) {
                int i2 = fn9.Q;
                if (((elc) wjcVar3).geo instanceof nyb) {
                    return true;
                }
            }
            if ((wjcVar3 instanceof slc) && a5((slc) wjcVar3)) {
                break;
            }
            wjc wjcVar4 = hm0Var.b;
            if ((wjcVar4 instanceof hkc) && !((hkc) wjcVar4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void p4(int i, int i2) {
        wp9 m;
        View L4 = L4(i);
        if (L4 instanceof tp9) {
            tp9 tp9Var = (tp9) L4;
            if (i2 == 0) {
                tp9Var.w();
                return;
            }
            kmc h = tp9Var.h(i2);
            if (h == null || (m = tp9Var.getGrid().m(h)) == null) {
                return;
            }
            gqe.d(h, m.a.getText());
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((hm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(hm0 hm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (hm0Var == null || (indexOf = (arrayList = this.w3).indexOf(hm0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        hm0 hm0Var2 = (hm0) arrayList.get(indexOf);
        if (hm0Var2.c == 0) {
            wjc wjcVar = hm0Var2.b;
            if (!(wjcVar instanceof ilc) && !H3(wjcVar) && !(wjcVar instanceof llc) && !(wjcVar instanceof tkc) && !s2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((hm0) arrayList.get(indexOf - 1)).c < hm0Var2.c) {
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
            Iterator it = W3((hm0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((f47) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(gk9 gk9Var) {
        if (gk9Var == null) {
            return;
        }
        gk9Var.g2 = this.u3;
        gk9Var.setInlineButtonContext(this.q3);
        gk9Var.setInlineButtonClickListener(new pl9(this));
    }

    public final boolean s2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && J3(((hm0) arrayList.get(i)).b) && ((hm0) arrayList.get(i - 1)).c >= 1;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                cq9Var.f.m();
                cq9Var.h.m();
            } else if (childAt instanceof tp9) {
                tp9 tp9Var = (tp9) childAt;
                vp9 vp9Var = tp9Var.w;
                tp9Var.r.m();
                for (int i2 = 0; i2 < vp9Var.getChildCount(); i2++) {
                    View childAt2 = vp9Var.getChildAt(i2);
                    if (childAt2 instanceof wp9) {
                        ((wp9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof cq9) || (layout = ((cq9) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(z77 z77Var) {
        this.t3 = z77Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, tn9.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((hm0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((hm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        cm9 cm9Var = this.y3;
        if (cm9Var != null) {
            if (z) {
                cm9Var.e(false);
            } else {
                pm.r(cm9Var.m0);
                cm9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final gk9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof cq9) {
            return ((cq9) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(hm0 hm0Var) {
        ArrayList arrayList;
        int indexOf;
        return hm0Var != null && (indexOf = (arrayList = this.w3).indexOf(hm0Var)) >= 0 && hm0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((hm0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean u3(int i) {
        return ((hm0) this.w3.get(i)).c + 1 <= gg7.w1(this.q3).r4.p0.f() + (-6);
    }

    public final boolean v2() {
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            return dl9Var.e || !dl9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                hm0 hm0Var = (hm0) arrayList.get(i);
                if (z) {
                    if (hm0Var.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (hm0Var.c == 0) {
                    wjc wjcVar = hm0Var.b;
                    boolean z3 = (wjcVar instanceof ilc) || H3(wjcVar) || (wjcVar instanceof llc) || (wjcVar instanceof tkc);
                    if ((z3 || s2(i)) && u3(i)) {
                        hm0 hm0Var2 = i > 0 ? (hm0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            hm0Var.c = hm0Var2.c;
                            hm0Var.d = hm0Var2.d > 0 ? 1 : 0;
                            hm0Var.e = false;
                            hm0Var.f = false;
                            return true;
                        }
                        hm0Var.c = 1;
                        if (hm0Var2 != null && hm0Var2.d > 0) {
                            i2 = 1;
                        }
                        hm0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((hm0) arrayList.get(i - 1)).c >= hm0Var.c)) && u3(i)) {
                    hm0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(hm0 hm0Var, f47 f47Var) {
        mm9 mm9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (f47Var != null) {
            rn9 rn9Var = (rn9) identityHashMap2.remove(f47Var);
            if (rn9Var != null) {
                rn9Var.b();
            }
            nn9 nn9Var = (nn9) identityHashMap.remove(f47Var);
            if (nn9Var != null) {
                nn9Var.a();
            }
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            A4(hm0Var, f47Var);
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            mm9Var.onContentChanged();
            return;
        }
        for (f47 f47Var2 : W3(hm0Var)) {
            rn9 rn9Var2 = (rn9) identityHashMap2.remove(f47Var2);
            if (rn9Var2 != null) {
                rn9Var2.b();
            }
            nn9 nn9Var2 = (nn9) identityHashMap.remove(f47Var2);
            if (nn9Var2 != null) {
                nn9Var2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf >= 0) {
            dl9 dl9Var3 = this.U3;
            if (dl9Var3 != null) {
                dl9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            dl9 dl9Var4 = this.U3;
            if (dl9Var4 != null) {
                dl9Var4.h();
            }
        }
        mm9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        hm0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i != i2) {
                w4(i, i2, z);
                return;
            }
            I2 = (hm0) this.w3.get(i);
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
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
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
                    hm0 hm0Var = (hm0) arrayList.get(i);
                    if (hm0Var.c >= 1 && (i == 0 || ((hm0) arrayList.get(i - 1)).c < hm0Var.c)) {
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
                    if (findFocus() instanceof gk9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final gk9 x2(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof qj9) {
            return ((qj9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(hm0 hm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = hm0Var.k;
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
                hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
                hm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    hm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = mp9.b;
                aff M = aff.M(mp9.class);
                M.H = hm0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(hm0Var2);
            }
        }
    }

    public final void x4(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof ln9) {
            ln9 ln9Var = (ln9) L1;
            ArrayList arrayList = ln9Var.H;
            if (ln9Var.a != null) {
                ln9Var.p();
                if (ln9Var.d0 >= arrayList.size()) {
                    ln9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                ln9Var.q(false);
                ln9Var.requestLayout();
                ln9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        hm0 hm0Var;
        int i2;
        ArrayList arrayList = this.w3;
        hm0 hm0Var2 = (hm0) arrayList.get(i);
        int i3 = hm0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        hm0Var2.c = i4;
        if (i4 == 0) {
            hm0Var2.d = 0;
            hm0Var2.e = false;
            hm0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (hm0Var = (hm0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                hm0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3() {
        dl9 dl9Var;
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.d();
        }
        mkc mkcVar = new mkc();
        mkcVar.open = true;
        mkcVar.title = new isc();
        hm0 hm0Var = new hm0(mkcVar, 0, 0);
        hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
        hm0 hm0Var3 = new hm0(new ilc(), 0, 0);
        hm0Var3.i = true;
        hm0 V2 = V2();
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (V2 != null) {
            wjc wjcVar = V2.b;
            if ((wjcVar instanceof ilc) && V2.g == null && !V2.i && cq9.y(wjcVar).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, hm0Var3);
                arrayList.add(indexOf, hm0Var2);
                arrayList.add(indexOf, hm0Var);
                this.j3.O(false);
                dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.h();
                }
                post(new kl9(this, hm0Var, (byte) 18));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, hm0Var3);
        arrayList.add(indexOf, hm0Var2);
        arrayList.add(indexOf, hm0Var);
        this.j3.O(false);
        dl9Var = this.U3;
        if (dl9Var != null) {
        }
        post(new kl9(this, hm0Var, (byte) 18));
    }

    public final void y4() {
        post(new v72(this, (byte) 3));
    }

    public final cq9 z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof cq9) {
            return (cq9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z3(hm0 hm0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = hm0Var.k;
        hm0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = V2 != null ? arrayList2.indexOf(V2) : -1;
        if (indexOf3 < 0 || !(V2.b instanceof dkc)) {
            z = false;
        } else {
            long a = tj9.a();
            urc urcVar = ((dkc) V2.b).caption_text;
            if (urcVar != null && !(urcVar instanceof isc)) {
                this.x3.put(Long.valueOf(a), urcVar);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new ilc();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !V2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(V2.k);
        }
        if (indexOf3 >= 0) {
            wjc wjcVar = V2.b;
            if ((wjcVar instanceof ilc) && V2.g == null && cq9.y(wjcVar).isEmpty()) {
                arrayList2.set(indexOf3, hm0Var);
                this.n4 = hm0Var;
                indexOf = arrayList2.indexOf(hm0Var);
                if (indexOf < arrayList2.size() - 1 || J3(((hm0) arrayList2.get(indexOf + 1)).b)) {
                    hm0 hm0Var2 = new hm0(new ilc(), 0, 0);
                    if (z2) {
                        hm0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, hm0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(hm0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || J3(((hm0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new kl9(this, (hm0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, hm0Var);
        } else {
            arrayList2.add(hm0Var);
        }
        this.n4 = hm0Var;
        indexOf = arrayList2.indexOf(hm0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        hm0 hm0Var22 = new hm0(new ilc(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, hm0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(hm0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            hm0 hm0Var = (hm0) arrayList.get(max);
            if (hm0Var.c > 0) {
                View L1 = L1(hm0Var);
                if (L1 instanceof cq9) {
                    ((cq9) L1).F();
                }
            }
        }
    }
}
