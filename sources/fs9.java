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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fs9 extends l8f {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public al9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public c92 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public ikc O3;
    public ikc P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public uq9 U3;
    public int V3;
    public wp9 W3;
    public final e92 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public nm0 d4;
    public boolean e4;
    public final xr9 f4;
    public final fr9 g4;
    public final yr9 h4;
    public final zr9 i4;
    public final as9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public nm0 m4;
    public nm0 n4;
    public final bs9 o4;
    public final lr9 p4;
    public final int q3;
    public final mr9 q4;
    public final ule r3;
    public final nr9 r4;
    public final ds9 s3;
    public final or9 s4;
    public dc7 t3;
    public ov9 t4;
    public boolean u3;
    public h16 u4;
    public qoc v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final gr9 x4;
    public final tr9 y3;
    public final pr9 y4;
    public final jke z3;
    public final hj8 z4;

    public fs9(Context context, int i, ule uleVar, ds9 ds9Var) {
        super(context, i, 0, false, new ps8(r1, (byte) 14), new o79((Object) r1, (byte) 11), null, uleVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new e92(this, (byte) 3);
        this.c4 = true;
        this.f4 = new xr9(this);
        this.g4 = new fr9(this);
        this.h4 = new yr9(this);
        this.i4 = new zr9(this);
        this.j4 = new as9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new bs9(this);
        this.p4 = new lr9(this);
        this.q4 = new mr9(this);
        this.r4 = new nr9(this);
        this.s4 = new or9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new gr9(this);
        this.y4 = new pr9(this);
        hj8 hj8Var = new hj8((Object) this, (byte) 10);
        this.z4 = hj8Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        fs9[] fs9VarArr = {this};
        this.q3 = i;
        this.r3 = uleVar;
        this.s3 = ds9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new ps8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        tr9 tr9Var = new tr9(this, ds9Var);
        this.y3 = tr9Var;
        tr9Var.Q(this);
        tr9Var.z0 = this.i3;
        jke m = tr9Var.m(context);
        this.z3 = m;
        nm.F2(m);
        tr9Var.D = new vr9(this, ds9Var);
        l(new sk1(this, ds9Var, (byte) 12));
        this.U3 = new uq9(hj8Var);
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

    public static boolean C3(nm0 nm0Var) {
        return nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !bw9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        return (J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean I3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || G3(pageBlock);
    }

    public static boolean J3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean K3(nm0 nm0Var) {
        return nm0Var != null && !nm0Var.i && !C3(nm0Var) && (nm0Var.b instanceof TL_iv.pageBlockParagraph) && nm0Var.c == 0 && nm0Var.d == 0 && !nm0Var.e && nm0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O2(nm0 nm0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            c87 c87Var = nm0Var.g;
            if (c87Var == null || !c87Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = nm0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new yjc();
                    nm0Var.b.caption.text = new TL_iv.textEmpty();
                    nm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            c87 c87Var2 = nm0Var.g;
            if (c87Var2 == null || !c87Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = nm0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new yjc();
                    nm0Var.b.caption.text = new TL_iv.textEmpty();
                    nm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nm0Var.b);
                return;
            }
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock4 = nm0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock4);
            List W3 = W3(nm0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; l3 != null && i < l3.size() && i < W3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i);
                if (((c87) W3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        cp9.d(pageBlock5);
                        arrayList2.add(pageBlock5);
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
            if (nm0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = nm0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = nm0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            cp9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            c87 c87Var3 = nm0Var.g;
            if (c87Var3 == null || !c87Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = nm0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new yjc();
                    nm0Var.b.caption.text = new TL_iv.textEmpty();
                    nm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            c87 c87Var4 = nm0Var.g;
            if (c87Var4 != null && (document = c87Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (c87Var4 == null || !c87Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = nm0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                cp9.d(pageBlock7);
                arrayList.add(nm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = ws9.Q;
            if (pageblockmap.geo instanceof l3c) {
                if (pageblockmap.caption == null) {
                    yjc yjcVar = new yjc();
                    pageblockmap.caption = yjcVar;
                    yjcVar.text = new TL_iv.textEmpty();
                    pageblockmap.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(pageblockmap);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMath) {
            if (TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock4).source)) {
                return;
            }
            arrayList.add(nm0Var.b);
            return;
        }
        if (!(pageBlock4 instanceof TL_iv.pageBlockTable)) {
            if (!(pageBlock4 instanceof TL_iv.pageBlockButtonRow)) {
                arrayList.add(pageBlock4);
                return;
            }
            TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock4;
            ArrayList<TL_keyboard.PageButton> arrayList3 = pageblockbuttonrow.buttons;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                return;
            }
            arrayList.add(pageblockbuttonrow);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
        if (pageblocktable.title == null) {
            pageblocktable.title = new TL_iv.textEmpty();
        }
        if (pageblocktable.rows != null) {
            for (int i3 = 0; i3 < pageblocktable.rows.size(); i3++) {
                jkc jkcVar = pageblocktable.rows.get(i3);
                if (jkcVar.cells != null) {
                    for (int i4 = 0; i4 < jkcVar.cells.size(); i4++) {
                        ikc ikcVar = jkcVar.cells.get(i4);
                        if (ikcVar.text == null) {
                            dhe.c(ikcVar, "");
                        } else {
                            ikcVar.flags |= 128;
                        }
                        int i5 = ikcVar.colspan;
                        int i6 = ikcVar.flags;
                        int i7 = i5 > 1 ? i6 | 2 : i6 & (-3);
                        ikcVar.flags = i7;
                        ikcVar.flags = ikcVar.rowspan > 1 ? i7 | 4 : i7 & (-5);
                    }
                }
            }
        }
        if (a5(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean P2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void Q2(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
        }
    }

    public static void S2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        X1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    T2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new nm0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        X1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        nm0 nm0Var = new nm0(pageBlock, i, i2);
                        nm0Var.e = z2;
                        nm0Var.f = z3;
                        arrayList.add(nm0Var);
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

    public static TL_iv.PageBlock S3(nm0 nm0Var, c87 c87Var) {
        boolean G3 = G3(nm0Var.b);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (!G3) {
            return pageBlock;
        }
        ArrayList l3 = l3(pageBlock);
        ArrayList arrayList = nm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(c87Var) : -1;
        if (indexOf < 0 || l3 == null || indexOf >= l3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) l3.get(indexOf);
    }

    public static void T2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<zjc> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                zjc zjcVar = arrayList2.get(i2);
                i2++;
                zjc zjcVar2 = zjcVar;
                if (zjcVar2 instanceof ckc) {
                    X1(arrayList, ((ckc) zjcVar2).text, i, 0, zjcVar2.checkbox, zjcVar2.checked);
                } else if (zjcVar2 instanceof akc) {
                    S2(arrayList, ((akc) zjcVar2).blocks, i, false, 0, zjcVar2.checkbox, zjcVar2.checked);
                }
            }
            return;
        }
        ArrayList<ekc> arrayList3 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
        int size2 = arrayList3.size();
        int i3 = 1;
        while (i2 < size2) {
            ekc ekcVar = arrayList3.get(i2);
            i2++;
            ekc ekcVar2 = ekcVar;
            if (ekcVar2 instanceof gkc) {
                X1(arrayList, ((gkc) ekcVar2).text, i, i3, ekcVar2.checkbox, ekcVar2.checked);
            } else if (ekcVar2 instanceof fkc) {
                int i4 = i3;
                S2(arrayList, ((fkc) ekcVar2).blocks, i, true, i4, ekcVar2.checkbox, ekcVar2.checked);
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
    public static void T3(fs9[] fs9VarArr, ArrayList arrayList, f8f f8fVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        fs9 fs9Var = fs9VarArr[0];
        if (fs9Var != null) {
            ArrayList arrayList3 = fs9Var.w3;
            fs9Var.e2();
            ArrayList arrayList4 = fs9Var.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                nm0 nm0Var = (nm0) arrayList3.get(i4);
                boolean z3 = nm0Var.i;
                ArrayList arrayList5 = nm0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new q11((byte) 1));
                    }
                    if (nm0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            nm0 nm0Var2 = null;
            while (i8 < arrayList3.size()) {
                nm0 nm0Var3 = (nm0) arrayList3.get(i8);
                boolean z5 = nm0Var3.i;
                ArrayList arrayList7 = nm0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        sh4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                f8fVar.L();
                                i9 = 0;
                            }
                            int i12 = lp9.b;
                            v6f M = v6f.M(lp9.class);
                            M.H = nm0Var3;
                            arrayList.add(M);
                            arrayList4.add(nm0Var3);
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
                    if (C3(nm0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) nm0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    f8fVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                f8fVar.M();
                                i9 = i;
                            }
                            or9 or9Var = fs9Var.s4;
                            int i14 = jp9.b;
                            v6f M2 = v6f.M(jp9.class);
                            M2.H = nm0Var3;
                            M2.I = or9Var;
                            arrayList.add(M2);
                            arrayList4.add(nm0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(nm0Var3);
                    } else if (i13 == 0) {
                        if (nm0Var2 != null) {
                            ArrayList arrayList8 = nm0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || fs9Var.x3.containsKey(l)) {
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
                        if (nm0Var2 != null) {
                            fs9Var.x3(nm0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                f8fVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            f8fVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = nm0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            fr9 fr9Var = fs9Var.g4;
                            int i17 = np9.b;
                            v6f M3 = v6f.M(np9.class);
                            M3.H = nm0Var3;
                            M3.I = fr9Var;
                            arrayList.add(M3);
                        } else if (I3(pageBlock)) {
                            yr9 yr9Var = fs9Var.h4;
                            int i18 = bt9.b;
                            v6f M4 = v6f.M(bt9.class);
                            M4.d = (int) nm0Var3.a;
                            M4.H = nm0Var3;
                            M4.I = yr9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = nm0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                zr9 zr9Var = fs9Var.i4;
                                int i19 = ro9.b;
                                v6f M5 = v6f.M(ro9.class);
                                M5.H = nm0Var3;
                                M5.I = zr9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                as9 as9Var = fs9Var.j4;
                                int i20 = pp9.b;
                                v6f M6 = v6f.M(pp9.class);
                                M6.H = nm0Var3;
                                M6.I = as9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                bs9 bs9Var = fs9Var.o4;
                                int i21 = vs9.b;
                                v6f M7 = v6f.M(vs9.class);
                                M7.H = nm0Var3;
                                M7.I = bs9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                lr9 lr9Var = fs9Var.p4;
                                int i22 = xs9.b;
                                v6f M8 = v6f.M(xs9.class);
                                M8.H = nm0Var3;
                                M8.I = lr9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                nr9 nr9Var = fs9Var.r4;
                                int i23 = mv9.b;
                                v6f M9 = v6f.M(mv9.class);
                                M9.H = nm0Var3;
                                M9.I = nr9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                xr9 xr9Var = fs9Var.f4;
                                int i24 = yo9.b;
                                v6f M10 = v6f.M(yo9.class);
                                M10.H = nm0Var3;
                                M10.I = xr9Var;
                                arrayList.add(M10);
                            } else {
                                nm0Var3.p = i8 == 0;
                                nm0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (nm0Var3.b instanceof TL_iv.pageBlockParagraph) && (((nm0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        pr9 pr9Var = fs9Var.y4;
                                        int i25 = zv9.b;
                                        v6f M11 = v6f.M(zv9.class);
                                        M11.H = nm0Var3;
                                        M11.I = pr9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(nm0Var3);
                                        nm0Var2 = nm0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                pr9 pr9Var2 = fs9Var.y4;
                                int i252 = zv9.b;
                                v6f M112 = v6f.M(zv9.class);
                                M112.H = nm0Var3;
                                M112.I = pr9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(nm0Var3);
                                nm0Var2 = nm0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(nm0Var3);
                        nm0Var2 = nm0Var3;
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
                f8fVar.L();
            }
            if (nm0Var2 != null) {
                fs9Var.x3(nm0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                nm0 nm0Var4 = (nm0) arrayList4.get(i27);
                nm0Var4.n = false;
                nm0Var4.o = false;
                nm0Var4.l = 0;
                nm0Var4.m = 0;
                int size2 = nm0Var4.k.size();
                if (size2 != 0) {
                    nm0 nm0Var5 = i27 > 0 ? (nm0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    nm0 nm0Var6 = i28 < arrayList4.size() ? (nm0) arrayList4.get(i28) : null;
                    nm0Var4.l = size2 - v4(nm0Var4, nm0Var5);
                    int v4 = size2 - v4(nm0Var4, nm0Var6);
                    nm0Var4.m = v4;
                    nm0Var4.n = nm0Var4.l > 0 ? i26 : 0;
                    nm0Var4.o = v4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List W3(nm0 nm0Var) {
        if (nm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(nm0Var.b)) {
            ArrayList arrayList = nm0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        c87 c87Var = nm0Var.g;
        return c87Var != null ? Collections.singletonList(c87Var) : Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        nm0 nm0Var = new nm0(pageblockparagraph, i, i2);
        nm0Var.e = z;
        nm0Var.f = z2;
        arrayList.add(nm0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wp9 X3(View view) {
        if (view instanceof bw9) {
            return ((bw9) view).getEditText();
        }
        if (view instanceof dp9) {
            return ((dp9) view).getCaptionEditText();
        }
        if (view instanceof kp9) {
            return ((kp9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock Y3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return new TL_iv.pageBlockHeading1();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return new TL_iv.pageBlockHeading2();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return new TL_iv.pageBlockHeading3();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return new TL_iv.pageBlockHeading4();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return new TL_iv.pageBlockHeading5();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return new TL_iv.pageBlockHeading6();
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return new TL_iv.pageBlockBlockquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return new TL_iv.pageBlockPullquote();
        }
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
            return pageBlock instanceof TL_iv.pageBlockFooter ? new TL_iv.pageBlockFooter() : new TL_iv.pageBlockParagraph();
        }
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.language = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        return pageblockpreformatted;
    }

    public static ov9 Z2(wp9 wp9Var) {
        for (ViewParent parent = wp9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ov9) {
                return (ov9) parent;
            }
        }
        return null;
    }

    public static c87 Z3(bw6 bw6Var, String str) {
        c87 c87Var = new c87();
        c87Var.b = bw6Var.b;
        c87Var.e = str;
        c87Var.j = bw6Var.F;
        c87Var.k = bw6Var.G;
        String str2 = bw6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        c87Var.l = z ? 0 : bw6Var.J;
        c87Var.m = z ? 0 : bw6Var.K;
        c87Var.a = (byte) 1;
        c87Var.f = 0.0f;
        return c87Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(dw9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            jkc jkcVar = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < jkcVar.cells.size(); i2++) {
                if (!dhe.g(jkcVar.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b3(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    T2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new nm0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    b3(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    nm0 nm0Var = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    nm0Var.i = true;
                    arrayList.add(nm0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = gp9.a();
                    b3(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((nm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new nm0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout b5(ov9 ov9Var, boolean z) {
        rv9 m;
        dhe model = ov9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            ikc ikcVar = null;
            for (ikc ikcVar2 : ov9Var.getSelectedCells()) {
                int a = model.a(ikcVar2);
                int o = z ? (dhe.o(ikcVar2) + model.b(ikcVar2)) - 1 : model.b(ikcVar2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    ikcVar = ikcVar2;
                    i = a;
                    i2 = o;
                }
            }
            if (ikcVar != null && (m = ov9Var.getGrid().m(ikcVar)) != null) {
                return m;
            }
        }
        return ov9Var;
    }

    public static ArrayList c3(qoc qocVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, qocVar.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList l3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] n5(ov9 ov9Var) {
        dhe dheVar = ov9Var.J;
        for (int size = dheVar != null ? dheVar.g.size() : 0; size >= 0; size--) {
            wp9 m = ov9Var.m(size);
            int length = m != null ? m.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean q3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || I3(pageBlock);
    }

    public static boolean q4(wp9 wp9Var, float f, float f2) {
        if (wp9Var != null && wp9Var.getVisibility() == 0) {
            wp9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= wp9Var.getWidth() && f4 <= wp9Var.getHeight()) {
                int offsetForPosition = wp9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                wp9Var.Q();
                wp9Var.setSelection(Math.max(0, Math.min(offsetForPosition, wp9Var.length())));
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
            if (childAt instanceof bw9) {
                ((bw9) childAt).setLocked(z);
            } else if (childAt instanceof ov9) {
                ((ov9) childAt).setLocked(z);
            } else if (childAt instanceof dp9) {
                ((dp9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof kp9) {
                ((kp9) childAt).setLocked(z);
            } else if (childAt instanceof op9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, nm0 nm0Var, boolean z) {
        if (nm0Var == null) {
            return nm.M(2.0f);
        }
        return y69.x(16.0f, Math.max(0, i - (nm0Var.k.size() - (z ? nm0Var.l : nm0Var.m))), nm.M(2.0f));
    }

    public static int v4(nm0 nm0Var, nm0 nm0Var2) {
        ArrayList arrayList = nm0Var.k;
        int i = 0;
        if (nm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = nm0Var2.k;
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
        this.U3 = new uq9(this.z4);
        K4();
        this.U3.j();
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.c0();
        }
    }

    public final void A4(nm0 nm0Var, c87 c87Var) {
        if (nm0Var == null) {
            return;
        }
        if (!G3(nm0Var.b)) {
            B4(nm0Var);
            return;
        }
        ArrayList l3 = l3(nm0Var.b);
        ArrayList arrayList = nm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(c87Var) : -1;
        if (indexOf >= 0) {
            nm0Var.h.remove(indexOf);
            if (l3 != null && indexOf < l3.size()) {
                l3.remove(indexOf);
            }
        }
        if (nm0Var.h.isEmpty()) {
            B4(nm0Var);
            return;
        }
        int size = nm0Var.h.size();
        f8f f8fVar = this.j3;
        if (size != 1) {
            f8fVar.O(true);
            x4(nm0Var);
            return;
        }
        yjc yjcVar = nm0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
        nm0Var.b = pageBlock;
        pageBlock.caption = yjcVar;
        nm0Var.g = (c87) nm0Var.h.get(0);
        nm0Var.h = null;
        f8fVar.O(true);
        x4(nm0Var);
    }

    public final boolean B3() {
        int i;
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w() || (i = tr9Var.p0) != tr9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return L4(i) instanceof dp9;
    }

    public final void B4(nm0 nm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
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
            nm0 nm0Var = (nm0) arrayList.get(i);
            boolean z = nm0Var.i;
            ArrayList arrayList2 = nm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new q11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            nm0 nm0Var2 = (nm0) arrayList.get(i3);
            ArrayList arrayList3 = nm0Var2.k;
            if (arrayList3.size() == 1 && (nm0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = nm0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    nm0Var2.b = pageblockblockquote;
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
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (nm0Var.c > 0 && nm0Var.d > 0 && !J3(nm0Var.b)) {
                int i2 = nm0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    nm0 nm0Var2 = (nm0) arrayList.get(i4);
                    int i5 = nm0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !J3(nm0Var2.b)) {
                        if (nm0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                nm0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        c87 c87Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            nm0 nm0Var = (nm0) arrayList2.get(i);
            if ((nm0Var.b instanceof TL_iv.pageBlockDocument) && (c87Var = nm0Var.g) != null && c87Var.b() && (document2 = nm0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) nm0Var.b).document_id = document2.id;
            }
            for (c87 c87Var2 : W3(nm0Var)) {
                if (c87Var2.b() && (document = c87Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(c87Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean D3() {
        int i;
        tr9 tr9Var = this.y3;
        return tr9Var != null && tr9Var.w() && (i = tr9Var.p0) == tr9Var.s0 && C3(J4(i));
    }

    public final void D4(String str) {
        tr9 tr9Var = this.y3;
        b2(tr9Var.p0, tr9Var.r0, tr9Var.s0, tr9Var.u0, str.split("\n", -1));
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
            for (c87 c87Var : W3((nm0) arrayList2.get(i))) {
                if (c87Var.b() && (document = c87Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(c87Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final c87 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                c87 c87Var = new c87();
                c87Var.c = true;
                c87Var.a = (byte) 2;
                c87Var.h = X2;
                c87Var.i = X2;
                return c87Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                c87 c87Var2 = new c87();
                c87Var2.d = true;
                c87Var2.a = (byte) 2;
                c87Var2.h = X22;
                return c87Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    c87 c87Var3 = new c87();
                    c87Var3.b = true;
                    c87Var3.a = (byte) 2;
                    c87Var3.h = X23;
                    c87Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof b1c) {
                            b1c b1cVar = (b1c) X23.attributes.get(i);
                            c87Var3.j = b1cVar.w;
                            c87Var3.k = b1cVar.h;
                            return c87Var3;
                        }
                    }
                    return c87Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.w3.size()) {
                            for (c87 c87Var4 : W3((nm0) this.w3.get(i2))) {
                                if (c87Var4 != null && (photo = c87Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            qoc qocVar = this.v3;
                            if (qocVar != null && (arrayList = qocVar.photos) != null) {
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
                            HashMap hashMap = dt9.a;
                            synchronized (dt9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) dt9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    c87 c87Var5 = new c87();
                    c87Var5.a = (byte) 2;
                    c87Var5.g = photo;
                    c87Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), false, null, false);
                    if (y != null) {
                        c87Var5.j = y.w;
                        c87Var5.k = y.h;
                    }
                    return c87Var5;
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
            for (c87 c87Var : W3((nm0) arrayList2.get(i))) {
                if (c87Var.b() && (photo = c87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(c87Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(nm0 nm0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 == null || nm0Var == null || (pageBlock = nm0Var.b) == null) {
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock2 = nm0Var.b;
        if (!G3) {
            c87 E4 = E4(pageBlock2);
            if (E4 != null) {
                nm0Var.g = E4;
                return;
            }
            return;
        }
        ArrayList l3 = l3(pageBlock2);
        nm0Var.h = new ArrayList();
        if (l3 != null) {
            for (int i = 0; i < l3.size(); i++) {
                c87 E42 = E4((TL_iv.PageBlock) l3.get(i));
                ArrayList arrayList = nm0Var.h;
                if (E42 == null) {
                    E42 = new c87();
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
            for (c87 c87Var : W3((nm0) arrayList2.get(i))) {
                if (c87Var.b() && (photo = c87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(c87Var.g);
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
            nm0 nm0Var = (nm0) obj;
            boolean G3 = G3(nm0Var.b);
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (l3 != null) {
                    int size2 = l3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = l3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        c87 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    nm0Var.h = arrayList4;
                    arrayList2.add(nm0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                c87 E42 = E4(pageBlock);
                if (E42 != null) {
                    nm0Var.g = E42;
                    arrayList2.add(nm0Var);
                }
            } else {
                arrayList2.add(nm0Var);
            }
        }
        return arrayList2;
    }

    public final void H2() {
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = kt9.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, kt9.b(g), hashMap);
        this.j3.O(false);
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.onContentChanged();
            ds9Var.c0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof bw9) {
                bw9 bw9Var = (bw9) m;
                wp9 authorEditText = (i2 == 1 && bw9Var.l()) ? bw9Var.getAuthorEditText() : bw9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof ov9)) {
                if (m instanceof dp9) {
                    wp9 captionEditText = ((dp9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            ov9 ov9Var = (ov9) m;
            wp9 m2 = ov9Var.m(i2);
            if (m2 == null) {
                m2 = ov9Var.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final nm0 I2() {
        int i;
        nm0 J4;
        nm0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        tr9 tr9Var = this.y3;
        if (tr9Var == null || (i = tr9Var.p0) < 0 || (J4 = J4(i)) == null) {
            return null;
        }
        return J4;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof to9) {
                to9 to9Var = (to9) childAt;
                to9Var.b.a(to9Var.a, new o79((Object) to9Var, (byte) 8));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        tr9 tr9Var = this.y3;
        int i = tr9Var.p0;
        int i2 = tr9Var.r0;
        int i3 = tr9Var.s0;
        if (b2(i, i2, i3, tr9Var.u0, new String[]{""})) {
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
            nm0 nm0Var = (nm0) arrayList3.get(max);
            if (nm0Var.t == 0 && arrayList.indexOf(nm0Var) >= 0) {
                arrayList2.add(nm0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((nm0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        C2();
        b4();
        C4();
        tr9Var.e(false);
        this.j3.O(false);
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        post(new br9(this, (nm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final nm0 J4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (nm0) arrayList.get(i);
        }
        return null;
    }

    public final boolean K2() {
        tr9 tr9Var = this.y3;
        if (tr9Var != null && tr9Var.w()) {
            tr9Var.e(false);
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
        arrayList.add(new nm0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        tr9 tr9Var = this.y3;
        if (tr9Var != null) {
            tr9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((it9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((et9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        nm0 J4;
        tr9 tr9Var = this.y3;
        return tr9Var != null && tr9Var.w() && (i = tr9Var.p0) == tr9Var.s0 && i >= 0 && i < this.A4.size() && tr9Var.q0 == 1 && tr9Var.t0 == 1 && (J4 = J4(i)) != null && bw9.n(J4.b);
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // l8f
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
            if (C3((nm0) arrayList.get(i3))) {
                i2++;
            } else if (((nm0) arrayList.get(i3)).i) {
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
                    nm0 nm0Var = (nm0) arrayList.get(i);
                    if (!nm0Var.i && !C3(nm0Var)) {
                        if (!nm0Var.k.isEmpty() || bw9.n(nm0Var.b)) {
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
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w()) {
            nm0 V2 = V2();
            int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(J4(tr9Var.p0));
        int indexOf3 = arrayList.indexOf(J4(tr9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final wp9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (L4 instanceof kp9) {
            return ((kp9) L4).getEditText();
        }
        return null;
    }

    public final boolean N3() {
        tr9 tr9Var = this.y3;
        if (tr9Var != null && tr9Var.w()) {
            int i = tr9Var.p0;
            int i2 = tr9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    nm0 J4 = J4(i);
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
        tr9 tr9Var = this.y3;
        if (tr9Var != null && tr9Var.w()) {
            if (Q3()) {
                int i = tr9Var.p0;
                int i2 = tr9Var.q0;
                int i3 = tr9Var.t0;
                int i4 = tr9Var.r0;
                int i5 = tr9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    wp9 Z4 = Z4(i, i6);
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
                wp9 N2 = N2(tr9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(tr9Var.r0, tr9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(tr9Var.r0, tr9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                wp9 x2 = x2(tr9Var.p0);
                if (x2 != null) {
                    int i9 = tr9Var.r0;
                    int i10 = tr9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), x2.length())) < Math.max(0, Math.min(Math.max(i9, i10), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i11 = tr9Var.p0;
                if (L3) {
                    wp9 t4 = t4(i11);
                    if (t4 != null) {
                        int i12 = tr9Var.r0;
                        int i13 = tr9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), t4.length())) < Math.max(0, Math.min(Math.max(i12, i13), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = tr9Var.s0;
                    int i15 = tr9Var.r0;
                    int i16 = tr9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            nm0 J4 = J4(i17);
                            if (J4 != null) {
                                if (J4.t == 0) {
                                    TL_iv.PageBlock pageBlock = J4.b;
                                    if (!F3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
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

    @Override // l8f
    public final void O1() {
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.N();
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
            wp9 N2 = N2(i2);
            return (N2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), N2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), N2.length()))) || (N2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!L3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                nm0 J4 = J4(i6);
                if (J4 != null) {
                    TL_iv.PageBlock pageBlock = J4.b;
                    if (F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int m2 = m2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : m2;
                        int max3 = Math.max(0, Math.min(i7, m2));
                        int max4 = Math.max(0, Math.min(i8, m2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            bw9 z2 = z2(i6);
                            if (z2 != null ? (z2.getStyleDelegate().c(max3, max4) & i) != 0 : dw9.i(max3, max4, i, bw9.z(J4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        wp9 t4 = t4(i2);
        if (t4 == null || (y = y69.y(i3, i5, (length = t4.length()), 0)) >= (w = y69.w(i3, i5, length, 0)) || (t4.c(y, w) & i) == 0) {
        }
    }

    public final int[] O4() {
        tr9 tr9Var = this.y3;
        if (tr9Var == null) {
            return null;
        }
        int i = tr9Var.p0;
        int i2 = tr9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        nm0 J4 = J4(i);
        nm0 J42 = J4(i2);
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

    @Override // l8f
    public final void P1() {
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.a0();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            wp9 Z4 = Z4(i2, i7);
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

    public final void P4(wp9 wp9Var) {
        wp9Var.g2 = this.u3;
        wp9Var.E(new c92(this, (byte) 4));
    }

    @Override // l8f
    public final void Q1(ci9 ci9Var) {
        ds9 ds9Var = this.s3;
        if (ds9Var == null || ci9Var == null) {
            return;
        }
        View view = ci9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = ds9Var.b(view.getHeight() + r1[1]);
    }

    public final boolean Q3() {
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w()) {
            return false;
        }
        int i = tr9Var.p0;
        int i2 = tr9Var.s0;
        nm0 J4 = J4(i);
        return i == i2 && J4 != null && (J4.b instanceof TL_iv.pageBlockTable);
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
    public final void Q4(ov9 ov9Var) {
        int i;
        int i2;
        HashSet hashSet;
        Iterator<ikc> it;
        boolean z;
        HashSet hashSet2;
        Iterator<ikc> it2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        h16 h16Var;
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
        Iterator<ikc> it5;
        boolean equals;
        final ov9 ov9Var2 = ov9Var;
        final dhe model = ov9Var2.getModel();
        LinkedHashSet linkedHashSet = ov9Var2.L;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<ikc> selectedCells = ov9Var2.getSelectedCells();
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
                for (ikc ikcVar : selectedCells) {
                    int b = model.b(ikcVar);
                    int a = model.a(ikcVar);
                    int o = dhe.o(ikcVar);
                    int i26 = ikcVar.colspan;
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
                        ikc next = selectedCells.iterator().next();
                        if (dhe.n(next) <= 1) {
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
                                    Iterator<ikc> it8 = selectedCells.iterator();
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
                                                i6 = (z4 || !z2 || model.c >= mk7.w1(this.q3).r4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                h16Var = this.u4;
                                                i8 = i;
                                                if (h16Var != null) {
                                                    this.u4 = null;
                                                    h16Var.v();
                                                }
                                                M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout b52 = b5(ov9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                b52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                                                    b5 = b52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    b5 = b5(ov9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final h16 b0 = this.s3.b0(b5);
                                                b0.s = (short) 0;
                                                b0.t = false;
                                                b0.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(nm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                sh4.u(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = yle.s6;
                                                ule uleVar = this.r3;
                                                ane.X(textView, i33, uleVar);
                                                linearLayout.addView(textView, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, euh.r(-2, -2, 17));
                                                mq9 mq9Var = new mq9(R.drawable.iv_align_horiz_left, uleVar, getContext());
                                                mq9Var.e = (byte) 4;
                                                mq9Var.updateColors();
                                                mq9Var.b();
                                                int i34 = yle.A8;
                                                mq9Var.c(i34);
                                                linearLayout2.addView(mq9Var, euh.o(32, 32));
                                                mq9 mq9Var2 = new mq9(R.drawable.iv_align_horiz_middle, uleVar, getContext());
                                                mq9Var2.e = (byte) 4;
                                                mq9Var2.updateColors();
                                                mq9Var2.b();
                                                mq9Var2.c(i34);
                                                linearLayout2.addView(mq9Var2, euh.o(32, 32));
                                                mq9 mq9Var3 = new mq9(R.drawable.iv_align_horiz_right, uleVar, getContext());
                                                mq9Var3.e = (byte) 4;
                                                mq9Var3.updateColors();
                                                mq9Var3.b();
                                                mq9Var3.c(i34);
                                                final mq9[] mq9VarArr = {mq9Var, mq9Var2, mq9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(mq9Var3, euh.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), euh.o(8, 0));
                                                mq9 mq9Var4 = new mq9(R.drawable.iv_align_vert_top, uleVar, getContext());
                                                mq9Var4.e = (byte) 4;
                                                mq9Var4.updateColors();
                                                mq9Var4.b();
                                                mq9Var4.c(i34);
                                                linearLayout2.addView(mq9Var4, euh.o(32, 32));
                                                mq9 mq9Var5 = new mq9(R.drawable.iv_align_vert_middle, uleVar, getContext());
                                                mq9Var5.e = (byte) 4;
                                                mq9Var5.updateColors();
                                                mq9Var5.b();
                                                mq9Var5.c(i34);
                                                linearLayout2.addView(mq9Var5, euh.o(32, 32));
                                                mq9 mq9Var6 = new mq9(R.drawable.iv_align_vert_bottom, uleVar, getContext());
                                                mq9Var6.e = (byte) 4;
                                                mq9Var6.updateColors();
                                                mq9Var6.b();
                                                mq9Var6.c(i34);
                                                final mq9[] mq9VarArr2 = {mq9Var4, mq9Var5, mq9Var6};
                                                linearLayout2.addView(mq9Var6, euh.o(32, 32));
                                                b0.q(linearLayout);
                                                it3 = linkedHashSet.iterator();
                                                int i35 = -1;
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    }
                                                    ikc ikcVar2 = (ikc) it3.next();
                                                    if (ikcVar2 != null) {
                                                        if (ikcVar2.align_right) {
                                                            i20 = 2;
                                                        } else if (ikcVar2.align_center) {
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
                                                    ikc ikcVar3 = (ikc) it4.next();
                                                    if (ikcVar3 != null) {
                                                        if (ikcVar3.valign_bottom) {
                                                            i19 = 2;
                                                        } else if (ikcVar3.valign_middle) {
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
                                                    mq9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    mq9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    mq9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: yq9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            mq9[] mq9VarArr3 = mq9VarArr;
                                                            int i37 = i16;
                                                            ov9 ov9Var3 = ov9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    qv9 qv9Var = ov9Var3.w;
                                                                    Iterator it9 = ov9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        ikc ikcVar4 = (ikc) it9.next();
                                                                        dhe.k(ikcVar4, i37);
                                                                        rv9 m = qv9Var.m(ikcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    qv9Var.invalidate();
                                                                    nr9 nr9Var = ov9Var3.I;
                                                                    if (nr9Var != null && ov9Var3.a != null) {
                                                                        nr9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        mq9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    qv9 qv9Var2 = ov9Var3.w;
                                                                    Iterator it10 = ov9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        ikc ikcVar5 = (ikc) it10.next();
                                                                        dhe.m(ikcVar5, i37);
                                                                        rv9 m2 = qv9Var2.m(ikcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    qv9Var2.invalidate();
                                                                    nr9 nr9Var2 = ov9Var3.I;
                                                                    if (nr9Var2 != null && ov9Var3.a != null) {
                                                                        nr9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        mq9VarArr3[i39].setSelected(i39 == i37);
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
                                                    mq9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: yq9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            mq9[] mq9VarArr3 = mq9VarArr2;
                                                            int i37 = i17;
                                                            ov9 ov9Var3 = ov9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    qv9 qv9Var = ov9Var3.w;
                                                                    Iterator it9 = ov9Var3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        ikc ikcVar4 = (ikc) it9.next();
                                                                        dhe.k(ikcVar4, i37);
                                                                        rv9 m = qv9Var.m(ikcVar4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    qv9Var.invalidate();
                                                                    nr9 nr9Var = ov9Var3.I;
                                                                    if (nr9Var != null && ov9Var3.a != null) {
                                                                        nr9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        mq9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    qv9 qv9Var2 = ov9Var3.w;
                                                                    Iterator it10 = ov9Var3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        ikc ikcVar5 = (ikc) it10.next();
                                                                        dhe.m(ikcVar5, i37);
                                                                        rv9 m2 = qv9Var2.m(ikcVar5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    qv9Var2.invalidate();
                                                                    nr9 nr9Var2 = ov9Var3.I;
                                                                    if (nr9Var2 != null && ov9Var3.a != null) {
                                                                        nr9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        mq9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                b0.o(true);
                                                b0.j0 = ex7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((ikc) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = fj6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = fj6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = fj6.M0(i18, str);
                                                    }
                                                    b0.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        b0.b(R.drawable.iv_table_merge, fj6.M0(2131753953, null), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b9 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b10 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b6 = dheVar2.b(ikcVar8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        b0.b(R.drawable.iv_table_unmerge, fj6.M0(2131753945, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b9 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b10 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        b0.b(R.drawable.iv_table_insert_left, fj6.M0(2131753963, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b9 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b10 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        b0.b(R.drawable.iv_table_insert_right, fj6.M0(2131753962, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b9 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b10 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b9 = 6;
                                                        b0.b(R.drawable.iv_table_insert_top, fj6.M0(2131753965, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b92 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b10 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b10 = 7;
                                                        b0.b(R.drawable.iv_table_insert_bottom, fj6.M0(2131753964, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b92 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b102 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b11, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = fj6.M0(2131753992, str2);
                                                        final byte b11 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b92 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b102 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b112, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b12 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        b0.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b12 = 0;
                                                        b0.b(R.drawable.iv_table_remove, fj6.M0(2131753988, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b12;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b92 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b102 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b112, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b122 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        b0.b(R.drawable.iv_table_remove, fj6.M0(2131753987, str2), new Runnable(this) { // from class: zq9
                                                            public final /* synthetic */ fs9 b;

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
                                                                fs9 fs9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                fs9 fs9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ov9Var3.L;
                                                                        if (ov9Var3.J == null || linkedHashSet2.isEmpty()) {
                                                                            fs9Var = fs9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = ov9Var3.J.b((ikc) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dhe dheVar = ov9Var3.J;
                                                                            dheVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                fs9Var = fs9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dheVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dheVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dheVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dheVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dheVar.a.rows.clear();
                                                                                    dheVar.i();
                                                                                    fs9Var = fs9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dheVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        ikc ikcVar4 = (ikc) obj;
                                                                                        int b92 = dheVar.b(ikcVar4);
                                                                                        int a2 = dheVar.a(ikcVar4);
                                                                                        int o2 = dhe.o(ikcVar4);
                                                                                        int i41 = ikcVar4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        fs9 fs9Var3 = fs9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < dheVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(ikcVar4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        fs9Var2 = fs9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    fs9Var = fs9Var2;
                                                                                    dheVar.j(identityHashMap, i38);
                                                                                    dheVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z10) {
                                                                                ov9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        fs9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        nm0 row = ov9Var3.getRow();
                                                                        fs9Var2.R2();
                                                                        if (row != null) {
                                                                            uq9 uq9Var = fs9Var2.U3;
                                                                            if (uq9Var != null) {
                                                                                uq9Var.d();
                                                                            }
                                                                            fs9Var2.B4(row);
                                                                            uq9 uq9Var2 = fs9Var2.U3;
                                                                            if (uq9Var2 != null) {
                                                                                uq9Var2.h();
                                                                            }
                                                                            ds9 ds9Var = fs9Var2.s3;
                                                                            if (ds9Var != null) {
                                                                                ds9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ov9Var3.L;
                                                                        if (ov9Var3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    ikc ikcVar5 = (ikc) it12.next();
                                                                                    i45 = Math.min(i45, ov9Var3.J.b(ikcVar5));
                                                                                    i46 = Math.min(i46, ov9Var3.J.a(ikcVar5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dhe dheVar2 = ov9Var3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        ikc ikcVar6 = (ikc) it13.next();
                                                                                        int b102 = dheVar2.b(ikcVar6);
                                                                                        char c2 = c;
                                                                                        int a3 = dheVar2.a(ikcVar6);
                                                                                        int o3 = dhe.o(ikcVar6);
                                                                                        int i51 = ikcVar6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dheVar2.b && i53 < dheVar2.c) {
                                                                                                    hashSet9.add(dheVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b11(dheVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dhe.g((ikc) obj2);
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
                                                                                            ikc ikcVar7 = dheVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            ikcVar7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            ikcVar7.rowspan = i56;
                                                                                            int i57 = ikcVar7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            ikcVar7.flags = i58;
                                                                                            ikcVar7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            dhe.c(ikcVar7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                ikc ikcVar8 = (ikc) it14.next();
                                                                                                if (ikcVar8 != ikcVar7 && (b62 = dheVar2.b(ikcVar8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(ikcVar8);
                                                                                                }
                                                                                            }
                                                                                            dheVar2.i();
                                                                                            ov9Var3.x();
                                                                                            ov9Var3.w.invalidate();
                                                                                            ov9Var3.s(i45, i46);
                                                                                            ov9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && linkedHashSet4.size() == 1) {
                                                                            ikc ikcVar9 = (ikc) linkedHashSet4.iterator().next();
                                                                            if (dhe.n(ikcVar9) <= 1) {
                                                                                int i59 = ikcVar9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = ov9Var3.J.b(ikcVar9);
                                                                            int a4 = ov9Var3.J.a(ikcVar9);
                                                                            linkedHashSet4.clear();
                                                                            if (ov9Var3.J.p(ikcVar9)) {
                                                                                ov9Var3.x();
                                                                                ov9Var3.w.invalidate();
                                                                                ov9Var3.s(b112, a4);
                                                                                ov9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(ikcVar9);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        ov9Var3.i(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        ov9Var3.i(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        ov9Var3.k(true);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        ov9Var3.k(false);
                                                                        fs9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ov9Var3.L;
                                                                        if (ov9Var3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ov9Var3.J.a((ikc) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dhe dheVar3 = ov9Var3.J;
                                                                            dheVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dheVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dheVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dheVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dheVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dheVar3.a.rows.clear();
                                                                                    dheVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dheVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        ikc ikcVar10 = (ikc) obj3;
                                                                                        int b122 = dheVar3.b(ikcVar10);
                                                                                        int a6 = dheVar3.a(ikcVar10);
                                                                                        int o4 = dhe.o(ikcVar10);
                                                                                        int i63 = ikcVar10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dheVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(ikcVar10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    dheVar3.j(identityHashMap2, dheVar3.b);
                                                                                    dheVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ov9Var3.x();
                                                                            if (z11) {
                                                                                ov9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        fs9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        b0.o(r9);
                                                        final byte b13 = 0;
                                                        b0.h(new Runnable() { // from class: ar9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b14 = b13;
                                                                a8[] a8VarArr = r4;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                dhe dheVar = model;
                                                                h16 h16Var2 = b0;
                                                                switch (b14) {
                                                                    case 0:
                                                                        h16Var2.J0 = true;
                                                                        boolean z10 = !dheVar.a.bordered;
                                                                        dhe dheVar2 = ov9Var3.J;
                                                                        if (dheVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                ov9Var3.w.invalidate();
                                                                                nr9 nr9Var = ov9Var3.I;
                                                                                if (nr9Var != null && ov9Var3.a != null) {
                                                                                    nr9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        h16Var2.J0 = true;
                                                                        boolean z11 = !dheVar.a.compact;
                                                                        dhe dheVar3 = ov9Var3.J;
                                                                        if (dheVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = dheVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                qv9 qv9Var = ov9Var3.w;
                                                                                if (qv9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < qv9Var.getChildCount(); i37++) {
                                                                                        View childAt = qv9Var.getChildAt(i37);
                                                                                        if (childAt instanceof rv9) {
                                                                                            ((rv9) childAt).setCompact(qv9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    qv9Var.requestLayout();
                                                                                    qv9Var.invalidate();
                                                                                }
                                                                                ov9Var3.x.requestLayout();
                                                                                ov9Var3.requestLayout();
                                                                                nr9 nr9Var2 = ov9Var3.I;
                                                                                if (nr9Var2 != null && ov9Var3.a != null) {
                                                                                    nr9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, fj6.M0(2131753944, str2), pageblocktable.bordered);
                                                        final byte b14 = 1;
                                                        ov9Var2 = ov9Var;
                                                        b0.h(new Runnable() { // from class: ar9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b142 = b14;
                                                                a8[] a8VarArr = r4;
                                                                ov9 ov9Var3 = ov9Var2;
                                                                dhe dheVar = model;
                                                                h16 h16Var2 = b0;
                                                                switch (b142) {
                                                                    case 0:
                                                                        h16Var2.J0 = true;
                                                                        boolean z10 = !dheVar.a.bordered;
                                                                        dhe dheVar2 = ov9Var3.J;
                                                                        if (dheVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = dheVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                ov9Var3.w.invalidate();
                                                                                nr9 nr9Var = ov9Var3.I;
                                                                                if (nr9Var != null && ov9Var3.a != null) {
                                                                                    nr9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        h16Var2.J0 = true;
                                                                        boolean z11 = !dheVar.a.compact;
                                                                        dhe dheVar3 = ov9Var3.J;
                                                                        if (dheVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = dheVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                qv9 qv9Var = ov9Var3.w;
                                                                                if (qv9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < qv9Var.getChildCount(); i37++) {
                                                                                        View childAt = qv9Var.getChildAt(i37);
                                                                                        if (childAt instanceof rv9) {
                                                                                            ((rv9) childAt).setCompact(qv9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    qv9Var.requestLayout();
                                                                                    qv9Var.invalidate();
                                                                                }
                                                                                ov9Var3.x.requestLayout();
                                                                                ov9Var3.requestLayout();
                                                                                nr9 nr9Var2 = ov9Var3.I;
                                                                                if (nr9Var2 != null && ov9Var3.a != null) {
                                                                                    nr9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, fj6.M0(2131753943, str2), pageblocktable.compact);
                                                        final a8[] a8VarArr = {b0.B(), b0.B()};
                                                    }
                                                    b0.p = new e49(this, b0, ov9Var2, (byte) 9);
                                                    this.u4 = b0;
                                                    b0.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                b0.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                                                b0.p = new e49(this, b0, ov9Var2, (byte) 9);
                                                this.u4 = b0;
                                                b0.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        h16Var = this.u4;
                                        i8 = i;
                                        if (h16Var != null) {
                                        }
                                        M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout b522 = b5(ov9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        b522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                                        }
                                        final h16 b02 = this.s3.b0(b5);
                                        b02.s = (short) 0;
                                        b02.t = false;
                                        b02.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(nm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        sh4.u(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = yle.s6;
                                        ule uleVar2 = this.r3;
                                        ane.X(textView2, i332, uleVar2);
                                        linearLayout3.addView(textView2, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, euh.r(-2, -2, 17));
                                        mq9 mq9Var7 = new mq9(R.drawable.iv_align_horiz_left, uleVar2, getContext());
                                        mq9Var7.e = (byte) 4;
                                        mq9Var7.updateColors();
                                        mq9Var7.b();
                                        int i342 = yle.A8;
                                        mq9Var7.c(i342);
                                        linearLayout22.addView(mq9Var7, euh.o(32, 32));
                                        mq9 mq9Var22 = new mq9(R.drawable.iv_align_horiz_middle, uleVar2, getContext());
                                        mq9Var22.e = (byte) 4;
                                        mq9Var22.updateColors();
                                        mq9Var22.b();
                                        mq9Var22.c(i342);
                                        linearLayout22.addView(mq9Var22, euh.o(32, 32));
                                        mq9 mq9Var32 = new mq9(R.drawable.iv_align_horiz_right, uleVar2, getContext());
                                        mq9Var32.e = (byte) 4;
                                        mq9Var32.updateColors();
                                        mq9Var32.b();
                                        mq9Var32.c(i342);
                                        final mq9[] mq9VarArr3 = {mq9Var7, mq9Var22, mq9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(mq9Var32, euh.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), euh.o(8, 0));
                                        mq9 mq9Var42 = new mq9(R.drawable.iv_align_vert_top, uleVar2, getContext());
                                        mq9Var42.e = (byte) 4;
                                        mq9Var42.updateColors();
                                        mq9Var42.b();
                                        mq9Var42.c(i342);
                                        linearLayout22.addView(mq9Var42, euh.o(32, 32));
                                        mq9 mq9Var52 = new mq9(R.drawable.iv_align_vert_middle, uleVar2, getContext());
                                        mq9Var52.e = (byte) 4;
                                        mq9Var52.updateColors();
                                        mq9Var52.b();
                                        mq9Var52.c(i342);
                                        linearLayout22.addView(mq9Var52, euh.o(32, 32));
                                        mq9 mq9Var62 = new mq9(R.drawable.iv_align_vert_bottom, uleVar2, getContext());
                                        mq9Var62.e = (byte) 4;
                                        mq9Var62.updateColors();
                                        mq9Var62.b();
                                        mq9Var62.c(i342);
                                        final mq9[] mq9VarArr22 = {mq9Var42, mq9Var52, mq9Var62};
                                        linearLayout22.addView(mq9Var62, euh.o(32, 32));
                                        b02.q(linearLayout3);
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
                                        b02.o(true);
                                        b02.j0 = ex7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        b02.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                                        b02.p = new e49(this, b02, ov9Var2, (byte) 9);
                                        this.u4 = b02;
                                        b02.c0();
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
                                h16Var = this.u4;
                                i8 = i;
                                if (h16Var != null) {
                                }
                                M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout b5222 = b5(ov9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                b5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                                }
                                final h16 b022 = this.s3.b0(b5);
                                b022.s = (short) 0;
                                b022.t = false;
                                b022.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(nm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                sh4.u(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = yle.s6;
                                ule uleVar22 = this.r3;
                                ane.X(textView22, i3322, uleVar22);
                                linearLayout32.addView(textView22, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, euh.r(-2, -2, 17));
                                mq9 mq9Var72 = new mq9(R.drawable.iv_align_horiz_left, uleVar22, getContext());
                                mq9Var72.e = (byte) 4;
                                mq9Var72.updateColors();
                                mq9Var72.b();
                                int i3422 = yle.A8;
                                mq9Var72.c(i3422);
                                linearLayout222.addView(mq9Var72, euh.o(32, 32));
                                mq9 mq9Var222 = new mq9(R.drawable.iv_align_horiz_middle, uleVar22, getContext());
                                mq9Var222.e = (byte) 4;
                                mq9Var222.updateColors();
                                mq9Var222.b();
                                mq9Var222.c(i3422);
                                linearLayout222.addView(mq9Var222, euh.o(32, 32));
                                mq9 mq9Var322 = new mq9(R.drawable.iv_align_horiz_right, uleVar22, getContext());
                                mq9Var322.e = (byte) 4;
                                mq9Var322.updateColors();
                                mq9Var322.b();
                                mq9Var322.c(i3422);
                                final mq9[] mq9VarArr32 = {mq9Var72, mq9Var222, mq9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(mq9Var322, euh.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), euh.o(8, 0));
                                mq9 mq9Var422 = new mq9(R.drawable.iv_align_vert_top, uleVar22, getContext());
                                mq9Var422.e = (byte) 4;
                                mq9Var422.updateColors();
                                mq9Var422.b();
                                mq9Var422.c(i3422);
                                linearLayout222.addView(mq9Var422, euh.o(32, 32));
                                mq9 mq9Var522 = new mq9(R.drawable.iv_align_vert_middle, uleVar22, getContext());
                                mq9Var522.e = (byte) 4;
                                mq9Var522.updateColors();
                                mq9Var522.b();
                                mq9Var522.c(i3422);
                                linearLayout222.addView(mq9Var522, euh.o(32, 32));
                                mq9 mq9Var622 = new mq9(R.drawable.iv_align_vert_bottom, uleVar22, getContext());
                                mq9Var622.e = (byte) 4;
                                mq9Var622.updateColors();
                                mq9Var622.b();
                                mq9Var622.c(i3422);
                                final mq9[] mq9VarArr222 = {mq9Var422, mq9Var522, mq9Var622};
                                linearLayout222.addView(mq9Var622, euh.o(32, 32));
                                b022.q(linearLayout32);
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
                                b022.o(true);
                                b022.j0 = ex7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                b022.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                                b022.p = new e49(this, b022, ov9Var2, (byte) 9);
                                this.u4 = b022;
                                b022.c0();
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
                            h16Var = this.u4;
                            i8 = i;
                            if (h16Var != null) {
                            }
                            M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout b52222 = b5(ov9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            b52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                            }
                            final h16 b0222 = this.s3.b0(b5);
                            b0222.s = (short) 0;
                            b0222.t = false;
                            b0222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(nm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            sh4.u(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = yle.s6;
                            ule uleVar222 = this.r3;
                            ane.X(textView222, i33222, uleVar222);
                            linearLayout322.addView(textView222, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, euh.r(-2, -2, 17));
                            mq9 mq9Var722 = new mq9(R.drawable.iv_align_horiz_left, uleVar222, getContext());
                            mq9Var722.e = (byte) 4;
                            mq9Var722.updateColors();
                            mq9Var722.b();
                            int i34222 = yle.A8;
                            mq9Var722.c(i34222);
                            linearLayout2222.addView(mq9Var722, euh.o(32, 32));
                            mq9 mq9Var2222 = new mq9(R.drawable.iv_align_horiz_middle, uleVar222, getContext());
                            mq9Var2222.e = (byte) 4;
                            mq9Var2222.updateColors();
                            mq9Var2222.b();
                            mq9Var2222.c(i34222);
                            linearLayout2222.addView(mq9Var2222, euh.o(32, 32));
                            mq9 mq9Var3222 = new mq9(R.drawable.iv_align_horiz_right, uleVar222, getContext());
                            mq9Var3222.e = (byte) 4;
                            mq9Var3222.updateColors();
                            mq9Var3222.b();
                            mq9Var3222.c(i34222);
                            final mq9[] mq9VarArr322 = {mq9Var722, mq9Var2222, mq9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(mq9Var3222, euh.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), euh.o(8, 0));
                            mq9 mq9Var4222 = new mq9(R.drawable.iv_align_vert_top, uleVar222, getContext());
                            mq9Var4222.e = (byte) 4;
                            mq9Var4222.updateColors();
                            mq9Var4222.b();
                            mq9Var4222.c(i34222);
                            linearLayout2222.addView(mq9Var4222, euh.o(32, 32));
                            mq9 mq9Var5222 = new mq9(R.drawable.iv_align_vert_middle, uleVar222, getContext());
                            mq9Var5222.e = (byte) 4;
                            mq9Var5222.updateColors();
                            mq9Var5222.b();
                            mq9Var5222.c(i34222);
                            linearLayout2222.addView(mq9Var5222, euh.o(32, 32));
                            mq9 mq9Var6222 = new mq9(R.drawable.iv_align_vert_bottom, uleVar222, getContext());
                            mq9Var6222.e = (byte) 4;
                            mq9Var6222.updateColors();
                            mq9Var6222.b();
                            mq9Var6222.c(i34222);
                            final mq9[] mq9VarArr2222 = {mq9Var4222, mq9Var5222, mq9Var6222};
                            linearLayout2222.addView(mq9Var6222, euh.o(32, 32));
                            b0222.q(linearLayout322);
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
                            b0222.o(true);
                            b0222.j0 = ex7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            b0222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                            b0222.p = new e49(this, b0222, ov9Var2, (byte) 9);
                            this.u4 = b0222;
                            b0222.c0();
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
                        h16Var = this.u4;
                        i8 = i;
                        if (h16Var != null) {
                        }
                        M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout b522222 = b5(ov9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        b522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                        }
                        final h16 b02222 = this.s3.b0(b5);
                        b02222.s = (short) 0;
                        b02222.t = false;
                        b02222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(nm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        sh4.u(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = yle.s6;
                        ule uleVar2222 = this.r3;
                        ane.X(textView2222, i332222, uleVar2222);
                        linearLayout3222.addView(textView2222, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, euh.r(-2, -2, 17));
                        mq9 mq9Var7222 = new mq9(R.drawable.iv_align_horiz_left, uleVar2222, getContext());
                        mq9Var7222.e = (byte) 4;
                        mq9Var7222.updateColors();
                        mq9Var7222.b();
                        int i342222 = yle.A8;
                        mq9Var7222.c(i342222);
                        linearLayout22222.addView(mq9Var7222, euh.o(32, 32));
                        mq9 mq9Var22222 = new mq9(R.drawable.iv_align_horiz_middle, uleVar2222, getContext());
                        mq9Var22222.e = (byte) 4;
                        mq9Var22222.updateColors();
                        mq9Var22222.b();
                        mq9Var22222.c(i342222);
                        linearLayout22222.addView(mq9Var22222, euh.o(32, 32));
                        mq9 mq9Var32222 = new mq9(R.drawable.iv_align_horiz_right, uleVar2222, getContext());
                        mq9Var32222.e = (byte) 4;
                        mq9Var32222.updateColors();
                        mq9Var32222.b();
                        mq9Var32222.c(i342222);
                        final mq9[] mq9VarArr3222 = {mq9Var7222, mq9Var22222, mq9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(mq9Var32222, euh.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), euh.o(8, 0));
                        mq9 mq9Var42222 = new mq9(R.drawable.iv_align_vert_top, uleVar2222, getContext());
                        mq9Var42222.e = (byte) 4;
                        mq9Var42222.updateColors();
                        mq9Var42222.b();
                        mq9Var42222.c(i342222);
                        linearLayout22222.addView(mq9Var42222, euh.o(32, 32));
                        mq9 mq9Var52222 = new mq9(R.drawable.iv_align_vert_middle, uleVar2222, getContext());
                        mq9Var52222.e = (byte) 4;
                        mq9Var52222.updateColors();
                        mq9Var52222.b();
                        mq9Var52222.c(i342222);
                        linearLayout22222.addView(mq9Var52222, euh.o(32, 32));
                        mq9 mq9Var62222 = new mq9(R.drawable.iv_align_vert_bottom, uleVar2222, getContext());
                        mq9Var62222.e = (byte) 4;
                        mq9Var62222.updateColors();
                        mq9Var62222.b();
                        mq9Var62222.c(i342222);
                        final mq9[] mq9VarArr22222 = {mq9Var42222, mq9Var52222, mq9Var62222};
                        linearLayout22222.addView(mq9Var62222, euh.o(32, 32));
                        b02222.q(linearLayout3222);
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
                        b02222.o(true);
                        b02222.j0 = ex7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        b02222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                        b02222.p = new e49(this, b02222, ov9Var2, (byte) 9);
                        this.u4 = b02222;
                        b02222.c0();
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
                    h16Var = this.u4;
                    i8 = i;
                    if (h16Var != null) {
                    }
                    M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout b5222222 = b5(ov9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    b5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
                    }
                    final h16 b022222 = this.s3.b0(b5);
                    b022222.s = (short) 0;
                    b022222.t = false;
                    b022222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(nm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    sh4.u(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = yle.s6;
                    ule uleVar22222 = this.r3;
                    ane.X(textView22222, i3322222, uleVar22222);
                    linearLayout32222.addView(textView22222, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, euh.r(-2, -2, 17));
                    mq9 mq9Var72222 = new mq9(R.drawable.iv_align_horiz_left, uleVar22222, getContext());
                    mq9Var72222.e = (byte) 4;
                    mq9Var72222.updateColors();
                    mq9Var72222.b();
                    int i3422222 = yle.A8;
                    mq9Var72222.c(i3422222);
                    linearLayout222222.addView(mq9Var72222, euh.o(32, 32));
                    mq9 mq9Var222222 = new mq9(R.drawable.iv_align_horiz_middle, uleVar22222, getContext());
                    mq9Var222222.e = (byte) 4;
                    mq9Var222222.updateColors();
                    mq9Var222222.b();
                    mq9Var222222.c(i3422222);
                    linearLayout222222.addView(mq9Var222222, euh.o(32, 32));
                    mq9 mq9Var322222 = new mq9(R.drawable.iv_align_horiz_right, uleVar22222, getContext());
                    mq9Var322222.e = (byte) 4;
                    mq9Var322222.updateColors();
                    mq9Var322222.b();
                    mq9Var322222.c(i3422222);
                    final mq9[] mq9VarArr32222 = {mq9Var72222, mq9Var222222, mq9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(mq9Var322222, euh.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), euh.o(8, 0));
                    mq9 mq9Var422222 = new mq9(R.drawable.iv_align_vert_top, uleVar22222, getContext());
                    mq9Var422222.e = (byte) 4;
                    mq9Var422222.updateColors();
                    mq9Var422222.b();
                    mq9Var422222.c(i3422222);
                    linearLayout222222.addView(mq9Var422222, euh.o(32, 32));
                    mq9 mq9Var522222 = new mq9(R.drawable.iv_align_vert_middle, uleVar22222, getContext());
                    mq9Var522222.e = (byte) 4;
                    mq9Var522222.updateColors();
                    mq9Var522222.b();
                    mq9Var522222.c(i3422222);
                    linearLayout222222.addView(mq9Var522222, euh.o(32, 32));
                    mq9 mq9Var622222 = new mq9(R.drawable.iv_align_vert_bottom, uleVar22222, getContext());
                    mq9Var622222.e = (byte) 4;
                    mq9Var622222.updateColors();
                    mq9Var622222.b();
                    mq9Var622222.c(i3422222);
                    final mq9[] mq9VarArr222222 = {mq9Var422222, mq9Var522222, mq9Var622222};
                    linearLayout222222.addView(mq9Var622222, euh.o(32, 32));
                    b022222.q(linearLayout32222);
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
                    b022222.o(true);
                    b022222.j0 = ex7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    b022222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
                    b022222.p = new e49(this, b022222, ov9Var2, (byte) 9);
                    this.u4 = b022222;
                    b022222.c0();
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
            h16Var = this.u4;
            i8 = i;
            if (h16Var != null) {
            }
            M = nm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout b52222222 = b5(ov9Var2, false);
            i9 = i5;
            iArr = new int[2];
            b52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - nm.M(8.0f) >= nm.M(8.0f) + nm.m) {
            }
            final h16 b0222222 = this.s3.b0(b5);
            b0222222.s = (short) 0;
            b0222222.t = false;
            b0222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(nm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            sh4.u(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = yle.s6;
            ule uleVar222222 = this.r3;
            ane.X(textView222222, i33222222, uleVar222222);
            linearLayout322222.addView(textView222222, euh.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, euh.r(-2, -2, 17));
            mq9 mq9Var722222 = new mq9(R.drawable.iv_align_horiz_left, uleVar222222, getContext());
            mq9Var722222.e = (byte) 4;
            mq9Var722222.updateColors();
            mq9Var722222.b();
            int i34222222 = yle.A8;
            mq9Var722222.c(i34222222);
            linearLayout2222222.addView(mq9Var722222, euh.o(32, 32));
            mq9 mq9Var2222222 = new mq9(R.drawable.iv_align_horiz_middle, uleVar222222, getContext());
            mq9Var2222222.e = (byte) 4;
            mq9Var2222222.updateColors();
            mq9Var2222222.b();
            mq9Var2222222.c(i34222222);
            linearLayout2222222.addView(mq9Var2222222, euh.o(32, 32));
            mq9 mq9Var3222222 = new mq9(R.drawable.iv_align_horiz_right, uleVar222222, getContext());
            mq9Var3222222.e = (byte) 4;
            mq9Var3222222.updateColors();
            mq9Var3222222.b();
            mq9Var3222222.c(i34222222);
            final mq9[] mq9VarArr322222 = {mq9Var722222, mq9Var2222222, mq9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(mq9Var3222222, euh.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), euh.o(8, 0));
            mq9 mq9Var4222222 = new mq9(R.drawable.iv_align_vert_top, uleVar222222, getContext());
            mq9Var4222222.e = (byte) 4;
            mq9Var4222222.updateColors();
            mq9Var4222222.b();
            mq9Var4222222.c(i34222222);
            linearLayout2222222.addView(mq9Var4222222, euh.o(32, 32));
            mq9 mq9Var5222222 = new mq9(R.drawable.iv_align_vert_middle, uleVar222222, getContext());
            mq9Var5222222.e = (byte) 4;
            mq9Var5222222.updateColors();
            mq9Var5222222.b();
            mq9Var5222222.c(i34222222);
            linearLayout2222222.addView(mq9Var5222222, euh.o(32, 32));
            mq9 mq9Var6222222 = new mq9(R.drawable.iv_align_vert_bottom, uleVar222222, getContext());
            mq9Var6222222.e = (byte) 4;
            mq9Var6222222.updateColors();
            mq9Var6222222.b();
            mq9Var6222222.c(i34222222);
            final mq9[] mq9VarArr2222222 = {mq9Var4222222, mq9Var5222222, mq9Var6222222};
            linearLayout2222222.addView(mq9Var6222222, euh.o(32, 32));
            b0222222.q(linearLayout322222);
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
            b0222222.o(true);
            b0222222.j0 = ex7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            b0222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) ov9Var2, z6, (byte) 19), false);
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
            b0222222.p = new e49(this, b0222222, ov9Var2, (byte) 9);
            this.u4 = b0222222;
            b0222222.c0();
        }
    }

    @Override // l8f
    public final void R1(ci9 ci9Var) {
        nm0 nm0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (nm0Var == null) {
            if (ci9Var != null) {
                View view = ci9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        B4(nm0Var);
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.onContentChanged();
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
        h16 h16Var = this.u4;
        if (h16Var != null) {
            this.u4 = null;
            h16Var.v();
        }
        ov9 ov9Var = this.t4;
        if (ov9Var != null) {
            LinkedHashSet linkedHashSet = ov9Var.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ov9Var.w.invalidate();
                ov9Var.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ss ssVar = mk7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((nm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        vq9 vq9Var = new vq9();
        vq9Var.d = i2;
        vq9Var.b = e3.size() + vq9Var.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            vq9.b((TL_iv.PageBlock) e3.get(i3), 1, vq9Var);
        }
        return vq9Var.a <= ssVar.n0.f() && vq9Var.b <= ssVar.o0.f() && vq9Var.c <= ssVar.p0.f() && vq9Var.d <= ssVar.q0.f() && vq9Var.e <= ssVar.r0.f();
    }

    public final bw9 R4() {
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w()) {
            return null;
        }
        int i = tr9Var.p0;
        int i2 = tr9Var.s0;
        nm0 J4 = J4(i);
        if (i == i2 && J4 != null && F3(J4.b)) {
            return z2(i);
        }
        return null;
    }

    @Override // l8f
    public final void S1(ci9 ci9Var) {
        int b;
        v6f G;
        nm0 nm0Var = null;
        if (ci9Var != null && (b = ci9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof nm0) {
                nm0Var = (nm0) obj;
            }
        }
        this.d4 = nm0Var;
        this.e4 = false;
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.G();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (C3(J4(i))) {
            wp9 N2 = N2(i);
            if (N2 != null) {
                return N2.getText();
            }
            return null;
        }
        if (L3()) {
            wp9 t4 = t4(i);
            if (t4 != null) {
                return t4.getText();
            }
            return null;
        }
        nm0 J4 = J4(i);
        if (J4 == null || !F3(J4.b)) {
            return null;
        }
        int m2 = m2(i);
        if (y69.y(i2, i4, m2, 0) >= y69.w(i2, i4, m2, 0)) {
            return null;
        }
        bw9 z2 = z2(i);
        return z2 != null ? z2.getEditText().getText() : bw9.z(J4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock T4(nm0 nm0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!F3(nm0Var.b)) {
            return null;
        }
        Editable Y4 = Y4(nm0Var);
        int length = Y4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock != null) {
            try {
                Q2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        bw9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final wp9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof wp9) {
            return (wp9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof bw9) {
                return ((bw9) childAt).getEditText();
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
                return new int[]{size2, bw9.y(((nm0) this.Y3.get(size2)).b).length()};
            }
            int length = bw9.y(((nm0) arrayList.get(i2)).b).length();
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
        nm0 nm0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        uq9 uq9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        uq9 uq9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        nm0 nm0Var2 = (nm0) arrayList3.get(i5);
                        if (!nm0Var2.i && !C3(nm0Var2) && !J3(nm0Var2.b) && !q3(nm0Var2.b) && !(nm0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    nm0Var = (nm0) arrayList3.get(i);
                    nm0 nm0Var3 = (nm0) arrayList3.get(i2);
                    z = bw9.z(nm0Var.b);
                    z2 = i != i2 ? z : bw9.z(nm0Var3.b);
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
                    uq9Var = this.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !K3((nm0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock Y3 = Y3(nm0Var.b);
                            bw9.b(Y3, subSequence);
                            arrayList2.add(0, new nm0(Y3, nm0Var.c, nm0Var.d));
                        }
                        nm0Var = (nm0) h50.g(1, arrayList);
                        if (nm0Var != null) {
                            boolean C3 = C3(nm0Var);
                            TL_iv.PageBlock pageBlock = nm0Var.b;
                            if (C3) {
                                i6 = dw9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock)) && (z3 = bw9.z(nm0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock Y32 = Y3(nm0Var3.b);
                                bw9.b(Y32, subSequence2);
                                arrayList2.add(new nm0(Y32, nm0Var3.c, nm0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (nm0) arrayList2.get(i7));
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
                        CharSequence z4 = bw9.z(((nm0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        bw9.b(nm0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    C4();
                    this.y3.e(false);
                    this.j3.O(false);
                    uq9Var2 = this.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.h();
                    }
                    post(new dr9(this, nm0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                nm0Var = (nm0) arrayList3.get(i);
                nm0 nm0Var32 = (nm0) arrayList3.get(i2);
                z = bw9.z(nm0Var.b);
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
                uq9Var = this.U3;
                if (uq9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                nm0Var = (nm0) h50.g(1, arrayList);
                if (nm0Var != null) {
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
                uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                }
                post(new dr9(this, nm0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean V1(nm0 nm0Var, nm0 nm0Var2, int i) {
        if (F3(nm0Var.b)) {
            TL_iv.PageBlock pageBlock = nm0Var2.b;
            ArrayList arrayList = nm0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(nm0Var2);
                if (L1 instanceof bw9) {
                    wp9 editText = ((bw9) L1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = oz3.n(bw9.z(nm0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, H3(nm0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        bw9.b(nm0Var.b, editText.getText());
                        nm0Var2.b = nm0Var.b;
                        nm0Var2.c = nm0Var.c;
                        nm0Var2.d = nm0Var.d;
                        nm0Var2.e = nm0Var.e;
                        nm0Var2.f = nm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(nm0Var.k);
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

    public final nm0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof bw9) {
                bw9 bw9Var = (bw9) childAt;
                if (bw9Var.getEditText().isFocused() || (bw9Var.l() && bw9Var.h.isFocused())) {
                    return bw9Var.getRow();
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
            nm0 nm0Var = (nm0) arrayList.get(i3);
            if (C3(nm0Var)) {
                i2++;
            } else if (nm0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void V4(View view) {
        ci9 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        tr9 tr9Var = this.y3;
        if (tr9Var.w()) {
            tr9Var.e(false);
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
    public final void W1(TL_iv.PageBlock pageBlock) {
        uq9 uq9Var;
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.d();
        }
        nm0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (indexOf >= 0 && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = gp9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) V2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.x3.put(Long.valueOf(a), richText);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !V2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = V2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && V2.g == null && bw9.y(pageBlock2).isEmpty()) {
                V2.b = pageBlock;
                this.n4 = V2;
                if (q3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(V2) + 1;
                    if (indexOf2 >= arrayList.size() || J3(((nm0) arrayList.get(indexOf2)).b)) {
                        nm0 nm0Var = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            nm0Var.k.addAll(V2.k);
                        }
                        arrayList.add(indexOf2, nm0Var);
                        V2 = nm0Var;
                    } else {
                        V2 = (nm0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.h();
                }
                post(new br9(this, V2, b));
            }
        }
        nm0 nm0Var2 = new nm0(pageBlock, 0, 0);
        if (z) {
            nm0Var2.k.addAll(V2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, nm0Var2);
        } else {
            arrayList.add(nm0Var2);
        }
        V2 = nm0Var2;
        this.n4 = V2;
        if (q3(pageBlock)) {
        }
        this.j3.O(false);
        uq9Var = this.U3;
        if (uq9Var != null) {
        }
        post(new br9(this, V2, b));
    }

    public final ov9 W2() {
        View findFocus = findFocus();
        if (findFocus instanceof wp9) {
            return Z2((wp9) findFocus);
        }
        return null;
    }

    public final void W4(nm0 nm0Var, c87 c87Var, bw6 bw6Var) {
        it9 it9Var = (it9) this.k4.remove(c87Var);
        if (it9Var != null) {
            it9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        et9 et9Var = (et9) identityHashMap.remove(c87Var);
        if (et9Var != null) {
            et9Var.a();
        }
        c87Var.a = (byte) 1;
        c87Var.f = 0.0f;
        et9 et9Var2 = new et9(this.q3, bw6Var, new cc7((Object) this, (Object) c87Var, (Object) nm0Var, false, (byte) 10));
        identityHashMap.put(c87Var, et9Var2);
        if (et9Var2.f || et9Var2.h || et9Var2.n) {
            return;
        }
        et9Var2.f = true;
        int i = bw6Var.F;
        int i2 = bw6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(bw6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        ydf ydfVar = null;
        r4 = null;
        ArrayList arrayList = null;
        ydfVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = bw6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            ydf ydfVar2 = new ydf();
            ydfVar2.a = 0L;
            ydfVar2.d = 0.0f;
            long j = 3000;
            ydfVar2.b = Math.min(3000L, bw6Var.t);
            while (true) {
                long j2 = ydfVar2.b;
                if (j2 <= 0) {
                    ydfVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    ydfVar2.b = j2 << 1;
                }
            }
            ydfVar2.e = j;
            ydfVar2.f = 1;
            ydfVar2.g = 0;
            ydfVar2.o = bw6Var.I;
            ydfVar2.q = (int) ((r9 / 1000.0f) * 115200.0f);
            ydfVar2.r = j;
            ydfVar2.n = 30;
            ydfVar2.w = j;
            ydfVar2.B = bw6Var.o;
            String str = bw6Var.k;
            if (str != null) {
                ydfVar2.C = str;
                ArrayList arrayList2 = bw6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = bw6Var.q;
                }
                ydfVar2.H = arrayList;
            } else {
                ydfVar2.C = bw6Var.j;
                ydfVar2.H = bw6Var.p;
            }
            ydfVar2.J = true;
            tv6 tv6Var = bw6Var.A;
            if (tv6Var != null) {
                int i5 = tv6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * tv6Var.e);
                i2 = (int) (i2 * tv6Var.f);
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
                i7 = y69.e(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = y69.e(i8, 16.0f, 1) << 4;
            }
            ydfVar2.k = i7;
            ydfVar2.h = i7;
            ydfVar2.l = i8;
            ydfVar2.i = i8;
            ydfVar2.m = -1;
            ydfVar2.u = true;
            ydfVar2.c = 0L;
            ydfVar = ydfVar2;
        }
        et9Var2.d = ydfVar;
        if (ydfVar == null || !ydfVar.b()) {
            et9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(pg4.B(4), "rich_anim_" + apa.p() + ".mp4").getAbsolutePath();
        et9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        dc7 dc7Var = new dc7(et9Var2.a, tL_message, null, false, false);
        et9Var2.c = dc7Var;
        dc7Var.r0 = et9Var2.d;
        ex7 f3 = ex7.f(et9Var2.a);
        f3.a(et9Var2, ex7.c2);
        f3.a(et9Var2, ex7.d2);
        f3.a(et9Var2, ex7.e2);
        MediaController.x().e0(et9Var2.c, false, false, false);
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
            for (c87 c87Var : W3((nm0) this.w3.get(i2))) {
                if (c87Var != null && (document2 = c87Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        qoc qocVar = this.v3;
        if (qocVar != null && (arrayList = qocVar.documents) != null) {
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
        HashMap hashMap = dt9.a;
        synchronized (dt9.class) {
            document = j != 0 ? (TLRPC.Document) dt9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void X4(nm0 nm0Var, c87 c87Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        it9 it9Var = (it9) identityHashMap.remove(c87Var);
        if (it9Var != null) {
            it9Var.b();
        }
        it9 it9Var2 = new it9(this.q3, str, z, i, i2, i3, new sr9(this, c87Var, nm0Var));
        identityHashMap.put(c87Var, it9Var2);
        it9Var2.d();
    }

    public final void Y1(nm0 nm0Var, bw6 bw6Var) {
        fs9 fs9Var;
        if (nm0Var == null || !I3(nm0Var.b)) {
            return;
        }
        String str = bw6Var.h;
        if (str == null) {
            str = bw6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        c87 Z3 = Z3(bw6Var, str2);
        boolean c = et9.c(bw6Var);
        TL_iv.PageBlock pageblockvideo = (bw6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (G3(nm0Var.b)) {
            l3(nm0Var.b).add(pageblockvideo);
            ArrayList arrayList = nm0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                nm0Var.h = arrayList;
            }
            arrayList.add(Z3);
        } else {
            c87 c87Var = nm0Var.g;
            if (c87Var == null || c87Var.a == 0) {
                nm0Var.b = pageblockvideo;
                nm0Var.g = Z3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = nm0Var.b.caption;
                cp9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(nm0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                nm0Var.h = arrayList3;
                arrayList3.add(nm0Var.g);
                nm0Var.h.add(Z3);
                nm0Var.g = null;
                nm0Var.b = pageblockcollage;
            }
        }
        this.j3.O(false);
        x4(nm0Var);
        if (c) {
            W4(nm0Var, Z3, bw6Var);
            fs9Var = this;
        } else {
            fs9Var = this;
            fs9Var.X4(nm0Var, Z3, str2, bw6Var.b, bw6Var.F, bw6Var.G, bw6Var.E);
        }
        uq9 uq9Var2 = fs9Var.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        fs9Var.s3.onContentChanged();
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (!nm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    nm0 nm0Var2 = (nm0) arrayList.get(i5);
                    if (C3(nm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) nm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (nm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if (!J3(pageBlock) || q3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable Y4(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        return L1 instanceof bw9 ? ((bw9) L1).getEditText().getText() : bw9.z(nm0Var.b);
    }

    public final void Z1(qoc qocVar) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (qocVar == null || (arrayList = qocVar.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        qoc qocVar2 = this.v3;
        if (qocVar2 == null) {
            this.v3 = qocVar;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = qocVar.photos;
            if (arrayList2 != null) {
                qocVar2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = qocVar.documents;
            if (arrayList3 != null) {
                this.v3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        b3(arrayList4, qocVar.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            F4((nm0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        nm0 V2 = V2();
        if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && bw9.y(pageBlock).isEmpty()) {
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
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        ds9 ds9Var = this.s3;
        if (ds9Var != null) {
            ds9Var.onContentChanged();
        }
    }

    public final wp9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (L4 instanceof ov9) {
            return ((ov9) L4).m(i2);
        }
        return null;
    }

    public final nm0 a2(nm0 nm0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        nm0 nm0Var2 = (nm0) arrayList.get(i2);
        if (nm0Var2.t != 0) {
            return nm0Var2;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof bw9) {
                bw9 bw9Var = (bw9) childAt;
                bw9Var.f.L();
                bw9Var.h.L();
            } else if (childAt instanceof dp9) {
                ((dp9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof kp9) {
                ((kp9) childAt).getEditText().L();
            }
        }
    }

    public final nm0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (!nm0Var.i) {
                if (nm0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return nm0Var;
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
        f8f f8fVar;
        String str;
        ov9 ov9Var;
        dhe model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        uq9 uq9Var;
        int i6 = i2;
        int i7 = i4;
        nm0 J4 = J4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        nm0 nm0Var = (nm0) arrayList.get(indexOf);
        nm0 nm0Var2 = (nm0) arrayList.get(indexOf2);
        tr9 tr9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && C3(nm0Var)) {
            View L1 = L1(nm0Var);
            if (!(L1 instanceof kp9) || !(nm0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            wp9 editText = ((kp9) L1).getEditText();
            uq9 uq9Var2 = this.U3;
            if (uq9Var2 != null) {
                uq9Var2.d();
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
            int y = y69.y(i6, i7, length4, 0);
            spannableStringBuilder.replace(y, y69.w(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) nm0Var.b).title = dw9.f(spannableStringBuilder);
            int length5 = sb2.length() + y;
            tr9Var.e(false);
            uq9 uq9Var3 = this.U3;
            if (uq9Var3 != null) {
                uq9Var3.h();
            }
            post(new ir9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            f8fVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                uq9 uq9Var4 = this.U3;
                if (uq9Var4 != null) {
                    uq9Var4.d();
                }
                TL_iv.PageBlock pageBlock = nm0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = nm0Var2.b instanceof TL_iv.pageBlockTable;
                ds9 ds9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = tr9Var.q0;
                        int i13 = tr9Var.t0;
                        View L12 = L1(nm0Var);
                        if ((L12 instanceof ov9) && (model = (ov9Var = (ov9) L12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = nm0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    uq9 uq9Var5 = this.U3;
                                    if (uq9Var5 != null) {
                                        uq9Var5.d();
                                    }
                                    String l = dw9.l(pageblocktable.title);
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
                                    TL_iv.textPlain textplain = new TL_iv.textPlain();
                                    textplain.text = str2;
                                    pageblocktable.title = textplain;
                                    wp9 titleEditText = ov9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    tr9Var.e(false);
                                    uq9 uq9Var6 = this.U3;
                                    if (uq9Var6 != null) {
                                        uq9Var6.h();
                                    }
                                    ds9Var.onContentChanged();
                                    post(new ir9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    uq9 uq9Var7 = this.U3;
                                    if (uq9Var7 != null) {
                                        uq9Var7.d();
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
                                    ikc ikcVar = (ikc) arrayList2.get(i15);
                                    ikc ikcVar2 = (ikc) arrayList2.get(i16);
                                    if (i15 == i16) {
                                        String g = dhe.g(ikcVar);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        dhe.c(ikcVar, str3);
                                        rv9 m = ov9Var.getGrid().m(ikcVar);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = dhe.g(ikcVar);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        dhe.c(ikcVar, concat);
                                        rv9 m2 = ov9Var.getGrid().m(ikcVar);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            ikc ikcVar3 = (ikc) arrayList2.get(i18);
                                            dhe.c(ikcVar3, "");
                                            rv9 m3 = ov9Var.getGrid().m(ikcVar3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = dhe.g(ikcVar2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        dhe.c(ikcVar2, substring);
                                        rv9 m4 = ov9Var.getGrid().m(ikcVar2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    tr9Var.e(false);
                                    uq9 uq9Var8 = this.U3;
                                    if (uq9Var8 != null) {
                                        uq9Var8.h();
                                    }
                                    post(new n19((Object) ov9Var, (Object) ikcVar, i19, (byte) 6));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean q3 = q3(pageBlock);
                    boolean q32 = q3(nm0Var2.b);
                    if (q3) {
                        if (q32 && indexOf == indexOf2) {
                            View L13 = L1(nm0Var);
                            if (L13 instanceof dp9) {
                                dp9 dp9Var = (dp9) L13;
                                wp9 captionEditText = dp9Var.getCaptionEditText();
                                uq9 uq9Var9 = this.U3;
                                if (uq9Var9 != null) {
                                    uq9Var9.d();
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
                                int y2 = y69.y(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(y2, y69.w(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                dp9Var.b();
                                int length8 = sb8.length() + y2;
                                tr9Var.e(false);
                                uq9 uq9Var10 = this.U3;
                                if (uq9Var10 != null) {
                                    uq9Var10.h();
                                }
                                post(new ir9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!q32) {
                        if (indexOf == indexOf2 && bw9.n(nm0Var.b) && tr9Var.q0 == i11 && tr9Var.t0 == i11) {
                            View L14 = L1(nm0Var);
                            if (L14 instanceof bw9) {
                                bw9 bw9Var = (bw9) L14;
                                wp9 authorEditText = bw9Var.getAuthorEditText();
                                uq9 uq9Var11 = this.U3;
                                if (uq9Var11 != null) {
                                    uq9Var11.d();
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
                                int y3 = y69.y(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(y3, y69.w(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                bw9Var.v();
                                int length10 = sb10.length() + y3;
                                tr9Var.e(false);
                                uq9 uq9Var12 = this.U3;
                                if (uq9Var12 != null) {
                                    uq9Var12.h();
                                }
                                ds9Var.onContentChanged();
                                post(new ir9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = bw9.z(nm0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : bw9.z(nm0Var2.b);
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
                            bw9.b(nm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            bw9.b(nm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            for (int i22 = 1; i22 < strArr.length - 1; i22++) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                String str4 = strArr[i22];
                                TL_iv.textPlain textplain2 = new TL_iv.textPlain();
                                textplain2.text = str4;
                                pageblockparagraph.text = textplain2;
                                int i23 = indexOf + i22;
                                int i24 = nm0Var.c;
                                int i25 = nm0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new nm0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            bw9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = nm0Var.c;
                            int i27 = nm0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new nm0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        C4();
                        nm0 nm0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (nm0) arrayList.get(indexOf);
                        byte b2 = 0;
                        tr9Var.e(false);
                        f8fVar.O(false);
                        uq9 uq9Var13 = this.U3;
                        if (uq9Var13 != null) {
                            uq9Var13.h();
                        }
                        post(new dr9(this, nm0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((nm0) arrayList.get(i10)).i || C3((nm0) arrayList.get(i10))) {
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
        nm0 nm0Var4 = (nm0) arrayList.get(indexOf);
        nm0 nm0Var5 = (nm0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || C3(nm0Var4) || nm0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || C3(nm0Var5) || nm0Var5.i) ? z ? 1 : 0 : false;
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
        uq9 uq9Var14 = this.U3;
        if (uq9Var14 != null) {
            uq9Var14.d();
        }
        if (!z8) {
            String y4 = bw9.y(nm0Var4.b);
            String substring2 = y4.substring(0, Math.max(0, Math.min(i6, y4.length())));
            if (!z9) {
                String y5 = bw9.y(nm0Var5.b);
                str = y5.substring(Math.max(0, Math.min(i7, y5.length())));
            }
            bw9.c(nm0Var4.b, substring2 + sb12 + str);
            arrayList.subList(i28 + 1, i5).clear();
            length3 = sb12.length() + substring2.length();
        } else {
            if (z9) {
                arrayList.subList(i28, i5).clear();
                TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                TL_iv.textPlain textplain3 = new TL_iv.textPlain();
                textplain3.text = sb12;
                pageblockparagraph3.text = textplain3;
                r6 = 0;
                nm0Var4 = new nm0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), nm0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    nm0Var4 = new nm0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(nm0Var4);
                    length3 = r6;
                }
                C4();
                tr9Var.e(r6);
                f8fVar.O(r6);
                uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.h();
                }
                post(new dr9(this, nm0Var4, length3, (byte) 3));
                return z;
            }
            String y6 = bw9.y(nm0Var5.b);
            bw9.c(nm0Var5.b, sb12.concat(y6.substring(Math.max(0, Math.min(i7, y6.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            nm0Var4 = nm0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        C4();
        tr9Var.e(r6);
        f8fVar.O(r6);
        uq9Var = this.U3;
        if (uq9Var != null) {
        }
        post(new dr9(this, nm0Var4, length3, (byte) 3));
        return z;
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (!nm0Var.k.isEmpty() && bw9.n(nm0Var.b)) {
                long a = gp9.a();
                TL_iv.RichText i2 = bw9.i(nm0Var.b);
                if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                    this.x3.put(Long.valueOf(a), i2);
                }
                nm0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = nm0Var.b.text;
                nm0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void c2() {
        bw9 bw9Var;
        nm0 nm0Var;
        yv9 yv9Var;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof bw9) && (nm0Var = (bw9Var = (bw9) childAt).y) != null && (yv9Var = bw9Var.H) != null) {
                bw9Var.d(nm0Var, yv9Var, bw9Var.I);
            }
        }
    }

    public final void c4(nm0 nm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf < 0) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        nm0Var2.k.addAll(nm0Var.k);
        arrayList.add(indexOf + 1, nm0Var2);
        C4();
        this.j3.O(false);
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        post(new br9(this, nm0Var2, (byte) 24));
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
                uq9 uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                if (M3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        nm0 nm0Var = (nm0) arrayList.get(i3);
                        boolean z = nm0Var.i;
                        ArrayList arrayList2 = nm0Var.k;
                        if (!z && !C3(nm0Var)) {
                            if (bw9.n(nm0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = nm0Var.b.text;
                                nm0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                sh4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = gp9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        nm0 nm0Var2 = (nm0) arrayList.get(i4);
                        boolean z2 = nm0Var2.i;
                        ArrayList arrayList3 = nm0Var2.k;
                        if (!z2 && !C3(nm0Var2)) {
                            if (bw9.n(nm0Var2.b)) {
                                long a2 = gp9.a();
                                TL_iv.RichText i5 = bw9.i(nm0Var2.b);
                                if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                    this.x3.put(Long.valueOf(a2), i5);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = nm0Var2.b.text;
                                nm0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                C2();
                b4();
                C4();
                tr9 tr9Var = this.y3;
                boolean z3 = tr9Var != null && tr9Var.w();
                nm0 nm0Var3 = (nm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                nm0 nm0Var4 = (nm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                uq9 uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                if (z3) {
                    post(new e49(this, nm0Var3, nm0Var4, (byte) 10));
                } else {
                    post(new br9(this, nm0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        tr9 tr9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            nm0 nm0Var = (nm0) this.Y3.get(U3[0]);
            if (U3[0] == U32[0] || max == max2) {
                View L1 = L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    wp9 editText = bw9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(U3[1], length), Math.min(U32[1], length));
                }
            } else {
                View L12 = L1(nm0Var);
                View L13 = L1(this.Y3.get(U32[0]));
                if ((L12 instanceof bw9) && (L13 instanceof bw9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        tr9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        tr9Var.W(i3, bw9.y(((nm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    bw9 bw9Var2 = (bw9) L12;
                    int length2 = bw9Var2.getEditText().length();
                    if (U3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!tr9Var.i0(bw9Var2, 0, U3[1], length2)) {
                        bw9Var2.A();
                        return true;
                    }
                    tr9Var.a0(0, U32[1], (bw9) L13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList d3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        fs9 fs9Var;
        int i4;
        int i5;
        fs9 fs9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            nm0 nm0Var = (nm0) arrayList2.get(i6);
            boolean z3 = nm0Var.i;
            ArrayList arrayList3 = nm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    nm0 nm0Var2 = (nm0) arrayList2.get(i7);
                    if (nm0Var2.k.size() <= i3 || ((Long) nm0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> d3 = this.d3(i6, i7, i3 + 1, true);
                if (d3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.x3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (d3.size() == 1 && (d3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = d3.get(0).text != null ? d3.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = d3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (C3(nm0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = nm0Var.c;
                if (i8 <= 0) {
                    O2(nm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    fs9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (nm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        fs9Var = this;
                    } else {
                        z2 = false;
                        fs9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = fs9Var.o2(i6, i8, i4, i5, z2, iArr);
                    fs9Var2 = fs9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = fs9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) h50.g(1, arrayList))) {
                sh4.v(1, arrayList);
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
    public final boolean d4(nm0 nm0Var, boolean z) {
        int i;
        boolean z2;
        wp9 editText;
        Editable text;
        int i2;
        uq9 uq9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            ArrayList arrayList2 = nm0Var.k;
            byte b = 1;
            if (H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                g5(nm0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = nm0Var.c;
            byte b2 = 2;
            int i4 = -1;
            f8f f8fVar = this.j3;
            if (i3 > 0) {
                uq9 uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                    uq9Var2.d();
                }
                View L1 = L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    if (bw9Var.getEditText().isFocused()) {
                        i4 = bw9Var.getEditText().getSelectionEnd();
                    }
                }
                y2(indexOf);
                C4();
                if (!(findFocus() instanceof wp9)) {
                    f8fVar.O(false);
                    uq9 uq9Var3 = this.U3;
                    if (uq9Var3 != null) {
                        uq9Var3.h();
                    }
                    post(new kr9(this, nm0Var, b));
                    return true;
                }
                c2();
                uq9 uq9Var4 = this.U3;
                if (uq9Var4 != null) {
                    uq9Var4.h();
                }
                if (i4 >= 0) {
                    post(new dr9(this, nm0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((nm0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            nm0 nm0Var2 = (nm0) arrayList.get(indexOf - 1);
                            if (nm0Var2.k.size() > size) {
                            }
                        }
                        uq9Var = this.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        C2();
                        C4();
                        if (findFocus() instanceof wp9) {
                            f8fVar.O(false);
                            uq9 uq9Var5 = this.U3;
                            if (uq9Var5 != null) {
                                uq9Var5.h();
                            }
                            post(new kr9(this, nm0Var, b2));
                            return true;
                        }
                        l5();
                        uq9 uq9Var6 = this.U3;
                        if (uq9Var6 != null) {
                            uq9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((nm0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            nm0 nm0Var3 = (nm0) arrayList.get(i5);
                            if (nm0Var3.k.size() > size2) {
                            }
                        }
                    }
                    uq9Var = this.U3;
                    if (uq9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    C2();
                    C4();
                    if (findFocus() instanceof wp9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    nm0 nm0Var4 = (nm0) arrayList.get(i6);
                    if (nm0Var4.i && F3(nm0Var.b)) {
                        View L12 = L1(nm0Var);
                        if ((L12 instanceof bw9) && ((bw9) L12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                nm0 nm0Var5 = (nm0) arrayList.get(i8);
                                if (!nm0Var5.i) {
                                    if (C3(nm0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                uq9 uq9Var7 = this.U3;
                                if (uq9Var7 != null) {
                                    uq9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((nm0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, nm0Var);
                                nm0 nm0Var6 = (nm0) arrayList.get(indexOf - 2);
                                if (C3(nm0Var6) || nm0Var6.i || !V1(nm0Var6, nm0Var, i6)) {
                                    C4();
                                    l5();
                                }
                                uq9 uq9Var8 = this.U3;
                                if (uq9Var8 != null) {
                                    uq9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (C3(nm0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((nm0) arrayList.get(i2)).i && F3(nm0Var.b)) {
                        View L13 = L1(nm0Var);
                        if ((L13 instanceof bw9) && ((bw9) L13).getEditText().isFocused()) {
                            uq9 uq9Var9 = this.U3;
                            if (uq9Var9 != null) {
                                uq9Var9.d();
                            }
                            wp9 editText2 = ((bw9) L1(nm0Var)).getEditText();
                            CharSequence m = oz3.m(dw9.r(((TL_iv.pageBlockDetails) nm0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            bw9.b(nm0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            C4();
                            l5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            uq9 uq9Var10 = this.U3;
                            if (uq9Var10 != null) {
                                uq9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (C3(nm0Var4) || nm0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (C3(nm0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((nm0) arrayList.get(i)).i)) {
                            return true;
                        }
                        uq9 uq9Var11 = this.U3;
                        if (uq9Var11 != null) {
                            uq9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        C4();
                        f8fVar.O(false);
                        uq9 uq9Var12 = this.U3;
                        if (uq9Var12 != null) {
                            uq9Var12.h();
                        }
                        post(new kr9(this, nm0Var4, (byte) 3));
                        return true;
                    }
                    boolean J3 = J3(nm0Var4.b);
                    uq9 uq9Var13 = this.U3;
                    byte b3 = 4;
                    if (J3) {
                        if (uq9Var13 != null) {
                            uq9Var13.d();
                        }
                        arrayList.remove(i6);
                        C4();
                        if (!(findFocus() instanceof wp9)) {
                            f8fVar.O(false);
                            uq9 uq9Var14 = this.U3;
                            if (uq9Var14 != null) {
                                uq9Var14.h();
                            }
                            post(new kr9(this, nm0Var, b3));
                            return true;
                        }
                        l5();
                        uq9 uq9Var15 = this.U3;
                        if (uq9Var15 != null) {
                            uq9Var15.h();
                            return true;
                        }
                    } else {
                        if (uq9Var13 != null) {
                            uq9Var13.d();
                        }
                        if (!V1(nm0Var4, nm0Var, indexOf)) {
                            View L14 = L1(nm0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(nm0Var);
                            if (!(L14 instanceof bw9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = bw9.z(nm0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) bw9.z(nm0Var.b));
                                bw9.b(nm0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                C2();
                                C4();
                                f8fVar.O(false);
                                uq9 uq9Var16 = this.U3;
                                if (uq9Var16 != null) {
                                    uq9Var16.h();
                                }
                                post(new dr9(this, nm0Var4, length2, (byte) 5));
                                return true;
                            }
                            bw9 bw9Var2 = (bw9) L14;
                            wp9 editText3 = bw9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = bw9.z(nm0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            bw9.b(nm0Var4.b, editText3.getText());
                            View L15 = L1(nm0Var);
                            if (!(L15 instanceof bw9) || (text = (editText = ((bw9) L15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            bw9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean C2 = C2();
                            C4();
                            if (C2) {
                                f8fVar.O(false);
                                uq9 uq9Var17 = this.U3;
                                if (uq9Var17 != null) {
                                    uq9Var17.h();
                                }
                                post(new dr9(this, nm0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            f8fVar.T();
                            z4(indexOf);
                            lh9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            f8fVar.s(indexOf2);
                            if ((nm0Var4.d > 0 || nm0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                f8fVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new cr9(this, itemAnimator, (byte) 2));
                            uq9 uq9Var18 = this.U3;
                            if (uq9Var18 == null) {
                                return z2;
                            }
                            uq9Var18.h();
                            return z2;
                        }
                        uq9 uq9Var19 = this.U3;
                        if (uq9Var19 != null) {
                            uq9Var19.h();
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
    public final void d5(nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        nm0 nm0Var2;
        uq9 uq9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0) {
            uq9 uq9Var2 = this.U3;
            if (uq9Var2 != null) {
                uq9Var2.d();
            }
            nm0Var.b = pageBlock;
            nm0Var.c = i;
            nm0Var.d = i2;
            nm0Var.e = z;
            nm0Var.f = z2;
            C4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || J3(((nm0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (J3(pageBlock)) {
                if (I3(pageBlock) && nm0Var.g == null) {
                    nm0Var.g = new c87();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || J3(((nm0) arrayList.get(i4)).b)) {
                    nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, nm0Var2);
                } else {
                    nm0Var2 = (nm0) arrayList.get(i4);
                }
                if (nm0Var2 == nm0Var || z3 || J3(pageBlock) || !(findFocus() instanceof wp9)) {
                    this.j3.O(false);
                    uq9Var = this.U3;
                    if (uq9Var != null) {
                        uq9Var.h();
                    }
                    post(new br9(this, nm0Var2, (byte) 17));
                }
                c2();
                uq9 uq9Var3 = this.U3;
                if (uq9Var3 != null) {
                    uq9Var3.h();
                }
                View L1 = L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(bw9Var.getEditText().length());
                    return;
                }
                return;
            }
            nm0Var2 = nm0Var;
            if (nm0Var2 == nm0Var) {
            }
            this.j3.O(false);
            uq9Var = this.U3;
            if (uq9Var != null) {
            }
            post(new br9(this, nm0Var2, (byte) 17));
        }
    }

    @Override // l8f, ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        nm0 nm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        nm0 nm0Var2;
        nm0 nm0Var3;
        float f;
        nm0 nm0Var4;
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
                nm0 nm0Var5 = (U < 0 || U >= arrayList.size()) ? null : (nm0) arrayList.get(U);
                if (nm0Var5 != null) {
                    ArrayList arrayList3 = nm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    al9 al9Var = new al9(this);
                    this.B4 = al9Var;
                    al9Var.a(null, null, null, this.r3, 1);
                    zzh.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    nm0 nm0Var6 = null;
                    nm0 nm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            nm0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (nm0) arrayList.get(U2);
                            if (nm0Var != null) {
                                ArrayList arrayList4 = nm0Var.k;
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
                            nm0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            nm0Var2 = nm0Var6;
                            nm0Var3 = nm0Var7;
                            f = f3;
                        } else {
                            int u4 = u4(i6, nm0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, nm0Var7, false);
                            if (f4 - f2 <= nm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = nm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = nm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int A = zt6.A(16.0f, getWidth(), M);
                                if (A - M2 > nm.M(8.0f)) {
                                    float floor = (float) Math.floor(apa.U0 / 3.0f);
                                    RectF rectF = nm.P;
                                    rectF.set(M2, u4 + f2, A, f4 - u42);
                                    nm0Var2 = nm0Var6;
                                    nm0Var3 = nm0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            nm0Var2 = nm0Var6;
                            nm0Var3 = nm0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            nm0Var7 = nm0Var3;
                            f3 = f;
                            nm0Var4 = nm0Var2;
                        } else {
                            if (z2) {
                                nm0Var4 = nm0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                nm0Var4 = nm0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (nm0Var == null || nm0Var != this.d4) {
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
                            nm0Var7 = nm0Var;
                        }
                        i7++;
                        nm0Var6 = nm0Var4;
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
            nm0 nm0Var = (nm0) arrayList6.get(i6);
            ArrayList arrayList7 = nm0Var.j;
            ArrayList arrayList8 = nm0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (nm0Var.i) {
                if (!arrayList.isEmpty()) {
                    sh4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new gp9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((gp9) arrayList.get(i9));
                }
                int max = Math.max(i5, nm0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = nm0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(gp9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !J3(nm0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(nm0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new gp9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new gp9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (C3(nm0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) nm0Var.b).open;
                    gp9.a();
                    arrayList.add(new gp9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (bw9.n(nm0Var.b)) {
                    gp9.a();
                    arrayList7.add(new gp9());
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
    public final boolean e4(nm0 nm0Var, boolean z) {
        int i;
        uq9 uq9Var;
        int indexOf = this.w3.indexOf(nm0Var);
        if (indexOf >= 0) {
            View L1 = L1(nm0Var);
            if (L1 instanceof bw9) {
                bw9 bw9Var = (bw9) L1;
                if (bw9Var.getEditText().isFocused()) {
                    i = bw9Var.getEditText().getSelectionEnd();
                    uq9Var = this.U3;
                    if (uq9Var != null) {
                        uq9Var.d();
                    }
                    if (v3(indexOf, z, false)) {
                        C4();
                        if (findFocus() instanceof wp9) {
                            c2();
                        } else {
                            this.j3.O(false);
                        }
                        uq9 uq9Var2 = this.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new dr9(this, nm0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            uq9Var = this.U3;
            if (uq9Var != null) {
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
        ov9 ov9Var;
        int[] n5;
        int[] n52;
        ArrayList arrayList;
        boolean z;
        int length;
        dp9 dp9Var;
        bw9 bw9Var;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        tr9 tr9Var = this.y3;
        boolean w = tr9Var.w();
        SparseIntArray sparseIntArray = tr9Var.y0;
        vib vibVar = tr9Var.m0;
        xje xjeVar = null;
        if (w) {
            int i = tr9Var.p0;
            if (i == tr9Var.s0) {
                View L4 = L4(i);
                if ((L4 instanceof ov9) && (((n5 = n5((ov9Var = (ov9) L4))) == null || tr9Var.q0 != 0 || tr9Var.r0 != 0 || tr9Var.t0 != n5[0] || tr9Var.u0 != n5[1]) && (n52 = n5(ov9Var)) != null)) {
                    int i2 = n52[0];
                    int i3 = n52[1];
                    ArrayList arrayList2 = tr9Var.A0;
                    int c0 = tr9Var.c0(ov9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        tr9Var.W = ov9Var;
                        tr9Var.s0 = c0;
                        tr9Var.p0 = c0;
                        tr9Var.q0 = 0;
                        tr9Var.t0 = i2;
                        tr9Var.r0 = 0;
                        tr9Var.u0 = i3;
                        tr9Var.u = 0;
                        tr9Var.v = i3;
                        tr9Var.B0 = c0;
                        tr9Var.D0 = 0;
                        tr9Var.C0 = 0;
                        tr9Var.g0(ov9Var, c0);
                        arrayList2.clear();
                        ov9Var.h(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            tr9Var.a = ((ike) arrayList2.get(0)).getX();
                            tr9Var.b = ((ike) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            tr9Var.a = ((ike) arrayList2.get(0)).getX();
                            tr9Var.b = ((ike) arrayList2.get(0)).getY();
                        }
                        jke jkeVar = tr9Var.C;
                        if (jkeVar != null) {
                            jkeVar.setVisibility(0);
                        }
                        tr9Var.S();
                        tr9Var.v();
                        tr9Var.t();
                        nm.r(vibVar);
                        nm.h3(vibVar);
                        v3i v3iVar = tr9Var.D;
                        if (v3iVar != null) {
                            v3iVar.a(true);
                        }
                        ov9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            wp9 U2 = U2();
            if (U2 != 0 && U2.getText() != null && (length = U2.getText().length()) > 0) {
                ov9 Z2 = Z2(U2);
                if (Z2 != null) {
                    if (U2 == Z2.getTitleEditText()) {
                        l = 0;
                    } else {
                        rv9 q = Z2.q(U2);
                        l = q != null ? Z2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = tr9Var.i0(Z2, l, 0, length);
                    }
                } else {
                    if (!(U2 instanceof dp9)) {
                        ViewParent parent = U2.getParent();
                        while (true) {
                            if (parent == null) {
                                dp9Var = null;
                                break;
                            }
                            if (parent instanceof dp9) {
                                dp9Var = (dp9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        dp9Var = (dp9) U2;
                    }
                    if (dp9Var instanceof xje) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = tr9Var.i0((xje) dp9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = U2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                bw9Var = null;
                                break;
                            }
                            if (parent2 instanceof bw9) {
                                bw9Var = (bw9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (bw9Var != null) {
                            int i4 = U2 == bw9Var.getAuthorEditText() ? 1 : 0;
                            U2.setSelection(U2.getSelectionEnd());
                            z = tr9Var.i0(bw9Var, i4, 0, length);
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
            nm0 nm0Var = (nm0) arrayList.get(i5);
            long j = nm0Var.t;
            if (j != 0) {
                tr9Var.W(i5, dw9.l((TL_iv.RichText) this.x3.get(Long.valueOf(j))));
            } else {
                tr9Var.W(i5, bw9.y(nm0Var.b));
                if (bw9.n(nm0Var.b)) {
                    String l2 = dw9.l(bw9.i(nm0Var.b));
                    if (!l2.isEmpty()) {
                        tr9Var.w0.put(65536 + i5, yje.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        nm0 nm0Var2 = (nm0) arrayList.get(size);
        String l3 = (nm0Var2.t == 0 && bw9.n(nm0Var2.b)) ? dw9.l(bw9.i(nm0Var2.b)) : "";
        if (l3.isEmpty()) {
            tr9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (tr9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= tr9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = tr9Var.F.getChildAt(i6);
                    if (childAt instanceof xje) {
                        xje xjeVar2 = (xje) childAt;
                        if (tr9Var.c0(xjeVar2) == size) {
                            xjeVar = xjeVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            tr9Var.W = xjeVar;
            tr9Var.u = 0;
            tr9Var.v = length2;
            tr9Var.p0 = 0;
            tr9Var.s0 = size;
            tr9Var.q0 = 0;
            tr9Var.t0 = 1;
            tr9Var.r0 = 0;
            tr9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            tr9Var.B0 = 0;
            tr9Var.D0 = 0;
            tr9Var.C0 = 0;
            jke jkeVar2 = tr9Var.C;
            if (jkeVar2 != null) {
                jkeVar2.setVisibility(0);
            }
            tr9Var.S();
            tr9Var.v();
            tr9Var.t();
            nm.r(vibVar);
            nm.h3(vibVar);
            v3i v3iVar2 = tr9Var.D;
            if (v3iVar2 != null) {
                v3iVar2.a(true);
            }
        }
        return true;
    }

    public final void f2(dc7 dc7Var) {
        TLRPC.Document I0;
        if (dc7Var == null || (I0 = dc7Var.I0()) == null) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        nm0 nm0Var = new nm0(pageblockaudio, 0, 0);
        c87 c87Var = new c87();
        nm0Var.g = c87Var;
        c87Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            TLRPC.Message message = dc7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c87 c87Var2 = nm0Var.g;
            c87Var2.i = I0;
            c87Var2.e = str;
            c87Var2.a = (byte) 1;
            c87Var2.f = 0.0f;
        } else {
            c87Var.h = I0;
            c87Var.i = I0;
            c87Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        z3(nm0Var);
        if (z) {
            c87 c87Var3 = nm0Var.g;
            String str2 = c87Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            it9 it9Var = (it9) identityHashMap.remove(c87Var3);
            if (it9Var != null) {
                it9Var.b();
            }
            it9 it9Var2 = new it9(this.q3, str2, I0, new rr9(this, c87Var3, nm0Var));
            identityHashMap.put(c87Var3, it9Var2);
            it9Var2.d();
        }
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean f3() {
        ArrayList arrayList = this.w3;
        nm0 nm0Var = arrayList.isEmpty() ? null : (nm0) h50.g(1, arrayList);
        if (nm0Var != null && !J3(nm0Var.b) && !nm0Var.i && !C3(nm0Var) && !P2(nm0Var.b)) {
            if (!(L1(nm0Var) instanceof bw9)) {
                return false;
            }
            j3(nm0Var);
            return true;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(nm0Var2);
        this.j3.O(false);
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        post(new br9(this, nm0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.h();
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
        rv9 m;
        int lineForVertical3;
        if (view != 0) {
            tr9 tr9Var = this.y3;
            if (!tr9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof bw9) {
                    bw9 bw9Var = (bw9) view;
                    wp9 wp9Var = bw9Var.h;
                    wp9 wp9Var2 = bw9Var.f;
                    LinearLayout linearLayout = bw9Var.b;
                    if (bw9.x(wp9Var2, wp9Var2.getLeft() + linearLayout.getLeft(), wp9Var2.getTop() + linearLayout.getTop(), left, top) || (wp9Var.getVisibility() == 0 && bw9.x(wp9Var, wp9Var.getLeft(), wp9Var.getTop(), left, top))) {
                        tr9Var.j0(bw9Var, left, top);
                        tr9Var.k0();
                        return true;
                    }
                } else if (view instanceof ov9) {
                    ov9 ov9Var = (ov9) view;
                    nv9 nv9Var = ov9Var.x;
                    js9 js9Var = ov9Var.s;
                    qv9 qv9Var = ov9Var.w;
                    ikc o = ov9Var.o(left, top);
                    if (o != null && (m = qv9Var.m(o)) != null) {
                        wp9 wp9Var3 = m.a;
                        int scrollX = js9Var.getScrollX() + (((left - js9Var.getLeft()) - nv9Var.getLeft()) - qv9Var.getLeft());
                        int top2 = ((top - js9Var.getTop()) - nv9Var.getTop()) - qv9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - wp9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - wp9Var3.getTop();
                        Layout layout = wp9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - wp9Var3.getPaddingTop();
                            int paddingLeft = left2 - wp9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    wp9 wp9Var4 = ov9Var.r;
                    Layout layout2 = wp9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (wp9Var4.getPaddingLeft() + wp9Var4.getLeft());
                        int paddingTop2 = top - (wp9Var4.getPaddingTop() + wp9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof dp9) {
                    if (((dp9) view).a(left, top)) {
                        tr9Var.j0(view, left, top);
                        tr9Var.k0();
                        return true;
                    }
                } else if (view instanceof kp9) {
                    kp9 kp9Var = (kp9) view;
                    wp9 wp9Var5 = kp9Var.d;
                    Layout layout3 = wp9Var5.getLayout();
                    if (layout3 != null && wp9Var5.length() != 0) {
                        int paddingLeft3 = left - (wp9Var5.getPaddingLeft() + wp9Var5.getLeft());
                        int paddingTop3 = top - (wp9Var5.getPaddingTop() + wp9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = nm.M(24.0f);
                            int max = Math.max(0, (wp9Var5.getWidth() - wp9Var5.getPaddingLeft()) - wp9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                tr9Var.j0(kp9Var, left, top);
                                tr9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof ys9) {
                    ys9 ys9Var = (ys9) view;
                    if (ys9Var.x != null) {
                        int[] iArr = new int[4];
                        ys9Var.i(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            tr9Var.j0(view, left, top);
                            tr9Var.k0();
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
            x0c x0cVar = new x0c();
            x0cVar.file_name = name;
            tL_document.attributes.add(x0cVar);
            h2(tL_document, str);
        }
    }

    public final void g3(nm0 nm0Var, boolean z) {
        View L1 = L1(nm0Var);
        if (!(L1 instanceof gv9)) {
            h3(nm0Var, z);
            return;
        }
        wp9 wp9Var = ((gv9) L1).r;
        wp9Var.P();
        wp9Var.setSelection(z ? wp9Var.length() : 0);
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
        wp9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        tr9 tr9Var = this.y3;
        if (Q3) {
            int i = tr9Var.p0;
            int i2 = tr9Var.q0;
            if (i2 != tr9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = y69.y(tr9Var.r0, tr9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = y69.w(tr9Var.r0, tr9Var.u0, length5, 0))) {
                return;
            }
            uq9 uq9Var = this.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            if (dw9.h(Z4.getText(), y5, w5)) {
                dw9.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                uq9 uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                y4();
            }
            Z4.Y1 = y5;
            Z4.Z1 = w5;
            Z4.D();
            return;
        }
        if (D3()) {
            int i3 = tr9Var.p0;
            wp9 N2 = N2(i3);
            if (N2 == null || (y4 = y69.y(tr9Var.r0, tr9Var.u0, (length4 = N2.length()), 0)) >= (w4 = y69.w(tr9Var.r0, tr9Var.u0, length4, 0))) {
                return;
            }
            uq9 uq9Var3 = this.U3;
            if (uq9Var3 != null) {
                uq9Var3.d();
            }
            if (dw9.h(N2.getText(), y4, w4)) {
                dw9.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                uq9 uq9Var4 = this.U3;
                if (uq9Var4 != null) {
                    uq9Var4.h();
                }
                y4();
            }
            N2.Y1 = y4;
            N2.Z1 = w4;
            N2.D();
            return;
        }
        if (B3()) {
            int i4 = tr9Var.p0;
            wp9 x2 = x2(i4);
            if (x2 == null || (y3 = y69.y(tr9Var.r0, tr9Var.u0, (length3 = x2.length()), 0)) >= (w3 = y69.w(tr9Var.r0, tr9Var.u0, length3, 0))) {
                return;
            }
            uq9 uq9Var5 = this.U3;
            if (uq9Var5 != null) {
                uq9Var5.d();
            }
            if (dw9.h(x2.getText(), y3, w3)) {
                dw9.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                uq9 uq9Var6 = this.U3;
                if (uq9Var6 != null) {
                    uq9Var6.h();
                }
                y4();
            }
            x2.Y1 = y3;
            x2.Z1 = w3;
            x2.D();
            return;
        }
        if (L3()) {
            int i5 = tr9Var.p0;
            wp9 t4 = t4(i5);
            if (t4 == null || (y2 = y69.y(tr9Var.r0, tr9Var.u0, (length2 = t4.length()), 0)) >= (w2 = y69.w(tr9Var.r0, tr9Var.u0, length2, 0))) {
                return;
            }
            uq9 uq9Var7 = this.U3;
            if (uq9Var7 != null) {
                uq9Var7.d();
            }
            if (dw9.h(t4.getText(), y2, w2)) {
                dw9.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                uq9 uq9Var8 = this.U3;
                if (uq9Var8 != null) {
                    uq9Var8.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t4.D();
            return;
        }
        bw9 R4 = R4();
        if (R4 == null || (y = y69.y(tr9Var.r0, tr9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = y69.w(tr9Var.r0, tr9Var.u0, length, 0))) {
            return;
        }
        uq9 uq9Var9 = this.U3;
        if (uq9Var9 != null) {
            uq9Var9.d();
        }
        if (dw9.h(R4.getEditText().getText(), y, w)) {
            dw9.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            uq9 uq9Var10 = this.U3;
            if (uq9Var10 != null) {
                uq9Var10.h();
            }
            y4();
        }
        wp9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        R4.getEditText().D();
    }

    public final void g5(nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(nm0Var2) < 0 || C3(nm0Var2) || nm0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = nm0Var2.b;
        if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
            bw9 z22 = z2(arrayList.indexOf(nm0Var2));
            bw9.b(pageBlock, z22 != null ? z22.getEditText().getText() : bw9.z(nm0Var2.b));
            TL_iv.RichText i3 = bw9.i(nm0Var2.b);
            if (i3 != null && bw9.i(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                }
            }
        }
        d5(nm0Var2, pageBlock, i, i2, z, z2);
    }

    public wp9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof wp9) {
            return (wp9) findFocus;
        }
        return null;
    }

    public us9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public yje getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            uq9 uq9Var = this.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            nm0 nm0Var = new nm0(pageblockdocument, 0, 0);
            c87 c87Var = new c87();
            nm0Var.g = c87Var;
            c87Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                c87Var.h = document;
                c87Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !oq1.u(str)) {
                    return;
                }
                c87 c87Var2 = nm0Var.g;
                c87Var2.h = document;
                c87Var2.e = str;
                c87Var2.a = (byte) 1;
                c87Var2.f = 0.0f;
            }
            z3(nm0Var);
            if (z) {
                c87 c87Var3 = nm0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                it9 it9Var = (it9) identityHashMap.remove(c87Var3);
                if (it9Var != null) {
                    it9Var.b();
                }
                it9 it9Var2 = new it9(this.q3, str, document, new qr9(this, c87Var3, nm0Var, str));
                identityHashMap.put(c87Var3, it9Var2);
                it9Var2.d();
            }
            uq9 uq9Var2 = this.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(nm0 nm0Var, boolean z) {
        View L1 = L1(nm0Var);
        if (!(L1 instanceof ov9)) {
            if (z && (L1 instanceof bw9)) {
                bw9 bw9Var = (bw9) L1;
                if (bw9Var.l()) {
                    bw9Var.f();
                    return;
                }
            }
            wp9 X3 = X3(L1);
            if (X3 == null) {
                i3(nm0Var);
                return;
            }
            X3.P();
            if (z) {
                X3.setSelection(X3.length());
                return;
            }
            return;
        }
        ov9 ov9Var = (ov9) L1;
        wp9 wp9Var = ov9Var.r;
        dhe dheVar = ov9Var.J;
        if (dheVar != null) {
            if (!z) {
                wp9Var.P();
                wp9Var.setSelection(0);
            } else {
                if (dheVar.g.isEmpty()) {
                    return;
                }
                rv9 m = ov9Var.w.m((ikc) h50.g(1, ov9Var.J.g));
                if (m != null) {
                    wp9 wp9Var2 = m.a;
                    wp9Var2.P();
                    wp9Var2.setSelection(wp9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h4(int i) {
        uq9 uq9Var;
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
        uq9 uq9Var2;
        int i4;
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w()) {
            return;
        }
        boolean Q3 = Q3();
        ds9 ds9Var = this.s3;
        int i5 = 0;
        if (Q3) {
            int i6 = tr9Var.p0;
            int i7 = tr9Var.q0;
            int i8 = tr9Var.t0;
            int i9 = tr9Var.r0;
            int i10 = tr9Var.u0;
            boolean P3 = P3(i, i6, i7, i9, i8, i10);
            int B2 = !P3 ? B2(i) : 0;
            uq9 uq9Var3 = this.U3;
            if (uq9Var3 != null) {
                uq9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                wp9 Z4 = Z4(i6, i11);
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
            if (z2 && (uq9Var2 = this.U3) != null) {
                uq9Var2.h();
            }
            ds9Var.w();
            if (z2) {
                y4();
                return;
            }
            return;
        }
        if (D3()) {
            int i15 = tr9Var.p0;
            wp9 N2 = N2(i15);
            if (N2 == null || (y3 = y69.y(tr9Var.r0, tr9Var.u0, (length3 = N2.length()), 0)) >= (w3 = y69.w(tr9Var.r0, tr9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (N2.c(y3, w3) & i) == 0;
            uq9 uq9Var4 = this.U3;
            if (uq9Var4 != null) {
                uq9Var4.d();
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
            uq9 uq9Var5 = this.U3;
            if (uq9Var5 != null) {
                uq9Var5.h();
            }
            ds9Var.w();
            y4();
            return;
        }
        if (B3()) {
            int i16 = tr9Var.p0;
            wp9 x2 = x2(i16);
            if (x2 == null || (y2 = y69.y(tr9Var.r0, tr9Var.u0, (length2 = x2.length()), 0)) >= (w2 = y69.w(tr9Var.r0, tr9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (x2.c(y2, w2) & i) == 0;
            int B23 = z4 ? B2(i) : 0;
            uq9 uq9Var6 = this.U3;
            if (uq9Var6 != null) {
                uq9Var6.d();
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
            uq9 uq9Var7 = this.U3;
            if (uq9Var7 != null) {
                uq9Var7.h();
            }
            ds9Var.w();
            y4();
            return;
        }
        boolean L3 = L3();
        int i17 = tr9Var.p0;
        if (L3) {
            wp9 t4 = t4(i17);
            if (t4 == null || (y = y69.y(tr9Var.r0, tr9Var.u0, (length = t4.length()), 0)) >= (w = y69.w(tr9Var.r0, tr9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (t4.c(y, w) & i) == 0;
            int B24 = z5 ? B2(i) : 0;
            uq9 uq9Var8 = this.U3;
            if (uq9Var8 != null) {
                uq9Var8.d();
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
            uq9 uq9Var9 = this.U3;
            if (uq9Var9 != null) {
                uq9Var9.h();
            }
            ds9Var.w();
            y4();
            return;
        }
        int i18 = tr9Var.s0;
        int i19 = tr9Var.r0;
        int i20 = tr9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean O3 = O3(i21, i17, i19, i18, i20);
        boolean z6 = !O3;
        int B25 = !O3 ? B2(i21) : 0;
        uq9 uq9Var10 = this.U3;
        if (uq9Var10 != null) {
            uq9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            nm0 J4 = J4(i22);
            if (J4 != null) {
                TL_iv.PageBlock pageBlock = J4.b;
                if (F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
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
                        bw9 z22 = z2(i22);
                        if (z22 != null) {
                            dr4 styleDelegate = z22.getStyleDelegate();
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
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(bw9.z(J4.b));
                            if (O3 || B25 == 0) {
                                i2 = B25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = B25;
                                i3 = max3;
                                dw9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            dw9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            bw9.b(J4.b, spannableStringBuilder);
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
        if (z8 && (uq9Var = this.U3) != null) {
            uq9Var.h();
        }
        ds9Var.w();
        if (z8) {
            y4();
        }
    }

    public final void h5(nm0 nm0Var, TL_iv.PageBlock pageBlock) {
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null) {
            return;
        }
        g5(nm0Var2, pageBlock, nm0Var2.c, nm0Var2.d, nm0Var2.e, nm0Var2.f);
    }

    public final void i2(Uri uri) {
        if (uri != null) {
            nm0 nm0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                ug4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new da5(this, uri, startsWith, str2, i, nm0Var));
        }
    }

    public final void i3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof bw9) {
            ((bw9) L1).A();
        } else if (L1 instanceof kp9) {
            ((kp9) L1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(View view) {
        fs9 fs9Var;
        wp9 editText;
        wp9 wp9Var;
        es9 es9Var = null;
        if (p2()) {
            boolean Q3 = Q3();
            tr9 tr9Var = this.y3;
            if (Q3) {
                int i = tr9Var.p0;
                int i2 = tr9Var.q0;
                if (i2 == tr9Var.t0) {
                    editText = Z4(i, i2);
                    wp9Var = editText;
                    if (wp9Var != null) {
                        int length = wp9Var.length();
                        fs9Var = this;
                        es9Var = new es9(fs9Var, wp9Var, y69.y(tr9Var.r0, tr9Var.u0, length, 0), y69.w(tr9Var.r0, tr9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(tr9Var.p0);
                } else if (B3()) {
                    editText = x2(tr9Var.p0);
                } else if (L3()) {
                    editText = t4(tr9Var.p0);
                } else {
                    bw9 R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                wp9Var = editText;
                if (wp9Var != null) {
                }
            }
            if (es9Var == null) {
                fs9Var.t3(false);
                fs9Var.s3.V(es9Var, view);
                return;
            }
            return;
        }
        fs9Var = this;
        if (es9Var == null) {
        }
    }

    public final void i5(nm0 nm0Var, int i) {
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(nm0Var2, nm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, nm0Var2.c);
        int max2 = i == 2 ? Math.max(1, nm0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = nm0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        g5(nm0Var2, pageBlock, max, max2, z, z && nm0Var2.f);
    }

    public final void j2(bw6 bw6Var) {
        fs9 fs9Var;
        String str = bw6Var.h;
        if (str == null) {
            str = bw6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        boolean c = et9.c(bw6Var);
        nm0 nm0Var = new nm0((bw6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        nm0Var.g = Z3(bw6Var, str2);
        z3(nm0Var);
        c87 c87Var = nm0Var.g;
        if (c) {
            W4(nm0Var, c87Var, bw6Var);
            fs9Var = this;
        } else {
            fs9Var = this;
            fs9Var.X4(nm0Var, c87Var, str2, bw6Var.b, bw6Var.F, bw6Var.G, bw6Var.E);
        }
        uq9 uq9Var2 = fs9Var.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        fs9Var.s3.onContentChanged();
    }

    public final void j3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof bw9) {
            bw9 bw9Var = (bw9) L1;
            bw9Var.A();
            wp9 editText = bw9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (L1 instanceof kp9) {
            kp9 kp9Var = (kp9) L1;
            kp9Var.d.P();
            wp9 editText2 = kp9Var.getEditText();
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
        wp9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        ds9 ds9Var = this.s3;
        tr9 tr9Var = this.y3;
        if (Q3) {
            int i = tr9Var.p0;
            int i2 = tr9Var.q0;
            if (i2 != tr9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = y69.y(tr9Var.r0, tr9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = y69.w(tr9Var.r0, tr9Var.u0, length5, 0))) {
                return;
            }
            boolean h = dw9.h(Z4.getText(), y5, w5);
            uq9 uq9Var = this.U3;
            if (h) {
                if (uq9Var != null) {
                    uq9Var.d();
                }
                dw9.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                uq9 uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                ds9Var.w();
                y4();
                return;
            }
            if (uq9Var != null) {
                uq9Var.d();
            }
            if (dw9.g(Z4.getText(), y5, w5)) {
                dw9.m(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                uq9 uq9Var3 = this.U3;
                if (uq9Var3 != null) {
                    uq9Var3.h();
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
            int i3 = tr9Var.p0;
            wp9 N2 = N2(i3);
            if (N2 == null || (y4 = y69.y(tr9Var.r0, tr9Var.u0, (length4 = N2.length()), 0)) >= (w4 = y69.w(tr9Var.r0, tr9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = dw9.h(N2.getText(), y4, w4);
            uq9 uq9Var4 = this.U3;
            if (h2) {
                if (uq9Var4 != null) {
                    uq9Var4.d();
                }
                dw9.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                uq9 uq9Var5 = this.U3;
                if (uq9Var5 != null) {
                    uq9Var5.h();
                }
                ds9Var.w();
                y4();
                return;
            }
            if (uq9Var4 != null) {
                uq9Var4.d();
            }
            if (dw9.g(N2.getText(), y4, w4)) {
                dw9.m(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                uq9 uq9Var6 = this.U3;
                if (uq9Var6 != null) {
                    uq9Var6.h();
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
            int i4 = tr9Var.p0;
            wp9 x2 = x2(i4);
            if (x2 == null || (y3 = y69.y(tr9Var.r0, tr9Var.u0, (length3 = x2.length()), 0)) >= (w3 = y69.w(tr9Var.r0, tr9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = dw9.h(x2.getText(), y3, w3);
            uq9 uq9Var7 = this.U3;
            if (h3) {
                if (uq9Var7 != null) {
                    uq9Var7.d();
                }
                dw9.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                uq9 uq9Var8 = this.U3;
                if (uq9Var8 != null) {
                    uq9Var8.h();
                }
                ds9Var.w();
                y4();
                return;
            }
            if (uq9Var7 != null) {
                uq9Var7.d();
            }
            if (dw9.g(x2.getText(), y3, w3)) {
                dw9.m(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                uq9 uq9Var9 = this.U3;
                if (uq9Var9 != null) {
                    uq9Var9.h();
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
            int i5 = tr9Var.p0;
            wp9 t4 = t4(i5);
            if (t4 == null || (y2 = y69.y(tr9Var.r0, tr9Var.u0, (length2 = t4.length()), 0)) >= (w2 = y69.w(tr9Var.r0, tr9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = dw9.h(t4.getText(), y2, w2);
            uq9 uq9Var10 = this.U3;
            if (h4) {
                if (uq9Var10 != null) {
                    uq9Var10.d();
                }
                dw9.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                uq9 uq9Var11 = this.U3;
                if (uq9Var11 != null) {
                    uq9Var11.h();
                }
                ds9Var.w();
                y4();
                return;
            }
            if (uq9Var10 != null) {
                uq9Var10.d();
            }
            if (dw9.g(t4.getText(), y2, w2)) {
                dw9.m(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                uq9 uq9Var12 = this.U3;
                if (uq9Var12 != null) {
                    uq9Var12.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t3(false);
            P4(t4);
            return;
        }
        bw9 R4 = R4();
        if (R4 == null || (y = y69.y(tr9Var.r0, tr9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = y69.w(tr9Var.r0, tr9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = dw9.h(R4.getEditText().getText(), y, w);
        uq9 uq9Var13 = this.U3;
        if (h5) {
            if (uq9Var13 != null) {
                uq9Var13.d();
            }
            dw9.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            uq9 uq9Var14 = this.U3;
            if (uq9Var14 != null) {
                uq9Var14.h();
            }
            ds9Var.w();
            y4();
            return;
        }
        if (uq9Var13 != null) {
            uq9Var13.d();
        }
        if (dw9.g(R4.getEditText().getText(), y, w)) {
            dw9.m(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            uq9 uq9Var15 = this.U3;
            if (uq9Var15 != null) {
                uq9Var15.h();
            }
            y4();
        }
        wp9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        t3(false);
        P4(R4.getEditText());
    }

    public final nm0 j5() {
        tr9 tr9Var;
        int i;
        nm0 V2 = V2();
        return (V2 == null && (tr9Var = this.y3) != null && tr9Var.w() && (i = tr9Var.p0) == tr9Var.s0) ? J4(i) : V2;
    }

    public final void k2(ov9 ov9Var) {
        ov9 ov9Var2 = this.t4;
        if (ov9Var2 != null && ov9Var2 != ov9Var) {
            LinkedHashSet linkedHashSet = ov9Var2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ov9Var2.w.invalidate();
                ov9Var2.v();
            }
        }
        this.t4 = ov9Var;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        ov9Var.setCellSelectionListener(this.x4);
        tr9 tr9Var = this.y3;
        if (tr9Var != null && tr9Var.w()) {
            tr9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof bw9) {
            bw9 bw9Var = (bw9) L1;
            bw9Var.A();
            bw9Var.getEditText().setSelection(0);
        } else if (L1 instanceof kp9) {
            kp9 kp9Var = (kp9) L1;
            kp9Var.d.P();
            kp9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        wp9 editText;
        Runnable xq9Var;
        int length;
        final int y;
        final int w;
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (Q3()) {
            int i = tr9Var.p0;
            int i2 = tr9Var.q0;
            if (i2 != tr9Var.t0) {
                return;
            }
            editText = Z4(i, i2);
            xq9Var = new er9(this, i, i2, (byte) 1);
        } else if (D3()) {
            int i3 = tr9Var.p0;
            editText = N2(i3);
            xq9Var = new wq9(this, i3, b2);
        } else if (B3()) {
            int i4 = tr9Var.p0;
            editText = x2(i4);
            xq9Var = new wq9(this, i4, b);
        } else if (L3()) {
            int i5 = tr9Var.p0;
            editText = t4(i5);
            xq9Var = new wq9(this, i5, (byte) 2);
        } else {
            bw9 R4 = R4();
            if (R4 == null) {
                return;
            }
            editText = R4.getEditText();
            xq9Var = new xq9(R4, b2);
        }
        final wp9 wp9Var = editText;
        final Runnable runnable = xq9Var;
        if (wp9Var == null || (y = y69.y(tr9Var.r0, tr9Var.u0, (length = wp9Var.length()), 0)) > (w = y69.w(tr9Var.r0, tr9Var.u0, length, 0))) {
            return;
        }
        Editable text = wp9Var.getText();
        int i6 = ot6.h;
        String str = null;
        if (text != null) {
            ot6[] ot6VarArr = (ot6[]) text.getSpans(y, w, ot6.class);
            if (ot6VarArr.length > 0) {
                str = ot6VarArr[0].a;
            }
        }
        if (str == null) {
            str = wp9Var.getText().subSequence(y, w).toString();
        }
        final float M = nm.M(apa.S0 + 4);
        int i7 = yle.A6;
        ule uleVar = this.r3;
        final int u0 = yle.u0(i7, uleVar);
        i92.p0(getContext(), str, new ubf() { // from class: jr9
            @Override // ubf
            public final void a(Object obj) {
                ot6 a;
                String str2 = (String) obj;
                fs9 fs9Var = fs9.this;
                fs9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = ot6.a(str2, u0, M)) == null) {
                    return;
                }
                uq9 uq9Var = fs9Var.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                tr9 tr9Var2 = fs9Var.y3;
                if (tr9Var2 != null) {
                    tr9Var2.e(false);
                }
                wp9 wp9Var2 = wp9Var;
                wp9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = wp9Var2.getText();
                int max = Math.max(0, Math.min(y, text2.length()));
                text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                runnable.run();
                uq9 uq9Var2 = fs9Var.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
                fs9Var.s3.onContentChanged();
                int min = Math.min(max + 1, wp9Var2.length());
                wp9Var2.P();
                fs9Var.post(new ir9(wp9Var2, min, (byte) 3));
            }
        }, uleVar);
    }

    public final void k5(float f, float f2) {
        ikc o;
        ov9 ov9Var = this.t4;
        if (!this.M3 || ov9Var == null || this.I3 != ov9Var || (o = ov9Var.o((int) ((f - ov9Var.getLeft()) - getLeft()), (int) ((f2 - ov9Var.getTop()) - getTop()))) == null || o == this.P3) {
            return;
        }
        this.P3 = o;
        ov9Var.y(this.O3, o);
    }

    public final wr9 l2() {
        int i;
        int i2;
        tr9 tr9Var = this.y3;
        if (tr9Var == null || !tr9Var.w() || L3()) {
            return null;
        }
        nm0 J4 = J4(tr9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(tr9Var.s0));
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
            nm0 nm0Var = (nm0) arrayList.get(i3);
            if (nm0Var.i || C3(nm0Var)) {
                return null;
            }
        }
        return new wr9(this, i, i2, tr9Var.r0, tr9Var.u0);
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
        fs9 fs9Var;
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
            tr9 tr9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    G4 = G4(ms9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    fs9Var = this;
                }
                if (!G4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    fs9Var = this;
                    try {
                        if (fs9Var.U4(arrayList.indexOf(J4(tr9Var.p0)), arrayList.indexOf(J4(tr9Var.s0)), tr9Var.r0, tr9Var.u0, G4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            fs9Var.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        ug4.g(e, true);
                        coerceToText = itemAt.coerceToText(fs9Var.getContext());
                        if (coerceToText == null) {
                        }
                        fs9Var.b2(tr9Var.p0, tr9Var.r0, tr9Var.s0, tr9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(fs9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    fs9Var.b2(tr9Var.p0, tr9Var.r0, tr9Var.s0, tr9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            fs9Var = this;
            coerceToText = itemAt.coerceToText(fs9Var.getContext());
            if (coerceToText == null) {
            }
            fs9Var.b2(tr9Var.p0, tr9Var.r0, tr9Var.s0, tr9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        tr9 tr9Var2 = this.y3;
        if (!isEmpty) {
        }
        fs9Var = this;
        coerceToText = itemAt.coerceToText(fs9Var.getContext());
        if (coerceToText == null) {
        }
        fs9Var.b2(tr9Var2.p0, tr9Var2.r0, tr9Var2.s0, tr9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void l5() {
        bw9 bw9Var;
        nm0 nm0Var;
        yv9 yv9Var;
        lh9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof bw9) && (nm0Var = (bw9Var = (bw9) childAt).y) != null && (yv9Var = bw9Var.H) != null) {
                bw9Var.d(nm0Var, yv9Var, bw9Var.I);
            }
        }
        post(new cr9(this, itemAnimator, b));
    }

    public final int m2(int i) {
        wp9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        bw9 z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        nm0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return bw9.y(J4.b).length();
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
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0684, code lost:
    
        if (r3 < (r0 - 1)) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0778, code lost:
    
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
    /* JADX WARN: Removed duplicated region for block: B:266:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08f1 A[ADDED_TO_REGION] */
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
        ov9 Z2;
        int i2;
        ov9 ov9Var;
        gv9 gv9Var;
        nm0 nm0Var;
        int indexOf;
        boolean z2;
        int i3;
        wp9 X3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        bw9 bw9Var;
        nm0 a4;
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
        nm0 V2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        uq9 uq9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        tr9 tr9Var = this.y3;
        boolean w = tr9Var.w();
        if (isCtrlPressed && !isAltPressed && (uq9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    uq9Var.k();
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
            tr9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = tr9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                o5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = tr9Var.q();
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
            if (L1 instanceof bw9) {
                bw9 bw9Var2 = (bw9) L1;
                wp9 editText = bw9Var2.getEditText();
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
                                    nm0 nm0Var2 = (nm0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        tr9Var.W(i22, bw9.y(((nm0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (tr9Var.i0(bw9Var2, 0, max, length2)) {
                                                KeyEvent.Callback L12 = L1(nm0Var2);
                                                if (L12 instanceof xje) {
                                                    tr9Var.a0(0, 0, (xje) L12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new br9(this, nm0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (tr9Var.i0(bw9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback L13 = L1(nm0Var2);
                                            if (L13 instanceof xje) {
                                                tr9Var.a0(0, L13 instanceof bw9 ? ((bw9) L13).getEditText().length() : 0, (xje) L13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new br9(this, nm0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && A3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = tr9Var.B0;
                                        int i26 = tr9Var.D0;
                                        int i27 = tr9Var.C0;
                                        int i28 = tr9Var.p0;
                                        int i29 = tr9Var.q0;
                                        int i30 = tr9Var.r0;
                                        int i31 = tr9Var.s0;
                                        int i32 = tr9Var.t0;
                                        int i33 = tr9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View L4 = L4(i28);
                                        if (L4 != null) {
                                            if (L4 instanceof ov9) {
                                                ov9 ov9Var2 = (ov9) L4;
                                                dhe model = ov9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        wp9 m = ov9Var2.m(i34);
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
                                                                            ikc ikcVar = (ikc) arrayList3.get(i35);
                                                                            int b3 = model.b(ikcVar);
                                                                            int a = model.a(ikcVar);
                                                                            int i36 = b3 - 1;
                                                                            if (i36 >= 0) {
                                                                                i14 = arrayList3.indexOf(model.d[i36][Math.min(a, model.c - 1)]);
                                                                                if (i14 < 0) {
                                                                                    i15 = i14 + 1;
                                                                                    wp9 m2 = ov9Var2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = ov9Var2.getTitleEditText().length();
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
                                                                                ikc ikcVar2 = (ikc) arrayList3.get(i38);
                                                                                int b4 = model.b(ikcVar2);
                                                                                int a2 = model.a(ikcVar2);
                                                                                i18 = 1;
                                                                                int max2 = Math.max(1, dhe.o(ikcVar2)) + b4;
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
                                                                            wp9 m3 = ov9Var2.m(i40);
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
                                                if (L4 instanceof bw9) {
                                                    Layout layout7 = ((bw9) L4).getEditText().getLayout();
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
                                                    if ((L4 instanceof op9) || (L4 instanceof ct9) || (L4 instanceof so9) || (L4 instanceof ws9) || (L4 instanceof ys9)) {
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
                                                if (L42 instanceof xje) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = tr9Var.a0(i12, i10, (xje) L42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new cn2(this, i11, i12, i10, (byte) 2));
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
                                        this.A3 = z6 ? tr9Var.s0 : tr9Var.p0;
                                        this.B3 = z6 ? tr9Var.u0 : tr9Var.r0;
                                        this.C3 = z6 ? tr9Var.t0 : tr9Var.q0;
                                        tr9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!tr9Var.Z() && !e5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof ov9) {
                                                        ov9Var = (ov9) childAt;
                                                        if (!ov9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    ov9Var = null;
                                                }
                                            }
                                            f8f f8fVar = this.j3;
                                            if (ov9Var == null) {
                                                int indexOf3 = arrayList.indexOf(ov9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!ov9Var.t()) {
                                                            int Y2 = Y2(indexOf3 + 1, 1);
                                                            if (Y2 < 0) {
                                                                nm0 nm0Var3 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(nm0Var3);
                                                                f8fVar.O(false);
                                                                post(new br9(this, nm0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new br9(this, (nm0) arrayList.get(Y2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int Y22 = Y2(indexOf3 - 1, -1);
                                                        if (Y22 >= 0) {
                                                            post(new br9(this, (nm0) arrayList.get(Y22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof gv9) {
                                                            gv9Var = (gv9) childAt2;
                                                            if (!gv9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        gv9Var = null;
                                                    }
                                                }
                                                if (gv9Var != null) {
                                                    wp9 wp9Var = gv9Var.r;
                                                    int indexOf4 = this.A4.indexOf(gv9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = wp9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(wp9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            nm0 a42 = a4(indexOf4 + i5, i5);
                                                            if (a42 == null) {
                                                                nm0 nm0Var4 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(nm0Var4);
                                                                f8fVar.O(false);
                                                                post(new br9(this, nm0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new br9(this, a42, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (a4 = a4(indexOf4 - 1, -1)) != null) {
                                                            post(new br9(this, a4, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof bw9) {
                                                                bw9Var = (bw9) childAt3;
                                                                if (bw9Var.getEditText().isFocused() || (bw9Var.l() && bw9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof dp9) {
                                                                dp9 dp9Var = (dp9) childAt3;
                                                                if (dp9Var.getCaptionEditText().isFocused()) {
                                                                    nm0Var = dp9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof kp9) {
                                                                    kp9 kp9Var = (kp9) childAt3;
                                                                    if (kp9Var.getEditText().isFocused()) {
                                                                        nm0Var = kp9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            nm0Var = null;
                                                        }
                                                    }
                                                    nm0Var = bw9Var.getRow();
                                                    if (nm0Var != null && (indexOf = arrayList.indexOf(nm0Var)) >= 0) {
                                                        View L14 = L1(nm0Var);
                                                        boolean z8 = L14 instanceof bw9;
                                                        if (z8) {
                                                            final bw9 bw9Var3 = (bw9) L14;
                                                            wp9 wp9Var2 = bw9Var3.f;
                                                            wp9 wp9Var3 = bw9Var3.h;
                                                            if (bw9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!wp9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = bw9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = wp9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(wp9Var2.getSelectionEnd(), wp9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (wp9Var3.getVisibility() != 0) {
                                                                            wp9Var3.setVisibility(i4);
                                                                            bw9Var3.requestLayout();
                                                                        }
                                                                        wp9Var3.P();
                                                                        final byte b5 = 1;
                                                                        wp9Var3.post(new Runnable() { // from class: sv9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                bw9 bw9Var4 = bw9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        wp9 wp9Var4 = bw9Var4.f;
                                                                                        Layout layout11 = wp9Var4.getLayout();
                                                                                        int length5 = wp9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        wp9Var4.setSelection(Math.max(0, Math.min(length5, wp9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        wp9 wp9Var5 = bw9Var4.h;
                                                                                        Layout layout12 = wp9Var5.getLayout();
                                                                                        int length6 = wp9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        wp9Var5.setSelection(Math.max(0, Math.min(length6, wp9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (wp9Var3.isFocused() && ((layout2 = bw9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(bw9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = wp9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(wp9Var3.getSelectionEnd(), wp9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        wp9Var2.P();
                                                                        wp9Var2.post(new Runnable() { // from class: sv9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                bw9 bw9Var4 = bw9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        wp9 wp9Var4 = bw9Var4.f;
                                                                                        Layout layout112 = wp9Var4.getLayout();
                                                                                        int length5 = wp9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        wp9Var4.setSelection(Math.max(0, Math.min(length5, wp9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        wp9 wp9Var5 = bw9Var4.h;
                                                                                        Layout layout12 = wp9Var5.getLayout();
                                                                                        int length6 = wp9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        wp9Var5.setSelection(Math.max(0, Math.min(length6, wp9Var5.length())));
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
                                                                    bw9 bw9Var4 = (bw9) L14;
                                                                    X3 = (bw9Var4.l() && bw9Var4.h.isFocused()) ? bw9Var4.getAuthorEditText() : bw9Var4.getEditText();
                                                                }
                                                                if (X3 != null && (layout = X3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(X3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            nm0 a22 = a2(nm0Var, -1);
                                                                            if (a22 != null) {
                                                                                post(new br9(this, a22, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int Y23 = Y2(i3 - 1, -1);
                                                                                if (Y23 >= 0) {
                                                                                    post(new br9(this, (nm0) arrayList.get(Y23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        nm0 a23 = a2(nm0Var, 1);
                                                                        if (a23 != null) {
                                                                            post(new br9(this, a23, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int Y24 = Y2(i3 + 1, 1);
                                                                            if (Y24 < 0) {
                                                                                nm0 nm0Var5 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(nm0Var5);
                                                                                f8fVar.O(false);
                                                                                post(new br9(this, nm0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new br9(this, (nm0) arrayList.get(Y24), (byte) 11));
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
                                            if (findFocus instanceof wp9) {
                                                if ((Z2 = Z2((r3 = (wp9) findFocus))) != null) {
                                                    if (findFocus != Z2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = tr9Var.p0;
                                            int i47 = tr9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    nm0 J4 = J4(i46);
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
                                    nm0 nm0Var22 = (nm0) arrayList2.get(i21);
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
                                        f8f f8fVar2 = this.j3;
                                        if (ov9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof wp9) && (Z2 = Z2((r3 = (wp9) findFocus))) != null) {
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
        if (L4 instanceof dp9) {
            ((dp9) L4).b();
        }
    }

    public final void m5(nm0 nm0Var, String str) {
        nm0 nm0Var2;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                uq9 uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.d();
                }
                pageblockpreformatted.language = str;
                bw9 z2 = z2(this.w3.indexOf(nm0Var));
                if (z2 != null && (nm0Var2 = z2.y) != null) {
                    z2.J(nm0Var2.b, true);
                    z2.L = null;
                    z2.B();
                }
                uq9 uq9Var2 = this.U3;
                if (uq9Var2 != null) {
                    uq9Var2.h();
                }
            }
        }
    }

    public final qoc n2() {
        if (!p3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> e3 = e3();
        if (e3.isEmpty()) {
            return null;
        }
        qoc qocVar = new qoc();
        qocVar.blocks = e3;
        qocVar.photos = G2();
        qocVar.documents = D2();
        return qocVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n3(MotionEvent motionEvent) {
        boolean z;
        nm0 row;
        int i;
        ov9 ov9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        tr9 tr9Var = this.y3;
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
                    ov9 ov9Var2 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = ov9Var2 != null && ov9Var2.getSelectedCells().size() > 1;
                    if (ov9Var2 != null && !ov9Var2.L.isEmpty()) {
                        Q4(ov9Var2);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof ov9) {
                        if (o3((ov9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (ov9Var = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == ov9Var) {
                        ov9 ov9Var3 = (ov9) view3;
                        ikc o = ov9Var3.o((int) ((motionEvent.getX() - ov9Var3.getLeft()) - getLeft()), (int) ((motionEvent.getY() - ov9Var3.getTop()) - getTop()));
                        if (o != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                R2();
                            } else {
                                LinkedHashSet linkedHashSet = ov9Var3.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                ov9Var3.w.invalidate();
                                ov9Var3.v();
                            }
                        }
                    } else if (view3 != null) {
                        R2();
                    }
                }
                boolean z2 = this.K3;
                f8f f8fVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !tr9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i2 = 0; i2 < getChildCount(); i2++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i2).getBottom() + getTop());
                        }
                        int A = zt6.A(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y >= paddingTop && y <= A) {
                            nm0 nm0Var = arrayList.isEmpty() ? null : (nm0) h50.g(1, arrayList);
                            if (nm0Var == null || !nm0Var.k.isEmpty() || J3(nm0Var.b) || nm0Var.i || C3(nm0Var) || P2(nm0Var.b)) {
                                uq9 uq9Var = this.U3;
                                if (uq9Var != null) {
                                    uq9Var.d();
                                }
                                nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(nm0Var2);
                                f8fVar.O(false);
                                uq9 uq9Var2 = this.U3;
                                if (uq9Var2 != null) {
                                    uq9Var2.h();
                                }
                                post(new br9(this, nm0Var2, (byte) 18));
                            } else {
                                j3(nm0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !tr9Var.w() && this.t4 == null) {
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
                            if (y2 >= nm.M(60.0f) + getTop() && y2 <= i) {
                                nm0 nm0Var3 = arrayList.isEmpty() ? null : (nm0) arrayList.get(0);
                                if (nm0Var3 == null || J3(nm0Var3.b) || nm0Var3.i || C3(nm0Var3) || P2(nm0Var3.b)) {
                                    uq9 uq9Var3 = this.U3;
                                    if (uq9Var3 != null) {
                                        uq9Var3.d();
                                    }
                                    nm0 nm0Var4 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, nm0Var4);
                                    f8fVar.O(false);
                                    uq9 uq9Var4 = this.U3;
                                    if (uq9Var4 != null) {
                                        uq9Var4.h();
                                    }
                                    post(new br9(this, nm0Var4, (byte) 15));
                                } else {
                                    k3(nm0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof ys9) && !tr9Var.w() && this.t4 == null && (row = ((ys9) this.I3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        i92.p0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new yn9(this, pageblockmath, b2), this.r3);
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
                if ((y3 * y3) + (x3 * x3) > nm.M(8.0f) * nm.M(8.0f)) {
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
            ov9 ov9Var4 = this.t4;
            if (ov9Var4 == null) {
                ov9Var4 = W2();
            }
            if (ov9Var4 != null && ov9Var4.getParent() == this) {
                int left = i4 - ov9Var4.getLeft();
                int top2 = top - ov9Var4.getTop();
                if (ov9Var4.r(left, top2) >= 0 || ov9Var4.p(left, top2) >= 0) {
                    view = ov9Var4;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = tr9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) nm.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) nm.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && f5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        vib vibVar = tr9Var.m0;
                        if (!tr9Var.w()) {
                            return true;
                        }
                        tr9Var.i = false;
                        tr9Var.R = false;
                        tr9Var.k = false;
                        jke jkeVar = tr9Var.C;
                        if (jkeVar != null) {
                            jkeVar.invalidate();
                        }
                        nm.r(vibVar);
                        nm.h3(vibVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable4 = this.J3;
                        if (runnable4 != null) {
                            removeCallbacks(runnable4);
                        }
                        c92 c92Var = new c92(this, b);
                        this.J3 = c92Var;
                        postDelayed(c92Var, ViewConfiguration.getLongPressTimeout());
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
            if (tr9Var.w()) {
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
        nm0 J4 = J4(i);
        wp9 N2 = N2(i);
        if (!C3(J4) || N2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) J4.b).title = dw9.f(N2.getText());
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        nm0 nm0Var;
        TL_iv.RichText richText2;
        ArrayList arrayList;
        boolean z2;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            pageblockorderedlist = new TL_iv.pageBlockOrderedList();
            pageblocklist = null;
        } else {
            pageblocklist = new TL_iv.pageBlockList();
            pageblockorderedlist = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            fs9 fs9Var = this;
            ArrayList arrayList2 = fs9Var.w3;
            nm0 nm0Var2 = (nm0) arrayList2.get(i9);
            if (nm0Var2.k.size() > i8 || (i5 = nm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((nm0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean J3 = J3(nm0Var2.b);
            if (J3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = nm0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(nm0Var2, arrayList3);
            }
            while (i11 < i7) {
                nm0 nm0Var3 = (nm0) arrayList2.get(i11);
                if (nm0Var3.k.size() > i8) {
                    break;
                }
                nm0Var = nm0Var2;
                int i12 = nm0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (nm0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        fs9 fs9Var2 = fs9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = fs9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        fs9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        nm0Var2 = nm0Var;
                        arrayList3 = arrayList;
                    } else if (J3(nm0Var3.b)) {
                        O2(nm0Var3, arrayList3);
                        i11++;
                        nm0Var2 = nm0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            nm0Var = nm0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (J3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!J3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (arrayList5.isEmpty()) {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                } else if (z) {
                    fkc fkcVar = new fkc();
                    fkcVar.num = oq1.o(i10, ".");
                    fkcVar.blocks = arrayList5;
                    fkcVar.checkbox = nm0Var.e;
                    fkcVar.checked = nm0Var.f;
                    pageblockorderedlist.items.add(fkcVar);
                } else {
                    akc akcVar = new akc();
                    akcVar.blocks = arrayList5;
                    akcVar.checkbox = nm0Var.e;
                    akcVar.checked = nm0Var.f;
                    pageblocklist.items.add(akcVar);
                }
            } else if (z) {
                gkc gkcVar = new gkc();
                gkcVar.num = oq1.o(i10, ".");
                gkcVar.text = richText2;
                gkcVar.checkbox = nm0Var.e;
                gkcVar.checked = nm0Var.f;
                pageblockorderedlist.items.add(gkcVar);
            } else {
                ckc ckcVar = new ckc();
                ckcVar.text = richText2;
                ckcVar.checkbox = nm0Var.e;
                ckcVar.checked = nm0Var.f;
                pageblocklist.items.add(ckcVar);
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!pageblockorderedlist.items.isEmpty()) {
                return pageblockorderedlist;
            }
        } else if (!pageblocklist.items.isEmpty()) {
            return pageblocklist;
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
    public final boolean o3(ov9 ov9Var, int i, int i2) {
        dhe dheVar;
        dhe dheVar2;
        int r = ov9Var.r(i, i2);
        LinkedHashSet linkedHashSet = ov9Var.L;
        qv9 qv9Var = ov9Var.w;
        if (r >= 0) {
            int r2 = (qv9Var.v() && r == qv9Var.k()) ? qv9Var.r() : r;
            if (ov9Var == this.t4 && (dheVar2 = ov9Var.J) != null && r >= 0 && r2 >= r && r2 < dheVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        dhe dheVar3 = ov9Var.J;
                        if (i4 < dheVar3.c) {
                            if (!linkedHashSet.contains(dheVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                Q4(ov9Var);
                return true;
            }
            k2(ov9Var);
            dhe dheVar4 = ov9Var.J;
            if (dheVar4 != null && r >= 0 && r2 >= r && r2 < dheVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        dhe dheVar5 = ov9Var.J;
                        if (i6 < dheVar5.c) {
                            ikc ikcVar = dheVar5.d[i5][i6];
                            if (ikcVar != null) {
                                linkedHashSet.add(ikcVar);
                            }
                            i6++;
                        }
                    }
                }
                qv9Var.invalidate();
                ov9Var.v();
            }
            this.v4 = r;
            return true;
        }
        int p = ov9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (qv9Var.u() && p == qv9Var.j()) ? qv9Var.q() : p;
        if (ov9Var == this.t4 && (dheVar = ov9Var.J) != null && p >= 0 && q >= p && q < dheVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    dhe dheVar6 = ov9Var.J;
                    if (i8 < dheVar6.b) {
                        if (!linkedHashSet.contains(dheVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            Q4(ov9Var);
            return true;
        }
        k2(ov9Var);
        dhe dheVar7 = ov9Var.J;
        if (dheVar7 != null && p >= 0 && q >= p && q < dheVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    dhe dheVar8 = ov9Var.J;
                    if (i10 < dheVar8.b) {
                        ikc ikcVar2 = dheVar8.d[i10][i9];
                        if (ikcVar2 != null) {
                            linkedHashSet.add(ikcVar2);
                        }
                        i10++;
                    }
                }
            }
            qv9Var.invalidate();
            ov9Var.v();
        }
        this.w4 = p;
        return true;
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof bw9) {
            ((bw9) L4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        ug4.g(r0, r3);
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
        tr9 tr9Var = this.y3;
        nm0 J4 = J4(tr9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(tr9Var.s0));
        int i4 = tr9Var.r0;
        int i5 = tr9Var.u0;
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
                    ze4 ze4Var = new ze4((byte) 2);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    ms9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, ze4Var, false, 0, hashMap);
                    ze4Var.c(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        dt9.a(F2(i2, i7), E2(i2, i7));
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
                ze4 ze4Var2 = new ze4((byte) 2);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                ms9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, ze4Var2, false, 0, hashMap2);
                ze4Var2.c(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            ug4.g(e, z);
            return;
        }
        str = null;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.V3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (nm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new wq9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        wp9 editText;
        int length;
        int y;
        int w;
        Editable text;
        tr9 tr9Var = this.y3;
        if (tr9Var != null && tr9Var.w() && tr9Var.p0 == tr9Var.s0) {
            if (Q3()) {
                int i = tr9Var.p0;
                int i2 = tr9Var.q0;
                if (i2 == tr9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = y69.y(tr9Var.r0, tr9Var.u0, (length = editText.length()), 0)) < (w = y69.w(tr9Var.r0, tr9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (ts9 ts9Var : (ts9[]) text.getSpans(y, w, ts9.class)) {
                                if (text.getSpanStart(ts9Var) >= w || text.getSpanEnd(ts9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(tr9Var.p0);
                } else if (B3()) {
                    editText = x2(tr9Var.p0);
                } else if (L3()) {
                    editText = t4(tr9Var.p0);
                } else {
                    bw9 R4 = R4();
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
    
        if ((r3 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockDocument) == false) goto L21;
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
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (!bw9.y(nm0Var.b).isEmpty()) {
                break;
            }
            if (!I3(nm0Var.b)) {
                TL_iv.PageBlock pageBlock = nm0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (c87 c87Var : W3(nm0Var)) {
                if (c87Var.b() || c87Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = nm0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = nm0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = ws9.Q;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof l3c) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && a5((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = nm0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void p4(int i, int i2) {
        rv9 m;
        View L4 = L4(i);
        if (L4 instanceof ov9) {
            ov9 ov9Var = (ov9) L4;
            if (i2 == 0) {
                ov9Var.w();
                return;
            }
            ikc g = ov9Var.g(i2);
            if (g == null || (m = ov9Var.getGrid().m(g)) == null) {
                return;
            }
            dhe.d(g, m.a.getText());
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((nm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(nm0 nm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nm0Var == null || (indexOf = (arrayList = this.w3).indexOf(nm0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        nm0 nm0Var2 = (nm0) arrayList.get(indexOf);
        if (nm0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = nm0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((nm0) arrayList.get(indexOf - 1)).c < nm0Var2.c) {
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
            Iterator it = W3((nm0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((c87) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(wp9 wp9Var) {
        if (wp9Var == null) {
            return;
        }
        wp9Var.g2 = this.u3;
        wp9Var.setInlineButtonContext(this.q3);
        wp9Var.setInlineButtonClickListener(new gr9(this));
    }

    public final boolean s2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && J3(((nm0) arrayList.get(i)).b) && ((nm0) arrayList.get(i - 1)).c >= 1;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof bw9) {
                bw9 bw9Var = (bw9) childAt;
                bw9Var.f.m();
                bw9Var.h.m();
            } else if (childAt instanceof ov9) {
                ov9 ov9Var = (ov9) childAt;
                qv9 qv9Var = ov9Var.w;
                ov9Var.r.m();
                for (int i2 = 0; i2 < qv9Var.getChildCount(); i2++) {
                    View childAt2 = qv9Var.getChildAt(i2);
                    if (childAt2 instanceof rv9) {
                        ((rv9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof dp9) {
                ((dp9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof kp9) {
                ((kp9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof bw9) || (layout = ((bw9) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(dc7 dc7Var) {
        this.t3 = dc7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, kt9.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((nm0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((nm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        tr9 tr9Var = this.y3;
        if (tr9Var != null) {
            if (z) {
                tr9Var.e(false);
            } else {
                nm.r(tr9Var.m0);
                tr9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final wp9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof bw9) {
            return ((bw9) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(nm0 nm0Var) {
        ArrayList arrayList;
        int indexOf;
        return nm0Var != null && (indexOf = (arrayList = this.w3).indexOf(nm0Var)) >= 0 && nm0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((nm0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean u3(int i) {
        return ((nm0) this.w3.get(i)).c + 1 <= mk7.w1(this.q3).r4.p0.f() + (-6);
    }

    public final boolean v2() {
        uq9 uq9Var = this.U3;
        if (uq9Var != null) {
            return uq9Var.e || !uq9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nm0 nm0Var = (nm0) arrayList.get(i);
                if (z) {
                    if (nm0Var.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (nm0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || s2(i)) && u3(i)) {
                        nm0 nm0Var2 = i > 0 ? (nm0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            nm0Var.c = nm0Var2.c;
                            nm0Var.d = nm0Var2.d > 0 ? 1 : 0;
                            nm0Var.e = false;
                            nm0Var.f = false;
                            return true;
                        }
                        nm0Var.c = 1;
                        if (nm0Var2 != null && nm0Var2.d > 0) {
                            i2 = 1;
                        }
                        nm0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((nm0) arrayList.get(i - 1)).c >= nm0Var.c)) && u3(i)) {
                    nm0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(nm0 nm0Var, c87 c87Var) {
        ds9 ds9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (c87Var != null) {
            it9 it9Var = (it9) identityHashMap2.remove(c87Var);
            if (it9Var != null) {
                it9Var.b();
            }
            et9 et9Var = (et9) identityHashMap.remove(c87Var);
            if (et9Var != null) {
                et9Var.a();
            }
            uq9 uq9Var = this.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            A4(nm0Var, c87Var);
            uq9 uq9Var2 = this.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            ds9Var.onContentChanged();
            return;
        }
        for (c87 c87Var2 : W3(nm0Var)) {
            it9 it9Var2 = (it9) identityHashMap2.remove(c87Var2);
            if (it9Var2 != null) {
                it9Var2.b();
            }
            et9 et9Var2 = (et9) identityHashMap.remove(c87Var2);
            if (et9Var2 != null) {
                et9Var2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0) {
            uq9 uq9Var3 = this.U3;
            if (uq9Var3 != null) {
                uq9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            uq9 uq9Var4 = this.U3;
            if (uq9Var4 != null) {
                uq9Var4.h();
            }
        }
        ds9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        nm0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i != i2) {
                w4(i, i2, z);
                return;
            }
            I2 = (nm0) this.w3.get(i);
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
                uq9 uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.d();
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
                    nm0 nm0Var = (nm0) arrayList.get(i);
                    if (nm0Var.c >= 1 && (i == 0 || ((nm0) arrayList.get(i - 1)).c < nm0Var.c)) {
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
                    if (findFocus() instanceof wp9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    uq9 uq9Var2 = this.U3;
                    if (uq9Var2 != null) {
                        uq9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final wp9 x2(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof dp9) {
            return ((dp9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(nm0 nm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = nm0Var.k;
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
                nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                nm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    nm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = fv9.b;
                v6f M = v6f.M(fv9.class);
                M.H = nm0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(nm0Var2);
            }
        }
    }

    public final void x4(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof ct9) {
            ct9 ct9Var = (ct9) L1;
            ArrayList arrayList = ct9Var.H;
            if (ct9Var.a != null) {
                ct9Var.p();
                if (ct9Var.d0 >= arrayList.size()) {
                    ct9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                ct9Var.q(false);
                ct9Var.requestLayout();
                ct9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        nm0 nm0Var;
        int i2;
        ArrayList arrayList = this.w3;
        nm0 nm0Var2 = (nm0) arrayList.get(i);
        int i3 = nm0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        nm0Var2.c = i4;
        if (i4 == 0) {
            nm0Var2.d = 0;
            nm0Var2.e = false;
            nm0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (nm0Var = (nm0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                nm0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3() {
        uq9 uq9Var;
        uq9 uq9Var2 = this.U3;
        if (uq9Var2 != null) {
            uq9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        nm0 nm0Var = new nm0(pageblockdetails, 0, 0);
        nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        nm0 nm0Var3 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        nm0Var3.i = true;
        nm0 V2 = V2();
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (V2 != null) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && !V2.i && bw9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, nm0Var3);
                arrayList.add(indexOf, nm0Var2);
                arrayList.add(indexOf, nm0Var);
                this.j3.O(false);
                uq9Var = this.U3;
                if (uq9Var != null) {
                    uq9Var.h();
                }
                post(new br9(this, nm0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, nm0Var3);
        arrayList.add(indexOf, nm0Var2);
        arrayList.add(indexOf, nm0Var);
        this.j3.O(false);
        uq9Var = this.U3;
        if (uq9Var != null) {
        }
        post(new br9(this, nm0Var, (byte) 19));
    }

    public final void y4() {
        post(new c92(this, (byte) 3));
    }

    public final bw9 z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof bw9) {
            return (bw9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z3(nm0 nm0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = nm0Var.k;
        nm0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = V2 != null ? arrayList2.indexOf(V2) : -1;
        if (indexOf3 < 0 || !(V2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = gp9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) V2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.x3.put(Long.valueOf(a), richText);
            }
            V2.k.add(Long.valueOf(a));
            V2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !V2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(V2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && bw9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, nm0Var);
                this.n4 = nm0Var;
                indexOf = arrayList2.indexOf(nm0Var);
                if (indexOf < arrayList2.size() - 1 || J3(((nm0) arrayList2.get(indexOf + 1)).b)) {
                    nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        nm0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, nm0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(nm0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || J3(((nm0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new br9(this, (nm0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, nm0Var);
        } else {
            arrayList2.add(nm0Var);
        }
        this.n4 = nm0Var;
        indexOf = arrayList2.indexOf(nm0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        nm0 nm0Var22 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, nm0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(nm0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            nm0 nm0Var = (nm0) arrayList.get(max);
            if (nm0Var.c > 0) {
                View L1 = L1(nm0Var);
                if (L1 instanceof bw9) {
                    ((bw9) L1).F();
                }
            }
        }
    }
}
