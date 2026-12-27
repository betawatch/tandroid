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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uy9 extends qce {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public nr9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public ab2 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public TL_iv.pageTableCell O3;
    public TL_iv.pageTableCell P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public jx9 U3;
    public int V3;
    public jw9 W3;
    public final cb2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public jn0 d4;
    public boolean e4;
    public final my9 f4;
    public final ux9 g4;
    public final ny9 h4;
    public final oy9 i4;
    public final py9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public jn0 m4;
    public jn0 n4;
    public final qy9 o4;
    public final ay9 p4;
    public final int q3;
    public final by9 q4;
    public final bqd r3;
    public final cy9 r4;
    public final sy9 s3;
    public final dy9 s4;
    public hh7 t3;
    public d2a t4;
    public boolean u3;
    public w66 u4;
    public j6c v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final vx9 x4;
    public final iy9 y3;
    public final ey9 y4;
    public final sod z3;
    public final zk8 z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uy9(Context context, int i, bqd bqdVar, sy9 sy9Var) {
        super(context, i, 0, false, new hy8(r2, r12), new uj9((Object) r2, (byte) 7), null, bqdVar);
        byte b = 14;
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new cb2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new my9(this);
        this.g4 = new ux9(this);
        this.h4 = new ny9(this);
        this.i4 = new oy9(this);
        this.j4 = new py9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new qy9(this);
        this.p4 = new ay9(this);
        this.q4 = new by9(this);
        this.r4 = new cy9(this);
        this.s4 = new dy9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new vx9(this);
        this.y4 = new ey9(this);
        zk8 zk8Var = new zk8(this, b);
        this.z4 = zk8Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        uy9[] uy9VarArr = {this};
        this.q3 = i;
        this.r3 = bqdVar;
        this.s3 = sy9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new hy8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        iy9 iy9Var = new iy9(this, sy9Var);
        this.y3 = iy9Var;
        iy9Var.Q(this);
        iy9Var.z0 = this.i3;
        sod m = iy9Var.m(context);
        this.z3 = m;
        an.F2(m);
        iy9Var.D = new ky9(this, sy9Var);
        l(new bm1(this, sy9Var, (byte) 11));
        this.U3 = new jx9(zk8Var);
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

    public static boolean C3(jn0 jn0Var) {
        return jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !q2a.y(pageBlock).isEmpty()) ? false : true;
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

    public static boolean K3(jn0 jn0Var) {
        return jn0Var != null && !jn0Var.i && !C3(jn0Var) && (jn0Var.b instanceof TL_iv.pageBlockParagraph) && jn0Var.c == 0 && jn0Var.d == 0 && !jn0Var.e && jn0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O2(jn0 jn0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ed7 ed7Var = jn0Var.g;
            if (ed7Var == null || !ed7Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = jn0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new c5c();
                    jn0Var.b.caption.text = new TL_iv.textEmpty();
                    jn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(jn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            ed7 ed7Var2 = jn0Var.g;
            if (ed7Var2 == null || !ed7Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = jn0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new c5c();
                    jn0Var.b.caption.text = new TL_iv.textEmpty();
                    jn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(jn0Var.b);
                return;
            }
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock4 = jn0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock4);
            List W3 = W3(jn0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; l3 != null && i < l3.size() && i < W3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i);
                if (((ed7) W3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        pv9.d(pageBlock5);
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
            if (jn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = jn0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = jn0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            pv9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            ed7 ed7Var3 = jn0Var.g;
            if (ed7Var3 == null || !ed7Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = jn0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new c5c();
                    jn0Var.b.caption.text = new TL_iv.textEmpty();
                    jn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(jn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            ed7 ed7Var4 = jn0Var.g;
            if (ed7Var4 != null && (document = ed7Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (ed7Var4 == null || !ed7Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = jn0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                pv9.d(pageBlock7);
                arrayList.add(jn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = lz9.Q;
            if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                if (pageblockmap.caption == null) {
                    c5c c5cVar = new c5c();
                    pageblockmap.caption = c5cVar;
                    c5cVar.text = new TL_iv.textEmpty();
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
            arrayList.add(jn0Var.b);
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
                d5c d5cVar = pageblocktable.rows.get(i3);
                if (d5cVar.cells != null) {
                    for (int i4 = 0; i4 < d5cVar.cells.size(); i4++) {
                        TL_iv.pageTableCell pagetablecell = d5cVar.cells.get(i4);
                        if (pagetablecell.text == null) {
                            hld.c(pagetablecell, "");
                        } else {
                            pagetablecell.flags |= 128;
                        }
                        int i5 = pagetablecell.colspan;
                        int i6 = pagetablecell.flags;
                        int i7 = i5 > 1 ? i6 | 2 : i6 & (-3);
                        pagetablecell.flags = i7;
                        pagetablecell.flags = pagetablecell.rowspan > 1 ? i7 | 4 : i7 & (-5);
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
                    arrayList.add(new jn0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        X1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        jn0 jn0Var = new jn0(pageBlock, i, i2);
                        jn0Var.e = z2;
                        jn0Var.f = z3;
                        arrayList.add(jn0Var);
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

    public static TL_iv.PageBlock S3(jn0 jn0Var, ed7 ed7Var) {
        boolean G3 = G3(jn0Var.b);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (!G3) {
            return pageBlock;
        }
        ArrayList l3 = l3(pageBlock);
        ArrayList arrayList = jn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ed7Var) : -1;
        if (indexOf < 0 || l3 == null || indexOf >= l3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) l3.get(indexOf);
    }

    public static void T2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    X1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    S2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
                }
            }
            return;
        }
        ArrayList<TL_iv.PageListOrderedItem> arrayList3 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
        int size2 = arrayList3.size();
        int i3 = 1;
        while (i2 < size2) {
            TL_iv.PageListOrderedItem pageListOrderedItem = arrayList3.get(i2);
            i2++;
            TL_iv.PageListOrderedItem pageListOrderedItem2 = pageListOrderedItem;
            if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                X1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                S2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
    public static void T3(uy9[] uy9VarArr, ArrayList arrayList, kce kceVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        uy9 uy9Var = uy9VarArr[0];
        if (uy9Var != null) {
            ArrayList arrayList3 = uy9Var.w3;
            uy9Var.e2();
            ArrayList arrayList4 = uy9Var.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                jn0 jn0Var = (jn0) arrayList3.get(i4);
                boolean z3 = jn0Var.i;
                ArrayList arrayList5 = jn0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new q21((byte) 1));
                    }
                    if (jn0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            jn0 jn0Var2 = null;
            while (i8 < arrayList3.size()) {
                jn0 jn0Var3 = (jn0) arrayList3.get(i8);
                boolean z5 = jn0Var3.i;
                ArrayList arrayList7 = jn0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        jl4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                kceVar.L();
                                i9 = 0;
                            }
                            int i12 = yv9.b;
                            zae M = zae.M(yv9.class);
                            M.H = jn0Var3;
                            arrayList.add(M);
                            arrayList4.add(jn0Var3);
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
                    if (C3(jn0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) jn0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    kceVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                kceVar.M();
                                i9 = i;
                            }
                            dy9 dy9Var = uy9Var.s4;
                            int i14 = wv9.b;
                            zae M2 = zae.M(wv9.class);
                            M2.H = jn0Var3;
                            M2.I = dy9Var;
                            arrayList.add(M2);
                            arrayList4.add(jn0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(jn0Var3);
                    } else if (i13 == 0) {
                        if (jn0Var2 != null) {
                            ArrayList arrayList8 = jn0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || uy9Var.x3.containsKey(l)) {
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
                        if (jn0Var2 != null) {
                            uy9Var.x3(jn0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                kceVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            kceVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = jn0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            ux9 ux9Var = uy9Var.g4;
                            int i17 = aw9.b;
                            zae M3 = zae.M(aw9.class);
                            M3.H = jn0Var3;
                            M3.I = ux9Var;
                            arrayList.add(M3);
                        } else if (I3(pageBlock)) {
                            ny9 ny9Var = uy9Var.h4;
                            int i18 = qz9.b;
                            zae M4 = zae.M(qz9.class);
                            M4.d = (int) jn0Var3.a;
                            M4.H = jn0Var3;
                            M4.I = ny9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = jn0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                oy9 oy9Var = uy9Var.i4;
                                int i19 = ev9.b;
                                zae M5 = zae.M(ev9.class);
                                M5.H = jn0Var3;
                                M5.I = oy9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                py9 py9Var = uy9Var.j4;
                                int i20 = cw9.b;
                                zae M6 = zae.M(cw9.class);
                                M6.H = jn0Var3;
                                M6.I = py9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                qy9 qy9Var = uy9Var.o4;
                                int i21 = kz9.b;
                                zae M7 = zae.M(kz9.class);
                                M7.H = jn0Var3;
                                M7.I = qy9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                ay9 ay9Var = uy9Var.p4;
                                int i22 = mz9.b;
                                zae M8 = zae.M(mz9.class);
                                M8.H = jn0Var3;
                                M8.I = ay9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                cy9 cy9Var = uy9Var.r4;
                                int i23 = b2a.b;
                                zae M9 = zae.M(b2a.class);
                                M9.H = jn0Var3;
                                M9.I = cy9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                my9 my9Var = uy9Var.f4;
                                int i24 = lv9.b;
                                zae M10 = zae.M(lv9.class);
                                M10.H = jn0Var3;
                                M10.I = my9Var;
                                arrayList.add(M10);
                            } else {
                                jn0Var3.p = i8 == 0;
                                jn0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (jn0Var3.b instanceof TL_iv.pageBlockParagraph) && (((jn0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        ey9 ey9Var = uy9Var.y4;
                                        int i25 = o2a.b;
                                        zae M11 = zae.M(o2a.class);
                                        M11.H = jn0Var3;
                                        M11.I = ey9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(jn0Var3);
                                        jn0Var2 = jn0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                ey9 ey9Var2 = uy9Var.y4;
                                int i252 = o2a.b;
                                zae M112 = zae.M(o2a.class);
                                M112.H = jn0Var3;
                                M112.I = ey9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(jn0Var3);
                                jn0Var2 = jn0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(jn0Var3);
                        jn0Var2 = jn0Var3;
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
                kceVar.L();
            }
            if (jn0Var2 != null) {
                uy9Var.x3(jn0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                jn0 jn0Var4 = (jn0) arrayList4.get(i27);
                jn0Var4.n = false;
                jn0Var4.o = false;
                jn0Var4.l = 0;
                jn0Var4.m = 0;
                int size2 = jn0Var4.k.size();
                if (size2 != 0) {
                    jn0 jn0Var5 = i27 > 0 ? (jn0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    jn0 jn0Var6 = i28 < arrayList4.size() ? (jn0) arrayList4.get(i28) : null;
                    jn0Var4.l = size2 - v4(jn0Var4, jn0Var5);
                    int v4 = size2 - v4(jn0Var4, jn0Var6);
                    jn0Var4.m = v4;
                    jn0Var4.n = jn0Var4.l > 0 ? i26 : 0;
                    jn0Var4.o = v4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List W3(jn0 jn0Var) {
        if (jn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(jn0Var.b)) {
            ArrayList arrayList = jn0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        ed7 ed7Var = jn0Var.g;
        return ed7Var != null ? Collections.singletonList(ed7Var) : Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        jn0 jn0Var = new jn0(pageblockparagraph, i, i2);
        jn0Var.e = z;
        jn0Var.f = z2;
        arrayList.add(jn0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jw9 X3(View view) {
        if (view instanceof q2a) {
            return ((q2a) view).getEditText();
        }
        if (view instanceof qv9) {
            return ((qv9) view).getCaptionEditText();
        }
        if (view instanceof xv9) {
            return ((xv9) view).getEditText();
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

    public static d2a Z2(jw9 jw9Var) {
        for (ViewParent parent = jw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof d2a) {
                return (d2a) parent;
            }
        }
        return null;
    }

    public static ed7 Z3(f17 f17Var, String str) {
        ed7 ed7Var = new ed7();
        ed7Var.b = f17Var.b;
        ed7Var.e = str;
        ed7Var.j = f17Var.F;
        ed7Var.k = f17Var.G;
        String str2 = f17Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        ed7Var.l = z ? 0 : f17Var.J;
        ed7Var.m = z ? 0 : f17Var.K;
        ed7Var.a = (byte) 1;
        ed7Var.f = 0.0f;
        return ed7Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(s2a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            d5c d5cVar = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < d5cVar.cells.size(); i2++) {
                if (!hld.g(d5cVar.cells.get(i2)).isEmpty()) {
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
                    arrayList.add(new jn0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    b3(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    jn0 jn0Var = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    jn0Var.i = true;
                    arrayList.add(jn0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = tv9.a();
                    b3(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((jn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new jn0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout b5(d2a d2aVar, boolean z) {
        g2a m;
        hld model = d2aVar.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : d2aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (hld.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = d2aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return d2aVar;
    }

    public static ArrayList c3(j6c j6cVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, j6cVar.blocks, hashMap);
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

    public static int[] n5(d2a d2aVar) {
        hld hldVar = d2aVar.J;
        for (int size = hldVar != null ? hldVar.g.size() : 0; size >= 0; size--) {
            jw9 m = d2aVar.m(size);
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

    public static boolean q4(jw9 jw9Var, float f, float f2) {
        if (jw9Var != null && jw9Var.getVisibility() == 0) {
            jw9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= jw9Var.getWidth() && f4 <= jw9Var.getHeight()) {
                int offsetForPosition = jw9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                jw9Var.Q();
                jw9Var.setSelection(Math.max(0, Math.min(offsetForPosition, jw9Var.length())));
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
            if (childAt instanceof q2a) {
                ((q2a) childAt).setLocked(z);
            } else if (childAt instanceof d2a) {
                ((d2a) childAt).setLocked(z);
            } else if (childAt instanceof qv9) {
                ((qv9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof xv9) {
                ((xv9) childAt).setLocked(z);
            } else if (childAt instanceof bw9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, jn0 jn0Var, boolean z) {
        if (jn0Var == null) {
            return an.M(2.0f);
        }
        return dd9.x(16.0f, Math.max(0, i - (jn0Var.k.size() - (z ? jn0Var.l : jn0Var.m))), an.M(2.0f));
    }

    public static int v4(jn0 jn0Var, jn0 jn0Var2) {
        ArrayList arrayList = jn0Var.k;
        int i = 0;
        if (jn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = jn0Var2.k;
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
        this.U3 = new jx9(this.z4);
        K4();
        this.U3.j();
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.A0();
        }
    }

    public final void A4(jn0 jn0Var, ed7 ed7Var) {
        if (jn0Var == null) {
            return;
        }
        if (!G3(jn0Var.b)) {
            B4(jn0Var);
            return;
        }
        ArrayList l3 = l3(jn0Var.b);
        ArrayList arrayList = jn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ed7Var) : -1;
        if (indexOf >= 0) {
            jn0Var.h.remove(indexOf);
            if (l3 != null && indexOf < l3.size()) {
                l3.remove(indexOf);
            }
        }
        if (jn0Var.h.isEmpty()) {
            B4(jn0Var);
            return;
        }
        int size = jn0Var.h.size();
        kce kceVar = this.j3;
        if (size != 1) {
            kceVar.O(true);
            x4(jn0Var);
            return;
        }
        c5c c5cVar = jn0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
        jn0Var.b = pageBlock;
        pageBlock.caption = c5cVar;
        jn0Var.g = (ed7) jn0Var.h.get(0);
        jn0Var.h = null;
        kceVar.O(true);
        x4(jn0Var);
    }

    public final boolean B3() {
        int i;
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w() || (i = iy9Var.p0) != iy9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return L4(i) instanceof qv9;
    }

    public final void B4(jn0 jn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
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
            jn0 jn0Var = (jn0) arrayList.get(i);
            boolean z = jn0Var.i;
            ArrayList arrayList2 = jn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new q21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jn0 jn0Var2 = (jn0) arrayList.get(i3);
            ArrayList arrayList3 = jn0Var2.k;
            if (arrayList3.size() == 1 && (jn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = jn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    jn0Var2.b = pageblockblockquote;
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
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (jn0Var.c > 0 && jn0Var.d > 0 && !J3(jn0Var.b)) {
                int i2 = jn0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    jn0 jn0Var2 = (jn0) arrayList.get(i4);
                    int i5 = jn0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !J3(jn0Var2.b)) {
                        if (jn0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                jn0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        ed7 ed7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            jn0 jn0Var = (jn0) arrayList2.get(i);
            if ((jn0Var.b instanceof TL_iv.pageBlockDocument) && (ed7Var = jn0Var.g) != null && ed7Var.b() && (document2 = jn0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) jn0Var.b).document_id = document2.id;
            }
            for (ed7 ed7Var2 : W3(jn0Var)) {
                if (ed7Var2.b() && (document = ed7Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(ed7Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean D3() {
        int i;
        iy9 iy9Var = this.y3;
        return iy9Var != null && iy9Var.w() && (i = iy9Var.p0) == iy9Var.s0 && C3(J4(i));
    }

    public final void D4(String str) {
        iy9 iy9Var = this.y3;
        b2(iy9Var.p0, iy9Var.r0, iy9Var.s0, iy9Var.u0, str.split("\n", -1));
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
            for (ed7 ed7Var : W3((jn0) arrayList2.get(i))) {
                if (ed7Var.b() && (document = ed7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(ed7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final ed7 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                ed7 ed7Var = new ed7();
                ed7Var.c = true;
                ed7Var.a = (byte) 2;
                ed7Var.h = X2;
                ed7Var.i = X2;
                return ed7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                ed7 ed7Var2 = new ed7();
                ed7Var2.d = true;
                ed7Var2.a = (byte) 2;
                ed7Var2.h = X22;
                return ed7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    ed7 ed7Var3 = new ed7();
                    ed7Var3.b = true;
                    ed7Var3.a = (byte) 2;
                    ed7Var3.h = X23;
                    ed7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) X23.attributes.get(i);
                            ed7Var3.j = tL_documentAttributeVideo.w;
                            ed7Var3.k = tL_documentAttributeVideo.h;
                            return ed7Var3;
                        }
                    }
                    return ed7Var3;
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
                            for (ed7 ed7Var4 : W3((jn0) this.w3.get(i2))) {
                                if (ed7Var4 != null && (photo = ed7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            j6c j6cVar = this.v3;
                            if (j6cVar != null && (arrayList = j6cVar.photos) != null) {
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
                            HashMap hashMap = sz9.a;
                            synchronized (sz9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) sz9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    ed7 ed7Var5 = new ed7();
                    ed7Var5.a = (byte) 2;
                    ed7Var5.g = photo;
                    ed7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), false, null, false);
                    if (y != null) {
                        ed7Var5.j = y.w;
                        ed7Var5.k = y.h;
                    }
                    return ed7Var5;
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
            for (ed7 ed7Var : W3((jn0) arrayList2.get(i))) {
                if (ed7Var.b() && (photo = ed7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ed7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(jn0 jn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 == null || jn0Var == null || (pageBlock = jn0Var.b) == null) {
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock2 = jn0Var.b;
        if (!G3) {
            ed7 E4 = E4(pageBlock2);
            if (E4 != null) {
                jn0Var.g = E4;
                return;
            }
            return;
        }
        ArrayList l3 = l3(pageBlock2);
        jn0Var.h = new ArrayList();
        if (l3 != null) {
            for (int i = 0; i < l3.size(); i++) {
                ed7 E42 = E4((TL_iv.PageBlock) l3.get(i));
                ArrayList arrayList = jn0Var.h;
                if (E42 == null) {
                    E42 = new ed7();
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
            for (ed7 ed7Var : W3((jn0) arrayList2.get(i))) {
                if (ed7Var.b() && (photo = ed7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ed7Var.g);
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
            jn0 jn0Var = (jn0) obj;
            boolean G3 = G3(jn0Var.b);
            TL_iv.PageBlock pageBlock = jn0Var.b;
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
                        ed7 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    jn0Var.h = arrayList4;
                    arrayList2.add(jn0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                ed7 E42 = E4(pageBlock);
                if (E42 != null) {
                    jn0Var.g = E42;
                    arrayList2.add(jn0Var);
                }
            } else {
                arrayList2.add(jn0Var);
            }
        }
        return arrayList2;
    }

    public final void H2() {
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = a0a.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, a0a.b(g), hashMap);
        this.j3.O(false);
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.onContentChanged();
            sy9Var.A0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof q2a) {
                q2a q2aVar = (q2a) m;
                jw9 authorEditText = (i2 == 1 && q2aVar.l()) ? q2aVar.getAuthorEditText() : q2aVar.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof d2a)) {
                if (m instanceof qv9) {
                    jw9 captionEditText = ((qv9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            d2a d2aVar = (d2a) m;
            jw9 m2 = d2aVar.m(i2);
            if (m2 == null) {
                m2 = d2aVar.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final jn0 I2() {
        int i;
        jn0 J4;
        jn0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        iy9 iy9Var = this.y3;
        if (iy9Var == null || (i = iy9Var.p0) < 0 || (J4 = J4(i)) == null) {
            return null;
        }
        return J4;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof gv9) {
                gv9 gv9Var = (gv9) childAt;
                gv9Var.b.a(gv9Var.a, new uj9((Object) gv9Var, (byte) 4));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        iy9 iy9Var = this.y3;
        int i = iy9Var.p0;
        int i2 = iy9Var.r0;
        int i3 = iy9Var.s0;
        if (b2(i, i2, i3, iy9Var.u0, new String[]{""})) {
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
            jn0 jn0Var = (jn0) arrayList3.get(max);
            if (jn0Var.t == 0 && arrayList.indexOf(jn0Var) >= 0) {
                arrayList2.add(jn0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((jn0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        C2();
        b4();
        C4();
        iy9Var.e(false);
        this.j3.O(false);
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        post(new qx9(this, (jn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final jn0 J4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (jn0) arrayList.get(i);
        }
        return null;
    }

    public final boolean K2() {
        iy9 iy9Var = this.y3;
        if (iy9Var != null && iy9Var.w()) {
            iy9Var.e(false);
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
        arrayList.add(new jn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        iy9 iy9Var = this.y3;
        if (iy9Var != null) {
            iy9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((yz9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((tz9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        jn0 J4;
        iy9 iy9Var = this.y3;
        return iy9Var != null && iy9Var.w() && (i = iy9Var.p0) == iy9Var.s0 && i >= 0 && i < this.A4.size() && iy9Var.q0 == 1 && iy9Var.t0 == 1 && (J4 = J4(i)) != null && q2a.n(J4.b);
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // qce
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
            if (C3((jn0) arrayList.get(i3))) {
                i2++;
            } else if (((jn0) arrayList.get(i3)).i) {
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
                    jn0 jn0Var = (jn0) arrayList.get(i);
                    if (!jn0Var.i && !C3(jn0Var)) {
                        if (!jn0Var.k.isEmpty() || q2a.n(jn0Var.b)) {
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
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w()) {
            jn0 V2 = V2();
            int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(J4(iy9Var.p0));
        int indexOf3 = arrayList.indexOf(J4(iy9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final jw9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (L4 instanceof xv9) {
            return ((xv9) L4).getEditText();
        }
        return null;
    }

    public final boolean N3() {
        iy9 iy9Var = this.y3;
        if (iy9Var != null && iy9Var.w()) {
            int i = iy9Var.p0;
            int i2 = iy9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    jn0 J4 = J4(i);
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
        iy9 iy9Var = this.y3;
        if (iy9Var != null && iy9Var.w()) {
            if (Q3()) {
                int i = iy9Var.p0;
                int i2 = iy9Var.q0;
                int i3 = iy9Var.t0;
                int i4 = iy9Var.r0;
                int i5 = iy9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    jw9 Z4 = Z4(i, i6);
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
                jw9 N2 = N2(iy9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(iy9Var.r0, iy9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(iy9Var.r0, iy9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                jw9 x2 = x2(iy9Var.p0);
                if (x2 != null) {
                    int i9 = iy9Var.r0;
                    int i10 = iy9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), x2.length())) < Math.max(0, Math.min(Math.max(i9, i10), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i11 = iy9Var.p0;
                if (L3) {
                    jw9 t4 = t4(i11);
                    if (t4 != null) {
                        int i12 = iy9Var.r0;
                        int i13 = iy9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), t4.length())) < Math.max(0, Math.min(Math.max(i12, i13), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = iy9Var.s0;
                    int i15 = iy9Var.r0;
                    int i16 = iy9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            jn0 J4 = J4(i17);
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

    @Override // qce
    public final void O1() {
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.d0();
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
            jw9 N2 = N2(i2);
            return (N2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), N2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), N2.length()))) || (N2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!L3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                jn0 J4 = J4(i6);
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
                            q2a z2 = z2(i6);
                            if (z2 != null ? (z2.getStyleDelegate().c(max3, max4) & i) != 0 : s2a.i(max3, max4, i, q2a.z(J4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        jw9 t4 = t4(i2);
        if (t4 == null || (y = dd9.y(i3, i5, (length = t4.length()), 0)) >= (w = dd9.w(i3, i5, length, 0)) || (t4.c(y, w) & i) == 0) {
        }
    }

    public final int[] O4() {
        iy9 iy9Var = this.y3;
        if (iy9Var == null) {
            return null;
        }
        int i = iy9Var.p0;
        int i2 = iy9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        jn0 J4 = J4(i);
        jn0 J42 = J4(i2);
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

    @Override // qce
    public final void P1() {
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.p0();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            jw9 Z4 = Z4(i2, i7);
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

    public final void P4(jw9 jw9Var) {
        jw9Var.g2 = this.u3;
        jw9Var.E(new ab2(this, (byte) 4));
    }

    @Override // qce
    public final void Q1(qo9 qo9Var) {
        sy9 sy9Var = this.s3;
        if (sy9Var == null || qo9Var == null) {
            return;
        }
        View view = qo9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = sy9Var.o(view.getHeight() + r1[1]);
    }

    public final boolean Q3() {
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w()) {
            return false;
        }
        int i = iy9Var.p0;
        int i2 = iy9Var.s0;
        jn0 J4 = J4(i);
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
    /* JADX WARN: Removed duplicated region for block: B:247:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x048f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0465 A[EDGE_INSN: B:295:0x0465->B:181:0x0465 BREAK  A[LOOP:13: B:168:0x0441->B:287:0x0441], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[LOOP:3: B:41:0x00ba->B:43:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120 A[LOOP:6: B:70:0x011a->B:72:0x0120, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(d2a d2aVar) {
        int i;
        int i2;
        HashSet hashSet;
        Iterator<TL_iv.pageTableCell> it;
        boolean z;
        HashSet hashSet2;
        Iterator<TL_iv.pageTableCell> it2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        w66 w66Var;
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
        final ?? r6;
        int i19;
        int i20;
        HashSet hashSet3;
        Iterator<TL_iv.pageTableCell> it5;
        boolean equals;
        final d2a d2aVar2 = d2aVar;
        final hld model = d2aVar2.getModel();
        LinkedHashSet linkedHashSet = d2aVar2.L;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = d2aVar2.getSelectedCells();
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
                for (TL_iv.pageTableCell pagetablecell : selectedCells) {
                    int b = model.b(pagetablecell);
                    int a = model.a(pagetablecell);
                    int o = hld.o(pagetablecell);
                    int i26 = pagetablecell.colspan;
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
                        TL_iv.pageTableCell next = selectedCells.iterator().next();
                        if (hld.n(next) <= 1) {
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
                                    Iterator<TL_iv.pageTableCell> it8 = selectedCells.iterator();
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
                                                i6 = (z4 || !z2 || model.c >= wp7.w1(this.q3).r4.q0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                w66Var = this.u4;
                                                i8 = i;
                                                if (w66Var != null) {
                                                    this.u4 = null;
                                                    w66Var.v();
                                                }
                                                M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout b52 = b5(d2aVar2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                b52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                                                    b5 = b52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    b5 = b5(d2aVar2, z7);
                                                    r1 = z7;
                                                }
                                                final w66 z0 = this.s3.z0(b5);
                                                z0.s = (short) 0;
                                                z0.t = false;
                                                z0.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(an.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                jl4.u(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = fqd.s6;
                                                bqd bqdVar = this.r3;
                                                hrd.X(textView, i33, bqdVar);
                                                linearLayout.addView(textView, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, hyg.r(-2, -2, 17));
                                                ax9 ax9Var = new ax9(R.drawable.iv_align_horiz_left, bqdVar, getContext());
                                                ax9Var.e = (byte) 4;
                                                ax9Var.updateColors();
                                                ax9Var.b();
                                                int i34 = fqd.A8;
                                                ax9Var.c(i34);
                                                linearLayout2.addView(ax9Var, hyg.o(32, 32));
                                                ax9 ax9Var2 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar, getContext());
                                                ax9Var2.e = (byte) 4;
                                                ax9Var2.updateColors();
                                                ax9Var2.b();
                                                ax9Var2.c(i34);
                                                linearLayout2.addView(ax9Var2, hyg.o(32, 32));
                                                ax9 ax9Var3 = new ax9(R.drawable.iv_align_horiz_right, bqdVar, getContext());
                                                ax9Var3.e = (byte) 4;
                                                ax9Var3.updateColors();
                                                ax9Var3.b();
                                                ax9Var3.c(i34);
                                                final ax9[] ax9VarArr = {ax9Var, ax9Var2, ax9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(ax9Var3, hyg.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), hyg.o(8, 0));
                                                ax9 ax9Var4 = new ax9(R.drawable.iv_align_vert_top, bqdVar, getContext());
                                                ax9Var4.e = (byte) 4;
                                                ax9Var4.updateColors();
                                                ax9Var4.b();
                                                ax9Var4.c(i34);
                                                linearLayout2.addView(ax9Var4, hyg.o(32, 32));
                                                ax9 ax9Var5 = new ax9(R.drawable.iv_align_vert_middle, bqdVar, getContext());
                                                ax9Var5.e = (byte) 4;
                                                ax9Var5.updateColors();
                                                ax9Var5.b();
                                                ax9Var5.c(i34);
                                                linearLayout2.addView(ax9Var5, hyg.o(32, 32));
                                                ax9 ax9Var6 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar, getContext());
                                                ax9Var6.e = (byte) 4;
                                                ax9Var6.updateColors();
                                                ax9Var6.b();
                                                ax9Var6.c(i34);
                                                final ax9[] ax9VarArr2 = {ax9Var4, ax9Var5, ax9Var6};
                                                linearLayout2.addView(ax9Var6, hyg.o(32, 32));
                                                z0.q(linearLayout);
                                                it3 = linkedHashSet.iterator();
                                                int i35 = -1;
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    }
                                                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) it3.next();
                                                    if (pagetablecell2 != null) {
                                                        if (pagetablecell2.align_right) {
                                                            i20 = 2;
                                                        } else if (pagetablecell2.align_center) {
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
                                                    TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) it4.next();
                                                    if (pagetablecell3 != null) {
                                                        if (pagetablecell3.valign_bottom) {
                                                            i19 = 2;
                                                        } else if (pagetablecell3.valign_middle) {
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
                                                    ax9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    ax9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    ax9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: nx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            ax9[] ax9VarArr3 = ax9VarArr;
                                                            int i37 = i16;
                                                            d2a d2aVar3 = d2aVar2;
                                                            switch (b3) {
                                                                case 0:
                                                                    f2a f2aVar = d2aVar3.w;
                                                                    Iterator it9 = d2aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        hld.k(pagetablecell4, i37);
                                                                        g2a m = f2aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    f2aVar.invalidate();
                                                                    cy9 cy9Var = d2aVar3.I;
                                                                    if (cy9Var != null && d2aVar3.a != null) {
                                                                        cy9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        ax9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    f2a f2aVar2 = d2aVar3.w;
                                                                    Iterator it10 = d2aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        hld.m(pagetablecell5, i37);
                                                                        g2a m2 = f2aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    f2aVar2.invalidate();
                                                                    cy9 cy9Var2 = d2aVar3.I;
                                                                    if (cy9Var2 != null && d2aVar3.a != null) {
                                                                        cy9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        ax9VarArr3[i39].setSelected(i39 == i37);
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
                                                    ax9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: nx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            ax9[] ax9VarArr3 = ax9VarArr2;
                                                            int i37 = i17;
                                                            d2a d2aVar3 = d2aVar2;
                                                            switch (b32) {
                                                                case 0:
                                                                    f2a f2aVar = d2aVar3.w;
                                                                    Iterator it9 = d2aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        hld.k(pagetablecell4, i37);
                                                                        g2a m = f2aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    f2aVar.invalidate();
                                                                    cy9 cy9Var = d2aVar3.I;
                                                                    if (cy9Var != null && d2aVar3.a != null) {
                                                                        cy9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        ax9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    f2a f2aVar2 = d2aVar3.w;
                                                                    Iterator it10 = d2aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        hld.m(pagetablecell5, i37);
                                                                        g2a m2 = f2aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    f2aVar2.invalidate();
                                                                    cy9 cy9Var2 = d2aVar3.I;
                                                                    if (cy9Var2 != null && d2aVar3.a != null) {
                                                                        cy9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        ax9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                z0.o(true);
                                                z0.j0 = q28.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = oo6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = oo6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = oo6.M0(i18, str);
                                                    }
                                                    z0.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        z0.b(R.drawable.iv_table_merge, oo6.M0(2131753953, null), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b6 = hldVar2.b(pagetablecell8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        z0.b(R.drawable.iv_table_unmerge, oo6.M0(2131753945, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        z0.b(R.drawable.iv_table_insert_left, oo6.M0(2131753963, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        z0.b(R.drawable.iv_table_insert_right, oo6.M0(2131753962, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    final byte b9 = 7;
                                                    if (i7 != 0) {
                                                        final byte b10 = 6;
                                                        z0.b(R.drawable.iv_table_insert_top, oo6.M0(2131753965, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        z0.b(R.drawable.iv_table_insert_bottom, oo6.M0(2131753964, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b11, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = oo6.M0(2131753992, str2);
                                                        final byte b11 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b112, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b12, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r6 = 1;
                                                        z0.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r6 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b12 = 0;
                                                        z0.b(R.drawable.iv_table_remove, oo6.M0(2131753988, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b12;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b112, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b122 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                    }
                                                    if (z5) {
                                                        z0.b(R.drawable.iv_table_remove, oo6.M0(2131753987, str2), new Runnable(this) { // from class: ox9
                                                            public final /* synthetic */ uy9 b;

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
                                                                uy9 uy9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                d2a d2aVar3 = d2aVar2;
                                                                uy9 uy9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = d2aVar3.L;
                                                                        if (d2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            uy9Var = uy9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = d2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            hld hldVar = d2aVar3.J;
                                                                            hldVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                uy9Var = uy9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[hldVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < hldVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[hldVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < hldVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    hldVar.a.rows.clear();
                                                                                    hldVar.i();
                                                                                    uy9Var = uy9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = hldVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = hldVar.b(pagetablecell4);
                                                                                        int a2 = hldVar.a(pagetablecell4);
                                                                                        int o2 = hld.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        uy9 uy9Var3 = uy9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < hldVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        uy9Var2 = uy9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    uy9Var = uy9Var2;
                                                                                    hldVar.j(identityHashMap, i38);
                                                                                    hldVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z10) {
                                                                                d2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        uy9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        jn0 row = d2aVar3.getRow();
                                                                        uy9Var2.R2();
                                                                        if (row != null) {
                                                                            jx9 jx9Var = uy9Var2.U3;
                                                                            if (jx9Var != null) {
                                                                                jx9Var.d();
                                                                            }
                                                                            uy9Var2.B4(row);
                                                                            jx9 jx9Var2 = uy9Var2.U3;
                                                                            if (jx9Var2 != null) {
                                                                                jx9Var2.h();
                                                                            }
                                                                            sy9 sy9Var = uy9Var2.s3;
                                                                            if (sy9Var != null) {
                                                                                sy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = d2aVar3.L;
                                                                        if (d2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, d2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, d2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                hld hldVar2 = d2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = hldVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = hldVar2.a(pagetablecell6);
                                                                                        int o3 = hld.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < hldVar2.b && i53 < hldVar2.c) {
                                                                                                    hashSet9.add(hldVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new b21(hldVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = hld.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = hldVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            hld.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = hldVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            hldVar2.i();
                                                                                            d2aVar3.x();
                                                                                            d2aVar3.w.invalidate();
                                                                                            d2aVar3.s(i45, i46);
                                                                                            d2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (hld.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = d2aVar3.J.b(pagetablecell9);
                                                                            int a4 = d2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (d2aVar3.J.p(pagetablecell9)) {
                                                                                d2aVar3.x();
                                                                                d2aVar3.w.invalidate();
                                                                                d2aVar3.s(b112, a4);
                                                                                d2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        d2aVar3.j(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        d2aVar3.j(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        d2aVar3.k(true);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        d2aVar3.k(false);
                                                                        uy9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = d2aVar3.L;
                                                                        if (d2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = d2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            hld hldVar3 = d2aVar3.J;
                                                                            hldVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[hldVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < hldVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[hldVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < hldVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    hldVar3.a.rows.clear();
                                                                                    hldVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = hldVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b122 = hldVar3.b(pagetablecell10);
                                                                                        int a6 = hldVar3.a(pagetablecell10);
                                                                                        int o4 = hld.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < hldVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b122, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    hldVar3.j(identityHashMap2, hldVar3.b);
                                                                                    hldVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            d2aVar3.x();
                                                                            if (z11) {
                                                                                d2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        uy9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                        z0.o(r6);
                                                        final byte b13 = 0;
                                                        z0.h(new Runnable() { // from class: px9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b14 = b13;
                                                                c8[] c8VarArr = r4;
                                                                d2a d2aVar3 = d2aVar2;
                                                                hld hldVar = model;
                                                                w66 w66Var2 = z0;
                                                                switch (b14) {
                                                                    case 0:
                                                                        w66Var2.J0 = true;
                                                                        boolean z10 = !hldVar.a.bordered;
                                                                        hld hldVar2 = d2aVar3.J;
                                                                        if (hldVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                d2aVar3.w.invalidate();
                                                                                cy9 cy9Var = d2aVar3.I;
                                                                                if (cy9Var != null && d2aVar3.a != null) {
                                                                                    cy9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        w66Var2.J0 = true;
                                                                        boolean z11 = !hldVar.a.compact;
                                                                        hld hldVar3 = d2aVar3.J;
                                                                        if (hldVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = hldVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                f2a f2aVar = d2aVar3.w;
                                                                                if (f2aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < f2aVar.getChildCount(); i37++) {
                                                                                        View childAt = f2aVar.getChildAt(i37);
                                                                                        if (childAt instanceof g2a) {
                                                                                            ((g2a) childAt).setCompact(f2aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    f2aVar.requestLayout();
                                                                                    f2aVar.invalidate();
                                                                                }
                                                                                d2aVar3.x.requestLayout();
                                                                                d2aVar3.requestLayout();
                                                                                cy9 cy9Var2 = d2aVar3.I;
                                                                                if (cy9Var2 != null && d2aVar3.a != null) {
                                                                                    cy9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, oo6.M0(2131753944, str2), pageblocktable.bordered);
                                                        final byte b14 = 1;
                                                        d2aVar2 = d2aVar;
                                                        z0.h(new Runnable() { // from class: px9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b142 = b14;
                                                                c8[] c8VarArr = r4;
                                                                d2a d2aVar3 = d2aVar2;
                                                                hld hldVar = model;
                                                                w66 w66Var2 = z0;
                                                                switch (b142) {
                                                                    case 0:
                                                                        w66Var2.J0 = true;
                                                                        boolean z10 = !hldVar.a.bordered;
                                                                        hld hldVar2 = d2aVar3.J;
                                                                        if (hldVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = hldVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                d2aVar3.w.invalidate();
                                                                                cy9 cy9Var = d2aVar3.I;
                                                                                if (cy9Var != null && d2aVar3.a != null) {
                                                                                    cy9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        w66Var2.J0 = true;
                                                                        boolean z11 = !hldVar.a.compact;
                                                                        hld hldVar3 = d2aVar3.J;
                                                                        if (hldVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = hldVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                f2a f2aVar = d2aVar3.w;
                                                                                if (f2aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < f2aVar.getChildCount(); i37++) {
                                                                                        View childAt = f2aVar.getChildAt(i37);
                                                                                        if (childAt instanceof g2a) {
                                                                                            ((g2a) childAt).setCompact(f2aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    f2aVar.requestLayout();
                                                                                    f2aVar.invalidate();
                                                                                }
                                                                                d2aVar3.x.requestLayout();
                                                                                d2aVar3.requestLayout();
                                                                                cy9 cy9Var2 = d2aVar3.I;
                                                                                if (cy9Var2 != null && d2aVar3.a != null) {
                                                                                    cy9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, oo6.M0(2131753943, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {z0.B(), z0.B()};
                                                    }
                                                    z0.p = new dg9(this, z0, d2aVar2, b9);
                                                    this.u4 = z0;
                                                    z0.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                z0.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                                                if (i8 == 0) {
                                                }
                                                if (i10 != 0) {
                                                }
                                                if (i6 != 0) {
                                                }
                                                final byte b92 = 7;
                                                if (i7 != 0) {
                                                }
                                                if (i9 == 0) {
                                                }
                                                if (i11 != 0) {
                                                }
                                                if (z5) {
                                                }
                                                z0.p = new dg9(this, z0, d2aVar2, b92);
                                                this.u4 = z0;
                                                z0.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        w66Var = this.u4;
                                        i8 = i;
                                        if (w66Var != null) {
                                        }
                                        M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout b522 = b5(d2aVar2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        b522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                                        }
                                        final w66 z02 = this.s3.z0(b5);
                                        z02.s = (short) 0;
                                        z02.t = false;
                                        z02.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(an.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        jl4.u(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = fqd.s6;
                                        bqd bqdVar2 = this.r3;
                                        hrd.X(textView2, i332, bqdVar2);
                                        linearLayout3.addView(textView2, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, hyg.r(-2, -2, 17));
                                        ax9 ax9Var7 = new ax9(R.drawable.iv_align_horiz_left, bqdVar2, getContext());
                                        ax9Var7.e = (byte) 4;
                                        ax9Var7.updateColors();
                                        ax9Var7.b();
                                        int i342 = fqd.A8;
                                        ax9Var7.c(i342);
                                        linearLayout22.addView(ax9Var7, hyg.o(32, 32));
                                        ax9 ax9Var22 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar2, getContext());
                                        ax9Var22.e = (byte) 4;
                                        ax9Var22.updateColors();
                                        ax9Var22.b();
                                        ax9Var22.c(i342);
                                        linearLayout22.addView(ax9Var22, hyg.o(32, 32));
                                        ax9 ax9Var32 = new ax9(R.drawable.iv_align_horiz_right, bqdVar2, getContext());
                                        ax9Var32.e = (byte) 4;
                                        ax9Var32.updateColors();
                                        ax9Var32.b();
                                        ax9Var32.c(i342);
                                        final ax9[] ax9VarArr3 = {ax9Var7, ax9Var22, ax9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(ax9Var32, hyg.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), hyg.o(8, 0));
                                        ax9 ax9Var42 = new ax9(R.drawable.iv_align_vert_top, bqdVar2, getContext());
                                        ax9Var42.e = (byte) 4;
                                        ax9Var42.updateColors();
                                        ax9Var42.b();
                                        ax9Var42.c(i342);
                                        linearLayout22.addView(ax9Var42, hyg.o(32, 32));
                                        ax9 ax9Var52 = new ax9(R.drawable.iv_align_vert_middle, bqdVar2, getContext());
                                        ax9Var52.e = (byte) 4;
                                        ax9Var52.updateColors();
                                        ax9Var52.b();
                                        ax9Var52.c(i342);
                                        linearLayout22.addView(ax9Var52, hyg.o(32, 32));
                                        ax9 ax9Var62 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar2, getContext());
                                        ax9Var62.e = (byte) 4;
                                        ax9Var62.updateColors();
                                        ax9Var62.b();
                                        ax9Var62.c(i342);
                                        final ax9[] ax9VarArr22 = {ax9Var42, ax9Var52, ax9Var62};
                                        linearLayout22.addView(ax9Var62, hyg.o(32, 32));
                                        z02.q(linearLayout3);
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
                                        z02.o(true);
                                        z02.j0 = q28.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        z02.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                                        if (i8 == 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if (i6 != 0) {
                                        }
                                        final byte b922 = 7;
                                        if (i7 != 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if (i11 != 0) {
                                        }
                                        if (z5) {
                                        }
                                        z02.p = new dg9(this, z02, d2aVar2, b922);
                                        this.u4 = z02;
                                        z02.c0();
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
                                w66Var = this.u4;
                                i8 = i;
                                if (w66Var != null) {
                                }
                                M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout b5222 = b5(d2aVar2, false);
                                i9 = i5;
                                iArr = new int[2];
                                b5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                                }
                                final w66 z022 = this.s3.z0(b5);
                                z022.s = (short) 0;
                                z022.t = false;
                                z022.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(an.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                jl4.u(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = fqd.s6;
                                bqd bqdVar22 = this.r3;
                                hrd.X(textView22, i3322, bqdVar22);
                                linearLayout32.addView(textView22, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, hyg.r(-2, -2, 17));
                                ax9 ax9Var72 = new ax9(R.drawable.iv_align_horiz_left, bqdVar22, getContext());
                                ax9Var72.e = (byte) 4;
                                ax9Var72.updateColors();
                                ax9Var72.b();
                                int i3422 = fqd.A8;
                                ax9Var72.c(i3422);
                                linearLayout222.addView(ax9Var72, hyg.o(32, 32));
                                ax9 ax9Var222 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar22, getContext());
                                ax9Var222.e = (byte) 4;
                                ax9Var222.updateColors();
                                ax9Var222.b();
                                ax9Var222.c(i3422);
                                linearLayout222.addView(ax9Var222, hyg.o(32, 32));
                                ax9 ax9Var322 = new ax9(R.drawable.iv_align_horiz_right, bqdVar22, getContext());
                                ax9Var322.e = (byte) 4;
                                ax9Var322.updateColors();
                                ax9Var322.b();
                                ax9Var322.c(i3422);
                                final ax9[] ax9VarArr32 = {ax9Var72, ax9Var222, ax9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(ax9Var322, hyg.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), hyg.o(8, 0));
                                ax9 ax9Var422 = new ax9(R.drawable.iv_align_vert_top, bqdVar22, getContext());
                                ax9Var422.e = (byte) 4;
                                ax9Var422.updateColors();
                                ax9Var422.b();
                                ax9Var422.c(i3422);
                                linearLayout222.addView(ax9Var422, hyg.o(32, 32));
                                ax9 ax9Var522 = new ax9(R.drawable.iv_align_vert_middle, bqdVar22, getContext());
                                ax9Var522.e = (byte) 4;
                                ax9Var522.updateColors();
                                ax9Var522.b();
                                ax9Var522.c(i3422);
                                linearLayout222.addView(ax9Var522, hyg.o(32, 32));
                                ax9 ax9Var622 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar22, getContext());
                                ax9Var622.e = (byte) 4;
                                ax9Var622.updateColors();
                                ax9Var622.b();
                                ax9Var622.c(i3422);
                                final ax9[] ax9VarArr222 = {ax9Var422, ax9Var522, ax9Var622};
                                linearLayout222.addView(ax9Var622, hyg.o(32, 32));
                                z022.q(linearLayout32);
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
                                z022.o(true);
                                z022.j0 = q28.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                z022.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                final byte b9222 = 7;
                                if (i7 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (z5) {
                                }
                                z022.p = new dg9(this, z022, d2aVar2, b9222);
                                this.u4 = z022;
                                z022.c0();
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
                            w66Var = this.u4;
                            i8 = i;
                            if (w66Var != null) {
                            }
                            M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout b52222 = b5(d2aVar2, false);
                            i9 = i5;
                            iArr = new int[2];
                            b52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                            }
                            final w66 z0222 = this.s3.z0(b5);
                            z0222.s = (short) 0;
                            z0222.t = false;
                            z0222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(an.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            jl4.u(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = fqd.s6;
                            bqd bqdVar222 = this.r3;
                            hrd.X(textView222, i33222, bqdVar222);
                            linearLayout322.addView(textView222, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, hyg.r(-2, -2, 17));
                            ax9 ax9Var722 = new ax9(R.drawable.iv_align_horiz_left, bqdVar222, getContext());
                            ax9Var722.e = (byte) 4;
                            ax9Var722.updateColors();
                            ax9Var722.b();
                            int i34222 = fqd.A8;
                            ax9Var722.c(i34222);
                            linearLayout2222.addView(ax9Var722, hyg.o(32, 32));
                            ax9 ax9Var2222 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar222, getContext());
                            ax9Var2222.e = (byte) 4;
                            ax9Var2222.updateColors();
                            ax9Var2222.b();
                            ax9Var2222.c(i34222);
                            linearLayout2222.addView(ax9Var2222, hyg.o(32, 32));
                            ax9 ax9Var3222 = new ax9(R.drawable.iv_align_horiz_right, bqdVar222, getContext());
                            ax9Var3222.e = (byte) 4;
                            ax9Var3222.updateColors();
                            ax9Var3222.b();
                            ax9Var3222.c(i34222);
                            final ax9[] ax9VarArr322 = {ax9Var722, ax9Var2222, ax9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(ax9Var3222, hyg.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), hyg.o(8, 0));
                            ax9 ax9Var4222 = new ax9(R.drawable.iv_align_vert_top, bqdVar222, getContext());
                            ax9Var4222.e = (byte) 4;
                            ax9Var4222.updateColors();
                            ax9Var4222.b();
                            ax9Var4222.c(i34222);
                            linearLayout2222.addView(ax9Var4222, hyg.o(32, 32));
                            ax9 ax9Var5222 = new ax9(R.drawable.iv_align_vert_middle, bqdVar222, getContext());
                            ax9Var5222.e = (byte) 4;
                            ax9Var5222.updateColors();
                            ax9Var5222.b();
                            ax9Var5222.c(i34222);
                            linearLayout2222.addView(ax9Var5222, hyg.o(32, 32));
                            ax9 ax9Var6222 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar222, getContext());
                            ax9Var6222.e = (byte) 4;
                            ax9Var6222.updateColors();
                            ax9Var6222.b();
                            ax9Var6222.c(i34222);
                            final ax9[] ax9VarArr2222 = {ax9Var4222, ax9Var5222, ax9Var6222};
                            linearLayout2222.addView(ax9Var6222, hyg.o(32, 32));
                            z0222.q(linearLayout322);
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
                            z0222.o(true);
                            z0222.j0 = q28.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            z0222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            final byte b92222 = 7;
                            if (i7 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (z5) {
                            }
                            z0222.p = new dg9(this, z0222, d2aVar2, b92222);
                            this.u4 = z0222;
                            z0222.c0();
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
                        w66Var = this.u4;
                        i8 = i;
                        if (w66Var != null) {
                        }
                        M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout b522222 = b5(d2aVar2, false);
                        i9 = i5;
                        iArr = new int[2];
                        b522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                        }
                        final w66 z02222 = this.s3.z0(b5);
                        z02222.s = (short) 0;
                        z02222.t = false;
                        z02222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(an.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        jl4.u(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = fqd.s6;
                        bqd bqdVar2222 = this.r3;
                        hrd.X(textView2222, i332222, bqdVar2222);
                        linearLayout3222.addView(textView2222, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, hyg.r(-2, -2, 17));
                        ax9 ax9Var7222 = new ax9(R.drawable.iv_align_horiz_left, bqdVar2222, getContext());
                        ax9Var7222.e = (byte) 4;
                        ax9Var7222.updateColors();
                        ax9Var7222.b();
                        int i342222 = fqd.A8;
                        ax9Var7222.c(i342222);
                        linearLayout22222.addView(ax9Var7222, hyg.o(32, 32));
                        ax9 ax9Var22222 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar2222, getContext());
                        ax9Var22222.e = (byte) 4;
                        ax9Var22222.updateColors();
                        ax9Var22222.b();
                        ax9Var22222.c(i342222);
                        linearLayout22222.addView(ax9Var22222, hyg.o(32, 32));
                        ax9 ax9Var32222 = new ax9(R.drawable.iv_align_horiz_right, bqdVar2222, getContext());
                        ax9Var32222.e = (byte) 4;
                        ax9Var32222.updateColors();
                        ax9Var32222.b();
                        ax9Var32222.c(i342222);
                        final ax9[] ax9VarArr3222 = {ax9Var7222, ax9Var22222, ax9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(ax9Var32222, hyg.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), hyg.o(8, 0));
                        ax9 ax9Var42222 = new ax9(R.drawable.iv_align_vert_top, bqdVar2222, getContext());
                        ax9Var42222.e = (byte) 4;
                        ax9Var42222.updateColors();
                        ax9Var42222.b();
                        ax9Var42222.c(i342222);
                        linearLayout22222.addView(ax9Var42222, hyg.o(32, 32));
                        ax9 ax9Var52222 = new ax9(R.drawable.iv_align_vert_middle, bqdVar2222, getContext());
                        ax9Var52222.e = (byte) 4;
                        ax9Var52222.updateColors();
                        ax9Var52222.b();
                        ax9Var52222.c(i342222);
                        linearLayout22222.addView(ax9Var52222, hyg.o(32, 32));
                        ax9 ax9Var62222 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar2222, getContext());
                        ax9Var62222.e = (byte) 4;
                        ax9Var62222.updateColors();
                        ax9Var62222.b();
                        ax9Var62222.c(i342222);
                        final ax9[] ax9VarArr22222 = {ax9Var42222, ax9Var52222, ax9Var62222};
                        linearLayout22222.addView(ax9Var62222, hyg.o(32, 32));
                        z02222.q(linearLayout3222);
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
                        z02222.o(true);
                        z02222.j0 = q28.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        z02222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        final byte b922222 = 7;
                        if (i7 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (z5) {
                        }
                        z02222.p = new dg9(this, z02222, d2aVar2, b922222);
                        this.u4 = z02222;
                        z02222.c0();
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
                    w66Var = this.u4;
                    i8 = i;
                    if (w66Var != null) {
                    }
                    M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout b5222222 = b5(d2aVar2, false);
                    i9 = i5;
                    iArr = new int[2];
                    b5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
                    }
                    final w66 z022222 = this.s3.z0(b5);
                    z022222.s = (short) 0;
                    z022222.t = false;
                    z022222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(an.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    jl4.u(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = fqd.s6;
                    bqd bqdVar22222 = this.r3;
                    hrd.X(textView22222, i3322222, bqdVar22222);
                    linearLayout32222.addView(textView22222, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, hyg.r(-2, -2, 17));
                    ax9 ax9Var72222 = new ax9(R.drawable.iv_align_horiz_left, bqdVar22222, getContext());
                    ax9Var72222.e = (byte) 4;
                    ax9Var72222.updateColors();
                    ax9Var72222.b();
                    int i3422222 = fqd.A8;
                    ax9Var72222.c(i3422222);
                    linearLayout222222.addView(ax9Var72222, hyg.o(32, 32));
                    ax9 ax9Var222222 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar22222, getContext());
                    ax9Var222222.e = (byte) 4;
                    ax9Var222222.updateColors();
                    ax9Var222222.b();
                    ax9Var222222.c(i3422222);
                    linearLayout222222.addView(ax9Var222222, hyg.o(32, 32));
                    ax9 ax9Var322222 = new ax9(R.drawable.iv_align_horiz_right, bqdVar22222, getContext());
                    ax9Var322222.e = (byte) 4;
                    ax9Var322222.updateColors();
                    ax9Var322222.b();
                    ax9Var322222.c(i3422222);
                    final ax9[] ax9VarArr32222 = {ax9Var72222, ax9Var222222, ax9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(ax9Var322222, hyg.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), hyg.o(8, 0));
                    ax9 ax9Var422222 = new ax9(R.drawable.iv_align_vert_top, bqdVar22222, getContext());
                    ax9Var422222.e = (byte) 4;
                    ax9Var422222.updateColors();
                    ax9Var422222.b();
                    ax9Var422222.c(i3422222);
                    linearLayout222222.addView(ax9Var422222, hyg.o(32, 32));
                    ax9 ax9Var522222 = new ax9(R.drawable.iv_align_vert_middle, bqdVar22222, getContext());
                    ax9Var522222.e = (byte) 4;
                    ax9Var522222.updateColors();
                    ax9Var522222.b();
                    ax9Var522222.c(i3422222);
                    linearLayout222222.addView(ax9Var522222, hyg.o(32, 32));
                    ax9 ax9Var622222 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar22222, getContext());
                    ax9Var622222.e = (byte) 4;
                    ax9Var622222.updateColors();
                    ax9Var622222.b();
                    ax9Var622222.c(i3422222);
                    final ax9[] ax9VarArr222222 = {ax9Var422222, ax9Var522222, ax9Var622222};
                    linearLayout222222.addView(ax9Var622222, hyg.o(32, 32));
                    z022222.q(linearLayout32222);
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
                    z022222.o(true);
                    z022222.j0 = q28.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    z022222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    final byte b9222222 = 7;
                    if (i7 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (z5) {
                    }
                    z022222.p = new dg9(this, z022222, d2aVar2, b9222222);
                    this.u4 = z022222;
                    z022222.c0();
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
            w66Var = this.u4;
            i8 = i;
            if (w66Var != null) {
            }
            M = an.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout b52222222 = b5(d2aVar2, false);
            i9 = i5;
            iArr = new int[2];
            b52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - an.M(8.0f) >= an.M(8.0f) + an.m) {
            }
            final w66 z0222222 = this.s3.z0(b5);
            z0222222.s = (short) 0;
            z0222222.t = false;
            z0222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(an.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            jl4.u(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = fqd.s6;
            bqd bqdVar222222 = this.r3;
            hrd.X(textView222222, i33222222, bqdVar222222);
            linearLayout322222.addView(textView222222, hyg.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, hyg.r(-2, -2, 17));
            ax9 ax9Var722222 = new ax9(R.drawable.iv_align_horiz_left, bqdVar222222, getContext());
            ax9Var722222.e = (byte) 4;
            ax9Var722222.updateColors();
            ax9Var722222.b();
            int i34222222 = fqd.A8;
            ax9Var722222.c(i34222222);
            linearLayout2222222.addView(ax9Var722222, hyg.o(32, 32));
            ax9 ax9Var2222222 = new ax9(R.drawable.iv_align_horiz_middle, bqdVar222222, getContext());
            ax9Var2222222.e = (byte) 4;
            ax9Var2222222.updateColors();
            ax9Var2222222.b();
            ax9Var2222222.c(i34222222);
            linearLayout2222222.addView(ax9Var2222222, hyg.o(32, 32));
            ax9 ax9Var3222222 = new ax9(R.drawable.iv_align_horiz_right, bqdVar222222, getContext());
            ax9Var3222222.e = (byte) 4;
            ax9Var3222222.updateColors();
            ax9Var3222222.b();
            ax9Var3222222.c(i34222222);
            final ax9[] ax9VarArr322222 = {ax9Var722222, ax9Var2222222, ax9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(ax9Var3222222, hyg.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), hyg.o(8, 0));
            ax9 ax9Var4222222 = new ax9(R.drawable.iv_align_vert_top, bqdVar222222, getContext());
            ax9Var4222222.e = (byte) 4;
            ax9Var4222222.updateColors();
            ax9Var4222222.b();
            ax9Var4222222.c(i34222222);
            linearLayout2222222.addView(ax9Var4222222, hyg.o(32, 32));
            ax9 ax9Var5222222 = new ax9(R.drawable.iv_align_vert_middle, bqdVar222222, getContext());
            ax9Var5222222.e = (byte) 4;
            ax9Var5222222.updateColors();
            ax9Var5222222.b();
            ax9Var5222222.c(i34222222);
            linearLayout2222222.addView(ax9Var5222222, hyg.o(32, 32));
            ax9 ax9Var6222222 = new ax9(R.drawable.iv_align_vert_bottom, bqdVar222222, getContext());
            ax9Var6222222.e = (byte) 4;
            ax9Var6222222.updateColors();
            ax9Var6222222.b();
            ax9Var6222222.c(i34222222);
            final ax9[] ax9VarArr2222222 = {ax9Var4222222, ax9Var5222222, ax9Var6222222};
            linearLayout2222222.addView(ax9Var6222222, hyg.o(32, 32));
            z0222222.q(linearLayout322222);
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
            z0222222.o(true);
            z0222222.j0 = q28.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            z0222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new k47((Object) this, (Object) d2aVar2, z6, (byte) 19), false);
            if (i8 == 0) {
            }
            if (i10 != 0) {
            }
            if (i6 != 0) {
            }
            final byte b92222222 = 7;
            if (i7 != 0) {
            }
            if (i9 == 0) {
            }
            if (i11 != 0) {
            }
            if (z5) {
            }
            z0222222.p = new dg9(this, z0222222, d2aVar2, b92222222);
            this.u4 = z0222222;
            z0222222.c0();
        }
    }

    @Override // qce
    public final void R1(qo9 qo9Var) {
        jn0 jn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (jn0Var == null) {
            if (qo9Var != null) {
                View view = qo9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        B4(jn0Var);
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.onContentChanged();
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
        w66 w66Var = this.u4;
        if (w66Var != null) {
            this.u4 = null;
            w66Var.v();
        }
        d2a d2aVar = this.t4;
        if (d2aVar != null) {
            LinkedHashSet linkedHashSet = d2aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                d2aVar.w.invalidate();
                d2aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ft ftVar = wp7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((jn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        kx9 kx9Var = new kx9();
        kx9Var.d = i2;
        kx9Var.b = e3.size() + kx9Var.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            kx9.b((TL_iv.PageBlock) e3.get(i3), 1, kx9Var);
        }
        return kx9Var.a <= ftVar.m0.f() && kx9Var.b <= ftVar.n0.f() && kx9Var.c <= ftVar.o0.f() && kx9Var.d <= ftVar.p0.f() && kx9Var.e <= ftVar.q0.f();
    }

    public final q2a R4() {
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w()) {
            return null;
        }
        int i = iy9Var.p0;
        int i2 = iy9Var.s0;
        jn0 J4 = J4(i);
        if (i == i2 && J4 != null && F3(J4.b)) {
            return z2(i);
        }
        return null;
    }

    @Override // qce
    public final void S1(qo9 qo9Var) {
        int b;
        zae G;
        jn0 jn0Var = null;
        if (qo9Var != null && (b = qo9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof jn0) {
                jn0Var = (jn0) obj;
            }
        }
        this.d4 = jn0Var;
        this.e4 = false;
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.V();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (C3(J4(i))) {
            jw9 N2 = N2(i);
            if (N2 != null) {
                return N2.getText();
            }
            return null;
        }
        if (L3()) {
            jw9 t4 = t4(i);
            if (t4 != null) {
                return t4.getText();
            }
            return null;
        }
        jn0 J4 = J4(i);
        if (J4 == null || !F3(J4.b)) {
            return null;
        }
        int m2 = m2(i);
        if (dd9.y(i2, i4, m2, 0) >= dd9.w(i2, i4, m2, 0)) {
            return null;
        }
        q2a z2 = z2(i);
        return z2 != null ? z2.getEditText().getText() : q2a.z(J4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock T4(jn0 jn0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!F3(jn0Var.b)) {
            return null;
        }
        Editable Y4 = Y4(jn0Var);
        int length = Y4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = jn0Var.b;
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
                lk4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        q2a.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final jw9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof jw9) {
            return (jw9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof q2a) {
                return ((q2a) childAt).getEditText();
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
                return new int[]{size2, q2a.y(((jn0) this.Y3.get(size2)).b).length()};
            }
            int length = q2a.y(((jn0) arrayList.get(i2)).b).length();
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
        jn0 jn0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        jx9 jx9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        jx9 jx9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        jn0 jn0Var2 = (jn0) arrayList3.get(i5);
                        if (!jn0Var2.i && !C3(jn0Var2) && !J3(jn0Var2.b) && !q3(jn0Var2.b) && !(jn0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    jn0Var = (jn0) arrayList3.get(i);
                    jn0 jn0Var3 = (jn0) arrayList3.get(i2);
                    z = q2a.z(jn0Var.b);
                    z2 = i != i2 ? z : q2a.z(jn0Var3.b);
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
                    jx9Var = this.U3;
                    if (jx9Var != null) {
                        jx9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !K3((jn0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock Y3 = Y3(jn0Var.b);
                            q2a.b(Y3, subSequence);
                            arrayList2.add(0, new jn0(Y3, jn0Var.c, jn0Var.d));
                        }
                        jn0Var = (jn0) w50.g(1, arrayList);
                        if (jn0Var != null) {
                            boolean C3 = C3(jn0Var);
                            TL_iv.PageBlock pageBlock = jn0Var.b;
                            if (C3) {
                                i6 = s2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock)) && (z3 = q2a.z(jn0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock Y32 = Y3(jn0Var3.b);
                                q2a.b(Y32, subSequence2);
                                arrayList2.add(new jn0(Y32, jn0Var3.c, jn0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (jn0) arrayList2.get(i7));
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
                        CharSequence z4 = q2a.z(((jn0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        q2a.b(jn0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    C4();
                    this.y3.e(false);
                    this.j3.O(false);
                    jx9Var2 = this.U3;
                    if (jx9Var2 != null) {
                        jx9Var2.h();
                    }
                    post(new sx9(this, jn0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                jn0Var = (jn0) arrayList3.get(i);
                jn0 jn0Var32 = (jn0) arrayList3.get(i2);
                z = q2a.z(jn0Var.b);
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
                jx9Var = this.U3;
                if (jx9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                jn0Var = (jn0) w50.g(1, arrayList);
                if (jn0Var != null) {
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
                jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                }
                post(new sx9(this, jn0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean V1(jn0 jn0Var, jn0 jn0Var2, int i) {
        if (F3(jn0Var.b)) {
            TL_iv.PageBlock pageBlock = jn0Var2.b;
            ArrayList arrayList = jn0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(jn0Var2);
                if (L1 instanceof q2a) {
                    jw9 editText = ((q2a) L1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = o24.n(q2a.z(jn0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, H3(jn0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        q2a.b(jn0Var.b, editText.getText());
                        jn0Var2.b = jn0Var.b;
                        jn0Var2.c = jn0Var.c;
                        jn0Var2.d = jn0Var.d;
                        jn0Var2.e = jn0Var.e;
                        jn0Var2.f = jn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(jn0Var.k);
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

    public final jn0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof q2a) {
                q2a q2aVar = (q2a) childAt;
                if (q2aVar.getEditText().isFocused() || (q2aVar.l() && q2aVar.h.isFocused())) {
                    return q2aVar.getRow();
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
            jn0 jn0Var = (jn0) arrayList.get(i3);
            if (C3(jn0Var)) {
                i2++;
            } else if (jn0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void V4(View view) {
        qo9 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        iy9 iy9Var = this.y3;
        if (iy9Var.w()) {
            iy9Var.e(false);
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
        jx9 jx9Var;
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.d();
        }
        jn0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (indexOf >= 0 && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = tv9.a();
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
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && V2.g == null && q2a.y(pageBlock2).isEmpty()) {
                V2.b = pageBlock;
                this.n4 = V2;
                if (q3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(V2) + 1;
                    if (indexOf2 >= arrayList.size() || J3(((jn0) arrayList.get(indexOf2)).b)) {
                        jn0 jn0Var = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            jn0Var.k.addAll(V2.k);
                        }
                        arrayList.add(indexOf2, jn0Var);
                        V2 = jn0Var;
                    } else {
                        V2 = (jn0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.h();
                }
                post(new qx9(this, V2, b));
            }
        }
        jn0 jn0Var2 = new jn0(pageBlock, 0, 0);
        if (z) {
            jn0Var2.k.addAll(V2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, jn0Var2);
        } else {
            arrayList.add(jn0Var2);
        }
        V2 = jn0Var2;
        this.n4 = V2;
        if (q3(pageBlock)) {
        }
        this.j3.O(false);
        jx9Var = this.U3;
        if (jx9Var != null) {
        }
        post(new qx9(this, V2, b));
    }

    public final d2a W2() {
        View findFocus = findFocus();
        if (findFocus instanceof jw9) {
            return Z2((jw9) findFocus);
        }
        return null;
    }

    public final void W4(jn0 jn0Var, ed7 ed7Var, f17 f17Var) {
        yz9 yz9Var = (yz9) this.k4.remove(ed7Var);
        if (yz9Var != null) {
            yz9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        tz9 tz9Var = (tz9) identityHashMap.remove(ed7Var);
        if (tz9Var != null) {
            tz9Var.a();
        }
        ed7Var.a = (byte) 1;
        ed7Var.f = 0.0f;
        tz9 tz9Var2 = new tz9(this.q3, f17Var, new sg8((Object) this, (Object) ed7Var, (Object) jn0Var, (byte) 6));
        identityHashMap.put(ed7Var, tz9Var2);
        if (tz9Var2.f || tz9Var2.h || tz9Var2.n) {
            return;
        }
        tz9Var2.f = true;
        int i = f17Var.F;
        int i2 = f17Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(f17Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        die dieVar = null;
        r8 = null;
        ArrayList arrayList = null;
        dieVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = f17Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            die dieVar2 = new die();
            dieVar2.a = 0L;
            dieVar2.d = 0.0f;
            long j = 3000;
            dieVar2.b = Math.min(3000L, f17Var.t);
            while (true) {
                long j2 = dieVar2.b;
                if (j2 <= 0) {
                    dieVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    dieVar2.b = j2 << 1;
                }
            }
            dieVar2.e = j;
            dieVar2.f = 1;
            dieVar2.g = 0;
            dieVar2.o = f17Var.I;
            dieVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            dieVar2.r = j;
            dieVar2.n = 30;
            dieVar2.w = j;
            dieVar2.B = f17Var.o;
            String str = f17Var.k;
            if (str != null) {
                dieVar2.C = str;
                ArrayList arrayList2 = f17Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = f17Var.q;
                }
                dieVar2.H = arrayList;
            } else {
                dieVar2.C = f17Var.j;
                dieVar2.H = f17Var.p;
            }
            dieVar2.J = true;
            x07 x07Var = f17Var.A;
            if (x07Var != null) {
                int i5 = x07Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * x07Var.e);
                i2 = (int) (i2 * x07Var.f);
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
                i7 = dd9.e(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = dd9.e(i8, 16.0f, 1) << 4;
            }
            dieVar2.k = i7;
            dieVar2.h = i7;
            dieVar2.l = i8;
            dieVar2.i = i8;
            dieVar2.m = -1;
            dieVar2.u = true;
            dieVar2.c = 0L;
            dieVar = dieVar2;
        }
        tz9Var2.d = dieVar;
        if (dieVar == null || !dieVar.b()) {
            tz9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(gk4.B(4), "rich_anim_" + pwa.p() + ".mp4").getAbsolutePath();
        tz9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        hh7 hh7Var = new hh7(tz9Var2.a, tL_message, null, false, false);
        tz9Var2.c = hh7Var;
        hh7Var.r0 = tz9Var2.d;
        q28 f3 = q28.f(tz9Var2.a);
        f3.a(tz9Var2, q28.c2);
        f3.a(tz9Var2, q28.d2);
        f3.a(tz9Var2, q28.e2);
        MediaController.x().e0(tz9Var2.c, false, false, false);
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
            for (ed7 ed7Var : W3((jn0) this.w3.get(i2))) {
                if (ed7Var != null && (document2 = ed7Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        j6c j6cVar = this.v3;
        if (j6cVar != null && (arrayList = j6cVar.documents) != null) {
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
        HashMap hashMap = sz9.a;
        synchronized (sz9.class) {
            document = j != 0 ? (TLRPC.Document) sz9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void X4(jn0 jn0Var, ed7 ed7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        yz9 yz9Var = (yz9) identityHashMap.remove(ed7Var);
        if (yz9Var != null) {
            yz9Var.b();
        }
        yz9 yz9Var2 = new yz9(this.q3, str, z, i, i2, i3, new hy9(this, ed7Var, jn0Var));
        identityHashMap.put(ed7Var, yz9Var2);
        yz9Var2.d();
    }

    public final void Y1(jn0 jn0Var, f17 f17Var) {
        uy9 uy9Var;
        if (jn0Var == null || !I3(jn0Var.b)) {
            return;
        }
        String str = f17Var.h;
        if (str == null) {
            str = f17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        ed7 Z3 = Z3(f17Var, str2);
        boolean c = tz9.c(f17Var);
        TL_iv.PageBlock pageblockvideo = (f17Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (G3(jn0Var.b)) {
            l3(jn0Var.b).add(pageblockvideo);
            ArrayList arrayList = jn0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                jn0Var.h = arrayList;
            }
            arrayList.add(Z3);
        } else {
            ed7 ed7Var = jn0Var.g;
            if (ed7Var == null || ed7Var.a == 0) {
                jn0Var.b = pageblockvideo;
                jn0Var.g = Z3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = jn0Var.b.caption;
                pv9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(jn0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                jn0Var.h = arrayList3;
                arrayList3.add(jn0Var.g);
                jn0Var.h.add(Z3);
                jn0Var.g = null;
                jn0Var.b = pageblockcollage;
            }
        }
        this.j3.O(false);
        x4(jn0Var);
        if (c) {
            W4(jn0Var, Z3, f17Var);
            uy9Var = this;
        } else {
            uy9Var = this;
            uy9Var.X4(jn0Var, Z3, str2, f17Var.b, f17Var.F, f17Var.G, f17Var.E);
        }
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        uy9Var.s3.onContentChanged();
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (!jn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    jn0 jn0Var2 = (jn0) arrayList.get(i5);
                    if (C3(jn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) jn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (jn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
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

    public final Editable Y4(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        return L1 instanceof q2a ? ((q2a) L1).getEditText().getText() : q2a.z(jn0Var.b);
    }

    public final void Z1(j6c j6cVar) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (j6cVar == null || (arrayList = j6cVar.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        j6c j6cVar2 = this.v3;
        if (j6cVar2 == null) {
            this.v3 = j6cVar;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = j6cVar.photos;
            if (arrayList2 != null) {
                j6cVar2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = j6cVar.documents;
            if (arrayList3 != null) {
                this.v3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        b3(arrayList4, j6cVar.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            F4((jn0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        jn0 V2 = V2();
        if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && q2a.y(pageBlock).isEmpty()) {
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
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        sy9 sy9Var = this.s3;
        if (sy9Var != null) {
            sy9Var.onContentChanged();
        }
    }

    public final jw9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (L4 instanceof d2a) {
            return ((d2a) L4).m(i2);
        }
        return null;
    }

    public final jn0 a2(jn0 jn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        jn0 jn0Var2 = (jn0) arrayList.get(i2);
        if (jn0Var2.t != 0) {
            return jn0Var2;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof q2a) {
                q2a q2aVar = (q2a) childAt;
                q2aVar.f.L();
                q2aVar.h.L();
            } else if (childAt instanceof qv9) {
                ((qv9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof xv9) {
                ((xv9) childAt).getEditText().L();
            }
        }
    }

    public final jn0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (!jn0Var.i) {
                if (jn0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return jn0Var;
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
        kce kceVar;
        String str;
        d2a d2aVar;
        hld model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        jx9 jx9Var;
        int i6 = i2;
        int i7 = i4;
        jn0 J4 = J4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        jn0 jn0Var = (jn0) arrayList.get(indexOf);
        jn0 jn0Var2 = (jn0) arrayList.get(indexOf2);
        iy9 iy9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && C3(jn0Var)) {
            View L1 = L1(jn0Var);
            if (!(L1 instanceof xv9) || !(jn0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            jw9 editText = ((xv9) L1).getEditText();
            jx9 jx9Var2 = this.U3;
            if (jx9Var2 != null) {
                jx9Var2.d();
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
            int y = dd9.y(i6, i7, length4, 0);
            spannableStringBuilder.replace(y, dd9.w(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) jn0Var.b).title = s2a.f(spannableStringBuilder);
            int length5 = sb2.length() + y;
            iy9Var.e(false);
            jx9 jx9Var3 = this.U3;
            if (jx9Var3 != null) {
                jx9Var3.h();
            }
            post(new xx9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            kceVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                jx9 jx9Var4 = this.U3;
                if (jx9Var4 != null) {
                    jx9Var4.d();
                }
                TL_iv.PageBlock pageBlock = jn0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = jn0Var2.b instanceof TL_iv.pageBlockTable;
                sy9 sy9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = iy9Var.q0;
                        int i13 = iy9Var.t0;
                        View L12 = L1(jn0Var);
                        if ((L12 instanceof d2a) && (model = (d2aVar = (d2a) L12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = jn0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    jx9 jx9Var5 = this.U3;
                                    if (jx9Var5 != null) {
                                        jx9Var5.d();
                                    }
                                    String l = s2a.l(pageblocktable.title);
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
                                    jw9 titleEditText = d2aVar.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    iy9Var.e(false);
                                    jx9 jx9Var6 = this.U3;
                                    if (jx9Var6 != null) {
                                        jx9Var6.h();
                                    }
                                    sy9Var.onContentChanged();
                                    post(new xx9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    jx9 jx9Var7 = this.U3;
                                    if (jx9Var7 != null) {
                                        jx9Var7.d();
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
                                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) arrayList2.get(i15);
                                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) arrayList2.get(i16);
                                    if (i15 == i16) {
                                        String g = hld.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        hld.c(pagetablecell, str3);
                                        g2a m = d2aVar.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = hld.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        hld.c(pagetablecell, concat);
                                        g2a m2 = d2aVar.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            hld.c(pagetablecell3, "");
                                            g2a m3 = d2aVar.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = hld.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        hld.c(pagetablecell2, substring);
                                        g2a m4 = d2aVar.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    iy9Var.e(false);
                                    jx9 jx9Var8 = this.U3;
                                    if (jx9Var8 != null) {
                                        jx9Var8.h();
                                    }
                                    post(new q79((Object) d2aVar, (Object) pagetablecell, i19, (byte) 8));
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
                    boolean q32 = q3(jn0Var2.b);
                    if (q3) {
                        if (q32 && indexOf == indexOf2) {
                            View L13 = L1(jn0Var);
                            if (L13 instanceof qv9) {
                                qv9 qv9Var = (qv9) L13;
                                jw9 captionEditText = qv9Var.getCaptionEditText();
                                jx9 jx9Var9 = this.U3;
                                if (jx9Var9 != null) {
                                    jx9Var9.d();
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
                                int y2 = dd9.y(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(y2, dd9.w(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                qv9Var.b();
                                int length8 = sb8.length() + y2;
                                iy9Var.e(false);
                                jx9 jx9Var10 = this.U3;
                                if (jx9Var10 != null) {
                                    jx9Var10.h();
                                }
                                post(new xx9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!q32) {
                        if (indexOf == indexOf2 && q2a.n(jn0Var.b) && iy9Var.q0 == i11 && iy9Var.t0 == i11) {
                            View L14 = L1(jn0Var);
                            if (L14 instanceof q2a) {
                                q2a q2aVar = (q2a) L14;
                                jw9 authorEditText = q2aVar.getAuthorEditText();
                                jx9 jx9Var11 = this.U3;
                                if (jx9Var11 != null) {
                                    jx9Var11.d();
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
                                int y3 = dd9.y(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(y3, dd9.w(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                q2aVar.v();
                                int length10 = sb10.length() + y3;
                                iy9Var.e(false);
                                jx9 jx9Var12 = this.U3;
                                if (jx9Var12 != null) {
                                    jx9Var12.h();
                                }
                                sy9Var.onContentChanged();
                                post(new xx9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = q2a.z(jn0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : q2a.z(jn0Var2.b);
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
                            q2a.b(jn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            q2a.b(jn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = jn0Var.c;
                                int i25 = jn0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new jn0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            q2a.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = jn0Var.c;
                            int i27 = jn0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new jn0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        C4();
                        jn0 jn0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (jn0) arrayList.get(indexOf);
                        byte b2 = 0;
                        iy9Var.e(false);
                        kceVar.O(false);
                        jx9 jx9Var13 = this.U3;
                        if (jx9Var13 != null) {
                            jx9Var13.h();
                        }
                        post(new sx9(this, jn0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((jn0) arrayList.get(i10)).i || C3((jn0) arrayList.get(i10))) {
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
        jn0 jn0Var4 = (jn0) arrayList.get(indexOf);
        jn0 jn0Var5 = (jn0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || C3(jn0Var4) || jn0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || C3(jn0Var5) || jn0Var5.i) ? z ? 1 : 0 : false;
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
        jx9 jx9Var14 = this.U3;
        if (jx9Var14 != null) {
            jx9Var14.d();
        }
        if (!z8) {
            String y4 = q2a.y(jn0Var4.b);
            String substring2 = y4.substring(0, Math.max(0, Math.min(i6, y4.length())));
            if (!z9) {
                String y5 = q2a.y(jn0Var5.b);
                str = y5.substring(Math.max(0, Math.min(i7, y5.length())));
            }
            q2a.c(jn0Var4.b, substring2 + sb12 + str);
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
                jn0Var4 = new jn0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), jn0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    jn0Var4 = new jn0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(jn0Var4);
                    length3 = r6;
                }
                C4();
                iy9Var.e(r6);
                kceVar.O(r6);
                jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.h();
                }
                post(new sx9(this, jn0Var4, length3, (byte) 3));
                return z;
            }
            String y6 = q2a.y(jn0Var5.b);
            q2a.c(jn0Var5.b, sb12.concat(y6.substring(Math.max(0, Math.min(i7, y6.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            jn0Var4 = jn0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        C4();
        iy9Var.e(r6);
        kceVar.O(r6);
        jx9Var = this.U3;
        if (jx9Var != null) {
        }
        post(new sx9(this, jn0Var4, length3, (byte) 3));
        return z;
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (!jn0Var.k.isEmpty() && q2a.n(jn0Var.b)) {
                long a = tv9.a();
                TL_iv.RichText i2 = q2a.i(jn0Var.b);
                if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                    this.x3.put(Long.valueOf(a), i2);
                }
                jn0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = jn0Var.b.text;
                jn0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void c2() {
        q2a q2aVar;
        jn0 jn0Var;
        n2a n2aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof q2a) && (jn0Var = (q2aVar = (q2a) childAt).y) != null && (n2aVar = q2aVar.H) != null) {
                q2aVar.d(jn0Var, n2aVar, q2aVar.I);
            }
        }
    }

    public final void c4(jn0 jn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf < 0) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        jn0Var2.k.addAll(jn0Var.k);
        arrayList.add(indexOf + 1, jn0Var2);
        C4();
        this.j3.O(false);
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        post(new qx9(this, jn0Var2, (byte) 24));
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
                jx9 jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.d();
                }
                if (M3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        jn0 jn0Var = (jn0) arrayList.get(i3);
                        boolean z = jn0Var.i;
                        ArrayList arrayList2 = jn0Var.k;
                        if (!z && !C3(jn0Var)) {
                            if (q2a.n(jn0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = jn0Var.b.text;
                                jn0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                jl4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = tv9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        jn0 jn0Var2 = (jn0) arrayList.get(i4);
                        boolean z2 = jn0Var2.i;
                        ArrayList arrayList3 = jn0Var2.k;
                        if (!z2 && !C3(jn0Var2)) {
                            if (q2a.n(jn0Var2.b)) {
                                long a2 = tv9.a();
                                TL_iv.RichText i5 = q2a.i(jn0Var2.b);
                                if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                    this.x3.put(Long.valueOf(a2), i5);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = jn0Var2.b.text;
                                jn0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                C2();
                b4();
                C4();
                iy9 iy9Var = this.y3;
                boolean z3 = iy9Var != null && iy9Var.w();
                jn0 jn0Var3 = (jn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                jn0 jn0Var4 = (jn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                jx9 jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                if (z3) {
                    post(new dg9((Object) this, (Object) jn0Var3, (Object) jn0Var4, (byte) 8));
                } else {
                    post(new qx9(this, jn0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        iy9 iy9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            jn0 jn0Var = (jn0) this.Y3.get(U3[0]);
            if (U3[0] == U32[0] || max == max2) {
                View L1 = L1(jn0Var);
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    q2aVar.A();
                    jw9 editText = q2aVar.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(U3[1], length), Math.min(U32[1], length));
                }
            } else {
                View L12 = L1(jn0Var);
                View L13 = L1(this.Y3.get(U32[0]));
                if ((L12 instanceof q2a) && (L13 instanceof q2a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        iy9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        iy9Var.W(i3, q2a.y(((jn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    q2a q2aVar2 = (q2a) L12;
                    int length2 = q2aVar2.getEditText().length();
                    if (U3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!iy9Var.i0(q2aVar2, 0, U3[1], length2)) {
                        q2aVar2.A();
                        return true;
                    }
                    iy9Var.a0(0, U32[1], (q2a) L13);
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
        uy9 uy9Var;
        int i4;
        int i5;
        uy9 uy9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            jn0 jn0Var = (jn0) arrayList2.get(i6);
            boolean z3 = jn0Var.i;
            ArrayList arrayList3 = jn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    jn0 jn0Var2 = (jn0) arrayList2.get(i7);
                    if (jn0Var2.k.size() <= i3 || ((Long) jn0Var2.k.get(i3)).longValue() != longValue) {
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
            } else if (C3(jn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = jn0Var.c;
                if (i8 <= 0) {
                    O2(jn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    uy9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (jn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        uy9Var = this;
                    } else {
                        z2 = false;
                        uy9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = uy9Var.o2(i6, i8, i4, i5, z2, iArr);
                    uy9Var2 = uy9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = uy9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) w50.g(1, arrayList))) {
                jl4.v(1, arrayList);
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
    public final boolean d4(jn0 jn0Var, boolean z) {
        int i;
        boolean z2;
        jw9 editText;
        Editable text;
        int i2;
        jx9 jx9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            ArrayList arrayList2 = jn0Var.k;
            byte b = 1;
            if (H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                g5(jn0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = jn0Var.c;
            byte b2 = 2;
            int i4 = -1;
            kce kceVar = this.j3;
            if (i3 > 0) {
                jx9 jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                    jx9Var2.d();
                }
                View L1 = L1(jn0Var);
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    if (q2aVar.getEditText().isFocused()) {
                        i4 = q2aVar.getEditText().getSelectionEnd();
                    }
                }
                y2(indexOf);
                C4();
                if (!(findFocus() instanceof jw9)) {
                    kceVar.O(false);
                    jx9 jx9Var3 = this.U3;
                    if (jx9Var3 != null) {
                        jx9Var3.h();
                    }
                    post(new zx9(this, jn0Var, b));
                    return true;
                }
                c2();
                jx9 jx9Var4 = this.U3;
                if (jx9Var4 != null) {
                    jx9Var4.h();
                }
                if (i4 >= 0) {
                    post(new sx9(this, jn0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((jn0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            jn0 jn0Var2 = (jn0) arrayList.get(indexOf - 1);
                            if (jn0Var2.k.size() > size) {
                            }
                        }
                        jx9Var = this.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        C2();
                        C4();
                        if (findFocus() instanceof jw9) {
                            kceVar.O(false);
                            jx9 jx9Var5 = this.U3;
                            if (jx9Var5 != null) {
                                jx9Var5.h();
                            }
                            post(new zx9(this, jn0Var, b2));
                            return true;
                        }
                        l5();
                        jx9 jx9Var6 = this.U3;
                        if (jx9Var6 != null) {
                            jx9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((jn0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            jn0 jn0Var3 = (jn0) arrayList.get(i5);
                            if (jn0Var3.k.size() > size2) {
                            }
                        }
                    }
                    jx9Var = this.U3;
                    if (jx9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    C2();
                    C4();
                    if (findFocus() instanceof jw9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    jn0 jn0Var4 = (jn0) arrayList.get(i6);
                    if (jn0Var4.i && F3(jn0Var.b)) {
                        View L12 = L1(jn0Var);
                        if ((L12 instanceof q2a) && ((q2a) L12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                jn0 jn0Var5 = (jn0) arrayList.get(i8);
                                if (!jn0Var5.i) {
                                    if (C3(jn0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                jx9 jx9Var7 = this.U3;
                                if (jx9Var7 != null) {
                                    jx9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((jn0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, jn0Var);
                                jn0 jn0Var6 = (jn0) arrayList.get(indexOf - 2);
                                if (C3(jn0Var6) || jn0Var6.i || !V1(jn0Var6, jn0Var, i6)) {
                                    C4();
                                    l5();
                                }
                                jx9 jx9Var8 = this.U3;
                                if (jx9Var8 != null) {
                                    jx9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (C3(jn0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((jn0) arrayList.get(i2)).i && F3(jn0Var.b)) {
                        View L13 = L1(jn0Var);
                        if ((L13 instanceof q2a) && ((q2a) L13).getEditText().isFocused()) {
                            jx9 jx9Var9 = this.U3;
                            if (jx9Var9 != null) {
                                jx9Var9.d();
                            }
                            jw9 editText2 = ((q2a) L1(jn0Var)).getEditText();
                            CharSequence m = o24.m(s2a.r(((TL_iv.pageBlockDetails) jn0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            q2a.b(jn0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            C4();
                            l5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            jx9 jx9Var10 = this.U3;
                            if (jx9Var10 != null) {
                                jx9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (C3(jn0Var4) || jn0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (C3(jn0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((jn0) arrayList.get(i)).i)) {
                            return true;
                        }
                        jx9 jx9Var11 = this.U3;
                        if (jx9Var11 != null) {
                            jx9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        C4();
                        kceVar.O(false);
                        jx9 jx9Var12 = this.U3;
                        if (jx9Var12 != null) {
                            jx9Var12.h();
                        }
                        post(new zx9(this, jn0Var4, (byte) 3));
                        return true;
                    }
                    boolean J3 = J3(jn0Var4.b);
                    jx9 jx9Var13 = this.U3;
                    byte b3 = 4;
                    if (J3) {
                        if (jx9Var13 != null) {
                            jx9Var13.d();
                        }
                        arrayList.remove(i6);
                        C4();
                        if (!(findFocus() instanceof jw9)) {
                            kceVar.O(false);
                            jx9 jx9Var14 = this.U3;
                            if (jx9Var14 != null) {
                                jx9Var14.h();
                            }
                            post(new zx9(this, jn0Var, b3));
                            return true;
                        }
                        l5();
                        jx9 jx9Var15 = this.U3;
                        if (jx9Var15 != null) {
                            jx9Var15.h();
                            return true;
                        }
                    } else {
                        if (jx9Var13 != null) {
                            jx9Var13.d();
                        }
                        if (!V1(jn0Var4, jn0Var, indexOf)) {
                            View L14 = L1(jn0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(jn0Var);
                            if (!(L14 instanceof q2a) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = q2a.z(jn0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) q2a.z(jn0Var.b));
                                q2a.b(jn0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                C2();
                                C4();
                                kceVar.O(false);
                                jx9 jx9Var16 = this.U3;
                                if (jx9Var16 != null) {
                                    jx9Var16.h();
                                }
                                post(new sx9(this, jn0Var4, length2, (byte) 5));
                                return true;
                            }
                            q2a q2aVar2 = (q2a) L14;
                            jw9 editText3 = q2aVar2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = q2a.z(jn0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            q2a.b(jn0Var4.b, editText3.getText());
                            View L15 = L1(jn0Var);
                            if (!(L15 instanceof q2a) || (text = (editText = ((q2a) L15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            q2aVar2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean C2 = C2();
                            C4();
                            if (C2) {
                                kceVar.O(false);
                                jx9 jx9Var17 = this.U3;
                                if (jx9Var17 != null) {
                                    jx9Var17.h();
                                }
                                post(new sx9(this, jn0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            kceVar.T();
                            z4(indexOf);
                            zn9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            kceVar.s(indexOf2);
                            if ((jn0Var4.d > 0 || jn0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                kceVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new rx9(this, itemAnimator, (byte) 2));
                            jx9 jx9Var18 = this.U3;
                            if (jx9Var18 == null) {
                                return z2;
                            }
                            jx9Var18.h();
                            return z2;
                        }
                        jx9 jx9Var19 = this.U3;
                        if (jx9Var19 != null) {
                            jx9Var19.h();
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
    public final void d5(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        jn0 jn0Var2;
        jx9 jx9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0) {
            jx9 jx9Var2 = this.U3;
            if (jx9Var2 != null) {
                jx9Var2.d();
            }
            jn0Var.b = pageBlock;
            jn0Var.c = i;
            jn0Var.d = i2;
            jn0Var.e = z;
            jn0Var.f = z2;
            C4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || J3(((jn0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new jn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (J3(pageBlock)) {
                if (I3(pageBlock) && jn0Var.g == null) {
                    jn0Var.g = new ed7();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || J3(((jn0) arrayList.get(i4)).b)) {
                    jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, jn0Var2);
                } else {
                    jn0Var2 = (jn0) arrayList.get(i4);
                }
                if (jn0Var2 == jn0Var || z3 || J3(pageBlock) || !(findFocus() instanceof jw9)) {
                    this.j3.O(false);
                    jx9Var = this.U3;
                    if (jx9Var != null) {
                        jx9Var.h();
                    }
                    post(new qx9(this, jn0Var2, (byte) 17));
                }
                c2();
                jx9 jx9Var3 = this.U3;
                if (jx9Var3 != null) {
                    jx9Var3.h();
                }
                View L1 = L1(jn0Var);
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    q2aVar.A();
                    q2aVar.getEditText().setSelection(q2aVar.getEditText().length());
                    return;
                }
                return;
            }
            jn0Var2 = jn0Var;
            if (jn0Var2 == jn0Var) {
            }
            this.j3.O(false);
            jx9Var = this.U3;
            if (jx9Var != null) {
            }
            post(new qx9(this, jn0Var2, (byte) 17));
        }
    }

    @Override // qce, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        jn0 jn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        jn0 jn0Var2;
        jn0 jn0Var3;
        float f;
        jn0 jn0Var4;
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
                jn0 jn0Var5 = (U < 0 || U >= arrayList.size()) ? null : (jn0) arrayList.get(U);
                if (jn0Var5 != null) {
                    ArrayList arrayList3 = jn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    nr9 nr9Var = new nr9(this);
                    this.B4 = nr9Var;
                    nr9Var.a(null, null, null, this.r3, 1);
                    e4h.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    jn0 jn0Var6 = null;
                    jn0 jn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            jn0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (jn0) arrayList.get(U2);
                            if (jn0Var != null) {
                                ArrayList arrayList4 = jn0Var.k;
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
                            jn0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            jn0Var2 = jn0Var6;
                            jn0Var3 = jn0Var7;
                            f = f3;
                        } else {
                            int u4 = u4(i6, jn0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, jn0Var7, false);
                            if (f4 - f2 <= an.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = an.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = an.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int z3 = cz6.z(16.0f, getWidth(), M);
                                if (z3 - M2 > an.M(8.0f)) {
                                    float floor = (float) Math.floor(pwa.U0 / 3.0f);
                                    RectF rectF = an.P;
                                    rectF.set(M2, u4 + f2, z3, f4 - u42);
                                    jn0Var2 = jn0Var6;
                                    jn0Var3 = jn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            jn0Var2 = jn0Var6;
                            jn0Var3 = jn0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            jn0Var7 = jn0Var3;
                            f3 = f;
                            jn0Var4 = jn0Var2;
                        } else {
                            if (z2) {
                                jn0Var4 = jn0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                jn0Var4 = jn0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (jn0Var == null || jn0Var != this.d4) {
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
                            jn0Var7 = jn0Var;
                        }
                        i7++;
                        jn0Var6 = jn0Var4;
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
            jn0 jn0Var = (jn0) arrayList6.get(i6);
            ArrayList arrayList7 = jn0Var.j;
            ArrayList arrayList8 = jn0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (jn0Var.i) {
                if (!arrayList.isEmpty()) {
                    jl4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new tv9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((tv9) arrayList.get(i9));
                }
                int max = Math.max(i5, jn0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = jn0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(tv9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !J3(jn0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(jn0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new tv9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new tv9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (C3(jn0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) jn0Var.b).open;
                    tv9.a();
                    arrayList.add(new tv9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (q2a.n(jn0Var.b)) {
                    tv9.a();
                    arrayList7.add(new tv9());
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
    public final boolean e4(jn0 jn0Var, boolean z) {
        int i;
        jx9 jx9Var;
        int indexOf = this.w3.indexOf(jn0Var);
        if (indexOf >= 0) {
            View L1 = L1(jn0Var);
            if (L1 instanceof q2a) {
                q2a q2aVar = (q2a) L1;
                if (q2aVar.getEditText().isFocused()) {
                    i = q2aVar.getEditText().getSelectionEnd();
                    jx9Var = this.U3;
                    if (jx9Var != null) {
                        jx9Var.d();
                    }
                    if (v3(indexOf, z, false)) {
                        C4();
                        if (findFocus() instanceof jw9) {
                            c2();
                        } else {
                            this.j3.O(false);
                        }
                        jx9 jx9Var2 = this.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new sx9(this, jn0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            jx9Var = this.U3;
            if (jx9Var != null) {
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
        d2a d2aVar;
        int[] n5;
        int[] n52;
        ArrayList arrayList;
        boolean z;
        int length;
        qv9 qv9Var;
        q2a q2aVar;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        iy9 iy9Var = this.y3;
        boolean w = iy9Var.w();
        SparseIntArray sparseIntArray = iy9Var.y0;
        ptb ptbVar = iy9Var.m0;
        god godVar = null;
        if (w) {
            int i = iy9Var.p0;
            if (i == iy9Var.s0) {
                View L4 = L4(i);
                if ((L4 instanceof d2a) && (((n5 = n5((d2aVar = (d2a) L4))) == null || iy9Var.q0 != 0 || iy9Var.r0 != 0 || iy9Var.t0 != n5[0] || iy9Var.u0 != n5[1]) && (n52 = n5(d2aVar)) != null)) {
                    int i2 = n52[0];
                    int i3 = n52[1];
                    ArrayList arrayList2 = iy9Var.A0;
                    int c0 = iy9Var.c0(d2aVar);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        iy9Var.W = d2aVar;
                        iy9Var.s0 = c0;
                        iy9Var.p0 = c0;
                        iy9Var.q0 = 0;
                        iy9Var.t0 = i2;
                        iy9Var.r0 = 0;
                        iy9Var.u0 = i3;
                        iy9Var.u = 0;
                        iy9Var.v = i3;
                        iy9Var.B0 = c0;
                        iy9Var.D0 = 0;
                        iy9Var.C0 = 0;
                        iy9Var.g0(d2aVar, c0);
                        arrayList2.clear();
                        d2aVar.g(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            iy9Var.a = ((rod) arrayList2.get(0)).getX();
                            iy9Var.b = ((rod) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            iy9Var.a = ((rod) arrayList2.get(0)).getX();
                            iy9Var.b = ((rod) arrayList2.get(0)).getY();
                        }
                        sod sodVar = iy9Var.C;
                        if (sodVar != null) {
                            sodVar.setVisibility(0);
                        }
                        iy9Var.S();
                        iy9Var.v();
                        iy9Var.t();
                        an.r(ptbVar);
                        an.h3(ptbVar);
                        r7h r7hVar = iy9Var.D;
                        if (r7hVar != null) {
                            r7hVar.a(true);
                        }
                        d2aVar.invalidate();
                        return true;
                    }
                }
            }
        } else {
            jw9 U2 = U2();
            if (U2 != 0 && U2.getText() != null && (length = U2.getText().length()) > 0) {
                d2a Z2 = Z2(U2);
                if (Z2 != null) {
                    if (U2 == Z2.getTitleEditText()) {
                        l = 0;
                    } else {
                        g2a q = Z2.q(U2);
                        l = q != null ? Z2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = iy9Var.i0(Z2, l, 0, length);
                    }
                } else {
                    if (!(U2 instanceof qv9)) {
                        ViewParent parent = U2.getParent();
                        while (true) {
                            if (parent == null) {
                                qv9Var = null;
                                break;
                            }
                            if (parent instanceof qv9) {
                                qv9Var = (qv9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        qv9Var = (qv9) U2;
                    }
                    if (qv9Var instanceof god) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = iy9Var.i0((god) qv9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = U2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                q2aVar = null;
                                break;
                            }
                            if (parent2 instanceof q2a) {
                                q2aVar = (q2a) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (q2aVar != null) {
                            int i4 = U2 == q2aVar.getAuthorEditText() ? 1 : 0;
                            U2.setSelection(U2.getSelectionEnd());
                            z = iy9Var.i0(q2aVar, i4, 0, length);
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
            jn0 jn0Var = (jn0) arrayList.get(i5);
            long j = jn0Var.t;
            if (j != 0) {
                iy9Var.W(i5, s2a.l((TL_iv.RichText) this.x3.get(Long.valueOf(j))));
            } else {
                iy9Var.W(i5, q2a.y(jn0Var.b));
                if (q2a.n(jn0Var.b)) {
                    String l2 = s2a.l(q2a.i(jn0Var.b));
                    if (!l2.isEmpty()) {
                        iy9Var.w0.put(65536 + i5, hod.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        jn0 jn0Var2 = (jn0) arrayList.get(size);
        String l3 = (jn0Var2.t == 0 && q2a.n(jn0Var2.b)) ? s2a.l(q2a.i(jn0Var2.b)) : "";
        if (l3.isEmpty()) {
            iy9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (iy9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= iy9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = iy9Var.F.getChildAt(i6);
                    if (childAt instanceof god) {
                        god godVar2 = (god) childAt;
                        if (iy9Var.c0(godVar2) == size) {
                            godVar = godVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            iy9Var.W = godVar;
            iy9Var.u = 0;
            iy9Var.v = length2;
            iy9Var.p0 = 0;
            iy9Var.s0 = size;
            iy9Var.q0 = 0;
            iy9Var.t0 = 1;
            iy9Var.r0 = 0;
            iy9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            iy9Var.B0 = 0;
            iy9Var.D0 = 0;
            iy9Var.C0 = 0;
            sod sodVar2 = iy9Var.C;
            if (sodVar2 != null) {
                sodVar2.setVisibility(0);
            }
            iy9Var.S();
            iy9Var.v();
            iy9Var.t();
            an.r(ptbVar);
            an.h3(ptbVar);
            r7h r7hVar2 = iy9Var.D;
            if (r7hVar2 != null) {
                r7hVar2.a(true);
            }
        }
        return true;
    }

    public final void f2(hh7 hh7Var) {
        TLRPC.Document I0;
        if (hh7Var == null || (I0 = hh7Var.I0()) == null) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        jn0 jn0Var = new jn0(pageblockaudio, 0, 0);
        ed7 ed7Var = new ed7();
        jn0Var.g = ed7Var;
        ed7Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            TLRPC.Message message = hh7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ed7 ed7Var2 = jn0Var.g;
            ed7Var2.i = I0;
            ed7Var2.e = str;
            ed7Var2.a = (byte) 1;
            ed7Var2.f = 0.0f;
        } else {
            ed7Var.h = I0;
            ed7Var.i = I0;
            ed7Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        z3(jn0Var);
        if (z) {
            ed7 ed7Var3 = jn0Var.g;
            String str2 = ed7Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            yz9 yz9Var = (yz9) identityHashMap.remove(ed7Var3);
            if (yz9Var != null) {
                yz9Var.b();
            }
            yz9 yz9Var2 = new yz9(this.q3, str2, I0, new gy9(this, ed7Var3, jn0Var));
            identityHashMap.put(ed7Var3, yz9Var2);
            yz9Var2.d();
        }
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean f3() {
        ArrayList arrayList = this.w3;
        jn0 jn0Var = arrayList.isEmpty() ? null : (jn0) w50.g(1, arrayList);
        if (jn0Var != null && !J3(jn0Var.b) && !jn0Var.i && !C3(jn0Var) && !P2(jn0Var.b)) {
            if (!(L1(jn0Var) instanceof q2a)) {
                return false;
            }
            j3(jn0Var);
            return true;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(jn0Var2);
        this.j3.O(false);
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        post(new qx9(this, jn0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.h();
        }
        this.s3.O();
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
        g2a m;
        int lineForVertical3;
        if (view != 0) {
            iy9 iy9Var = this.y3;
            if (!iy9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof q2a) {
                    q2a q2aVar = (q2a) view;
                    jw9 jw9Var = q2aVar.h;
                    jw9 jw9Var2 = q2aVar.f;
                    LinearLayout linearLayout = q2aVar.b;
                    if (q2a.x(jw9Var2, jw9Var2.getLeft() + linearLayout.getLeft(), jw9Var2.getTop() + linearLayout.getTop(), left, top) || (jw9Var.getVisibility() == 0 && q2a.x(jw9Var, jw9Var.getLeft(), jw9Var.getTop(), left, top))) {
                        iy9Var.j0(q2aVar, left, top);
                        iy9Var.k0();
                        return true;
                    }
                } else if (view instanceof d2a) {
                    d2a d2aVar = (d2a) view;
                    c2a c2aVar = d2aVar.x;
                    yy9 yy9Var = d2aVar.s;
                    f2a f2aVar = d2aVar.w;
                    TL_iv.pageTableCell o = d2aVar.o(left, top);
                    if (o != null && (m = f2aVar.m(o)) != null) {
                        jw9 jw9Var3 = m.a;
                        int scrollX = yy9Var.getScrollX() + (((left - yy9Var.getLeft()) - c2aVar.getLeft()) - f2aVar.getLeft());
                        int top2 = ((top - yy9Var.getTop()) - c2aVar.getTop()) - f2aVar.getTop();
                        int left2 = (scrollX - m.getLeft()) - jw9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - jw9Var3.getTop();
                        Layout layout = jw9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - jw9Var3.getPaddingTop();
                            int paddingLeft = left2 - jw9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    jw9 jw9Var4 = d2aVar.r;
                    Layout layout2 = jw9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (jw9Var4.getPaddingLeft() + jw9Var4.getLeft());
                        int paddingTop2 = top - (jw9Var4.getPaddingTop() + jw9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof qv9) {
                    if (((qv9) view).a(left, top)) {
                        iy9Var.j0(view, left, top);
                        iy9Var.k0();
                        return true;
                    }
                } else if (view instanceof xv9) {
                    xv9 xv9Var = (xv9) view;
                    jw9 jw9Var5 = xv9Var.d;
                    Layout layout3 = jw9Var5.getLayout();
                    if (layout3 != null && jw9Var5.length() != 0) {
                        int paddingLeft3 = left - (jw9Var5.getPaddingLeft() + jw9Var5.getLeft());
                        int paddingTop3 = top - (jw9Var5.getPaddingTop() + jw9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = an.M(24.0f);
                            int max = Math.max(0, (jw9Var5.getWidth() - jw9Var5.getPaddingLeft()) - jw9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                iy9Var.j0(xv9Var, left, top);
                                iy9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof nz9) {
                    nz9 nz9Var = (nz9) view;
                    if (nz9Var.x != null) {
                        int[] iArr = new int[4];
                        nz9Var.j(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            iy9Var.j0(view, left, top);
                            iy9Var.k0();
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
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = name;
            tL_document.attributes.add(tL_documentAttributeFilename);
            h2(tL_document, str);
        }
    }

    public final void g3(jn0 jn0Var, boolean z) {
        View L1 = L1(jn0Var);
        if (!(L1 instanceof v1a)) {
            h3(jn0Var, z);
            return;
        }
        jw9 jw9Var = ((v1a) L1).r;
        jw9Var.P();
        jw9Var.setSelection(z ? jw9Var.length() : 0);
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
        jw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        iy9 iy9Var = this.y3;
        if (Q3) {
            int i = iy9Var.p0;
            int i2 = iy9Var.q0;
            if (i2 != iy9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = dd9.y(iy9Var.r0, iy9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = dd9.w(iy9Var.r0, iy9Var.u0, length5, 0))) {
                return;
            }
            jx9 jx9Var = this.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            if (s2a.h(Z4.getText(), y5, w5)) {
                s2a.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                jx9 jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                y4();
            }
            Z4.Y1 = y5;
            Z4.Z1 = w5;
            Z4.D();
            return;
        }
        if (D3()) {
            int i3 = iy9Var.p0;
            jw9 N2 = N2(i3);
            if (N2 == null || (y4 = dd9.y(iy9Var.r0, iy9Var.u0, (length4 = N2.length()), 0)) >= (w4 = dd9.w(iy9Var.r0, iy9Var.u0, length4, 0))) {
                return;
            }
            jx9 jx9Var3 = this.U3;
            if (jx9Var3 != null) {
                jx9Var3.d();
            }
            if (s2a.h(N2.getText(), y4, w4)) {
                s2a.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                jx9 jx9Var4 = this.U3;
                if (jx9Var4 != null) {
                    jx9Var4.h();
                }
                y4();
            }
            N2.Y1 = y4;
            N2.Z1 = w4;
            N2.D();
            return;
        }
        if (B3()) {
            int i4 = iy9Var.p0;
            jw9 x2 = x2(i4);
            if (x2 == null || (y3 = dd9.y(iy9Var.r0, iy9Var.u0, (length3 = x2.length()), 0)) >= (w3 = dd9.w(iy9Var.r0, iy9Var.u0, length3, 0))) {
                return;
            }
            jx9 jx9Var5 = this.U3;
            if (jx9Var5 != null) {
                jx9Var5.d();
            }
            if (s2a.h(x2.getText(), y3, w3)) {
                s2a.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                jx9 jx9Var6 = this.U3;
                if (jx9Var6 != null) {
                    jx9Var6.h();
                }
                y4();
            }
            x2.Y1 = y3;
            x2.Z1 = w3;
            x2.D();
            return;
        }
        if (L3()) {
            int i5 = iy9Var.p0;
            jw9 t4 = t4(i5);
            if (t4 == null || (y2 = dd9.y(iy9Var.r0, iy9Var.u0, (length2 = t4.length()), 0)) >= (w2 = dd9.w(iy9Var.r0, iy9Var.u0, length2, 0))) {
                return;
            }
            jx9 jx9Var7 = this.U3;
            if (jx9Var7 != null) {
                jx9Var7.d();
            }
            if (s2a.h(t4.getText(), y2, w2)) {
                s2a.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                jx9 jx9Var8 = this.U3;
                if (jx9Var8 != null) {
                    jx9Var8.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t4.D();
            return;
        }
        q2a R4 = R4();
        if (R4 == null || (y = dd9.y(iy9Var.r0, iy9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd9.w(iy9Var.r0, iy9Var.u0, length, 0))) {
            return;
        }
        jx9 jx9Var9 = this.U3;
        if (jx9Var9 != null) {
            jx9Var9.d();
        }
        if (s2a.h(R4.getEditText().getText(), y, w)) {
            s2a.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            jx9 jx9Var10 = this.U3;
            if (jx9Var10 != null) {
                jx9Var10.h();
            }
            y4();
        }
        jw9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        R4.getEditText().D();
    }

    public final void g5(jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(jn0Var2) < 0 || C3(jn0Var2) || jn0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = jn0Var2.b;
        if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
            q2a z22 = z2(arrayList.indexOf(jn0Var2));
            q2a.b(pageBlock, z22 != null ? z22.getEditText().getText() : q2a.z(jn0Var2.b));
            TL_iv.RichText i3 = q2a.i(jn0Var2.b);
            if (i3 != null && q2a.i(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                }
            }
        }
        d5(jn0Var2, pageBlock, i, i2, z, z2);
    }

    public jw9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof jw9) {
            return (jw9) findFocus;
        }
        return null;
    }

    public jz9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public hod getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            jx9 jx9Var = this.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            jn0 jn0Var = new jn0(pageblockdocument, 0, 0);
            ed7 ed7Var = new ed7();
            jn0Var.g = ed7Var;
            ed7Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                ed7Var.h = document;
                ed7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !wr1.t(str)) {
                    return;
                }
                ed7 ed7Var2 = jn0Var.g;
                ed7Var2.h = document;
                ed7Var2.e = str;
                ed7Var2.a = (byte) 1;
                ed7Var2.f = 0.0f;
            }
            z3(jn0Var);
            if (z) {
                ed7 ed7Var3 = jn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                yz9 yz9Var = (yz9) identityHashMap.remove(ed7Var3);
                if (yz9Var != null) {
                    yz9Var.b();
                }
                yz9 yz9Var2 = new yz9(this.q3, str, document, new fy9(this, ed7Var3, jn0Var, str));
                identityHashMap.put(ed7Var3, yz9Var2);
                yz9Var2.d();
            }
            jx9 jx9Var2 = this.U3;
            if (jx9Var2 != null) {
                jx9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(jn0 jn0Var, boolean z) {
        View L1 = L1(jn0Var);
        if (!(L1 instanceof d2a)) {
            if (z && (L1 instanceof q2a)) {
                q2a q2aVar = (q2a) L1;
                if (q2aVar.l()) {
                    q2aVar.f();
                    return;
                }
            }
            jw9 X3 = X3(L1);
            if (X3 == null) {
                i3(jn0Var);
                return;
            }
            X3.P();
            if (z) {
                X3.setSelection(X3.length());
                return;
            }
            return;
        }
        d2a d2aVar = (d2a) L1;
        jw9 jw9Var = d2aVar.r;
        hld hldVar = d2aVar.J;
        if (hldVar != null) {
            if (!z) {
                jw9Var.P();
                jw9Var.setSelection(0);
            } else {
                if (hldVar.g.isEmpty()) {
                    return;
                }
                g2a m = d2aVar.w.m((TL_iv.pageTableCell) w50.g(1, d2aVar.J.g));
                if (m != null) {
                    jw9 jw9Var2 = m.a;
                    jw9Var2.P();
                    jw9Var2.setSelection(jw9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h4(int i) {
        jx9 jx9Var;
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
        jx9 jx9Var2;
        int i4;
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w()) {
            return;
        }
        boolean Q3 = Q3();
        sy9 sy9Var = this.s3;
        int i5 = 0;
        if (Q3) {
            int i6 = iy9Var.p0;
            int i7 = iy9Var.q0;
            int i8 = iy9Var.t0;
            int i9 = iy9Var.r0;
            int i10 = iy9Var.u0;
            boolean P3 = P3(i, i6, i7, i9, i8, i10);
            int B2 = !P3 ? B2(i) : 0;
            jx9 jx9Var3 = this.U3;
            if (jx9Var3 != null) {
                jx9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                jw9 Z4 = Z4(i6, i11);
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
            if (z2 && (jx9Var2 = this.U3) != null) {
                jx9Var2.h();
            }
            sy9Var.O();
            if (z2) {
                y4();
                return;
            }
            return;
        }
        if (D3()) {
            int i15 = iy9Var.p0;
            jw9 N2 = N2(i15);
            if (N2 == null || (y3 = dd9.y(iy9Var.r0, iy9Var.u0, (length3 = N2.length()), 0)) >= (w3 = dd9.w(iy9Var.r0, iy9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (N2.c(y3, w3) & i) == 0;
            jx9 jx9Var4 = this.U3;
            if (jx9Var4 != null) {
                jx9Var4.d();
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
            jx9 jx9Var5 = this.U3;
            if (jx9Var5 != null) {
                jx9Var5.h();
            }
            sy9Var.O();
            y4();
            return;
        }
        if (B3()) {
            int i16 = iy9Var.p0;
            jw9 x2 = x2(i16);
            if (x2 == null || (y2 = dd9.y(iy9Var.r0, iy9Var.u0, (length2 = x2.length()), 0)) >= (w2 = dd9.w(iy9Var.r0, iy9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (x2.c(y2, w2) & i) == 0;
            int B23 = z4 ? B2(i) : 0;
            jx9 jx9Var6 = this.U3;
            if (jx9Var6 != null) {
                jx9Var6.d();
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
            jx9 jx9Var7 = this.U3;
            if (jx9Var7 != null) {
                jx9Var7.h();
            }
            sy9Var.O();
            y4();
            return;
        }
        boolean L3 = L3();
        int i17 = iy9Var.p0;
        if (L3) {
            jw9 t4 = t4(i17);
            if (t4 == null || (y = dd9.y(iy9Var.r0, iy9Var.u0, (length = t4.length()), 0)) >= (w = dd9.w(iy9Var.r0, iy9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (t4.c(y, w) & i) == 0;
            int B24 = z5 ? B2(i) : 0;
            jx9 jx9Var8 = this.U3;
            if (jx9Var8 != null) {
                jx9Var8.d();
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
            jx9 jx9Var9 = this.U3;
            if (jx9Var9 != null) {
                jx9Var9.h();
            }
            sy9Var.O();
            y4();
            return;
        }
        int i18 = iy9Var.s0;
        int i19 = iy9Var.r0;
        int i20 = iy9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean O3 = O3(i21, i17, i19, i18, i20);
        boolean z6 = !O3;
        int B25 = !O3 ? B2(i21) : 0;
        jx9 jx9Var10 = this.U3;
        if (jx9Var10 != null) {
            jx9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            jn0 J4 = J4(i22);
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
                        q2a z22 = z2(i22);
                        if (z22 != null) {
                            zu4 styleDelegate = z22.getStyleDelegate();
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
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(q2a.z(J4.b));
                            if (O3 || B25 == 0) {
                                i2 = B25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = B25;
                                i3 = max3;
                                s2a.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            s2a.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            q2a.b(J4.b, spannableStringBuilder);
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
        if (z8 && (jx9Var = this.U3) != null) {
            jx9Var.h();
        }
        sy9Var.O();
        if (z8) {
            y4();
        }
    }

    public final void h5(jn0 jn0Var, TL_iv.PageBlock pageBlock) {
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null) {
            return;
        }
        g5(jn0Var2, pageBlock, jn0Var2.c, jn0Var2.d, jn0Var2.e, jn0Var2.f);
    }

    public final void i2(Uri uri) {
        if (uri != null) {
            jn0 jn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                lk4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new ee5(this, uri, startsWith, str2, i, jn0Var));
        }
    }

    public final void i3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof q2a) {
            ((q2a) L1).A();
        } else if (L1 instanceof xv9) {
            ((xv9) L1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(View view) {
        uy9 uy9Var;
        jw9 editText;
        jw9 jw9Var;
        ty9 ty9Var = null;
        if (p2()) {
            boolean Q3 = Q3();
            iy9 iy9Var = this.y3;
            if (Q3) {
                int i = iy9Var.p0;
                int i2 = iy9Var.q0;
                if (i2 == iy9Var.t0) {
                    editText = Z4(i, i2);
                    jw9Var = editText;
                    if (jw9Var != null) {
                        int length = jw9Var.length();
                        uy9Var = this;
                        ty9Var = new ty9(uy9Var, jw9Var, dd9.y(iy9Var.r0, iy9Var.u0, length, 0), dd9.w(iy9Var.r0, iy9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(iy9Var.p0);
                } else if (B3()) {
                    editText = x2(iy9Var.p0);
                } else if (L3()) {
                    editText = t4(iy9Var.p0);
                } else {
                    q2a R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                jw9Var = editText;
                if (jw9Var != null) {
                }
            }
            if (ty9Var == null) {
                uy9Var.t3(false);
                uy9Var.s3.l0(ty9Var, view);
                return;
            }
            return;
        }
        uy9Var = this;
        if (ty9Var == null) {
        }
    }

    public final void i5(jn0 jn0Var, int i) {
        if (jn0Var == null) {
            jn0Var = j5();
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(jn0Var2, jn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, jn0Var2.c);
        int max2 = i == 2 ? Math.max(1, jn0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = jn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        g5(jn0Var2, pageBlock, max, max2, z, z && jn0Var2.f);
    }

    public final void j2(f17 f17Var) {
        uy9 uy9Var;
        String str = f17Var.h;
        if (str == null) {
            str = f17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        boolean c = tz9.c(f17Var);
        jn0 jn0Var = new jn0((f17Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        jn0Var.g = Z3(f17Var, str2);
        z3(jn0Var);
        ed7 ed7Var = jn0Var.g;
        if (c) {
            W4(jn0Var, ed7Var, f17Var);
            uy9Var = this;
        } else {
            uy9Var = this;
            uy9Var.X4(jn0Var, ed7Var, str2, f17Var.b, f17Var.F, f17Var.G, f17Var.E);
        }
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        uy9Var.s3.onContentChanged();
    }

    public final void j3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof q2a) {
            q2a q2aVar = (q2a) L1;
            q2aVar.A();
            jw9 editText = q2aVar.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (L1 instanceof xv9) {
            xv9 xv9Var = (xv9) L1;
            xv9Var.d.P();
            jw9 editText2 = xv9Var.getEditText();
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
        jw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        sy9 sy9Var = this.s3;
        iy9 iy9Var = this.y3;
        if (Q3) {
            int i = iy9Var.p0;
            int i2 = iy9Var.q0;
            if (i2 != iy9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = dd9.y(iy9Var.r0, iy9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = dd9.w(iy9Var.r0, iy9Var.u0, length5, 0))) {
                return;
            }
            boolean h = s2a.h(Z4.getText(), y5, w5);
            jx9 jx9Var = this.U3;
            if (h) {
                if (jx9Var != null) {
                    jx9Var.d();
                }
                s2a.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                jx9 jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                sy9Var.O();
                y4();
                return;
            }
            if (jx9Var != null) {
                jx9Var.d();
            }
            if (s2a.g(Z4.getText(), y5, w5)) {
                s2a.m(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                jx9 jx9Var3 = this.U3;
                if (jx9Var3 != null) {
                    jx9Var3.h();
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
            int i3 = iy9Var.p0;
            jw9 N2 = N2(i3);
            if (N2 == null || (y4 = dd9.y(iy9Var.r0, iy9Var.u0, (length4 = N2.length()), 0)) >= (w4 = dd9.w(iy9Var.r0, iy9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = s2a.h(N2.getText(), y4, w4);
            jx9 jx9Var4 = this.U3;
            if (h2) {
                if (jx9Var4 != null) {
                    jx9Var4.d();
                }
                s2a.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                jx9 jx9Var5 = this.U3;
                if (jx9Var5 != null) {
                    jx9Var5.h();
                }
                sy9Var.O();
                y4();
                return;
            }
            if (jx9Var4 != null) {
                jx9Var4.d();
            }
            if (s2a.g(N2.getText(), y4, w4)) {
                s2a.m(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                jx9 jx9Var6 = this.U3;
                if (jx9Var6 != null) {
                    jx9Var6.h();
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
            int i4 = iy9Var.p0;
            jw9 x2 = x2(i4);
            if (x2 == null || (y3 = dd9.y(iy9Var.r0, iy9Var.u0, (length3 = x2.length()), 0)) >= (w3 = dd9.w(iy9Var.r0, iy9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = s2a.h(x2.getText(), y3, w3);
            jx9 jx9Var7 = this.U3;
            if (h3) {
                if (jx9Var7 != null) {
                    jx9Var7.d();
                }
                s2a.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                jx9 jx9Var8 = this.U3;
                if (jx9Var8 != null) {
                    jx9Var8.h();
                }
                sy9Var.O();
                y4();
                return;
            }
            if (jx9Var7 != null) {
                jx9Var7.d();
            }
            if (s2a.g(x2.getText(), y3, w3)) {
                s2a.m(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                jx9 jx9Var9 = this.U3;
                if (jx9Var9 != null) {
                    jx9Var9.h();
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
            int i5 = iy9Var.p0;
            jw9 t4 = t4(i5);
            if (t4 == null || (y2 = dd9.y(iy9Var.r0, iy9Var.u0, (length2 = t4.length()), 0)) >= (w2 = dd9.w(iy9Var.r0, iy9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = s2a.h(t4.getText(), y2, w2);
            jx9 jx9Var10 = this.U3;
            if (h4) {
                if (jx9Var10 != null) {
                    jx9Var10.d();
                }
                s2a.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                jx9 jx9Var11 = this.U3;
                if (jx9Var11 != null) {
                    jx9Var11.h();
                }
                sy9Var.O();
                y4();
                return;
            }
            if (jx9Var10 != null) {
                jx9Var10.d();
            }
            if (s2a.g(t4.getText(), y2, w2)) {
                s2a.m(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                jx9 jx9Var12 = this.U3;
                if (jx9Var12 != null) {
                    jx9Var12.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t3(false);
            P4(t4);
            return;
        }
        q2a R4 = R4();
        if (R4 == null || (y = dd9.y(iy9Var.r0, iy9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd9.w(iy9Var.r0, iy9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = s2a.h(R4.getEditText().getText(), y, w);
        jx9 jx9Var13 = this.U3;
        if (h5) {
            if (jx9Var13 != null) {
                jx9Var13.d();
            }
            s2a.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            jx9 jx9Var14 = this.U3;
            if (jx9Var14 != null) {
                jx9Var14.h();
            }
            sy9Var.O();
            y4();
            return;
        }
        if (jx9Var13 != null) {
            jx9Var13.d();
        }
        if (s2a.g(R4.getEditText().getText(), y, w)) {
            s2a.m(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            jx9 jx9Var15 = this.U3;
            if (jx9Var15 != null) {
                jx9Var15.h();
            }
            y4();
        }
        jw9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        t3(false);
        P4(R4.getEditText());
    }

    public final jn0 j5() {
        iy9 iy9Var;
        int i;
        jn0 V2 = V2();
        return (V2 == null && (iy9Var = this.y3) != null && iy9Var.w() && (i = iy9Var.p0) == iy9Var.s0) ? J4(i) : V2;
    }

    public final void k2(d2a d2aVar) {
        d2a d2aVar2 = this.t4;
        if (d2aVar2 != null && d2aVar2 != d2aVar) {
            LinkedHashSet linkedHashSet = d2aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                d2aVar2.w.invalidate();
                d2aVar2.v();
            }
        }
        this.t4 = d2aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        d2aVar.setCellSelectionListener(this.x4);
        iy9 iy9Var = this.y3;
        if (iy9Var != null && iy9Var.w()) {
            iy9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof q2a) {
            q2a q2aVar = (q2a) L1;
            q2aVar.A();
            q2aVar.getEditText().setSelection(0);
        } else if (L1 instanceof xv9) {
            xv9 xv9Var = (xv9) L1;
            xv9Var.d.P();
            xv9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        jw9 editText;
        Runnable mx9Var;
        int length;
        final int y;
        final int w;
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (Q3()) {
            int i = iy9Var.p0;
            int i2 = iy9Var.q0;
            if (i2 != iy9Var.t0) {
                return;
            }
            editText = Z4(i, i2);
            mx9Var = new tx9(this, i, i2, (byte) 1);
        } else if (D3()) {
            int i3 = iy9Var.p0;
            editText = N2(i3);
            mx9Var = new lx9(this, i3, b2);
        } else if (B3()) {
            int i4 = iy9Var.p0;
            editText = x2(i4);
            mx9Var = new lx9(this, i4, b);
        } else if (L3()) {
            int i5 = iy9Var.p0;
            editText = t4(i5);
            mx9Var = new lx9(this, i5, (byte) 2);
        } else {
            q2a R4 = R4();
            if (R4 == null) {
                return;
            }
            editText = R4.getEditText();
            mx9Var = new mx9(R4, b2);
        }
        final jw9 jw9Var = editText;
        final Runnable runnable = mx9Var;
        if (jw9Var == null || (y = dd9.y(iy9Var.r0, iy9Var.u0, (length = jw9Var.length()), 0)) > (w = dd9.w(iy9Var.r0, iy9Var.u0, length, 0))) {
            return;
        }
        Editable text = jw9Var.getText();
        int i6 = ry6.h;
        String str = null;
        if (text != null) {
            ry6[] ry6VarArr = (ry6[]) text.getSpans(y, w, ry6.class);
            if (ry6VarArr.length > 0) {
                str = ry6VarArr[0].a;
            }
        }
        if (str == null) {
            str = jw9Var.getText().subSequence(y, w).toString();
        }
        final float M = an.M(pwa.S0 + 4);
        int i7 = fqd.A6;
        bqd bqdVar = this.r3;
        final int u0 = fqd.u0(i7, bqdVar);
        hb2.p0(getContext(), str, new ege() { // from class: yx9
            @Override // ege
            public final void a(Object obj) {
                ry6 a;
                String str2 = (String) obj;
                uy9 uy9Var = uy9.this;
                uy9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = ry6.a(str2, u0, M)) == null) {
                    return;
                }
                jx9 jx9Var = uy9Var.U3;
                if (jx9Var != null) {
                    jx9Var.d();
                }
                iy9 iy9Var2 = uy9Var.y3;
                if (iy9Var2 != null) {
                    iy9Var2.e(false);
                }
                jw9 jw9Var2 = jw9Var;
                jw9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = jw9Var2.getText();
                int max = Math.max(0, Math.min(y, text2.length()));
                text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                runnable.run();
                jx9 jx9Var2 = uy9Var.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                uy9Var.s3.onContentChanged();
                int min = Math.min(max + 1, jw9Var2.length());
                jw9Var2.P();
                uy9Var.post(new xx9(jw9Var2, min, (byte) 3));
            }
        }, bqdVar);
    }

    public final void k5(float f, float f2) {
        TL_iv.pageTableCell o;
        d2a d2aVar = this.t4;
        if (!this.M3 || d2aVar == null || this.I3 != d2aVar || (o = d2aVar.o((int) ((f - d2aVar.getLeft()) - getLeft()), (int) ((f2 - d2aVar.getTop()) - getTop()))) == null || o == this.P3) {
            return;
        }
        this.P3 = o;
        d2aVar.y(this.O3, o);
    }

    public final ly9 l2() {
        int i;
        int i2;
        iy9 iy9Var = this.y3;
        if (iy9Var == null || !iy9Var.w() || L3()) {
            return null;
        }
        jn0 J4 = J4(iy9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(iy9Var.s0));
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
            jn0 jn0Var = (jn0) arrayList.get(i3);
            if (jn0Var.i || C3(jn0Var)) {
                return null;
            }
        }
        return new ly9(this, i, i2, iy9Var.r0, iy9Var.u0);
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
        uy9 uy9Var;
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
            iy9 iy9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    G4 = G4(bz9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    uy9Var = this;
                }
                if (!G4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    uy9Var = this;
                    try {
                        if (uy9Var.U4(arrayList.indexOf(J4(iy9Var.p0)), arrayList.indexOf(J4(iy9Var.s0)), iy9Var.r0, iy9Var.u0, G4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            uy9Var.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        lk4.g(e, true);
                        coerceToText = itemAt.coerceToText(uy9Var.getContext());
                        if (coerceToText == null) {
                        }
                        uy9Var.b2(iy9Var.p0, iy9Var.r0, iy9Var.s0, iy9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(uy9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    uy9Var.b2(iy9Var.p0, iy9Var.r0, iy9Var.s0, iy9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            uy9Var = this;
            coerceToText = itemAt.coerceToText(uy9Var.getContext());
            if (coerceToText == null) {
            }
            uy9Var.b2(iy9Var.p0, iy9Var.r0, iy9Var.s0, iy9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        iy9 iy9Var2 = this.y3;
        if (!isEmpty) {
        }
        uy9Var = this;
        coerceToText = itemAt.coerceToText(uy9Var.getContext());
        if (coerceToText == null) {
        }
        uy9Var.b2(iy9Var2.p0, iy9Var2.r0, iy9Var2.s0, iy9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void l5() {
        q2a q2aVar;
        jn0 jn0Var;
        n2a n2aVar;
        zn9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof q2a) && (jn0Var = (q2aVar = (q2a) childAt).y) != null && (n2aVar = q2aVar.H) != null) {
                q2aVar.d(jn0Var, n2aVar, q2aVar.I);
            }
        }
        post(new rx9(this, itemAnimator, b));
    }

    public final int m2(int i) {
        jw9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        q2a z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        jn0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return q2a.y(J4.b).length();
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
        d2a Z2;
        int i2;
        d2a d2aVar;
        v1a v1aVar;
        jn0 jn0Var;
        int indexOf;
        boolean z2;
        int i3;
        jw9 X3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        q2a q2aVar;
        jn0 a4;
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
        jn0 V2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        jx9 jx9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        iy9 iy9Var = this.y3;
        boolean w = iy9Var.w();
        if (isCtrlPressed && !isAltPressed && (jx9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    jx9Var.k();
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
            iy9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = iy9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                o5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = iy9Var.q();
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
            if (L1 instanceof q2a) {
                q2a q2aVar2 = (q2a) L1;
                jw9 editText = q2aVar2.getEditText();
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
                                    jn0 jn0Var2 = (jn0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        iy9Var.W(i22, q2a.y(((jn0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (iy9Var.i0(q2aVar2, 0, max, length2)) {
                                                KeyEvent.Callback L12 = L1(jn0Var2);
                                                if (L12 instanceof god) {
                                                    iy9Var.a0(0, 0, (god) L12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new qx9(this, jn0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (iy9Var.i0(q2aVar2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback L13 = L1(jn0Var2);
                                            if (L13 instanceof god) {
                                                iy9Var.a0(0, L13 instanceof q2a ? ((q2a) L13).getEditText().length() : 0, (god) L13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new qx9(this, jn0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && A3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = iy9Var.B0;
                                        int i26 = iy9Var.D0;
                                        int i27 = iy9Var.C0;
                                        int i28 = iy9Var.p0;
                                        int i29 = iy9Var.q0;
                                        int i30 = iy9Var.r0;
                                        int i31 = iy9Var.s0;
                                        int i32 = iy9Var.t0;
                                        int i33 = iy9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View L4 = L4(i28);
                                        if (L4 != null) {
                                            if (L4 instanceof d2a) {
                                                d2a d2aVar2 = (d2a) L4;
                                                hld model = d2aVar2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        jw9 m = d2aVar2.m(i34);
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
                                                                            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) arrayList3.get(i35);
                                                                            int b3 = model.b(pagetablecell);
                                                                            int a = model.a(pagetablecell);
                                                                            int i36 = b3 - 1;
                                                                            if (i36 >= 0) {
                                                                                i14 = arrayList3.indexOf(model.d[i36][Math.min(a, model.c - 1)]);
                                                                                if (i14 < 0) {
                                                                                    i15 = i14 + 1;
                                                                                    jw9 m2 = d2aVar2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = d2aVar2.getTitleEditText().length();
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
                                                                                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) arrayList3.get(i38);
                                                                                int b4 = model.b(pagetablecell2);
                                                                                int a2 = model.a(pagetablecell2);
                                                                                i18 = 1;
                                                                                int max2 = Math.max(1, hld.o(pagetablecell2)) + b4;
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
                                                                            jw9 m3 = d2aVar2.m(i40);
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
                                                if (L4 instanceof q2a) {
                                                    Layout layout7 = ((q2a) L4).getEditText().getLayout();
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
                                                    if ((L4 instanceof bw9) || (L4 instanceof rz9) || (L4 instanceof fv9) || (L4 instanceof lz9) || (L4 instanceof nz9)) {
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
                                                if (L42 instanceof god) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = iy9Var.a0(i12, i10, (god) L42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new pp2(this, i11, i12, i10, (byte) 2));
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
                                        this.A3 = z6 ? iy9Var.s0 : iy9Var.p0;
                                        this.B3 = z6 ? iy9Var.u0 : iy9Var.r0;
                                        this.C3 = z6 ? iy9Var.t0 : iy9Var.q0;
                                        iy9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!iy9Var.Z() && !e5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof d2a) {
                                                        d2aVar = (d2a) childAt;
                                                        if (!d2aVar.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    d2aVar = null;
                                                }
                                            }
                                            kce kceVar = this.j3;
                                            if (d2aVar == null) {
                                                int indexOf3 = arrayList.indexOf(d2aVar.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!d2aVar.t()) {
                                                            int Y2 = Y2(indexOf3 + 1, 1);
                                                            if (Y2 < 0) {
                                                                jn0 jn0Var3 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(jn0Var3);
                                                                kceVar.O(false);
                                                                post(new qx9(this, jn0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new qx9(this, (jn0) arrayList.get(Y2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int Y22 = Y2(indexOf3 - 1, -1);
                                                        if (Y22 >= 0) {
                                                            post(new qx9(this, (jn0) arrayList.get(Y22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof v1a) {
                                                            v1aVar = (v1a) childAt2;
                                                            if (!v1aVar.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        v1aVar = null;
                                                    }
                                                }
                                                if (v1aVar != null) {
                                                    jw9 jw9Var = v1aVar.r;
                                                    int indexOf4 = this.A4.indexOf(v1aVar.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = jw9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(jw9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            jn0 a42 = a4(indexOf4 + i5, i5);
                                                            if (a42 == null) {
                                                                jn0 jn0Var4 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(jn0Var4);
                                                                kceVar.O(false);
                                                                post(new qx9(this, jn0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new qx9(this, a42, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (a4 = a4(indexOf4 - 1, -1)) != null) {
                                                            post(new qx9(this, a4, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof q2a) {
                                                                q2aVar = (q2a) childAt3;
                                                                if (q2aVar.getEditText().isFocused() || (q2aVar.l() && q2aVar.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof qv9) {
                                                                qv9 qv9Var = (qv9) childAt3;
                                                                if (qv9Var.getCaptionEditText().isFocused()) {
                                                                    jn0Var = qv9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof xv9) {
                                                                    xv9 xv9Var = (xv9) childAt3;
                                                                    if (xv9Var.getEditText().isFocused()) {
                                                                        jn0Var = xv9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            jn0Var = null;
                                                        }
                                                    }
                                                    jn0Var = q2aVar.getRow();
                                                    if (jn0Var != null && (indexOf = arrayList.indexOf(jn0Var)) >= 0) {
                                                        View L14 = L1(jn0Var);
                                                        boolean z8 = L14 instanceof q2a;
                                                        if (z8) {
                                                            final q2a q2aVar3 = (q2a) L14;
                                                            jw9 jw9Var2 = q2aVar3.f;
                                                            jw9 jw9Var3 = q2aVar3.h;
                                                            if (q2aVar3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!jw9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = q2aVar3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = jw9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(jw9Var2.getSelectionEnd(), jw9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (jw9Var3.getVisibility() != 0) {
                                                                            jw9Var3.setVisibility(i4);
                                                                            q2aVar3.requestLayout();
                                                                        }
                                                                        jw9Var3.P();
                                                                        final byte b5 = 1;
                                                                        jw9Var3.post(new Runnable() { // from class: h2a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                q2a q2aVar4 = q2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        jw9 jw9Var4 = q2aVar4.f;
                                                                                        Layout layout11 = jw9Var4.getLayout();
                                                                                        int length5 = jw9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        jw9Var4.setSelection(Math.max(0, Math.min(length5, jw9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        jw9 jw9Var5 = q2aVar4.h;
                                                                                        Layout layout12 = jw9Var5.getLayout();
                                                                                        int length6 = jw9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        jw9Var5.setSelection(Math.max(0, Math.min(length6, jw9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (jw9Var3.isFocused() && ((layout2 = q2aVar3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(q2aVar3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = jw9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(jw9Var3.getSelectionEnd(), jw9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        jw9Var2.P();
                                                                        jw9Var2.post(new Runnable() { // from class: h2a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                q2a q2aVar4 = q2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        jw9 jw9Var4 = q2aVar4.f;
                                                                                        Layout layout112 = jw9Var4.getLayout();
                                                                                        int length5 = jw9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        jw9Var4.setSelection(Math.max(0, Math.min(length5, jw9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        jw9 jw9Var5 = q2aVar4.h;
                                                                                        Layout layout12 = jw9Var5.getLayout();
                                                                                        int length6 = jw9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        jw9Var5.setSelection(Math.max(0, Math.min(length6, jw9Var5.length())));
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
                                                                    q2a q2aVar4 = (q2a) L14;
                                                                    X3 = (q2aVar4.l() && q2aVar4.h.isFocused()) ? q2aVar4.getAuthorEditText() : q2aVar4.getEditText();
                                                                }
                                                                if (X3 != null && (layout = X3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(X3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            jn0 a22 = a2(jn0Var, -1);
                                                                            if (a22 != null) {
                                                                                post(new qx9(this, a22, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int Y23 = Y2(i3 - 1, -1);
                                                                                if (Y23 >= 0) {
                                                                                    post(new qx9(this, (jn0) arrayList.get(Y23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        jn0 a23 = a2(jn0Var, 1);
                                                                        if (a23 != null) {
                                                                            post(new qx9(this, a23, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int Y24 = Y2(i3 + 1, 1);
                                                                            if (Y24 < 0) {
                                                                                jn0 jn0Var5 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(jn0Var5);
                                                                                kceVar.O(false);
                                                                                post(new qx9(this, jn0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new qx9(this, (jn0) arrayList.get(Y24), (byte) 11));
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
                                            if (findFocus instanceof jw9) {
                                                if ((Z2 = Z2((r3 = (jw9) findFocus))) != null) {
                                                    if (findFocus != Z2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = iy9Var.p0;
                                            int i47 = iy9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    jn0 J4 = J4(i46);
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
                                    jn0 jn0Var22 = (jn0) arrayList2.get(i21);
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
                                        kce kceVar2 = this.j3;
                                        if (d2aVar == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof jw9) && (Z2 = Z2((r3 = (jw9) findFocus))) != null) {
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
        if (L4 instanceof qv9) {
            ((qv9) L4).b();
        }
    }

    public final void m5(jn0 jn0Var, String str) {
        jn0 jn0Var2;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                jx9 jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.d();
                }
                pageblockpreformatted.language = str;
                q2a z2 = z2(this.w3.indexOf(jn0Var));
                if (z2 != null && (jn0Var2 = z2.y) != null) {
                    z2.J(jn0Var2.b, true);
                    z2.L = null;
                    z2.B();
                }
                jx9 jx9Var2 = this.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
            }
        }
    }

    public final j6c n2() {
        if (!p3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> e3 = e3();
        if (e3.isEmpty()) {
            return null;
        }
        j6c j6cVar = new j6c();
        j6cVar.blocks = e3;
        j6cVar.photos = G2();
        j6cVar.documents = D2();
        return j6cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0427  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n3(MotionEvent motionEvent) {
        boolean z;
        jn0 row;
        int i;
        d2a d2aVar;
        int action = motionEvent.getAction();
        byte b = 2;
        iy9 iy9Var = this.y3;
        View view = null;
        if (action == 0) {
            this.G3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.H3 = y;
            this.K3 = false;
            this.L3 = false;
            int i2 = (int) this.G3;
            int top = ((int) y) - getTop();
            d2a d2aVar2 = this.t4;
            if (d2aVar2 == null) {
                d2aVar2 = W2();
            }
            if (d2aVar2 != null && d2aVar2.getParent() == this) {
                int left = i2 - d2aVar2.getLeft();
                int top2 = top - d2aVar2.getTop();
                if (d2aVar2.r(left, top2) >= 0 || d2aVar2.p(left, top2) >= 0) {
                    view = d2aVar2;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = iy9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) an.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) an.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && f5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        ptb ptbVar = iy9Var.m0;
                        if (!iy9Var.w()) {
                            return true;
                        }
                        iy9Var.i = false;
                        iy9Var.R = false;
                        iy9Var.k = false;
                        sod sodVar = iy9Var.C;
                        if (sodVar != null) {
                            sodVar.invalidate();
                        }
                        an.r(ptbVar);
                        an.h3(ptbVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable = this.J3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        ab2 ab2Var = new ab2(this, b);
                        this.J3 = ab2Var;
                        postDelayed(ab2Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
            }
            int i3 = 0;
            while (true) {
                if (i3 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (top >= childAt.getTop() && top < childAt.getBottom() && i2 >= childAt.getLeft() && i2 < childAt.getRight()) {
                    view = childAt;
                    break;
                }
                i3++;
            }
            this.I3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (iy9Var.w()) {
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
        } else {
            if (action == 1) {
                Runnable runnable2 = this.J3;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.J3 = null;
                }
                if (this.M3) {
                    k5(motionEvent.getX(), motionEvent.getY());
                    d2a d2aVar3 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = d2aVar3 != null && d2aVar3.getSelectedCells().size() > 1;
                    if (d2aVar3 != null && !d2aVar3.L.isEmpty()) {
                        Q4(d2aVar3);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof d2a) {
                        if (o3((d2a) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (d2aVar = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == d2aVar) {
                        d2a d2aVar4 = (d2a) view3;
                        TL_iv.pageTableCell o = d2aVar4.o((int) ((motionEvent.getX() - d2aVar4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - d2aVar4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                R2();
                            } else {
                                LinkedHashSet linkedHashSet = d2aVar4.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                d2aVar4.w.invalidate();
                                d2aVar4.v();
                            }
                        }
                    } else if (view3 != null) {
                        R2();
                    }
                }
                boolean z2 = this.K3;
                kce kceVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !iy9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int z3 = cz6.z(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y2 >= paddingTop && y2 <= z3) {
                            jn0 jn0Var = arrayList.isEmpty() ? null : (jn0) w50.g(1, arrayList);
                            if (jn0Var == null || !jn0Var.k.isEmpty() || J3(jn0Var.b) || jn0Var.i || C3(jn0Var) || P2(jn0Var.b)) {
                                jx9 jx9Var = this.U3;
                                if (jx9Var != null) {
                                    jx9Var.d();
                                }
                                jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(jn0Var2);
                                kceVar.O(false);
                                jx9 jx9Var2 = this.U3;
                                if (jx9Var2 != null) {
                                    jx9Var2.h();
                                }
                                post(new qx9(this, jn0Var2, (byte) 18));
                            } else {
                                j3(jn0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !iy9Var.w() && this.t4 == null) {
                    float x2 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (this.c4 && x2 >= getLeft() && x2 <= getRight()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= getChildCount()) {
                                i = Integer.MAX_VALUE;
                                break;
                            }
                            View childAt2 = getChildAt(i5);
                            if (RecyclerView.U(childAt2) == 0) {
                                i = childAt2.getTop() + getTop();
                                break;
                            }
                            i5++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y3 >= an.M(60.0f) + getTop() && y3 <= i) {
                                jn0 jn0Var3 = arrayList.isEmpty() ? null : (jn0) arrayList.get(0);
                                if (jn0Var3 == null || J3(jn0Var3.b) || jn0Var3.i || C3(jn0Var3) || P2(jn0Var3.b)) {
                                    jx9 jx9Var3 = this.U3;
                                    if (jx9Var3 != null) {
                                        jx9Var3.d();
                                    }
                                    jn0 jn0Var4 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, jn0Var4);
                                    kceVar.O(false);
                                    jx9 jx9Var4 = this.U3;
                                    if (jx9Var4 != null) {
                                        jx9Var4.h();
                                    }
                                    post(new qx9(this, jn0Var4, (byte) 15));
                                } else {
                                    k3(jn0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof nz9) && !iy9Var.w() && this.t4 == null && (row = ((nz9) this.I3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        hb2.p0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new qt9(this, pageblockmath, (byte) 4), this.r3);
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
                float y4 = motionEvent.getY() - this.H3;
                if ((y4 * y4) + (x3 * x3) > an.M(8.0f) * an.M(8.0f)) {
                    this.K3 = true;
                    Runnable runnable3 = this.J3;
                    if (runnable3 != null) {
                        removeCallbacks(runnable3);
                        this.J3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable4 = this.J3;
                if (runnable4 != null) {
                    removeCallbacks(runnable4);
                    this.J3 = null;
                }
                if (this.M3) {
                    R2();
                }
                this.I3 = null;
                this.L3 = false;
                return false;
            }
        }
        return false;
    }

    public final void n4(int i) {
        jn0 J4 = J4(i);
        jw9 N2 = N2(i);
        if (!C3(J4) || N2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) J4.b).title = s2a.f(N2.getText());
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        jn0 jn0Var;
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
            uy9 uy9Var = this;
            ArrayList arrayList2 = uy9Var.w3;
            jn0 jn0Var2 = (jn0) arrayList2.get(i9);
            if (jn0Var2.k.size() > i8 || (i5 = jn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((jn0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean J3 = J3(jn0Var2.b);
            if (J3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = jn0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(jn0Var2, arrayList3);
            }
            while (i11 < i7) {
                jn0 jn0Var3 = (jn0) arrayList2.get(i11);
                if (jn0Var3.k.size() > i8) {
                    break;
                }
                jn0Var = jn0Var2;
                int i12 = jn0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (jn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        uy9 uy9Var2 = uy9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = uy9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        uy9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        jn0Var2 = jn0Var;
                        arrayList3 = arrayList;
                    } else if (J3(jn0Var3.b)) {
                        O2(jn0Var3, arrayList3);
                        i11++;
                        jn0Var2 = jn0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            jn0Var = jn0Var2;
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
                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                    tL_pageListOrderedItemBlocks.num = wr1.o(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = jn0Var.e;
                    tL_pageListOrderedItemBlocks.checked = jn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = jn0Var.e;
                    tL_pageListItemBlocks.checked = jn0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = wr1.o(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = jn0Var.e;
                tL_pageListOrderedItemText.checked = jn0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = jn0Var.e;
                tL_pageListItemText.checked = jn0Var.f;
                pageblocklist.items.add(tL_pageListItemText);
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
    public final boolean o3(d2a d2aVar, int i, int i2) {
        hld hldVar;
        hld hldVar2;
        int r = d2aVar.r(i, i2);
        LinkedHashSet linkedHashSet = d2aVar.L;
        f2a f2aVar = d2aVar.w;
        if (r >= 0) {
            int r2 = (f2aVar.v() && r == f2aVar.k()) ? f2aVar.r() : r;
            if (d2aVar == this.t4 && (hldVar2 = d2aVar.J) != null && r >= 0 && r2 >= r && r2 < hldVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        hld hldVar3 = d2aVar.J;
                        if (i4 < hldVar3.c) {
                            if (!linkedHashSet.contains(hldVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                Q4(d2aVar);
                return true;
            }
            k2(d2aVar);
            hld hldVar4 = d2aVar.J;
            if (hldVar4 != null && r >= 0 && r2 >= r && r2 < hldVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        hld hldVar5 = d2aVar.J;
                        if (i6 < hldVar5.c) {
                            TL_iv.pageTableCell pagetablecell = hldVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                f2aVar.invalidate();
                d2aVar.v();
            }
            this.v4 = r;
            return true;
        }
        int p = d2aVar.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (f2aVar.u() && p == f2aVar.j()) ? f2aVar.q() : p;
        if (d2aVar == this.t4 && (hldVar = d2aVar.J) != null && p >= 0 && q >= p && q < hldVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    hld hldVar6 = d2aVar.J;
                    if (i8 < hldVar6.b) {
                        if (!linkedHashSet.contains(hldVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            Q4(d2aVar);
            return true;
        }
        k2(d2aVar);
        hld hldVar7 = d2aVar.J;
        if (hldVar7 != null && p >= 0 && q >= p && q < hldVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    hld hldVar8 = d2aVar.J;
                    if (i10 < hldVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = hldVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            f2aVar.invalidate();
            d2aVar.v();
        }
        this.w4 = p;
        return true;
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof q2a) {
            ((q2a) L4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        lk4.g(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007c, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #1 {Exception -> 0x0079, blocks: (B:15:0x005d, B:17:0x006d), top: B:14:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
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
        iy9 iy9Var = this.y3;
        jn0 J4 = J4(iy9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(iy9Var.s0));
        int i4 = iy9Var.r0;
        int i5 = iy9Var.u0;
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
                    wx7 wx7Var = new wx7((byte) 1);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    bz9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, wx7Var, false, 0, hashMap);
                    wx7Var.c(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        sz9.a(F2(i2, i7), E2(i2, i7));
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
                wx7 wx7Var2 = new wx7((byte) 1);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                bz9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, wx7Var2, false, 0, hashMap2);
                wx7Var2.c(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            lk4.g(e, z);
            return;
        }
        str = null;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.V3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (an.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new lx9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        jw9 editText;
        int length;
        int y;
        int w;
        Editable text;
        iy9 iy9Var = this.y3;
        if (iy9Var != null && iy9Var.w() && iy9Var.p0 == iy9Var.s0) {
            if (Q3()) {
                int i = iy9Var.p0;
                int i2 = iy9Var.q0;
                if (i2 == iy9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = dd9.y(iy9Var.r0, iy9Var.u0, (length = editText.length()), 0)) < (w = dd9.w(iy9Var.r0, iy9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (iz9 iz9Var : (iz9[]) text.getSpans(y, w, iz9.class)) {
                                if (text.getSpanStart(iz9Var) >= w || text.getSpanEnd(iz9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(iy9Var.p0);
                } else if (B3()) {
                    editText = x2(iy9Var.p0);
                } else if (L3()) {
                    editText = t4(iy9Var.p0);
                } else {
                    q2a R4 = R4();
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
            jn0 jn0Var = (jn0) arrayList.get(i);
            if (!q2a.y(jn0Var.b).isEmpty()) {
                break;
            }
            if (!I3(jn0Var.b)) {
                TL_iv.PageBlock pageBlock = jn0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (ed7 ed7Var : W3(jn0Var)) {
                if (ed7Var.b() || ed7Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = jn0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = jn0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = lz9.Q;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && a5((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = jn0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void p4(int i, int i2) {
        g2a m;
        View L4 = L4(i);
        if (L4 instanceof d2a) {
            d2a d2aVar = (d2a) L4;
            if (i2 == 0) {
                d2aVar.w();
                return;
            }
            TL_iv.pageTableCell h = d2aVar.h(i2);
            if (h == null || (m = d2aVar.getGrid().m(h)) == null) {
                return;
            }
            hld.d(h, m.a.getText());
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((jn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(jn0 jn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (jn0Var == null || (indexOf = (arrayList = this.w3).indexOf(jn0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        jn0 jn0Var2 = (jn0) arrayList.get(indexOf);
        if (jn0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = jn0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((jn0) arrayList.get(indexOf - 1)).c < jn0Var2.c) {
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
            Iterator it = W3((jn0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((ed7) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(jw9 jw9Var) {
        if (jw9Var == null) {
            return;
        }
        jw9Var.g2 = this.u3;
        jw9Var.setInlineButtonContext(this.q3);
        jw9Var.setInlineButtonClickListener(new vx9(this));
    }

    public final boolean s2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && J3(((jn0) arrayList.get(i)).b) && ((jn0) arrayList.get(i - 1)).c >= 1;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof q2a) {
                q2a q2aVar = (q2a) childAt;
                q2aVar.f.m();
                q2aVar.h.m();
            } else if (childAt instanceof d2a) {
                d2a d2aVar = (d2a) childAt;
                f2a f2aVar = d2aVar.w;
                d2aVar.r.m();
                for (int i2 = 0; i2 < f2aVar.getChildCount(); i2++) {
                    View childAt2 = f2aVar.getChildAt(i2);
                    if (childAt2 instanceof g2a) {
                        ((g2a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof qv9) {
                ((qv9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof xv9) {
                ((xv9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof q2a) || (layout = ((q2a) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(hh7 hh7Var) {
        this.t3 = hh7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, a0a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((jn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((jn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        iy9 iy9Var = this.y3;
        if (iy9Var != null) {
            if (z) {
                iy9Var.e(false);
            } else {
                an.r(iy9Var.m0);
                iy9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final jw9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof q2a) {
            return ((q2a) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(jn0 jn0Var) {
        ArrayList arrayList;
        int indexOf;
        return jn0Var != null && (indexOf = (arrayList = this.w3).indexOf(jn0Var)) >= 0 && jn0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((jn0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean u3(int i) {
        return ((jn0) this.w3.get(i)).c + 1 <= wp7.w1(this.q3).r4.o0.f() + (-6);
    }

    public final boolean v2() {
        jx9 jx9Var = this.U3;
        if (jx9Var != null) {
            return jx9Var.e || !jx9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                jn0 jn0Var = (jn0) arrayList.get(i);
                if (z) {
                    if (jn0Var.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (jn0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || s2(i)) && u3(i)) {
                        jn0 jn0Var2 = i > 0 ? (jn0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            jn0Var.c = jn0Var2.c;
                            jn0Var.d = jn0Var2.d > 0 ? 1 : 0;
                            jn0Var.e = false;
                            jn0Var.f = false;
                            return true;
                        }
                        jn0Var.c = 1;
                        if (jn0Var2 != null && jn0Var2.d > 0) {
                            i2 = 1;
                        }
                        jn0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((jn0) arrayList.get(i - 1)).c >= jn0Var.c)) && u3(i)) {
                    jn0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(jn0 jn0Var, ed7 ed7Var) {
        sy9 sy9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (ed7Var != null) {
            yz9 yz9Var = (yz9) identityHashMap2.remove(ed7Var);
            if (yz9Var != null) {
                yz9Var.b();
            }
            tz9 tz9Var = (tz9) identityHashMap.remove(ed7Var);
            if (tz9Var != null) {
                tz9Var.a();
            }
            jx9 jx9Var = this.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            A4(jn0Var, ed7Var);
            jx9 jx9Var2 = this.U3;
            if (jx9Var2 != null) {
                jx9Var2.h();
            }
            sy9Var.onContentChanged();
            return;
        }
        for (ed7 ed7Var2 : W3(jn0Var)) {
            yz9 yz9Var2 = (yz9) identityHashMap2.remove(ed7Var2);
            if (yz9Var2 != null) {
                yz9Var2.b();
            }
            tz9 tz9Var2 = (tz9) identityHashMap.remove(ed7Var2);
            if (tz9Var2 != null) {
                tz9Var2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(jn0Var);
        if (indexOf >= 0) {
            jx9 jx9Var3 = this.U3;
            if (jx9Var3 != null) {
                jx9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            jx9 jx9Var4 = this.U3;
            if (jx9Var4 != null) {
                jx9Var4.h();
            }
        }
        sy9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        jn0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i != i2) {
                w4(i, i2, z);
                return;
            }
            I2 = (jn0) this.w3.get(i);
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
                jx9 jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.d();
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
                    jn0 jn0Var = (jn0) arrayList.get(i);
                    if (jn0Var.c >= 1 && (i == 0 || ((jn0) arrayList.get(i - 1)).c < jn0Var.c)) {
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
                    if (findFocus() instanceof jw9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    jx9 jx9Var2 = this.U3;
                    if (jx9Var2 != null) {
                        jx9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final jw9 x2(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof qv9) {
            return ((qv9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(jn0 jn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = jn0Var.k;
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
                jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                jn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    jn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = u1a.b;
                zae M = zae.M(u1a.class);
                M.H = jn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(jn0Var2);
            }
        }
    }

    public final void x4(jn0 jn0Var) {
        View L1 = L1(jn0Var);
        if (L1 instanceof rz9) {
            rz9 rz9Var = (rz9) L1;
            ArrayList arrayList = rz9Var.H;
            if (rz9Var.a != null) {
                rz9Var.p();
                if (rz9Var.d0 >= arrayList.size()) {
                    rz9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                rz9Var.q(false);
                rz9Var.requestLayout();
                rz9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        jn0 jn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        jn0 jn0Var2 = (jn0) arrayList.get(i);
        int i3 = jn0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        jn0Var2.c = i4;
        if (i4 == 0) {
            jn0Var2.d = 0;
            jn0Var2.e = false;
            jn0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (jn0Var = (jn0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                jn0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3() {
        jx9 jx9Var;
        jx9 jx9Var2 = this.U3;
        if (jx9Var2 != null) {
            jx9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        jn0 jn0Var = new jn0(pageblockdetails, 0, 0);
        jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        jn0 jn0Var3 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        jn0Var3.i = true;
        jn0 V2 = V2();
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (V2 != null) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && !V2.i && q2a.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, jn0Var3);
                arrayList.add(indexOf, jn0Var2);
                arrayList.add(indexOf, jn0Var);
                this.j3.O(false);
                jx9Var = this.U3;
                if (jx9Var != null) {
                    jx9Var.h();
                }
                post(new qx9(this, jn0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, jn0Var3);
        arrayList.add(indexOf, jn0Var2);
        arrayList.add(indexOf, jn0Var);
        this.j3.O(false);
        jx9Var = this.U3;
        if (jx9Var != null) {
        }
        post(new qx9(this, jn0Var, (byte) 19));
    }

    public final void y4() {
        post(new ab2(this, (byte) 3));
    }

    public final q2a z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof q2a) {
            return (q2a) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z3(jn0 jn0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = jn0Var.k;
        jn0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = V2 != null ? arrayList2.indexOf(V2) : -1;
        if (indexOf3 < 0 || !(V2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = tv9.a();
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
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && q2a.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, jn0Var);
                this.n4 = jn0Var;
                indexOf = arrayList2.indexOf(jn0Var);
                if (indexOf < arrayList2.size() - 1 || J3(((jn0) arrayList2.get(indexOf + 1)).b)) {
                    jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        jn0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, jn0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(jn0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || J3(((jn0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new qx9(this, (jn0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, jn0Var);
        } else {
            arrayList2.add(jn0Var);
        }
        this.n4 = jn0Var;
        indexOf = arrayList2.indexOf(jn0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        jn0 jn0Var22 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, jn0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(jn0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            jn0 jn0Var = (jn0) arrayList.get(max);
            if (jn0Var.c > 0) {
                View L1 = L1(jn0Var);
                if (L1 instanceof q2a) {
                    ((q2a) L1).F();
                }
            }
        }
    }
}
