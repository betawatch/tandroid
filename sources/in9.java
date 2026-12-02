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
import android.view.ViewGroup;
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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class in9 extends vec {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public o82 G3;
    public boolean H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public TL_iv.pageTableCell L3;
    public TL_iv.pageTableCell M3;
    public long N3;
    public float O3;
    public float P3;
    public boolean Q3;
    public vl9 R3;
    public int S3;
    public xk9 T3;
    public final q82 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public xk0 a4;
    public boolean b4;
    public final an9 c4;
    public final gm9 d4;
    public final bn9 e4;
    public final cn9 f4;
    public final dn9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public xk0 j4;
    public xk0 k4;
    public final en9 l4;
    public final om9 m4;
    public final int n3;
    public final pm9 n4;
    public final atb o3;
    public final qm9 o4;
    public final gn9 p3;
    public final rm9 p4;
    public z77 q3;
    public rq9 q4;
    public boolean r3;
    public hx5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final hm9 u4;
    public final wm9 v3;
    public final sm9 v4;
    public final rrb w3;
    public final ru8 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public uf9 y4;
    public int z3;
    public int z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public in9(Context context, int i, atb atbVar, gn9 gn9Var) {
        super(context, i, 0, false, new cn8(r2, (byte) 13), new tj9(r2, r12), null, atbVar);
        byte b = 3;
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new q82(this, b);
        this.Z3 = true;
        this.c4 = new an9(this);
        this.d4 = new gm9(this);
        this.e4 = new bn9(this);
        this.f4 = new cn9(this);
        this.g4 = new dn9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new en9(this);
        this.m4 = new om9(this);
        this.n4 = new pm9(this);
        this.o4 = new qm9(this);
        this.p4 = new rm9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new hm9(this);
        this.v4 = new sm9(this);
        ru8 ru8Var = new ru8(this, (byte) 7);
        this.w4 = ru8Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        in9[] in9VarArr = {this};
        this.n3 = i;
        this.o3 = atbVar;
        this.p3 = gn9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        K1(new cn8(this, (byte) 14), false);
        setReorderLongPressEnabled(false);
        F1(true);
        wm9 wm9Var = new wm9(this, gn9Var);
        this.v3 = wm9Var;
        wm9Var.Q(this);
        wm9Var.z0 = this.f3;
        rrb m = wm9Var.m(context);
        this.w3 = m;
        gl.C2(m);
        wm9Var.D = new ym9(this, gn9Var);
        j(new pj1(this, gn9Var, (byte) 11));
        this.R3 = new vl9(ru8Var);
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !er9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        return (G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || D3(pageBlock);
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean H3(xk0 xk0Var) {
        return xk0Var != null && !xk0Var.i && !z3(xk0Var) && (xk0Var.b instanceof TL_iv.pageBlockParagraph) && xk0Var.c == 0 && xk0Var.d == 0 && !xk0Var.e && xk0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L2(xk0 xk0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            t37 t37Var = xk0Var.g;
            if (t37Var == null || !t37Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = xk0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    xk0Var.b.caption.text = new TL_iv.textEmpty();
                    xk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(xk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            t37 t37Var2 = xk0Var.g;
            if (t37Var2 == null || !t37Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = xk0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    xk0Var.b.caption.text = new TL_iv.textEmpty();
                    xk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(xk0Var.b);
                return;
            }
            return;
        }
        boolean D3 = D3(pageBlock);
        TL_iv.PageBlock pageBlock4 = xk0Var.b;
        if (D3) {
            ArrayList i3 = i3(pageBlock4);
            List T3 = T3(xk0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; i3 != null && i < i3.size() && i < T3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) i3.get(i);
                if (((t37) T3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        dk9.d(pageBlock5);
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
            if (xk0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = xk0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = xk0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            dk9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            t37 t37Var3 = xk0Var.g;
            if (t37Var3 == null || !t37Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = xk0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    xk0Var.b.caption.text = new TL_iv.textEmpty();
                    xk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(xk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            t37 t37Var4 = xk0Var.g;
            if (t37Var4 != null && (document = t37Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (t37Var4 == null || !t37Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = xk0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                dk9.d(pageBlock7);
                arrayList.add(xk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = zn9.N;
            if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                if (pageblockmap.caption == null) {
                    TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                    pageblockmap.caption = pageCaption;
                    pageCaption.text = new TL_iv.textEmpty();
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
            arrayList.add(xk0Var.b);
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
            for (int i4 = 0; i4 < pageblocktable.rows.size(); i4++) {
                TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i4);
                if (pagetablerow.cells != null) {
                    for (int i5 = 0; i5 < pagetablerow.cells.size(); i5++) {
                        TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i5);
                        if (pagetablecell.text == null) {
                            eob.c(pagetablecell, "");
                        } else {
                            pagetablecell.flags |= 128;
                        }
                        int i6 = pagetablecell.colspan;
                        int i7 = pagetablecell.flags;
                        int i8 = i6 > 1 ? i7 | 2 : i7 & (-3);
                        pagetablecell.flags = i8;
                        pagetablecell.flags = pagetablecell.rowspan > 1 ? i8 | 4 : i8 & (-5);
                    }
                }
            }
        }
        if (X4(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean M2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void N2(TL_iv.PageBlock pageBlock) {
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

    public static void P2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        U1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    Q2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new xk0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        U1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        xk0 xk0Var = new xk0(pageBlock, i, i2);
                        xk0Var.e = z2;
                        xk0Var.f = z3;
                        arrayList.add(xk0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        U1(arrayList, null, i, i2, z2, z3);
    }

    public static TL_iv.PageBlock P3(xk0 xk0Var, t37 t37Var) {
        boolean D3 = D3(xk0Var.b);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (!D3) {
            return pageBlock;
        }
        ArrayList i3 = i3(pageBlock);
        ArrayList arrayList = xk0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(t37Var) : -1;
        if (indexOf < 0 || i3 == null || indexOf >= i3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) i3.get(indexOf);
    }

    public static void Q2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    U1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    P2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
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
                U1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                P2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
    public static void Q3(in9[] in9VarArr, ArrayList arrayList, qec qecVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        in9 in9Var = in9VarArr[0];
        if (in9Var != null) {
            ArrayList arrayList3 = in9Var.t3;
            in9Var.b2();
            ArrayList arrayList4 = in9Var.x4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                xk0 xk0Var = (xk0) arrayList3.get(i4);
                boolean z3 = xk0Var.i;
                ArrayList arrayList5 = xk0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new k01((byte) 1));
                    }
                    if (xk0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            xk0 xk0Var2 = null;
            while (i8 < arrayList3.size()) {
                xk0 xk0Var3 = (xk0) arrayList3.get(i8);
                boolean z5 = xk0Var3.i;
                ArrayList arrayList7 = xk0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        nf4.w(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                qecVar.L();
                                i9 = 0;
                            }
                            int i12 = mk9.b;
                            hdc L = hdc.L(mk9.class);
                            L.H = xk0Var3;
                            arrayList.add(L);
                            arrayList4.add(xk0Var3);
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
                    if (z3(xk0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) xk0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    qecVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                qecVar.M();
                                i9 = i;
                            }
                            rm9 rm9Var = in9Var.p4;
                            int i14 = kk9.b;
                            hdc L2 = hdc.L(kk9.class);
                            L2.H = xk0Var3;
                            L2.I = rm9Var;
                            arrayList.add(L2);
                            arrayList4.add(xk0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(xk0Var3);
                    } else if (i13 == 0) {
                        if (xk0Var2 != null) {
                            ArrayList arrayList8 = xk0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || in9Var.u3.containsKey(l)) {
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
                        if (xk0Var2 != null) {
                            in9Var.u3(xk0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                qecVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            qecVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = xk0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            gm9 gm9Var = in9Var.d4;
                            int i17 = ok9.b;
                            hdc L3 = hdc.L(ok9.class);
                            L3.H = xk0Var3;
                            L3.I = gm9Var;
                            arrayList.add(L3);
                        } else if (F3(pageBlock)) {
                            bn9 bn9Var = in9Var.e4;
                            int i18 = eo9.b;
                            hdc L4 = hdc.L(eo9.class);
                            L4.d = (int) xk0Var3.a;
                            L4.H = xk0Var3;
                            L4.I = bn9Var;
                            arrayList.add(L4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = xk0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                cn9 cn9Var = in9Var.f4;
                                int i19 = rj9.b;
                                hdc L5 = hdc.L(rj9.class);
                                L5.H = xk0Var3;
                                L5.I = cn9Var;
                                arrayList.add(L5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                dn9 dn9Var = in9Var.g4;
                                int i20 = qk9.b;
                                hdc L6 = hdc.L(qk9.class);
                                L6.H = xk0Var3;
                                L6.I = dn9Var;
                                arrayList.add(L6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                en9 en9Var = in9Var.l4;
                                int i21 = yn9.b;
                                hdc L7 = hdc.L(yn9.class);
                                L7.H = xk0Var3;
                                L7.I = en9Var;
                                arrayList.add(L7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                om9 om9Var = in9Var.m4;
                                int i22 = ao9.b;
                                hdc L8 = hdc.L(ao9.class);
                                L8.H = xk0Var3;
                                L8.I = om9Var;
                                arrayList.add(L8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                qm9 qm9Var = in9Var.o4;
                                int i23 = pq9.b;
                                hdc L9 = hdc.L(pq9.class);
                                L9.H = xk0Var3;
                                L9.I = qm9Var;
                                arrayList.add(L9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                an9 an9Var = in9Var.c4;
                                int i24 = zj9.b;
                                hdc L10 = hdc.L(zj9.class);
                                L10.H = xk0Var3;
                                L10.I = an9Var;
                                arrayList.add(L10);
                            } else {
                                xk0Var3.p = i8 == 0;
                                xk0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (xk0Var3.b instanceof TL_iv.pageBlockParagraph) && (((xk0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        sm9 sm9Var = in9Var.v4;
                                        int i25 = cr9.b;
                                        hdc L11 = hdc.L(cr9.class);
                                        L11.H = xk0Var3;
                                        L11.I = sm9Var;
                                        L11.s = z2;
                                        arrayList.add(L11);
                                        arrayList4.add(xk0Var3);
                                        xk0Var2 = xk0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                sm9 sm9Var2 = in9Var.v4;
                                int i252 = cr9.b;
                                hdc L112 = hdc.L(cr9.class);
                                L112.H = xk0Var3;
                                L112.I = sm9Var2;
                                L112.s = z2;
                                arrayList.add(L112);
                                arrayList4.add(xk0Var3);
                                xk0Var2 = xk0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(xk0Var3);
                        xk0Var2 = xk0Var3;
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
                qecVar.L();
            }
            if (xk0Var2 != null) {
                in9Var.u3(xk0Var2, A4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                xk0 xk0Var4 = (xk0) arrayList4.get(i27);
                xk0Var4.n = false;
                xk0Var4.o = false;
                xk0Var4.l = 0;
                xk0Var4.m = 0;
                int size2 = xk0Var4.k.size();
                if (size2 != 0) {
                    xk0 xk0Var5 = i27 > 0 ? (xk0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    xk0 xk0Var6 = i28 < arrayList4.size() ? (xk0) arrayList4.get(i28) : null;
                    xk0Var4.l = size2 - s4(xk0Var4, xk0Var5);
                    int s4 = size2 - s4(xk0Var4, xk0Var6);
                    xk0Var4.m = s4;
                    xk0Var4.n = xk0Var4.l > 0 ? i26 : 0;
                    xk0Var4.o = s4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List T3(xk0 xk0Var) {
        if (xk0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (D3(xk0Var.b)) {
            ArrayList arrayList = xk0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        t37 t37Var = xk0Var.g;
        return t37Var != null ? Collections.singletonList(t37Var) : Collections.EMPTY_LIST;
    }

    public static void U1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        xk0 xk0Var = new xk0(pageblockparagraph, i, i2);
        xk0Var.e = z;
        xk0Var.f = z2;
        arrayList.add(xk0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xk9 U3(View view) {
        if (view instanceof er9) {
            return ((er9) view).getEditText();
        }
        if (view instanceof ek9) {
            return ((ek9) view).getCaptionEditText();
        }
        if (view instanceof lk9) {
            return ((lk9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock V3(TL_iv.PageBlock pageBlock) {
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

    public static rq9 W2(xk9 xk9Var) {
        for (ViewParent parent = xk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof rq9) {
                return (rq9) parent;
            }
        }
        return null;
    }

    public static t37 W3(rr6 rr6Var, String str) {
        t37 t37Var = new t37();
        t37Var.b = rr6Var.b;
        t37Var.e = str;
        t37Var.j = rr6Var.F;
        t37Var.k = rr6Var.G;
        String str2 = rr6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        t37Var.l = z ? 0 : rr6Var.J;
        t37Var.m = z ? 0 : rr6Var.K;
        t37Var.a = (byte) 1;
        t37Var.f = 0.0f;
        return t37Var;
    }

    public static boolean X4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(gr9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!eob.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void Y2(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    Q2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new xk0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    Y2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    xk0 xk0Var = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    xk0Var.i = true;
                    arrayList.add(xk0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = hk9.a();
                    Y2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((xk0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new xk0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout Y4(rq9 rq9Var, boolean z) {
        uq9 m;
        eob model = rq9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : rq9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (eob.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = rq9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return rq9Var;
    }

    public static ArrayList Z2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        Y2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList i3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] k5(rq9 rq9Var) {
        eob eobVar = rq9Var.G;
        for (int size = eobVar != null ? eobVar.g.size() : 0; size >= 0; size--) {
            xk9 n = rq9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean n3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || F3(pageBlock);
    }

    public static boolean n4(xk9 xk9Var, float f, float f2) {
        if (xk9Var != null && xk9Var.getVisibility() == 0) {
            xk9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= xk9Var.getWidth() && f4 <= xk9Var.getHeight()) {
                int offsetForPosition = xk9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                xk9Var.P();
                xk9Var.setSelection(Math.max(0, Math.min(offsetForPosition, xk9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int r4(int i, xk0 xk0Var, boolean z) {
        if (xk0Var == null) {
            return gl.M(2.0f);
        }
        return nm9.y(16.0f, Math.max(0, i - (xk0Var.k.size() - (z ? xk0Var.l : xk0Var.m))), gl.M(2.0f));
    }

    public static int s4(xk0 xk0Var, xk0 xk0Var2) {
        ArrayList arrayList = xk0Var.k;
        int i = 0;
        if (xk0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = xk0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                ((er9) childAt).setLocked(z);
            } else if (childAt instanceof rq9) {
                ((rq9) childAt).setLocked(z);
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).setLocked(z);
            } else if (childAt instanceof pk9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean x3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public static int y2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public static boolean z3(xk0 xk0Var) {
        return xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public final ArrayList A2() {
        TLRPC.Document document;
        t37 t37Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            xk0 xk0Var = (xk0) arrayList2.get(i);
            if ((xk0Var.b instanceof TL_iv.pageBlockDocument) && (t37Var = xk0Var.g) != null && t37Var.b() && (document2 = xk0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) xk0Var.b).document_id = document2.id;
            }
            for (t37 t37Var2 : T3(xk0Var)) {
                if (t37Var2.b() && (document = t37Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(t37Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean A3() {
        int i;
        wm9 wm9Var = this.v3;
        return wm9Var != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0 && z3(G4(i));
    }

    public final void A4(String str) {
        wm9 wm9Var = this.v3;
        Y1(wm9Var.p0, wm9Var.r0, wm9Var.s0, wm9Var.u0, str.split("\n", -1));
    }

    public final ArrayList B2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                if (t37Var.b() && (document = t37Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(t37Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final t37 B4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document U2 = U2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (U2 != null) {
                t37 t37Var = new t37();
                t37Var.c = true;
                t37Var.a = (byte) 2;
                t37Var.h = U2;
                t37Var.i = U2;
                return t37Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document U22 = U2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (U22 != null) {
                t37 t37Var2 = new t37();
                t37Var2.d = true;
                t37Var2.a = (byte) 2;
                t37Var2.h = U22;
                return t37Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document U23 = U2(pageblockvideo.video_id);
                if (U23 != null) {
                    t37 t37Var3 = new t37();
                    t37Var3.b = true;
                    t37Var3.a = (byte) 2;
                    t37Var3.h = U23;
                    t37Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < U23.attributes.size(); i++) {
                        if (U23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) U23.attributes.get(i);
                            t37Var3.j = tL_documentAttributeVideo.w;
                            t37Var3.k = tL_documentAttributeVideo.h;
                            return t37Var3;
                        }
                    }
                    return t37Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.t3.size()) {
                            for (t37 t37Var4 : T3((xk0) this.t3.get(i2))) {
                                if (t37Var4 != null && (photo = t37Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            TL_iv.RichMessage richMessage = this.s3;
                            if (richMessage != null && (arrayList = richMessage.photos) != null) {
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
                            HashMap hashMap = go9.a;
                            synchronized (go9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) go9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    t37 t37Var5 = new t37();
                    t37Var5.a = (byte) 2;
                    t37Var5.g = photo;
                    t37Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
                    if (x != null) {
                        t37Var5.j = x.w;
                        t37Var5.k = x.h;
                    }
                    return t37Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                if (t37Var.b() && (photo = t37Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t37Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void C4(xk0 xk0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 == null || xk0Var == null || (pageBlock = xk0Var.b) == null) {
            return;
        }
        boolean D3 = D3(pageBlock);
        TL_iv.PageBlock pageBlock2 = xk0Var.b;
        if (!D3) {
            t37 B4 = B4(pageBlock2);
            if (B4 != null) {
                xk0Var.g = B4;
                return;
            }
            return;
        }
        ArrayList i3 = i3(pageBlock2);
        xk0Var.h = new ArrayList();
        if (i3 != null) {
            for (int i = 0; i < i3.size(); i++) {
                t37 B42 = B4((TL_iv.PageBlock) i3.get(i));
                ArrayList arrayList = xk0Var.h;
                if (B42 == null) {
                    B42 = new t37();
                }
                arrayList.add(B42);
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (t37 t37Var : T3((xk0) arrayList2.get(i))) {
                if (t37Var.b() && (photo = t37Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t37Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList D4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xk0 xk0Var = (xk0) obj;
            boolean D3 = D3(xk0Var.b);
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (D3) {
                ArrayList i3 = i3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (i3 != null) {
                    int size2 = i3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = i3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        t37 B4 = B4(pageBlock2);
                        if (B4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(B4);
                        }
                    }
                    i3.clear();
                    i3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    xk0Var.h = arrayList4;
                    arrayList2.add(xk0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                t37 B42 = B4(pageBlock);
                if (B42 != null) {
                    xk0Var.g = B42;
                    arrayList2.add(xk0Var);
                }
            } else {
                arrayList2.add(xk0Var);
            }
        }
        return arrayList2;
    }

    public final void E2() {
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = oo9.g(arrayList);
        I2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        Y2(arrayList, oo9.b(g), hashMap);
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.onContentChanged();
            gn9Var.E();
        }
    }

    public final void E4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.f3.m(i);
            if (m instanceof er9) {
                er9 er9Var = (er9) m;
                xk9 authorEditText = (i2 == 1 && er9Var.l()) ? er9Var.getAuthorEditText() : er9Var.getEditText();
                authorEditText.P();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof rq9)) {
                if (m instanceof ek9) {
                    xk9 captionEditText = ((ek9) m).getCaptionEditText();
                    captionEditText.P();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            rq9 rq9Var = (rq9) m;
            xk9 n = rq9Var.n(i2);
            if (n == null) {
                n = rq9Var.n(0);
            }
            if (n != null) {
                n.P();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final xk0 F2() {
        int i;
        xk0 G4;
        xk0 S2 = S2();
        if (S2 != null) {
            return S2;
        }
        wm9 wm9Var = this.v3;
        if (wm9Var == null || (i = wm9Var.p0) < 0 || (G4 = G4(i)) == null) {
            return null;
        }
        return G4;
    }

    public final void F4() {
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof uj9) {
                uj9 uj9Var = (uj9) childAt;
                uj9Var.b.a(uj9Var.a, new tj9(uj9Var, b));
            }
        }
        invalidate();
    }

    public final void G2() {
        ArrayList arrayList;
        wm9 wm9Var = this.v3;
        int i = wm9Var.p0;
        int i2 = wm9Var.r0;
        int i3 = wm9Var.s0;
        if (Y1(i, i2, i3, wm9Var.u0, new String[]{""})) {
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
            arrayList = this.t3;
            if (max > i3) {
                break;
            }
            ArrayList arrayList3 = this.x4;
            if (max >= arrayList3.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList3.get(max);
            if (xk0Var.t == 0 && arrayList.indexOf(xk0Var) >= 0) {
                arrayList2.add(xk0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.u3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((xk0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        z2();
        Y3();
        z4();
        wm9Var.e(false);
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        post(new cm9(this, (xk0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final xk0 G4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.x4;
        if (i < arrayList.size()) {
            return (xk0) arrayList.get(i);
        }
        return null;
    }

    public final boolean H2() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            wm9Var.e(false);
            return true;
        }
        if (this.q4 == null) {
            return false;
        }
        O2();
        return true;
    }

    public final void H4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new xk0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void I2() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null) {
            wm9Var.e(true);
        }
        O2();
        p3();
        IdentityHashMap identityHashMap = this.h4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((mo9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((ho9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean I3() {
        int i;
        xk0 G4;
        wm9 wm9Var = this.v3;
        return wm9Var != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0 && i >= 0 && i < this.x4.size() && wm9Var.q0 == 1 && wm9Var.t0 == 1 && (G4 = G4(i)) != null && er9.n(G4.b);
    }

    public final View I4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override // vec
    public final boolean J1() {
        return this.b4;
    }

    public final int J2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (z3((xk0) arrayList.get(i3))) {
                i2++;
            } else if (((xk0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean J3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    xk0 xk0Var = (xk0) arrayList.get(i);
                    if (!xk0Var.i && !z3(xk0Var)) {
                        if (!xk0Var.k.isEmpty() || er9.n(xk0Var.b)) {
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

    public final int[] J4() {
        ArrayList arrayList = this.t3;
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w()) {
            xk0 S2 = S2();
            int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(G4(wm9Var.p0));
        int indexOf3 = arrayList.indexOf(G4(wm9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final xk9 K2(int i) {
        if (!z3(G4(i))) {
            return null;
        }
        View I4 = I4(i);
        if (I4 instanceof lk9) {
            return ((lk9) I4).getEditText();
        }
        return null;
    }

    public final boolean K3() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            int i = wm9Var.p0;
            int i2 = wm9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    xk0 G4 = G4(i);
                    if (G4 != null) {
                        if (E3(G4.b)) {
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

    public final boolean K4() {
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            if (N3()) {
                int i = wm9Var.p0;
                int i2 = wm9Var.q0;
                int i3 = wm9Var.t0;
                int i4 = wm9Var.r0;
                int i5 = wm9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    xk9 W4 = W4(i, i6);
                    if (W4 != null) {
                        int length = W4.length();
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
            } else if (A3()) {
                xk9 K2 = K2(wm9Var.p0);
                if (K2 != null && Math.max(0, Math.min(Math.min(wm9Var.r0, wm9Var.u0), K2.length())) < Math.max(0, Math.min(Math.max(wm9Var.r0, wm9Var.u0), K2.length()))) {
                    return true;
                }
            } else if (y3()) {
                xk9 u2 = u2(wm9Var.p0);
                if (u2 != null) {
                    int i9 = wm9Var.r0;
                    int i10 = wm9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), u2.length())) < Math.max(0, Math.min(Math.max(i9, i10), u2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean I3 = I3();
                int i11 = wm9Var.p0;
                if (I3) {
                    xk9 q4 = q4(i11);
                    if (q4 != null) {
                        int i12 = wm9Var.r0;
                        int i13 = wm9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), q4.length())) < Math.max(0, Math.min(Math.max(i12, i13), q4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = wm9Var.s0;
                    int i15 = wm9Var.r0;
                    int i16 = wm9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.x4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            xk0 G4 = G4(i17);
                            if (G4 != null) {
                                if (G4.t == 0) {
                                    TL_iv.PageBlock pageBlock = G4.b;
                                    if (!C3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int j2 = j2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, j2)) < Math.max(0, Math.min(i17 == i14 ? i16 : j2, j2))) {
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

    @Override // vec
    public final void L1() {
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int w;
        int g;
        int max;
        int max2;
        if (A3()) {
            xk9 K2 = K2(i2);
            return (K2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), K2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), K2.length()))) || (K2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!I3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                xk0 G4 = G4(i6);
                if (G4 != null) {
                    TL_iv.PageBlock pageBlock = G4.b;
                    if (C3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int j2 = j2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : j2;
                        int max3 = Math.max(0, Math.min(i7, j2));
                        int max4 = Math.max(0, Math.min(i8, j2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            er9 w2 = w2(i6);
                            if (w2 != null ? (w2.getStyleDelegate().c(max3, max4) & i) != 0 : gr9.i(max3, max4, i, er9.z(G4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        xk9 q4 = q4(i2);
        if (q4 == null || (w = nm9.w(i3, i5, (length = q4.length()), 0)) >= (g = nm9.g(i3, i5, length, 0)) || (q4.c(w, g) & i) == 0) {
        }
    }

    public final int[] L4() {
        wm9 wm9Var = this.v3;
        if (wm9Var == null) {
            return null;
        }
        int i = wm9Var.p0;
        int i2 = wm9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        xk0 G4 = G4(i);
        xk0 G42 = G4(i2);
        if (G4 == null || G42 == null) {
            return null;
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // vec
    public final void M1() {
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.w();
        }
        F4();
    }

    public final boolean M3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            xk9 W4 = W4(i2, i7);
            if (W4 != null) {
                int length = W4.length();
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
                    if ((W4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void M4(xk9 xk9Var) {
        xk9Var.d2 = this.r3;
        xk9Var.D(new o82(this, (byte) 4));
    }

    @Override // vec
    public final void N1(zc9 zc9Var) {
        gn9 gn9Var = this.p3;
        if (gn9Var == null || zc9Var == null) {
            return;
        }
        View view = zc9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.b4 = gn9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean N3() {
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w()) {
            return false;
        }
        int i = wm9Var.p0;
        int i2 = wm9Var.s0;
        xk0 G4 = G4(i);
        return i == i2 && G4 != null && (G4.b instanceof TL_iv.pageBlockTable);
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
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N4(rq9 rq9Var) {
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
        hx5 hx5Var;
        int i8;
        int M;
        int i9;
        int[] iArr;
        FrameLayout Y4;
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
        Iterator<TL_iv.pageTableCell> it5;
        boolean equals;
        final rq9 rq9Var2 = rq9Var;
        final eob model = rq9Var2.getModel();
        LinkedHashSet linkedHashSet = rq9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = rq9Var2.getSelectedCells();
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
                    int o = eob.o(pagetablecell);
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
                        if (eob.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= fg7.s1(this.n3).l4.k0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                hx5Var = this.r4;
                                                i8 = i;
                                                if (hx5Var != null) {
                                                    this.r4 = null;
                                                    hx5Var.v();
                                                }
                                                M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout Y42 = Y4(rq9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                Y42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                                    Y4 = Y42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    Y4 = Y4(rq9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final hx5 A = this.p3.A(Y4);
                                                A.s = (short) 0;
                                                A.t = false;
                                                A.k0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(gl.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                nf4.v(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = etb.y6;
                                                atb atbVar = this.o3;
                                                cub.X(textView, i33, atbVar);
                                                linearLayout.addView(textView, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, vxe.r(-2, -2, 17));
                                                nl9 nl9Var = new nl9(R.drawable.iv_align_horiz_left, atbVar, getContext());
                                                nl9Var.e = (byte) 4;
                                                nl9Var.updateColors();
                                                nl9Var.b();
                                                int i34 = etb.G8;
                                                nl9Var.c(i34);
                                                linearLayout2.addView(nl9Var, vxe.o(32, 32));
                                                nl9 nl9Var2 = new nl9(R.drawable.iv_align_horiz_middle, atbVar, getContext());
                                                nl9Var2.e = (byte) 4;
                                                nl9Var2.updateColors();
                                                nl9Var2.b();
                                                nl9Var2.c(i34);
                                                linearLayout2.addView(nl9Var2, vxe.o(32, 32));
                                                nl9 nl9Var3 = new nl9(R.drawable.iv_align_horiz_right, atbVar, getContext());
                                                nl9Var3.e = (byte) 4;
                                                nl9Var3.updateColors();
                                                nl9Var3.b();
                                                nl9Var3.c(i34);
                                                final nl9[] nl9VarArr = {nl9Var, nl9Var2, nl9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(nl9Var3, vxe.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), vxe.o(8, 0));
                                                nl9 nl9Var4 = new nl9(R.drawable.iv_align_vert_top, atbVar, getContext());
                                                nl9Var4.e = (byte) 4;
                                                nl9Var4.updateColors();
                                                nl9Var4.b();
                                                nl9Var4.c(i34);
                                                linearLayout2.addView(nl9Var4, vxe.o(32, 32));
                                                nl9 nl9Var5 = new nl9(R.drawable.iv_align_vert_middle, atbVar, getContext());
                                                nl9Var5.e = (byte) 4;
                                                nl9Var5.updateColors();
                                                nl9Var5.b();
                                                nl9Var5.c(i34);
                                                linearLayout2.addView(nl9Var5, vxe.o(32, 32));
                                                nl9 nl9Var6 = new nl9(R.drawable.iv_align_vert_bottom, atbVar, getContext());
                                                nl9Var6.e = (byte) 4;
                                                nl9Var6.updateColors();
                                                nl9Var6.b();
                                                nl9Var6.c(i34);
                                                final nl9[] nl9VarArr2 = {nl9Var4, nl9Var5, nl9Var6};
                                                linearLayout2.addView(nl9Var6, vxe.o(32, 32));
                                                A.q(linearLayout);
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
                                                    nl9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    nl9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    nl9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: zl9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            nl9[] nl9VarArr3 = nl9VarArr;
                                                            int i37 = i16;
                                                            rq9 rq9Var3 = rq9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    tq9 tq9Var = rq9Var3.w;
                                                                    Iterator it9 = rq9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        eob.k(pagetablecell4, i37);
                                                                        uq9 m = tq9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    tq9Var.invalidate();
                                                                    qm9 qm9Var = rq9Var3.F;
                                                                    if (qm9Var != null && rq9Var3.a != null) {
                                                                        qm9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        nl9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    tq9 tq9Var2 = rq9Var3.w;
                                                                    Iterator it10 = rq9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        eob.m(pagetablecell5, i37);
                                                                        uq9 m2 = tq9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    tq9Var2.invalidate();
                                                                    qm9 qm9Var2 = rq9Var3.F;
                                                                    if (qm9Var2 != null && rq9Var3.a != null) {
                                                                        qm9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        nl9VarArr3[i39].setSelected(i39 == i37);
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
                                                    nl9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: zl9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            nl9[] nl9VarArr3 = nl9VarArr2;
                                                            int i37 = i17;
                                                            rq9 rq9Var3 = rq9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    tq9 tq9Var = rq9Var3.w;
                                                                    Iterator it9 = rq9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        eob.k(pagetablecell4, i37);
                                                                        uq9 m = tq9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    tq9Var.invalidate();
                                                                    qm9 qm9Var = rq9Var3.F;
                                                                    if (qm9Var != null && rq9Var3.a != null) {
                                                                        qm9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        nl9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    tq9 tq9Var2 = rq9Var3.w;
                                                                    Iterator it10 = rq9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        eob.m(pagetablecell5, i37);
                                                                        uq9 m2 = tq9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    tq9Var2.invalidate();
                                                                    qm9 qm9Var2 = rq9Var3.F;
                                                                    if (qm9Var2 != null && rq9Var3.a != null) {
                                                                        qm9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        nl9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                A.o(true);
                                                A.d0 = or7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = ue6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = ue6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = ue6.M0(i18, str);
                                                    }
                                                    A.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        A.b(R.drawable.iv_table_merge, ue6.M0(2131753985, null), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = eobVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        A.b(R.drawable.iv_table_unmerge, ue6.M0(2131753977, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        A.b(R.drawable.iv_table_insert_left, ue6.M0(2131753995, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        A.b(R.drawable.iv_table_insert_right, ue6.M0(2131753994, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        A.b(R.drawable.iv_table_insert_top, ue6.M0(2131753997, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        A.b(R.drawable.iv_table_insert_bottom, ue6.M0(2131753996, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b10, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = ue6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b102, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        A.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        A.b(R.drawable.iv_table_remove, ue6.M0(2131754020, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b102, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b112, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        A.b(R.drawable.iv_table_remove, ue6.M0(2131754019, str2), new Runnable(this) { // from class: am9
                                                            public final /* synthetic */ in9 b;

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
                                                                in9 in9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                in9 in9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = rq9Var3.I;
                                                                        if (rq9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            in9Var = in9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = rq9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            eob eobVar = rq9Var3.G;
                                                                            eobVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                in9Var = in9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[eobVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < eobVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[eobVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < eobVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    eobVar.a.rows.clear();
                                                                                    eobVar.i();
                                                                                    in9Var = in9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = eobVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = eobVar.b(pagetablecell4);
                                                                                        int a2 = eobVar.a(pagetablecell4);
                                                                                        int o2 = eob.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        in9 in9Var3 = in9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < eobVar.b; i44++) {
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
                                                                                        in9Var2 = in9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    in9Var = in9Var2;
                                                                                    eobVar.j(identityHashMap, i38);
                                                                                    eobVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z10) {
                                                                                rq9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        in9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        xk0 row = rq9Var3.getRow();
                                                                        in9Var2.O2();
                                                                        if (row != null) {
                                                                            vl9 vl9Var = in9Var2.R3;
                                                                            if (vl9Var != null) {
                                                                                vl9Var.d();
                                                                            }
                                                                            in9Var2.y4(row);
                                                                            vl9 vl9Var2 = in9Var2.R3;
                                                                            if (vl9Var2 != null) {
                                                                                vl9Var2.h();
                                                                            }
                                                                            gn9 gn9Var = in9Var2.p3;
                                                                            if (gn9Var != null) {
                                                                                gn9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = rq9Var3.I;
                                                                        if (rq9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, rq9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, rq9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                eob eobVar2 = rq9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = eobVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = eobVar2.a(pagetablecell6);
                                                                                        int o3 = eob.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < eobVar2.b && i53 < eobVar2.c) {
                                                                                                    hashSet9.add(eobVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new vz0(eobVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = eob.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = eobVar2.d[i47][i48];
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
                                                                                            eob.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = eobVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            eobVar2.i();
                                                                                            rq9Var3.x();
                                                                                            rq9Var3.w.invalidate();
                                                                                            rq9Var3.s(i45, i46);
                                                                                            rq9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (eob.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = rq9Var3.G.b(pagetablecell9);
                                                                            int a4 = rq9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (rq9Var3.G.p(pagetablecell9)) {
                                                                                rq9Var3.x();
                                                                                rq9Var3.w.invalidate();
                                                                                rq9Var3.s(b102, a4);
                                                                                rq9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        rq9Var3.i(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        rq9Var3.i(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        rq9Var3.j(true);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        rq9Var3.j(false);
                                                                        in9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = rq9Var3.I;
                                                                        if (rq9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = rq9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            eob eobVar3 = rq9Var3.G;
                                                                            eobVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[eobVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < eobVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[eobVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < eobVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    eobVar3.a.rows.clear();
                                                                                    eobVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = eobVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = eobVar3.b(pagetablecell10);
                                                                                        int a6 = eobVar3.a(pagetablecell10);
                                                                                        int o4 = eob.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < eobVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b112, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    eobVar3.j(identityHashMap2, eobVar3.b);
                                                                                    eobVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            rq9Var3.x();
                                                                            if (z11) {
                                                                                rq9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        in9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        A.o(r9);
                                                        final byte b12 = 0;
                                                        A.h(new Runnable() { // from class: bm9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                a8[] a8VarArr = r4;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                eob eobVar = model;
                                                                hx5 hx5Var2 = A;
                                                                switch (b13) {
                                                                    case 0:
                                                                        hx5Var2.y0 = true;
                                                                        boolean z10 = !eobVar.a.bordered;
                                                                        eob eobVar2 = rq9Var3.G;
                                                                        if (eobVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                rq9Var3.w.invalidate();
                                                                                qm9 qm9Var = rq9Var3.F;
                                                                                if (qm9Var != null && rq9Var3.a != null) {
                                                                                    qm9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        hx5Var2.y0 = true;
                                                                        boolean z11 = !eobVar.a.compact;
                                                                        eob eobVar3 = rq9Var3.G;
                                                                        if (eobVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = eobVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                tq9 tq9Var = rq9Var3.w;
                                                                                if (tq9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < tq9Var.getChildCount(); i37++) {
                                                                                        View childAt = tq9Var.getChildAt(i37);
                                                                                        if (childAt instanceof uq9) {
                                                                                            ((uq9) childAt).setCompact(tq9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    tq9Var.requestLayout();
                                                                                    tq9Var.invalidate();
                                                                                }
                                                                                rq9Var3.x.requestLayout();
                                                                                rq9Var3.requestLayout();
                                                                                qm9 qm9Var2 = rq9Var3.F;
                                                                                if (qm9Var2 != null && rq9Var3.a != null) {
                                                                                    qm9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, ue6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        rq9Var2 = rq9Var;
                                                        A.h(new Runnable() { // from class: bm9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                a8[] a8VarArr = r4;
                                                                rq9 rq9Var3 = rq9Var2;
                                                                eob eobVar = model;
                                                                hx5 hx5Var2 = A;
                                                                switch (b132) {
                                                                    case 0:
                                                                        hx5Var2.y0 = true;
                                                                        boolean z10 = !eobVar.a.bordered;
                                                                        eob eobVar2 = rq9Var3.G;
                                                                        if (eobVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = eobVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                rq9Var3.w.invalidate();
                                                                                qm9 qm9Var = rq9Var3.F;
                                                                                if (qm9Var != null && rq9Var3.a != null) {
                                                                                    qm9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        hx5Var2.y0 = true;
                                                                        boolean z11 = !eobVar.a.compact;
                                                                        eob eobVar3 = rq9Var3.G;
                                                                        if (eobVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = eobVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                tq9 tq9Var = rq9Var3.w;
                                                                                if (tq9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < tq9Var.getChildCount(); i37++) {
                                                                                        View childAt = tq9Var.getChildAt(i37);
                                                                                        if (childAt instanceof uq9) {
                                                                                            ((uq9) childAt).setCompact(tq9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    tq9Var.requestLayout();
                                                                                    tq9Var.invalidate();
                                                                                }
                                                                                rq9Var3.x.requestLayout();
                                                                                rq9Var3.requestLayout();
                                                                                qm9 qm9Var2 = rq9Var3.F;
                                                                                if (qm9Var2 != null && rq9Var3.a != null) {
                                                                                    qm9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, ue6.M0(2131753975, str2), pageblocktable.compact);
                                                        final a8[] a8VarArr = {A.B(), A.B()};
                                                    }
                                                    A.p = new la8((Object) this, (Object) A, (Object) rq9Var2, (byte) 26);
                                                    this.r4 = A;
                                                    A.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                A.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                                                A.p = new la8((Object) this, (Object) A, (Object) rq9Var2, (byte) 26);
                                                this.r4 = A;
                                                A.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        hx5Var = this.r4;
                                        i8 = i;
                                        if (hx5Var != null) {
                                        }
                                        M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout Y422 = Y4(rq9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        Y422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                        }
                                        final hx5 A2 = this.p3.A(Y4);
                                        A2.s = (short) 0;
                                        A2.t = false;
                                        A2.k0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(gl.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        nf4.v(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = etb.y6;
                                        atb atbVar2 = this.o3;
                                        cub.X(textView2, i332, atbVar2);
                                        linearLayout3.addView(textView2, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, vxe.r(-2, -2, 17));
                                        nl9 nl9Var7 = new nl9(R.drawable.iv_align_horiz_left, atbVar2, getContext());
                                        nl9Var7.e = (byte) 4;
                                        nl9Var7.updateColors();
                                        nl9Var7.b();
                                        int i342 = etb.G8;
                                        nl9Var7.c(i342);
                                        linearLayout22.addView(nl9Var7, vxe.o(32, 32));
                                        nl9 nl9Var22 = new nl9(R.drawable.iv_align_horiz_middle, atbVar2, getContext());
                                        nl9Var22.e = (byte) 4;
                                        nl9Var22.updateColors();
                                        nl9Var22.b();
                                        nl9Var22.c(i342);
                                        linearLayout22.addView(nl9Var22, vxe.o(32, 32));
                                        nl9 nl9Var32 = new nl9(R.drawable.iv_align_horiz_right, atbVar2, getContext());
                                        nl9Var32.e = (byte) 4;
                                        nl9Var32.updateColors();
                                        nl9Var32.b();
                                        nl9Var32.c(i342);
                                        final nl9[] nl9VarArr3 = {nl9Var7, nl9Var22, nl9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(nl9Var32, vxe.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), vxe.o(8, 0));
                                        nl9 nl9Var42 = new nl9(R.drawable.iv_align_vert_top, atbVar2, getContext());
                                        nl9Var42.e = (byte) 4;
                                        nl9Var42.updateColors();
                                        nl9Var42.b();
                                        nl9Var42.c(i342);
                                        linearLayout22.addView(nl9Var42, vxe.o(32, 32));
                                        nl9 nl9Var52 = new nl9(R.drawable.iv_align_vert_middle, atbVar2, getContext());
                                        nl9Var52.e = (byte) 4;
                                        nl9Var52.updateColors();
                                        nl9Var52.b();
                                        nl9Var52.c(i342);
                                        linearLayout22.addView(nl9Var52, vxe.o(32, 32));
                                        nl9 nl9Var62 = new nl9(R.drawable.iv_align_vert_bottom, atbVar2, getContext());
                                        nl9Var62.e = (byte) 4;
                                        nl9Var62.updateColors();
                                        nl9Var62.b();
                                        nl9Var62.c(i342);
                                        final nl9[] nl9VarArr22 = {nl9Var42, nl9Var52, nl9Var62};
                                        linearLayout22.addView(nl9Var62, vxe.o(32, 32));
                                        A2.q(linearLayout3);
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
                                        A2.o(true);
                                        A2.d0 = or7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        A2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                                        A2.p = new la8((Object) this, (Object) A2, (Object) rq9Var2, (byte) 26);
                                        this.r4 = A2;
                                        A2.c0();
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
                                hx5Var = this.r4;
                                i8 = i;
                                if (hx5Var != null) {
                                }
                                M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout Y4222 = Y4(rq9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                Y4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                }
                                final hx5 A22 = this.p3.A(Y4);
                                A22.s = (short) 0;
                                A22.t = false;
                                A22.k0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(gl.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                nf4.v(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = etb.y6;
                                atb atbVar22 = this.o3;
                                cub.X(textView22, i3322, atbVar22);
                                linearLayout32.addView(textView22, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, vxe.r(-2, -2, 17));
                                nl9 nl9Var72 = new nl9(R.drawable.iv_align_horiz_left, atbVar22, getContext());
                                nl9Var72.e = (byte) 4;
                                nl9Var72.updateColors();
                                nl9Var72.b();
                                int i3422 = etb.G8;
                                nl9Var72.c(i3422);
                                linearLayout222.addView(nl9Var72, vxe.o(32, 32));
                                nl9 nl9Var222 = new nl9(R.drawable.iv_align_horiz_middle, atbVar22, getContext());
                                nl9Var222.e = (byte) 4;
                                nl9Var222.updateColors();
                                nl9Var222.b();
                                nl9Var222.c(i3422);
                                linearLayout222.addView(nl9Var222, vxe.o(32, 32));
                                nl9 nl9Var322 = new nl9(R.drawable.iv_align_horiz_right, atbVar22, getContext());
                                nl9Var322.e = (byte) 4;
                                nl9Var322.updateColors();
                                nl9Var322.b();
                                nl9Var322.c(i3422);
                                final nl9[] nl9VarArr32 = {nl9Var72, nl9Var222, nl9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(nl9Var322, vxe.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), vxe.o(8, 0));
                                nl9 nl9Var422 = new nl9(R.drawable.iv_align_vert_top, atbVar22, getContext());
                                nl9Var422.e = (byte) 4;
                                nl9Var422.updateColors();
                                nl9Var422.b();
                                nl9Var422.c(i3422);
                                linearLayout222.addView(nl9Var422, vxe.o(32, 32));
                                nl9 nl9Var522 = new nl9(R.drawable.iv_align_vert_middle, atbVar22, getContext());
                                nl9Var522.e = (byte) 4;
                                nl9Var522.updateColors();
                                nl9Var522.b();
                                nl9Var522.c(i3422);
                                linearLayout222.addView(nl9Var522, vxe.o(32, 32));
                                nl9 nl9Var622 = new nl9(R.drawable.iv_align_vert_bottom, atbVar22, getContext());
                                nl9Var622.e = (byte) 4;
                                nl9Var622.updateColors();
                                nl9Var622.b();
                                nl9Var622.c(i3422);
                                final nl9[] nl9VarArr222 = {nl9Var422, nl9Var522, nl9Var622};
                                linearLayout222.addView(nl9Var622, vxe.o(32, 32));
                                A22.q(linearLayout32);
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
                                A22.o(true);
                                A22.d0 = or7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                A22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                                A22.p = new la8((Object) this, (Object) A22, (Object) rq9Var2, (byte) 26);
                                this.r4 = A22;
                                A22.c0();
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
                            hx5Var = this.r4;
                            i8 = i;
                            if (hx5Var != null) {
                            }
                            M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout Y42222 = Y4(rq9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            Y42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                            }
                            final hx5 A222 = this.p3.A(Y4);
                            A222.s = (short) 0;
                            A222.t = false;
                            A222.k0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(gl.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            nf4.v(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = etb.y6;
                            atb atbVar222 = this.o3;
                            cub.X(textView222, i33222, atbVar222);
                            linearLayout322.addView(textView222, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, vxe.r(-2, -2, 17));
                            nl9 nl9Var722 = new nl9(R.drawable.iv_align_horiz_left, atbVar222, getContext());
                            nl9Var722.e = (byte) 4;
                            nl9Var722.updateColors();
                            nl9Var722.b();
                            int i34222 = etb.G8;
                            nl9Var722.c(i34222);
                            linearLayout2222.addView(nl9Var722, vxe.o(32, 32));
                            nl9 nl9Var2222 = new nl9(R.drawable.iv_align_horiz_middle, atbVar222, getContext());
                            nl9Var2222.e = (byte) 4;
                            nl9Var2222.updateColors();
                            nl9Var2222.b();
                            nl9Var2222.c(i34222);
                            linearLayout2222.addView(nl9Var2222, vxe.o(32, 32));
                            nl9 nl9Var3222 = new nl9(R.drawable.iv_align_horiz_right, atbVar222, getContext());
                            nl9Var3222.e = (byte) 4;
                            nl9Var3222.updateColors();
                            nl9Var3222.b();
                            nl9Var3222.c(i34222);
                            final nl9[] nl9VarArr322 = {nl9Var722, nl9Var2222, nl9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(nl9Var3222, vxe.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), vxe.o(8, 0));
                            nl9 nl9Var4222 = new nl9(R.drawable.iv_align_vert_top, atbVar222, getContext());
                            nl9Var4222.e = (byte) 4;
                            nl9Var4222.updateColors();
                            nl9Var4222.b();
                            nl9Var4222.c(i34222);
                            linearLayout2222.addView(nl9Var4222, vxe.o(32, 32));
                            nl9 nl9Var5222 = new nl9(R.drawable.iv_align_vert_middle, atbVar222, getContext());
                            nl9Var5222.e = (byte) 4;
                            nl9Var5222.updateColors();
                            nl9Var5222.b();
                            nl9Var5222.c(i34222);
                            linearLayout2222.addView(nl9Var5222, vxe.o(32, 32));
                            nl9 nl9Var6222 = new nl9(R.drawable.iv_align_vert_bottom, atbVar222, getContext());
                            nl9Var6222.e = (byte) 4;
                            nl9Var6222.updateColors();
                            nl9Var6222.b();
                            nl9Var6222.c(i34222);
                            final nl9[] nl9VarArr2222 = {nl9Var4222, nl9Var5222, nl9Var6222};
                            linearLayout2222.addView(nl9Var6222, vxe.o(32, 32));
                            A222.q(linearLayout322);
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
                            A222.o(true);
                            A222.d0 = or7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            A222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                            A222.p = new la8((Object) this, (Object) A222, (Object) rq9Var2, (byte) 26);
                            this.r4 = A222;
                            A222.c0();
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
                        hx5Var = this.r4;
                        i8 = i;
                        if (hx5Var != null) {
                        }
                        M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout Y422222 = Y4(rq9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        Y422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                        }
                        final hx5 A2222 = this.p3.A(Y4);
                        A2222.s = (short) 0;
                        A2222.t = false;
                        A2222.k0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(gl.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        nf4.v(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = etb.y6;
                        atb atbVar2222 = this.o3;
                        cub.X(textView2222, i332222, atbVar2222);
                        linearLayout3222.addView(textView2222, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, vxe.r(-2, -2, 17));
                        nl9 nl9Var7222 = new nl9(R.drawable.iv_align_horiz_left, atbVar2222, getContext());
                        nl9Var7222.e = (byte) 4;
                        nl9Var7222.updateColors();
                        nl9Var7222.b();
                        int i342222 = etb.G8;
                        nl9Var7222.c(i342222);
                        linearLayout22222.addView(nl9Var7222, vxe.o(32, 32));
                        nl9 nl9Var22222 = new nl9(R.drawable.iv_align_horiz_middle, atbVar2222, getContext());
                        nl9Var22222.e = (byte) 4;
                        nl9Var22222.updateColors();
                        nl9Var22222.b();
                        nl9Var22222.c(i342222);
                        linearLayout22222.addView(nl9Var22222, vxe.o(32, 32));
                        nl9 nl9Var32222 = new nl9(R.drawable.iv_align_horiz_right, atbVar2222, getContext());
                        nl9Var32222.e = (byte) 4;
                        nl9Var32222.updateColors();
                        nl9Var32222.b();
                        nl9Var32222.c(i342222);
                        final nl9[] nl9VarArr3222 = {nl9Var7222, nl9Var22222, nl9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(nl9Var32222, vxe.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), vxe.o(8, 0));
                        nl9 nl9Var42222 = new nl9(R.drawable.iv_align_vert_top, atbVar2222, getContext());
                        nl9Var42222.e = (byte) 4;
                        nl9Var42222.updateColors();
                        nl9Var42222.b();
                        nl9Var42222.c(i342222);
                        linearLayout22222.addView(nl9Var42222, vxe.o(32, 32));
                        nl9 nl9Var52222 = new nl9(R.drawable.iv_align_vert_middle, atbVar2222, getContext());
                        nl9Var52222.e = (byte) 4;
                        nl9Var52222.updateColors();
                        nl9Var52222.b();
                        nl9Var52222.c(i342222);
                        linearLayout22222.addView(nl9Var52222, vxe.o(32, 32));
                        nl9 nl9Var62222 = new nl9(R.drawable.iv_align_vert_bottom, atbVar2222, getContext());
                        nl9Var62222.e = (byte) 4;
                        nl9Var62222.updateColors();
                        nl9Var62222.b();
                        nl9Var62222.c(i342222);
                        final nl9[] nl9VarArr22222 = {nl9Var42222, nl9Var52222, nl9Var62222};
                        linearLayout22222.addView(nl9Var62222, vxe.o(32, 32));
                        A2222.q(linearLayout3222);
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
                        A2222.o(true);
                        A2222.d0 = or7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        A2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                        A2222.p = new la8((Object) this, (Object) A2222, (Object) rq9Var2, (byte) 26);
                        this.r4 = A2222;
                        A2222.c0();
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
                    hx5Var = this.r4;
                    i8 = i;
                    if (hx5Var != null) {
                    }
                    M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout Y4222222 = Y4(rq9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    Y4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                    }
                    final hx5 A22222 = this.p3.A(Y4);
                    A22222.s = (short) 0;
                    A22222.t = false;
                    A22222.k0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(gl.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    nf4.v(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = etb.y6;
                    atb atbVar22222 = this.o3;
                    cub.X(textView22222, i3322222, atbVar22222);
                    linearLayout32222.addView(textView22222, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, vxe.r(-2, -2, 17));
                    nl9 nl9Var72222 = new nl9(R.drawable.iv_align_horiz_left, atbVar22222, getContext());
                    nl9Var72222.e = (byte) 4;
                    nl9Var72222.updateColors();
                    nl9Var72222.b();
                    int i3422222 = etb.G8;
                    nl9Var72222.c(i3422222);
                    linearLayout222222.addView(nl9Var72222, vxe.o(32, 32));
                    nl9 nl9Var222222 = new nl9(R.drawable.iv_align_horiz_middle, atbVar22222, getContext());
                    nl9Var222222.e = (byte) 4;
                    nl9Var222222.updateColors();
                    nl9Var222222.b();
                    nl9Var222222.c(i3422222);
                    linearLayout222222.addView(nl9Var222222, vxe.o(32, 32));
                    nl9 nl9Var322222 = new nl9(R.drawable.iv_align_horiz_right, atbVar22222, getContext());
                    nl9Var322222.e = (byte) 4;
                    nl9Var322222.updateColors();
                    nl9Var322222.b();
                    nl9Var322222.c(i3422222);
                    final nl9[] nl9VarArr32222 = {nl9Var72222, nl9Var222222, nl9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(nl9Var322222, vxe.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), vxe.o(8, 0));
                    nl9 nl9Var422222 = new nl9(R.drawable.iv_align_vert_top, atbVar22222, getContext());
                    nl9Var422222.e = (byte) 4;
                    nl9Var422222.updateColors();
                    nl9Var422222.b();
                    nl9Var422222.c(i3422222);
                    linearLayout222222.addView(nl9Var422222, vxe.o(32, 32));
                    nl9 nl9Var522222 = new nl9(R.drawable.iv_align_vert_middle, atbVar22222, getContext());
                    nl9Var522222.e = (byte) 4;
                    nl9Var522222.updateColors();
                    nl9Var522222.b();
                    nl9Var522222.c(i3422222);
                    linearLayout222222.addView(nl9Var522222, vxe.o(32, 32));
                    nl9 nl9Var622222 = new nl9(R.drawable.iv_align_vert_bottom, atbVar22222, getContext());
                    nl9Var622222.e = (byte) 4;
                    nl9Var622222.updateColors();
                    nl9Var622222.b();
                    nl9Var622222.c(i3422222);
                    final nl9[] nl9VarArr222222 = {nl9Var422222, nl9Var522222, nl9Var622222};
                    linearLayout222222.addView(nl9Var622222, vxe.o(32, 32));
                    A22222.q(linearLayout32222);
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
                    A22222.o(true);
                    A22222.d0 = or7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    A22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
                    A22222.p = new la8((Object) this, (Object) A22222, (Object) rq9Var2, (byte) 26);
                    this.r4 = A22222;
                    A22222.c0();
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
            hx5Var = this.r4;
            i8 = i;
            if (hx5Var != null) {
            }
            M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout Y42222222 = Y4(rq9Var2, false);
            i9 = i5;
            iArr = new int[2];
            Y42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
            }
            final hx5 A222222 = this.p3.A(Y4);
            A222222.s = (short) 0;
            A222222.t = false;
            A222222.k0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(gl.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            nf4.v(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = etb.y6;
            atb atbVar222222 = this.o3;
            cub.X(textView222222, i33222222, atbVar222222);
            linearLayout322222.addView(textView222222, vxe.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, vxe.r(-2, -2, 17));
            nl9 nl9Var722222 = new nl9(R.drawable.iv_align_horiz_left, atbVar222222, getContext());
            nl9Var722222.e = (byte) 4;
            nl9Var722222.updateColors();
            nl9Var722222.b();
            int i34222222 = etb.G8;
            nl9Var722222.c(i34222222);
            linearLayout2222222.addView(nl9Var722222, vxe.o(32, 32));
            nl9 nl9Var2222222 = new nl9(R.drawable.iv_align_horiz_middle, atbVar222222, getContext());
            nl9Var2222222.e = (byte) 4;
            nl9Var2222222.updateColors();
            nl9Var2222222.b();
            nl9Var2222222.c(i34222222);
            linearLayout2222222.addView(nl9Var2222222, vxe.o(32, 32));
            nl9 nl9Var3222222 = new nl9(R.drawable.iv_align_horiz_right, atbVar222222, getContext());
            nl9Var3222222.e = (byte) 4;
            nl9Var3222222.updateColors();
            nl9Var3222222.b();
            nl9Var3222222.c(i34222222);
            final nl9[] nl9VarArr322222 = {nl9Var722222, nl9Var2222222, nl9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(nl9Var3222222, vxe.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), vxe.o(8, 0));
            nl9 nl9Var4222222 = new nl9(R.drawable.iv_align_vert_top, atbVar222222, getContext());
            nl9Var4222222.e = (byte) 4;
            nl9Var4222222.updateColors();
            nl9Var4222222.b();
            nl9Var4222222.c(i34222222);
            linearLayout2222222.addView(nl9Var4222222, vxe.o(32, 32));
            nl9 nl9Var5222222 = new nl9(R.drawable.iv_align_vert_middle, atbVar222222, getContext());
            nl9Var5222222.e = (byte) 4;
            nl9Var5222222.updateColors();
            nl9Var5222222.b();
            nl9Var5222222.c(i34222222);
            linearLayout2222222.addView(nl9Var5222222, vxe.o(32, 32));
            nl9 nl9Var6222222 = new nl9(R.drawable.iv_align_vert_bottom, atbVar222222, getContext());
            nl9Var6222222.e = (byte) 4;
            nl9Var6222222.updateColors();
            nl9Var6222222.b();
            nl9Var6222222.c(i34222222);
            final nl9[] nl9VarArr2222222 = {nl9Var4222222, nl9Var5222222, nl9Var6222222};
            linearLayout2222222.addView(nl9Var6222222, vxe.o(32, 32));
            A222222.q(linearLayout322222);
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
            A222222.o(true);
            A222222.d0 = or7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            A222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new yu6((Object) this, (Object) rq9Var2, z6, (byte) 17), false);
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
            A222222.p = new la8((Object) this, (Object) A222222, (Object) rq9Var2, (byte) 26);
            this.r4 = A222222;
            A222222.c0();
        }
    }

    @Override // vec
    public final void O1(zc9 zc9Var) {
        xk0 xk0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (xk0Var == null) {
            if (zc9Var != null) {
                View view = zc9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        y4(xk0Var);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.onContentChanged();
        }
    }

    public final void O2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        hx5 hx5Var = this.r4;
        if (hx5Var != null) {
            this.r4 = null;
            hx5Var.v();
        }
        rq9 rq9Var = this.q4;
        if (rq9Var != null) {
            LinkedHashSet linkedHashSet = rq9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rq9Var.w.invalidate();
                rq9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean O3() {
        fr frVar = fg7.s1(this.n3).l4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += T3((xk0) arrayList.get(i)).size();
            i++;
        }
        ArrayList b3 = b3();
        wl9 wl9Var = new wl9();
        wl9Var.d = i2;
        wl9Var.b = b3.size() + wl9Var.b;
        for (int i3 = 0; i3 < b3.size(); i3++) {
            wl9.b((TL_iv.PageBlock) b3.get(i3), 1, wl9Var);
        }
        return wl9Var.a <= frVar.g0.f() && wl9Var.b <= frVar.h0.f() && wl9Var.c <= frVar.i0.f() && wl9Var.d <= frVar.j0.f() && wl9Var.e <= frVar.k0.f();
    }

    public final er9 O4() {
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w()) {
            return null;
        }
        int i = wm9Var.p0;
        int i2 = wm9Var.s0;
        xk0 G4 = G4(i);
        if (i == i2 && G4 != null && C3(G4.b)) {
            return w2(i);
        }
        return null;
    }

    @Override // vec
    public final void P1(zc9 zc9Var) {
        int b;
        hdc G;
        xk0 xk0Var = null;
        if (zc9Var != null && (b = zc9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof xk0) {
                xk0Var = (xk0) obj;
            }
        }
        this.a4 = xk0Var;
        this.b4 = false;
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.f();
        }
    }

    public final Editable P4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (z3(G4(i))) {
            xk9 K2 = K2(i);
            if (K2 != null) {
                return K2.getText();
            }
            return null;
        }
        if (I3()) {
            xk9 q4 = q4(i);
            if (q4 != null) {
                return q4.getText();
            }
            return null;
        }
        xk0 G4 = G4(i);
        if (G4 == null || !C3(G4.b)) {
            return null;
        }
        int j2 = j2(i);
        if (nm9.w(i2, i4, j2, 0) >= nm9.g(i2, i4, j2, 0)) {
            return null;
        }
        er9 w2 = w2(i);
        return w2 != null ? w2.getEditText().getText() : er9.z(G4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock Q4(xk0 xk0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!C3(xk0Var.b)) {
            return null;
        }
        Editable V4 = V4(xk0Var);
        int length = V4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock != null) {
            try {
                N2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        er9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final xk9 R2() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return (xk9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                return ((er9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] R3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, er9.y(((xk0) this.V3.get(size2)).b).length()};
            }
            int length = er9.y(((xk0) arrayList.get(i2)).b).length();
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
    public final boolean R4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        xk0 xk0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        vl9 vl9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        vl9 vl9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.t3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        xk0 xk0Var2 = (xk0) arrayList3.get(i5);
                        if (!xk0Var2.i && !z3(xk0Var2) && !G3(xk0Var2.b) && !n3(xk0Var2.b) && !(xk0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    xk0Var = (xk0) arrayList3.get(i);
                    xk0 xk0Var3 = (xk0) arrayList3.get(i2);
                    z = er9.z(xk0Var.b);
                    z2 = i != i2 ? z : er9.z(xk0Var3.b);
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
                    vl9Var = this.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !H3((xk0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock V3 = V3(xk0Var.b);
                            er9.b(V3, subSequence);
                            arrayList2.add(0, new xk0(V3, xk0Var.c, xk0Var.d));
                        }
                        xk0Var = (xk0) m00.g(1, arrayList);
                        if (xk0Var != null) {
                            boolean z32 = z3(xk0Var);
                            TL_iv.PageBlock pageBlock = xk0Var.b;
                            if (z32) {
                                i6 = gr9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || E3(pageBlock)) && (z3 = er9.z(xk0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock V32 = V3(xk0Var3.b);
                                er9.b(V32, subSequence2);
                                arrayList2.add(new xk0(V32, xk0Var3.c, xk0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (xk0) arrayList2.get(i7));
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
                        CharSequence z4 = er9.z(((xk0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        er9.b(xk0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    z4();
                    this.v3.e(false);
                    this.g3.O(false);
                    vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                    post(new em9(this, xk0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                xk0Var = (xk0) arrayList3.get(i);
                xk0 xk0Var32 = (xk0) arrayList3.get(i2);
                z = er9.z(xk0Var.b);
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
                vl9Var = this.R3;
                if (vl9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                xk0Var = (xk0) m00.g(1, arrayList);
                if (xk0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                z4();
                this.v3.e(false);
                this.g3.O(false);
                vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                }
                post(new em9(this, xk0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean S1(xk0 xk0Var, xk0 xk0Var2, int i) {
        if (C3(xk0Var.b)) {
            TL_iv.PageBlock pageBlock = xk0Var2.b;
            ArrayList arrayList = xk0Var2.k;
            if (C3(pageBlock)) {
                View I1 = I1(xk0Var2);
                if (I1 instanceof er9) {
                    xk9 editText = ((er9) I1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = yw3.n(er9.z(xk0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, E3(xk0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        er9.b(xk0Var.b, editText.getText());
                        xk0Var2.b = xk0Var.b;
                        xk0Var2.c = xk0Var.c;
                        xk0Var2.d = xk0Var.d;
                        xk0Var2.e = xk0Var.e;
                        xk0Var2.f = xk0Var.f;
                        arrayList.clear();
                        arrayList.addAll(xk0Var.k);
                        this.t3.remove(i - 1);
                        z2();
                        z4();
                        i5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final xk0 S2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                if (er9Var.getEditText().isFocused() || (er9Var.l() && er9Var.h.isFocused())) {
                    return er9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int S3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            xk0 xk0Var = (xk0) arrayList.get(i3);
            if (z3(xk0Var)) {
                i2++;
            } else if (xk0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void S4(View view) {
        zc9 U;
        int b;
        if (view == null || this.h3 == null || !this.k3 || (U = U(view)) == null || (b = U.b()) < 0 || this.g3.H(b) < 0) {
            return;
        }
        this.I3 = true;
        wm9 wm9Var = this.v3;
        if (wm9Var.w()) {
            wm9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.h3.s(U);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T1(TL_iv.PageBlock pageBlock) {
        vl9 vl9Var;
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.d();
        }
        xk0 S2 = S2();
        if (S2 == null) {
            S2 = this.k4;
        }
        ArrayList arrayList = this.t3;
        int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
        if (indexOf >= 0 && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = hk9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) S2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            S2.k.add(Long.valueOf(a));
            S2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !S2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = S2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && S2.g == null && er9.y(pageBlock2).isEmpty()) {
                S2.b = pageBlock;
                this.k4 = S2;
                if (n3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(S2) + 1;
                    if (indexOf2 >= arrayList.size() || G3(((xk0) arrayList.get(indexOf2)).b)) {
                        xk0 xk0Var = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            xk0Var.k.addAll(S2.k);
                        }
                        arrayList.add(indexOf2, xk0Var);
                        S2 = xk0Var;
                    } else {
                        S2 = (xk0) arrayList.get(indexOf2);
                    }
                }
                this.g3.O(false);
                vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.h();
                }
                post(new cm9(this, S2, b));
            }
        }
        xk0 xk0Var2 = new xk0(pageBlock, 0, 0);
        if (z) {
            xk0Var2.k.addAll(S2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, xk0Var2);
        } else {
            arrayList.add(xk0Var2);
        }
        S2 = xk0Var2;
        this.k4 = S2;
        if (n3(pageBlock)) {
        }
        this.g3.O(false);
        vl9Var = this.R3;
        if (vl9Var != null) {
        }
        post(new cm9(this, S2, b));
    }

    public final rq9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return W2((xk9) findFocus);
        }
        return null;
    }

    public final void T4(xk0 xk0Var, t37 t37Var, rr6 rr6Var) {
        mo9 mo9Var = (mo9) this.h4.remove(t37Var);
        if (mo9Var != null) {
            mo9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        ho9 ho9Var = (ho9) identityHashMap.remove(t37Var);
        if (ho9Var != null) {
            ho9Var.a();
        }
        t37Var.a = (byte) 1;
        t37Var.f = 0.0f;
        ho9 ho9Var2 = new ho9(this.n3, rr6Var, new un3((ViewGroup) this, (Object) t37Var, (Object) xk0Var, (byte) 29));
        identityHashMap.put(t37Var, ho9Var2);
        if (ho9Var2.f || ho9Var2.h || ho9Var2.n) {
            return;
        }
        ho9Var2.f = true;
        int i = rr6Var.F;
        int i2 = rr6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(rr6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        vjc vjcVar = null;
        r8 = null;
        ArrayList arrayList = null;
        vjcVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = rr6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            vjc vjcVar2 = new vjc();
            vjcVar2.a = 0L;
            vjcVar2.d = 0.0f;
            long j = 3000;
            vjcVar2.b = Math.min(3000L, rr6Var.t);
            while (true) {
                long j2 = vjcVar2.b;
                if (j2 <= 0) {
                    vjcVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    vjcVar2.b = j2 << 1;
                }
            }
            vjcVar2.e = j;
            vjcVar2.f = 1;
            vjcVar2.g = 0;
            vjcVar2.o = rr6Var.I;
            vjcVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            vjcVar2.r = j;
            vjcVar2.n = 30;
            vjcVar2.v = j;
            vjcVar2.A = rr6Var.o;
            String str = rr6Var.k;
            if (str != null) {
                vjcVar2.B = str;
                ArrayList arrayList2 = rr6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = rr6Var.q;
                }
                vjcVar2.G = arrayList;
            } else {
                vjcVar2.B = rr6Var.j;
                vjcVar2.G = rr6Var.p;
            }
            vjcVar2.I = true;
            jr6 jr6Var = rr6Var.A;
            if (jr6Var != null) {
                int i5 = jr6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * jr6Var.e);
                i2 = (int) (i2 * jr6Var.f);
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
                i7 = Math.max(1, Math.round(i7 / 16.0f)) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = Math.max(1, Math.round(i8 / 16.0f)) << 4;
            }
            vjcVar2.k = i7;
            vjcVar2.h = i7;
            vjcVar2.l = i8;
            vjcVar2.i = i8;
            vjcVar2.m = -1;
            vjcVar2.t = true;
            vjcVar2.c = 0L;
            vjcVar = vjcVar2;
        }
        ho9Var2.d = vjcVar;
        if (vjcVar == null || !vjcVar.b()) {
            ho9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(ud4.A(4), "rich_anim_" + wja.p() + ".mp4").getAbsolutePath();
        ho9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        z77 z77Var = new z77(ho9Var2.a, tL_message, null, false, false);
        ho9Var2.c = z77Var;
        z77Var.r0 = ho9Var2.d;
        or7 f3 = or7.f(ho9Var2.a);
        f3.a(ho9Var2, or7.a2);
        f3.a(ho9Var2, or7.b2);
        f3.a(ho9Var2, or7.c2);
        MediaController.z().j0(ho9Var2.c, false, false, false);
    }

    public final TLRPC.Document U2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.t3.size(); i2++) {
            for (t37 t37Var : T3((xk0) this.t3.get(i2))) {
                if (t37Var != null && (document2 = t37Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.s3;
        if (richMessage != null && (arrayList = richMessage.documents) != null) {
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
        HashMap hashMap = go9.a;
        synchronized (go9.class) {
            document = j != 0 ? (TLRPC.Document) go9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void U4(xk0 xk0Var, t37 t37Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        mo9 mo9Var = (mo9) identityHashMap.remove(t37Var);
        if (mo9Var != null) {
            mo9Var.b();
        }
        mo9 mo9Var2 = new mo9(this.n3, str, z, i, i2, i3, new vm9(this, t37Var, xk0Var));
        identityHashMap.put(t37Var, mo9Var2);
        mo9Var2.d();
    }

    public final void V1(xk0 xk0Var, rr6 rr6Var) {
        in9 in9Var;
        if (xk0Var == null || !F3(xk0Var.b)) {
            return;
        }
        String str = rr6Var.h;
        if (str == null) {
            str = rr6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        t37 W3 = W3(rr6Var, str2);
        boolean c = ho9.c(rr6Var);
        TL_iv.PageBlock pageblockvideo = (rr6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (D3(xk0Var.b)) {
            i3(xk0Var.b).add(pageblockvideo);
            ArrayList arrayList = xk0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                xk0Var.h = arrayList;
            }
            arrayList.add(W3);
        } else {
            t37 t37Var = xk0Var.g;
            if (t37Var == null || t37Var.a == 0) {
                xk0Var.b = pageblockvideo;
                xk0Var.g = W3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = xk0Var.b.caption;
                dk9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(xk0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                xk0Var.h = arrayList3;
                arrayList3.add(xk0Var.g);
                xk0Var.h.add(W3);
                xk0Var.g = null;
                xk0Var.b = pageblockcollage;
            }
        }
        this.g3.O(false);
        u4(xk0Var);
        if (c) {
            T4(xk0Var, W3, rr6Var);
            in9Var = this;
        } else {
            in9Var = this;
            in9Var.U4(xk0Var, W3, str2, rr6Var.b, rr6Var.F, rr6Var.G, rr6Var.E);
        }
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        in9Var.p3.onContentChanged();
    }

    public final int V2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (!xk0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    xk0 xk0Var2 = (xk0) arrayList.get(i5);
                    if (z3(xk0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) xk0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (xk0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (!G3(pageBlock) || n3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable V4(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        return I1 instanceof er9 ? ((er9) I1).getEditText().getText() : er9.z(xk0Var.b);
    }

    public final void W1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        TL_iv.RichMessage richMessage2 = this.s3;
        if (richMessage2 == null) {
            this.s3 = richMessage;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null) {
                richMessage2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null) {
                this.s3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Y2(arrayList4, richMessage.blocks, this.u3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            C4((xk0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.t3;
        int size = arrayList5.size();
        xk0 S2 = S2();
        if (S2 != null && (indexOf = arrayList5.indexOf(S2)) >= 0) {
            TL_iv.PageBlock pageBlock = S2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && er9.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        Y3();
        z4();
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.onContentChanged();
        }
    }

    public final xk9 W4(int i, int i2) {
        View I4 = I4(i);
        if (I4 instanceof rq9) {
            return ((rq9) I4).n(i2);
        }
        return null;
    }

    public final xk0 X1(xk0 xk0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        xk0 xk0Var2 = (xk0) arrayList.get(i2);
        if (xk0Var2.t != 0) {
            return xk0Var2;
        }
        return null;
    }

    public final void X2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                er9Var.f.K();
                er9Var.h.K();
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).getEditText().K();
            }
        }
    }

    public final xk0 X3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i >= arrayList.size()) {
                return null;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (!xk0Var.i) {
                if (xk0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    if (G3(pageBlock) && !n3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return xk0Var;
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
    public final boolean Y1(int i, int i2, int i3, int i4, String[] strArr) {
        qec qecVar;
        String str;
        rq9 rq9Var;
        eob model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        vl9 vl9Var;
        int i6 = i2;
        int i7 = i4;
        xk0 G4 = G4(i);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        xk0 xk0Var = (xk0) arrayList.get(indexOf);
        xk0 xk0Var2 = (xk0) arrayList.get(indexOf2);
        wm9 wm9Var = this.v3;
        int i8 = 1;
        if (indexOf == indexOf2 && z3(xk0Var)) {
            View I1 = I1(xk0Var);
            if (!(I1 instanceof lk9) || !(xk0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            xk9 editText = ((lk9) I1).getEditText();
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.d();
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
            int w = nm9.w(i6, i7, length4, 0);
            spannableStringBuilder.replace(w, nm9.g(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) xk0Var.b).title = gr9.f(spannableStringBuilder);
            int length5 = sb2.length() + w;
            wm9Var.e(false);
            vl9 vl9Var3 = this.R3;
            if (vl9Var3 != null) {
                vl9Var3.h();
            }
            post(new jm9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            qecVar = this.g3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                vl9 vl9Var4 = this.R3;
                if (vl9Var4 != null) {
                    vl9Var4.d();
                }
                TL_iv.PageBlock pageBlock = xk0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = xk0Var2.b instanceof TL_iv.pageBlockTable;
                gn9 gn9Var = this.p3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = wm9Var.q0;
                        int i13 = wm9Var.t0;
                        View I12 = I1(xk0Var);
                        if ((I12 instanceof rq9) && (model = (rq9Var = (rq9) I12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            byte b2 = 4;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = xk0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    vl9 vl9Var5 = this.R3;
                                    if (vl9Var5 != null) {
                                        vl9Var5.d();
                                    }
                                    String l = gr9.l(pageblocktable.title);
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
                                    xk9 titleEditText = rq9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    wm9Var.e(false);
                                    vl9 vl9Var6 = this.R3;
                                    if (vl9Var6 != null) {
                                        vl9Var6.h();
                                    }
                                    gn9Var.onContentChanged();
                                    post(new jm9(titleEditText, length6, b2));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    vl9 vl9Var7 = this.R3;
                                    if (vl9Var7 != null) {
                                        vl9Var7.d();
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
                                        String g = eob.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        eob.c(pagetablecell, str3);
                                        uq9 m = rq9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = eob.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        eob.c(pagetablecell, concat);
                                        uq9 m2 = rq9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            eob.c(pagetablecell3, "");
                                            uq9 m3 = rq9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = eob.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        eob.c(pagetablecell2, substring);
                                        uq9 m4 = rq9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    wm9Var.e(false);
                                    vl9 vl9Var8 = this.R3;
                                    if (vl9Var8 != null) {
                                        vl9Var8.h();
                                    }
                                    post(new z39(rq9Var, pagetablecell, i19, b2));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean n3 = n3(pageBlock);
                    boolean n32 = n3(xk0Var2.b);
                    if (n3) {
                        if (n32 && indexOf == indexOf2) {
                            View I13 = I1(xk0Var);
                            if (I13 instanceof ek9) {
                                ek9 ek9Var = (ek9) I13;
                                xk9 captionEditText = ek9Var.getCaptionEditText();
                                vl9 vl9Var9 = this.R3;
                                if (vl9Var9 != null) {
                                    vl9Var9.d();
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
                                int w2 = nm9.w(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(w2, nm9.g(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                ek9Var.b();
                                int length8 = sb8.length() + w2;
                                wm9Var.e(false);
                                vl9 vl9Var10 = this.R3;
                                if (vl9Var10 != null) {
                                    vl9Var10.h();
                                }
                                post(new jm9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!n32) {
                        if (indexOf == indexOf2 && er9.n(xk0Var.b) && wm9Var.q0 == i11 && wm9Var.t0 == i11) {
                            View I14 = I1(xk0Var);
                            if (I14 instanceof er9) {
                                er9 er9Var = (er9) I14;
                                xk9 authorEditText = er9Var.getAuthorEditText();
                                vl9 vl9Var11 = this.R3;
                                if (vl9Var11 != null) {
                                    vl9Var11.d();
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
                                int w3 = nm9.w(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(w3, nm9.g(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                er9Var.v();
                                int length10 = sb10.length() + w3;
                                wm9Var.e(false);
                                vl9 vl9Var12 = this.R3;
                                if (vl9Var12 != null) {
                                    vl9Var12.h();
                                }
                                gn9Var.onContentChanged();
                                post(new jm9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = er9.z(xk0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : er9.z(xk0Var2.b);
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
                            er9.b(xk0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            er9.b(xk0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = xk0Var.c;
                                int i25 = xk0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new xk0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            er9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = xk0Var.c;
                            int i27 = xk0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new xk0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        z4();
                        xk0 xk0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (xk0) arrayList.get(indexOf);
                        byte b3 = 0;
                        wm9Var.e(false);
                        qecVar.O(false);
                        vl9 vl9Var13 = this.R3;
                        if (vl9Var13 != null) {
                            vl9Var13.h();
                        }
                        post(new em9(this, xk0Var3, length2, b3));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((xk0) arrayList.get(i10)).i || z3((xk0) arrayList.get(i10))) {
                break;
            }
            i10++;
            i8 = z ? 1 : 0;
        }
        int i28 = indexOf;
        while (i28 > 0 && J2(i28) > 0) {
            i28--;
        }
        int i29 = indexOf2;
        while (true) {
            i5 = i29 + 1;
            if (i5 >= arrayList.size() || J2(i5) <= 0) {
                break;
            }
            i29 = i5;
        }
        xk0 xk0Var4 = (xk0) arrayList.get(indexOf);
        xk0 xk0Var5 = (xk0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || z3(xk0Var4) || xk0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || z3(xk0Var5) || xk0Var5.i) ? z ? 1 : 0 : false;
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
        vl9 vl9Var14 = this.R3;
        if (vl9Var14 != null) {
            vl9Var14.d();
        }
        if (!z8) {
            String y = er9.y(xk0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = er9.y(xk0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            er9.c(xk0Var4.b, substring2 + sb12 + str);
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
                xk0Var4 = new xk0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), xk0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    xk0Var4 = new xk0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(xk0Var4);
                    length3 = r6;
                }
                z4();
                wm9Var.e(r6);
                qecVar.O(r6);
                vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.h();
                }
                post(new em9(this, xk0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = er9.y(xk0Var5.b);
            er9.c(xk0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            xk0Var4 = xk0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        z4();
        wm9Var.e(r6);
        qecVar.O(r6);
        vl9Var = this.R3;
        if (vl9Var != null) {
        }
        post(new em9(this, xk0Var4, length3, (byte) 3));
        return z;
    }

    public final void Y3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (!xk0Var.k.isEmpty() && er9.n(xk0Var.b)) {
                long a = hk9.a();
                TL_iv.RichText h = er9.h(xk0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.u3.put(Long.valueOf(a), h);
                }
                xk0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = xk0Var.b.text;
                xk0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void Z1() {
        er9 er9Var;
        xk0 xk0Var;
        br9 br9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof er9) && (xk0Var = (er9Var = (er9) childAt).y) != null && (br9Var = er9Var.E) != null) {
                er9Var.d(xk0Var, br9Var, er9Var.F);
            }
        }
    }

    public final void Z3(xk0 xk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf < 0) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        xk0Var2.k.addAll(xk0Var.k);
        arrayList.add(indexOf + 1, xk0Var2);
        z4();
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        post(new cm9(this, xk0Var2, (byte) 24));
    }

    public final void Z4() {
        int[] J4 = J4();
        if (J4 != null) {
            int i = J4[0];
            int i2 = J4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                if (J3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        xk0 xk0Var = (xk0) arrayList.get(i3);
                        boolean z = xk0Var.i;
                        ArrayList arrayList2 = xk0Var.k;
                        if (!z && !z3(xk0Var)) {
                            if (er9.n(xk0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = xk0Var.b.text;
                                xk0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                nf4.w(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = hk9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        xk0 xk0Var2 = (xk0) arrayList.get(i4);
                        boolean z2 = xk0Var2.i;
                        ArrayList arrayList3 = xk0Var2.k;
                        if (!z2 && !z3(xk0Var2)) {
                            if (er9.n(xk0Var2.b)) {
                                long a2 = hk9.a();
                                TL_iv.RichText h = er9.h(xk0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.u3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = xk0Var2.b.text;
                                xk0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                z2();
                Y3();
                z4();
                wm9 wm9Var = this.v3;
                boolean z3 = wm9Var != null && wm9Var.w();
                xk0 xk0Var3 = (xk0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                xk0 xk0Var4 = (xk0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.g3.O(false);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                if (z3) {
                    post(new la8((Object) this, (Object) xk0Var3, (Object) xk0Var4, (byte) 27));
                } else {
                    post(new cm9(this, xk0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean a2(int i, int i2) {
        wm9 wm9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] R3 = R3(max);
            int[] R32 = R3(max2);
            xk0 xk0Var = (xk0) this.V3.get(R3[0]);
            if (R3[0] == R32[0] || max == max2) {
                View I1 = I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    xk9 editText = er9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(R3[1], length), Math.min(R32[1], length));
                }
            } else {
                View I12 = I1(xk0Var);
                View I13 = I1(this.V3.get(R32[0]));
                if ((I12 instanceof er9) && (I13 instanceof er9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        wm9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        wm9Var.W(i3, er9.y(((xk0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    er9 er9Var2 = (er9) I12;
                    int length2 = er9Var2.getEditText().length();
                    if (R3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!wm9Var.i0(er9Var2, 0, R3[1], length2)) {
                        er9Var2.A();
                        return true;
                    }
                    wm9Var.a0(0, R32[1], (er9) I13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList a3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        in9 in9Var;
        int i4;
        int i5;
        in9 in9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            xk0 xk0Var = (xk0) arrayList2.get(i6);
            boolean z3 = xk0Var.i;
            ArrayList arrayList3 = xk0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    xk0 xk0Var2 = (xk0) arrayList2.get(i7);
                    if (xk0Var2.k.size() <= i3 || ((Long) xk0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> a3 = this.a3(i6, i7, i3 + 1, true);
                if (a3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (a3.size() == 1 && (a3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = a3.get(0).text != null ? a3.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = a3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (z3(xk0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int S3 = this.S3(i6);
                pageblockdetails.blocks = this.a3(i6 + 1, Math.min(S3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = S3 + 1;
            } else {
                int i8 = xk0Var.c;
                if (i8 <= 0) {
                    L2(xk0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    in9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (xk0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        in9Var = this;
                    } else {
                        z2 = false;
                        in9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock l2 = in9Var.l2(i6, i8, i4, i5, z2, iArr);
                    in9Var2 = in9Var;
                    if (l2 != null) {
                        arrayList.add(l2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = in9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) m00.g(1, arrayList))) {
                nf4.w(1, arrayList);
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
    public final boolean a4(xk0 xk0Var, boolean z) {
        int i;
        boolean z2;
        xk9 editText;
        Editable text;
        int i2;
        vl9 vl9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            ArrayList arrayList2 = xk0Var.k;
            byte b = 1;
            if (E3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                d5(xk0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = xk0Var.c;
            byte b2 = 2;
            int i4 = -1;
            qec qecVar = this.g3;
            if (i3 > 0) {
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.d();
                }
                View I1 = I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    if (er9Var.getEditText().isFocused()) {
                        i4 = er9Var.getEditText().getSelectionEnd();
                    }
                }
                v2(indexOf);
                z4();
                if (!(findFocus() instanceof xk9)) {
                    qecVar.O(false);
                    vl9 vl9Var3 = this.R3;
                    if (vl9Var3 != null) {
                        vl9Var3.h();
                    }
                    post(new mm9(this, xk0Var, b));
                    return true;
                }
                Z1();
                vl9 vl9Var4 = this.R3;
                if (vl9Var4 != null) {
                    vl9Var4.h();
                }
                if (i4 >= 0) {
                    post(new em9(this, xk0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((xk0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            xk0 xk0Var2 = (xk0) arrayList.get(indexOf - 1);
                            if (xk0Var2.k.size() > size) {
                            }
                        }
                        vl9Var = this.R3;
                        if (vl9Var != null) {
                            vl9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        z2();
                        z4();
                        if (findFocus() instanceof xk9) {
                            qecVar.O(false);
                            vl9 vl9Var5 = this.R3;
                            if (vl9Var5 != null) {
                                vl9Var5.h();
                            }
                            post(new mm9(this, xk0Var, b2));
                            return true;
                        }
                        i5();
                        vl9 vl9Var6 = this.R3;
                        if (vl9Var6 != null) {
                            vl9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((xk0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            xk0 xk0Var3 = (xk0) arrayList.get(i5);
                            if (xk0Var3.k.size() > size2) {
                            }
                        }
                    }
                    vl9Var = this.R3;
                    if (vl9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    z2();
                    z4();
                    if (findFocus() instanceof xk9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    xk0 xk0Var4 = (xk0) arrayList.get(i6);
                    if (xk0Var4.i && C3(xk0Var.b)) {
                        View I12 = I1(xk0Var);
                        if ((I12 instanceof er9) && ((er9) I12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                xk0 xk0Var5 = (xk0) arrayList.get(i8);
                                if (!xk0Var5.i) {
                                    if (z3(xk0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                vl9 vl9Var7 = this.R3;
                                if (vl9Var7 != null) {
                                    vl9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((xk0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, xk0Var);
                                xk0 xk0Var6 = (xk0) arrayList.get(indexOf - 2);
                                if (z3(xk0Var6) || xk0Var6.i || !S1(xk0Var6, xk0Var, i6)) {
                                    z4();
                                    i5();
                                }
                                vl9 vl9Var8 = this.R3;
                                if (vl9Var8 != null) {
                                    vl9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (z3(xk0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((xk0) arrayList.get(i2)).i && C3(xk0Var.b)) {
                        View I13 = I1(xk0Var);
                        if ((I13 instanceof er9) && ((er9) I13).getEditText().isFocused()) {
                            vl9 vl9Var9 = this.R3;
                            if (vl9Var9 != null) {
                                vl9Var9.d();
                            }
                            xk9 editText2 = ((er9) I1(xk0Var)).getEditText();
                            CharSequence m = yw3.m(gr9.r(((TL_iv.pageBlockDetails) xk0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            er9.b(xk0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            z4();
                            i5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            vl9 vl9Var10 = this.R3;
                            if (vl9Var10 != null) {
                                vl9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (z3(xk0Var4) || xk0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (z3(xk0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((xk0) arrayList.get(i)).i)) {
                            return true;
                        }
                        vl9 vl9Var11 = this.R3;
                        if (vl9Var11 != null) {
                            vl9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        z4();
                        qecVar.O(false);
                        vl9 vl9Var12 = this.R3;
                        if (vl9Var12 != null) {
                            vl9Var12.h();
                        }
                        post(new mm9(this, xk0Var4, (byte) 3));
                        return true;
                    }
                    boolean G3 = G3(xk0Var4.b);
                    vl9 vl9Var13 = this.R3;
                    byte b3 = 4;
                    if (G3) {
                        if (vl9Var13 != null) {
                            vl9Var13.d();
                        }
                        arrayList.remove(i6);
                        z4();
                        if (!(findFocus() instanceof xk9)) {
                            qecVar.O(false);
                            vl9 vl9Var14 = this.R3;
                            if (vl9Var14 != null) {
                                vl9Var14.h();
                            }
                            post(new mm9(this, xk0Var, b3));
                            return true;
                        }
                        i5();
                        vl9 vl9Var15 = this.R3;
                        if (vl9Var15 != null) {
                            vl9Var15.h();
                            return true;
                        }
                    } else {
                        if (vl9Var13 != null) {
                            vl9Var13.d();
                        }
                        if (!S1(xk0Var4, xk0Var, indexOf)) {
                            View I14 = I1(xk0Var4);
                            ArrayList arrayList5 = this.x4;
                            int indexOf2 = arrayList5.indexOf(xk0Var);
                            if (!(I14 instanceof er9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = er9.z(xk0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) er9.z(xk0Var.b));
                                er9.b(xk0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                z2();
                                z4();
                                qecVar.O(false);
                                vl9 vl9Var16 = this.R3;
                                if (vl9Var16 != null) {
                                    vl9Var16.h();
                                }
                                post(new em9(this, xk0Var4, length2, (byte) 5));
                                return true;
                            }
                            er9 er9Var2 = (er9) I14;
                            xk9 editText3 = er9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = er9.z(xk0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            er9.b(xk0Var4.b, editText3.getText());
                            View I15 = I1(xk0Var);
                            if (!(I15 instanceof er9) || (text = (editText = ((er9) I15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            er9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean z22 = z2();
                            z4();
                            if (z22) {
                                qecVar.O(false);
                                vl9 vl9Var17 = this.R3;
                                if (vl9Var17 != null) {
                                    vl9Var17.h();
                                }
                                post(new em9(this, xk0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            qecVar.T();
                            w4(indexOf);
                            hc9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            qecVar.s(indexOf2);
                            if ((xk0Var4.d > 0 || xk0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                qecVar.l(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new dm9(this, itemAnimator, (byte) 2));
                            vl9 vl9Var18 = this.R3;
                            if (vl9Var18 == null) {
                                return z2;
                            }
                            vl9Var18.h();
                            return z2;
                        }
                        vl9 vl9Var19 = this.R3;
                        if (vl9Var19 != null) {
                            vl9Var19.h();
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
    public final void a5(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        xk0 xk0Var2;
        vl9 vl9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0) {
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.d();
            }
            xk0Var.b = pageBlock;
            xk0Var.c = i;
            xk0Var.d = i2;
            xk0Var.e = z;
            xk0Var.f = z2;
            z4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || G3(((xk0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new xk0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (G3(pageBlock)) {
                if (F3(pageBlock) && xk0Var.g == null) {
                    xk0Var.g = new t37();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || G3(((xk0) arrayList.get(i4)).b)) {
                    xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, xk0Var2);
                } else {
                    xk0Var2 = (xk0) arrayList.get(i4);
                }
                if (xk0Var2 == xk0Var || z3 || G3(pageBlock) || !(findFocus() instanceof xk9)) {
                    this.g3.O(false);
                    vl9Var = this.R3;
                    if (vl9Var != null) {
                        vl9Var.h();
                    }
                    post(new cm9(this, xk0Var2, (byte) 17));
                }
                Z1();
                vl9 vl9Var3 = this.R3;
                if (vl9Var3 != null) {
                    vl9Var3.h();
                }
                View I1 = I1(xk0Var);
                if (I1 instanceof er9) {
                    er9 er9Var = (er9) I1;
                    er9Var.A();
                    er9Var.getEditText().setSelection(er9Var.getEditText().length());
                    return;
                }
                return;
            }
            xk0Var2 = xk0Var;
            if (xk0Var2 == xk0Var) {
            }
            this.g3.O(false);
            vl9Var = this.R3;
            if (vl9Var != null) {
            }
            post(new cm9(this, xk0Var2, (byte) 17));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2() {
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
            ArrayList arrayList6 = this.t3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            xk0 xk0Var = (xk0) arrayList6.get(i6);
            ArrayList arrayList7 = xk0Var.j;
            ArrayList arrayList8 = xk0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (xk0Var.i) {
                if (!arrayList.isEmpty()) {
                    nf4.w(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new hk9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((hk9) arrayList.get(i9));
                }
                int max = Math.max(i5, xk0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = xk0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(hk9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !G3(xk0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(xk0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new hk9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new hk9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (z3(xk0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) xk0Var.b).open;
                    hk9.a();
                    arrayList.add(new hk9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (er9.n(xk0Var.b)) {
                    hk9.a();
                    arrayList7.add(new hk9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList b3() {
        return a3(0, this.t3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b4(xk0 xk0Var, boolean z) {
        int i;
        vl9 vl9Var;
        int indexOf = this.t3.indexOf(xk0Var);
        if (indexOf >= 0) {
            View I1 = I1(xk0Var);
            if (I1 instanceof er9) {
                er9 er9Var = (er9) I1;
                if (er9Var.getEditText().isFocused()) {
                    i = er9Var.getEditText().getSelectionEnd();
                    vl9Var = this.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    if (s3(indexOf, z, false)) {
                        z4();
                        if (findFocus() instanceof xk9) {
                            Z1();
                        } else {
                            this.g3.O(false);
                        }
                        vl9 vl9Var2 = this.R3;
                        if (vl9Var2 != null) {
                            vl9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new em9(this, xk0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            vl9Var = this.R3;
            if (vl9Var != null) {
            }
            if (s3(indexOf, z, false)) {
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
    public final boolean b5() {
        rq9 rq9Var;
        int[] k5;
        int[] k52;
        ArrayList arrayList;
        boolean z;
        int length;
        ek9 ek9Var;
        er9 er9Var;
        int m;
        if (this.t3.isEmpty()) {
            return false;
        }
        wm9 wm9Var = this.v3;
        boolean w = wm9Var.w();
        SparseIntArray sparseIntArray = wm9Var.y0;
        pbb pbbVar = wm9Var.m0;
        frb frbVar = null;
        if (w) {
            int i = wm9Var.p0;
            if (i == wm9Var.s0) {
                View I4 = I4(i);
                if ((I4 instanceof rq9) && (((k5 = k5((rq9Var = (rq9) I4))) == null || wm9Var.q0 != 0 || wm9Var.r0 != 0 || wm9Var.t0 != k5[0] || wm9Var.u0 != k5[1]) && (k52 = k5(rq9Var)) != null)) {
                    int i2 = k52[0];
                    int i3 = k52[1];
                    ArrayList arrayList2 = wm9Var.A0;
                    int c0 = wm9Var.c0(rq9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        wm9Var.W = rq9Var;
                        wm9Var.s0 = c0;
                        wm9Var.p0 = c0;
                        wm9Var.q0 = 0;
                        wm9Var.t0 = i2;
                        wm9Var.r0 = 0;
                        wm9Var.u0 = i3;
                        wm9Var.u = 0;
                        wm9Var.v = i3;
                        wm9Var.B0 = c0;
                        wm9Var.D0 = 0;
                        wm9Var.C0 = 0;
                        wm9Var.g0(rq9Var, c0);
                        arrayList2.clear();
                        rq9Var.k(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            wm9Var.a = ((qrb) arrayList2.get(0)).getX();
                            wm9Var.b = ((qrb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            wm9Var.a = ((qrb) arrayList2.get(0)).getX();
                            wm9Var.b = ((qrb) arrayList2.get(0)).getY();
                        }
                        rrb rrbVar = wm9Var.C;
                        if (rrbVar != null) {
                            rrbVar.setVisibility(0);
                        }
                        wm9Var.S();
                        wm9Var.v();
                        wm9Var.t();
                        gl.r(pbbVar);
                        gl.d3(pbbVar);
                        w5f w5fVar = wm9Var.D;
                        if (w5fVar != null) {
                            w5fVar.a(true);
                        }
                        rq9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            xk9 R2 = R2();
            if (R2 != 0 && R2.getText() != null && (length = R2.getText().length()) > 0) {
                rq9 W2 = W2(R2);
                if (W2 != null) {
                    if (R2 == W2.getTitleEditText()) {
                        m = 0;
                    } else {
                        uq9 q = W2.q(R2);
                        m = q != null ? W2.m(q.b) : -1;
                    }
                    if (m >= 0) {
                        R2.setSelection(R2.getSelectionEnd());
                        z = wm9Var.i0(W2, m, 0, length);
                    }
                } else {
                    if (!(R2 instanceof ek9)) {
                        ViewParent parent = R2.getParent();
                        while (true) {
                            if (parent == null) {
                                ek9Var = null;
                                break;
                            }
                            if (parent instanceof ek9) {
                                ek9Var = (ek9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        ek9Var = (ek9) R2;
                    }
                    if (ek9Var instanceof frb) {
                        R2.setSelection(R2.getSelectionEnd());
                        z = wm9Var.i0((frb) ek9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = R2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                er9Var = null;
                                break;
                            }
                            if (parent2 instanceof er9) {
                                er9Var = (er9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (er9Var != null) {
                            int i4 = R2 == er9Var.getAuthorEditText() ? 1 : 0;
                            R2.setSelection(R2.getSelectionEnd());
                            z = wm9Var.i0(er9Var, i4, 0, length);
                        }
                    }
                }
            }
            z = false;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.x4;
            if (i5 >= arrayList.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList.get(i5);
            long j = xk0Var.t;
            if (j != 0) {
                wm9Var.W(i5, gr9.l((TL_iv.RichText) this.u3.get(Long.valueOf(j))));
            } else {
                wm9Var.W(i5, er9.y(xk0Var.b));
                if (er9.n(xk0Var.b)) {
                    String l = gr9.l(er9.h(xk0Var.b));
                    if (!l.isEmpty()) {
                        wm9Var.w0.put(65536 + i5, grb.X(l));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        xk0 xk0Var2 = (xk0) arrayList.get(size);
        String l2 = (xk0Var2.t == 0 && er9.n(xk0Var2.b)) ? gr9.l(er9.h(xk0Var2.b)) : "";
        if (l2.isEmpty()) {
            wm9Var.h0(0, size);
            return true;
        }
        int length2 = l2.length();
        if (size >= 0) {
            if (wm9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= wm9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = wm9Var.F.getChildAt(i6);
                    if (childAt instanceof frb) {
                        frb frbVar2 = (frb) childAt;
                        if (wm9Var.c0(frbVar2) == size) {
                            frbVar = frbVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            wm9Var.W = frbVar;
            wm9Var.u = 0;
            wm9Var.v = length2;
            wm9Var.p0 = 0;
            wm9Var.s0 = size;
            wm9Var.q0 = 0;
            wm9Var.t0 = 1;
            wm9Var.r0 = 0;
            wm9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            wm9Var.B0 = 0;
            wm9Var.D0 = 0;
            wm9Var.C0 = 0;
            rrb rrbVar2 = wm9Var.C;
            if (rrbVar2 != null) {
                rrbVar2.setVisibility(0);
            }
            wm9Var.S();
            wm9Var.v();
            wm9Var.t();
            gl.r(pbbVar);
            gl.d3(pbbVar);
            w5f w5fVar2 = wm9Var.D;
            if (w5fVar2 != null) {
                w5fVar2.a(true);
            }
        }
        return true;
    }

    public final void c2(z77 z77Var) {
        TLRPC.Document F0;
        if (z77Var == null || (F0 = z77Var.F0()) == null) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        xk0 xk0Var = new xk0(pageblockaudio, 0, 0);
        t37 t37Var = new t37();
        xk0Var.g = t37Var;
        t37Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = z77Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            t37 t37Var2 = xk0Var.g;
            t37Var2.i = F0;
            t37Var2.e = str;
            t37Var2.a = (byte) 1;
            t37Var2.f = 0.0f;
        } else {
            t37Var.h = F0;
            t37Var.i = F0;
            t37Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        w3(xk0Var);
        if (z) {
            t37 t37Var3 = xk0Var.g;
            String str2 = t37Var3.e;
            IdentityHashMap identityHashMap = this.h4;
            mo9 mo9Var = (mo9) identityHashMap.remove(t37Var3);
            if (mo9Var != null) {
                mo9Var.b();
            }
            mo9 mo9Var2 = new mo9(this.n3, str2, F0, new um9(this, t37Var3, xk0Var));
            identityHashMap.put(t37Var3, mo9Var2);
            mo9Var2.d();
        }
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        this.p3.onContentChanged();
    }

    public final boolean c3() {
        ArrayList arrayList = this.t3;
        xk0 xk0Var = arrayList.isEmpty() ? null : (xk0) m00.g(1, arrayList);
        if (xk0Var != null && !G3(xk0Var.b) && !xk0Var.i && !z3(xk0Var) && !M2(xk0Var.b)) {
            if (!(I1(xk0Var) instanceof er9)) {
                return false;
            }
            g3(xk0Var);
            return true;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(xk0Var2);
        this.g3.O(false);
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        post(new cm9(this, xk0Var2, (byte) 20));
        return true;
    }

    public final void c4() {
        if (this.Q3) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.h();
        }
        this.p3.d();
        v4();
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
    public final boolean c5(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        uq9 m;
        int lineForVertical3;
        if (view != 0) {
            wm9 wm9Var = this.v3;
            if (!wm9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof er9) {
                    er9 er9Var = (er9) view;
                    xk9 xk9Var = er9Var.h;
                    xk9 xk9Var2 = er9Var.f;
                    LinearLayout linearLayout = er9Var.b;
                    if (er9.x(xk9Var2, xk9Var2.getLeft() + linearLayout.getLeft(), xk9Var2.getTop() + linearLayout.getTop(), left, top) || (xk9Var.getVisibility() == 0 && er9.x(xk9Var, xk9Var.getLeft(), xk9Var.getTop(), left, top))) {
                        wm9Var.j0(er9Var, left, top);
                        wm9Var.k0();
                        return true;
                    }
                } else if (view instanceof rq9) {
                    rq9 rq9Var = (rq9) view;
                    qq9 qq9Var = rq9Var.x;
                    mn9 mn9Var = rq9Var.s;
                    tq9 tq9Var = rq9Var.w;
                    TL_iv.pageTableCell o = rq9Var.o(left, top);
                    if (o != null && (m = tq9Var.m(o)) != null) {
                        xk9 xk9Var3 = m.a;
                        int scrollX = mn9Var.getScrollX() + (((left - mn9Var.getLeft()) - qq9Var.getLeft()) - tq9Var.getLeft());
                        int top2 = ((top - mn9Var.getTop()) - qq9Var.getTop()) - tq9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - xk9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - xk9Var3.getTop();
                        Layout layout = xk9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - xk9Var3.getPaddingTop();
                            int paddingLeft = left2 - xk9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    xk9 xk9Var4 = rq9Var.r;
                    Layout layout2 = xk9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (xk9Var4.getPaddingLeft() + xk9Var4.getLeft());
                        int paddingTop2 = top - (xk9Var4.getPaddingTop() + xk9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof ek9) {
                    if (((ek9) view).a(left, top)) {
                        wm9Var.j0(view, left, top);
                        wm9Var.k0();
                        return true;
                    }
                } else if (view instanceof lk9) {
                    lk9 lk9Var = (lk9) view;
                    xk9 xk9Var5 = lk9Var.d;
                    Layout layout3 = xk9Var5.getLayout();
                    if (layout3 != null && xk9Var5.length() != 0) {
                        int paddingLeft3 = left - (xk9Var5.getPaddingLeft() + xk9Var5.getLeft());
                        int paddingTop3 = top - (xk9Var5.getPaddingTop() + xk9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = gl.M(24.0f);
                            int max = Math.max(0, (xk9Var5.getWidth() - xk9Var5.getPaddingLeft()) - xk9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                wm9Var.j0(lk9Var, left, top);
                                wm9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof bo9) {
                    bo9 bo9Var = (bo9) view;
                    if (bo9Var.x != null) {
                        int[] iArr = new int[4];
                        bo9Var.i(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            wm9Var.j0(view, left, top);
                            wm9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void d2(String str) {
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
            e2(tL_document, str);
        }
    }

    public final void d3(xk0 xk0Var, boolean z) {
        View I1 = I1(xk0Var);
        if (!(I1 instanceof jq9)) {
            e3(xk0Var, z);
            return;
        }
        xk9 xk9Var = ((jq9) I1).r;
        xk9Var.O();
        xk9Var.setSelection(z ? xk9Var.length() : 0);
    }

    public final void d4() {
        int length;
        int w;
        int g;
        int length2;
        int w2;
        int g2;
        int length3;
        int w3;
        int g3;
        int length4;
        int w4;
        int g4;
        xk9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        wm9 wm9Var = this.v3;
        if (N3) {
            int i = wm9Var.p0;
            int i2 = wm9Var.q0;
            if (i2 != wm9Var.t0 || (W4 = W4(i, i2)) == null || (w5 = nm9.w(wm9Var.r0, wm9Var.u0, (length5 = W4.length()), 0)) >= (g5 = nm9.g(wm9Var.r0, wm9Var.u0, length5, 0))) {
                return;
            }
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            if (gr9.h(W4.getText(), w5, g5)) {
                gr9.n(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                v4();
            }
            W4.V1 = w5;
            W4.W1 = g5;
            W4.C();
            return;
        }
        if (A3()) {
            int i3 = wm9Var.p0;
            xk9 K2 = K2(i3);
            if (K2 == null || (w4 = nm9.w(wm9Var.r0, wm9Var.u0, (length4 = K2.length()), 0)) >= (g4 = nm9.g(wm9Var.r0, wm9Var.u0, length4, 0))) {
                return;
            }
            vl9 vl9Var3 = this.R3;
            if (vl9Var3 != null) {
                vl9Var3.d();
            }
            if (gr9.h(K2.getText(), w4, g4)) {
                gr9.n(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                vl9 vl9Var4 = this.R3;
                if (vl9Var4 != null) {
                    vl9Var4.h();
                }
                v4();
            }
            K2.V1 = w4;
            K2.W1 = g4;
            K2.C();
            return;
        }
        if (y3()) {
            int i4 = wm9Var.p0;
            xk9 u2 = u2(i4);
            if (u2 == null || (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = u2.length()), 0)) >= (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                return;
            }
            vl9 vl9Var5 = this.R3;
            if (vl9Var5 != null) {
                vl9Var5.d();
            }
            if (gr9.h(u2.getText(), w3, g3)) {
                gr9.n(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                vl9 vl9Var6 = this.R3;
                if (vl9Var6 != null) {
                    vl9Var6.h();
                }
                v4();
            }
            u2.V1 = w3;
            u2.W1 = g3;
            u2.C();
            return;
        }
        if (I3()) {
            int i5 = wm9Var.p0;
            xk9 q4 = q4(i5);
            if (q4 == null || (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = q4.length()), 0)) >= (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                return;
            }
            vl9 vl9Var7 = this.R3;
            if (vl9Var7 != null) {
                vl9Var7.d();
            }
            if (gr9.h(q4.getText(), w2, g2)) {
                gr9.n(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                vl9 vl9Var8 = this.R3;
                if (vl9Var8 != null) {
                    vl9Var8.h();
                }
                v4();
            }
            q4.V1 = w2;
            q4.W1 = g2;
            q4.C();
            return;
        }
        er9 O4 = O4();
        if (O4 == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
            return;
        }
        vl9 vl9Var9 = this.R3;
        if (vl9Var9 != null) {
            vl9Var9.d();
        }
        if (gr9.h(O4.getEditText().getText(), w, g)) {
            gr9.n(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            vl9 vl9Var10 = this.R3;
            if (vl9Var10 != null) {
                vl9Var10.h();
            }
            v4();
        }
        xk9 editText = O4.getEditText();
        editText.V1 = w;
        editText.W1 = g;
        O4.getEditText().C();
    }

    public final void d5(xk0 xk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.t3;
        if (arrayList.indexOf(xk0Var2) < 0 || z3(xk0Var2) || xk0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = xk0Var2.b;
        if (pageBlock != pageBlock2 && C3(pageBlock2) && C3(pageBlock)) {
            er9 w2 = w2(arrayList.indexOf(xk0Var2));
            er9.b(pageBlock, w2 != null ? w2.getEditText().getText() : er9.z(xk0Var2.b));
            TL_iv.RichText h = er9.h(xk0Var2.b);
            if (h != null && er9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        a5(xk0Var2, pageBlock, i, i2, z, z2);
    }

    @Override // vec, ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        xk0 xk0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        xk0 xk0Var2;
        xk0 xk0Var3;
        float f;
        xk0 xk0Var4;
        boolean z;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.x4;
                if (i4 >= childCount) {
                    break;
                }
                int S = RecyclerView.S(getChildAt(i4));
                xk0 xk0Var5 = (S < 0 || S >= arrayList.size()) ? null : (xk0) arrayList.get(S);
                if (xk0Var5 != null) {
                    ArrayList arrayList3 = xk0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    uf9 uf9Var = new uf9(this);
                    this.y4 = uf9Var;
                    uf9Var.a(null, null, null, this.o3, 1);
                    n3f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    xk0 xk0Var6 = null;
                    xk0 xk0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            xk0Var = (S2 < 0 || S2 >= arrayList.size()) ? null : (xk0) arrayList.get(S2);
                            if (xk0Var != null) {
                                ArrayList arrayList4 = xk0Var.k;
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
                            xk0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            xk0Var2 = xk0Var6;
                            xk0Var3 = xk0Var7;
                            f = f3;
                        } else {
                            int r4 = r4(i6, xk0Var6, true);
                            l2 = l;
                            int r42 = r4(i6, xk0Var7, false);
                            if (f4 - f2 <= gl.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = gl.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = gl.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = rw6.y(16.0f, getWidth(), M);
                                if (y - M2 > gl.M(8.0f)) {
                                    float floor = (float) Math.floor(wja.U0 / 3.0f);
                                    RectF rectF = gl.P;
                                    rectF.set(M2, r4 + f2, y, f4 - r42);
                                    xk0Var2 = xk0Var6;
                                    xk0Var3 = xk0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            xk0Var2 = xk0Var6;
                            xk0Var3 = xk0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            xk0Var7 = xk0Var3;
                            f3 = f;
                            xk0Var4 = xk0Var2;
                        } else {
                            if (z2) {
                                xk0Var4 = xk0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                xk0Var4 = xk0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (xk0Var == null || xk0Var != this.a4) {
                                float y2 = view.getY();
                                float height = view.getHeight() + y2;
                                if (y2 < f2) {
                                    f2 = y2;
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
                            xk0Var7 = xk0Var;
                        }
                        i7++;
                        xk0Var6 = xk0Var4;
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

    public final void e2(TLRPC.Document document, String str) {
        if (document != null) {
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            xk0 xk0Var = new xk0(pageblockdocument, 0, 0);
            t37 t37Var = new t37();
            xk0Var.g = t37Var;
            t37Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                t37Var.h = document;
                t37Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !pp1.t(str)) {
                    return;
                }
                t37 t37Var2 = xk0Var.g;
                t37Var2.h = document;
                t37Var2.e = str;
                t37Var2.a = (byte) 1;
                t37Var2.f = 0.0f;
            }
            w3(xk0Var);
            if (z) {
                t37 t37Var3 = xk0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                mo9 mo9Var = (mo9) identityHashMap.remove(t37Var3);
                if (mo9Var != null) {
                    mo9Var.b();
                }
                mo9 mo9Var2 = new mo9(this.n3, str, document, new tm9(this, t37Var3, xk0Var, str));
                identityHashMap.put(t37Var3, mo9Var2);
                mo9Var2.d();
            }
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void e3(xk0 xk0Var, boolean z) {
        View I1 = I1(xk0Var);
        if (!(I1 instanceof rq9)) {
            if (z && (I1 instanceof er9)) {
                er9 er9Var = (er9) I1;
                if (er9Var.l()) {
                    er9Var.f();
                    return;
                }
            }
            xk9 U3 = U3(I1);
            if (U3 == null) {
                f3(xk0Var);
                return;
            }
            U3.O();
            if (z) {
                U3.setSelection(U3.length());
                return;
            }
            return;
        }
        rq9 rq9Var = (rq9) I1;
        xk9 xk9Var = rq9Var.r;
        eob eobVar = rq9Var.G;
        if (eobVar != null) {
            if (!z) {
                xk9Var.O();
                xk9Var.setSelection(0);
            } else {
                if (eobVar.g.isEmpty()) {
                    return;
                }
                uq9 m = rq9Var.w.m((TL_iv.pageTableCell) m00.g(1, rq9Var.G.g));
                if (m != null) {
                    xk9 xk9Var2 = m.a;
                    xk9Var2.O();
                    xk9Var2.setSelection(xk9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e4(int i) {
        vl9 vl9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int w;
        int g;
        int length2;
        int w2;
        int g2;
        int length3;
        int w3;
        int g3;
        vl9 vl9Var2;
        int i4;
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w()) {
            return;
        }
        boolean N3 = N3();
        gn9 gn9Var = this.p3;
        int i5 = 0;
        if (N3) {
            int i6 = wm9Var.p0;
            int i7 = wm9Var.q0;
            int i8 = wm9Var.t0;
            int i9 = wm9Var.r0;
            int i10 = wm9Var.u0;
            boolean M3 = M3(i, i6, i7, i9, i8, i10);
            int y2 = !M3 ? y2(i) : 0;
            vl9 vl9Var3 = this.R3;
            if (vl9Var3 != null) {
                vl9Var3.d();
            }
            this.Q3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                xk9 W4 = W4(i6, i11);
                if (W4 == null) {
                    i4 = i7;
                } else {
                    int length4 = W4.length();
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
                        if (M3) {
                            W4.b(i, max, max2);
                        } else {
                            if (y2 != 0) {
                                W4.b(y2, max, max2);
                            }
                            W4.a(i, max, max2);
                        }
                        W4.f();
                        W4.requestLayout();
                        m4(i6, i11);
                        z2 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.Q3 = false;
            if (z2 && (vl9Var2 = this.R3) != null) {
                vl9Var2.h();
            }
            gn9Var.d();
            if (z2) {
                v4();
                return;
            }
            return;
        }
        if (A3()) {
            int i15 = wm9Var.p0;
            xk9 K2 = K2(i15);
            if (K2 == null || (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = K2.length()), 0)) >= (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (K2.c(w3, g3) & i) == 0;
            vl9 vl9Var4 = this.R3;
            if (vl9Var4 != null) {
                vl9Var4.d();
            }
            this.Q3 = true;
            if (z3) {
                int y22 = y2(i);
                if (y22 != 0) {
                    K2.b(y22, w3, g3);
                }
                K2.a(i, w3, g3);
            } else {
                K2.b(i, w3, g3);
            }
            this.Q3 = false;
            k4(i15);
            K2.f();
            K2.requestLayout();
            vl9 vl9Var5 = this.R3;
            if (vl9Var5 != null) {
                vl9Var5.h();
            }
            gn9Var.d();
            v4();
            return;
        }
        if (y3()) {
            int i16 = wm9Var.p0;
            xk9 u2 = u2(i16);
            if (u2 == null || (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = u2.length()), 0)) >= (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (u2.c(w2, g2) & i) == 0;
            int y23 = z4 ? y2(i) : 0;
            vl9 vl9Var6 = this.R3;
            if (vl9Var6 != null) {
                vl9Var6.d();
            }
            this.Q3 = true;
            if (z4) {
                if (y23 != 0) {
                    u2.b(y23, w2, g2);
                }
                u2.a(i, w2, g2);
            } else {
                u2.b(i, w2, g2);
            }
            u2.f();
            u2.requestLayout();
            j4(i16);
            this.Q3 = false;
            vl9 vl9Var7 = this.R3;
            if (vl9Var7 != null) {
                vl9Var7.h();
            }
            gn9Var.d();
            v4();
            return;
        }
        boolean I3 = I3();
        int i17 = wm9Var.p0;
        if (I3) {
            xk9 q4 = q4(i17);
            if (q4 == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = q4.length()), 0)) >= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (q4.c(w, g) & i) == 0;
            int y24 = z5 ? y2(i) : 0;
            vl9 vl9Var8 = this.R3;
            if (vl9Var8 != null) {
                vl9Var8.d();
            }
            this.Q3 = true;
            if (z5) {
                if (y24 != 0) {
                    q4.b(y24, w, g);
                }
                q4.a(i, w, g);
            } else {
                q4.b(i, w, g);
            }
            q4.f();
            q4.requestLayout();
            l4(i17);
            this.Q3 = false;
            vl9 vl9Var9 = this.R3;
            if (vl9Var9 != null) {
                vl9Var9.h();
            }
            gn9Var.d();
            v4();
            return;
        }
        int i18 = wm9Var.s0;
        int i19 = wm9Var.r0;
        int i20 = wm9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.x4.size()) {
            return;
        }
        int i21 = i;
        boolean L3 = L3(i21, i17, i19, i18, i20);
        boolean z6 = !L3;
        int y25 = !L3 ? y2(i21) : 0;
        vl9 vl9Var10 = this.R3;
        if (vl9Var10 != null) {
            vl9Var10.d();
        }
        this.Q3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            xk0 G4 = G4(i22);
            if (G4 != null) {
                TL_iv.PageBlock pageBlock = G4.b;
                if (C3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    int j2 = j2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z7;
                    int i24 = i22 == i18 ? i20 : j2;
                    int max3 = Math.max(i5, Math.min(i23, j2));
                    int max4 = Math.max(i5, Math.min(i24, j2));
                    if (max3 >= max4) {
                        i2 = y25;
                        z7 = z;
                        i22++;
                        i21 = i;
                        y25 = i2;
                        i5 = 0;
                    } else {
                        er9 w22 = w2(i22);
                        if (w22 != null) {
                            jo4 styleDelegate = w22.getStyleDelegate();
                            if (L3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (y25 != 0) {
                                    styleDelegate.b(y25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            w22.getEditText().f();
                            w22.getEditText().requestLayout();
                            w22.w();
                            i2 = y25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(er9.z(G4.b));
                            if (L3 || y25 == 0) {
                                i2 = y25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = y25;
                                i3 = max3;
                                gr9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            gr9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            er9.b(G4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        y25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = y25;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            y25 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.Q3 = i5;
        if (z8 && (vl9Var = this.R3) != null) {
            vl9Var.h();
        }
        gn9Var.d();
        if (z8) {
            v4();
        }
    }

    public final void e5(xk0 xk0Var, TL_iv.PageBlock pageBlock) {
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 == null) {
            return;
        }
        d5(xk0Var2, pageBlock, xk0Var2.c, xk0Var2.d, xk0Var2.e, xk0Var2.f);
    }

    public final void f2(Uri uri) {
        if (uri != null) {
            xk0 xk0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                zd4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.c(new f55(this, uri, startsWith, str2, i, xk0Var));
        }
    }

    public final void f3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            ((er9) I1).A();
        } else if (I1 instanceof lk9) {
            ((lk9) I1).d.O();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4(View view) {
        in9 in9Var;
        xk9 editText;
        xk9 xk9Var;
        hn9 hn9Var = null;
        if (m2()) {
            boolean N3 = N3();
            wm9 wm9Var = this.v3;
            if (N3) {
                int i = wm9Var.p0;
                int i2 = wm9Var.q0;
                if (i2 == wm9Var.t0) {
                    editText = W4(i, i2);
                    xk9Var = editText;
                    if (xk9Var != null) {
                        int length = xk9Var.length();
                        in9Var = this;
                        hn9Var = new hn9(in9Var, xk9Var, nm9.w(wm9Var.r0, wm9Var.u0, length, 0), nm9.g(wm9Var.r0, wm9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (A3()) {
                    editText = K2(wm9Var.p0);
                } else if (y3()) {
                    editText = u2(wm9Var.p0);
                } else if (I3()) {
                    editText = q4(wm9Var.p0);
                } else {
                    er9 O4 = O4();
                    if (O4 != null) {
                        editText = O4.getEditText();
                    }
                }
                xk9Var = editText;
                if (xk9Var != null) {
                }
            }
            if (hn9Var == null) {
                in9Var.q3(false);
                in9Var.p3.v(hn9Var, view);
                return;
            }
            return;
        }
        in9Var = this;
        if (hn9Var == null) {
        }
    }

    public final void f5(xk0 xk0Var, int i) {
        if (xk0Var == null) {
            xk0Var = g5();
        }
        xk0 xk0Var2 = xk0Var;
        if (xk0Var2 == null) {
            return;
        }
        if (i == 0) {
            d5(xk0Var2, xk0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, xk0Var2.c);
        int max2 = i == 2 ? Math.max(1, xk0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = xk0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        d5(xk0Var2, pageBlock, max, max2, z, z && xk0Var2.f);
    }

    public final void g2(rr6 rr6Var) {
        in9 in9Var;
        String str = rr6Var.h;
        if (str == null) {
            str = rr6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            vl9Var.d();
        }
        boolean c = ho9.c(rr6Var);
        xk0 xk0Var = new xk0((rr6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        xk0Var.g = W3(rr6Var, str2);
        w3(xk0Var);
        t37 t37Var = xk0Var.g;
        if (c) {
            T4(xk0Var, t37Var, rr6Var);
            in9Var = this;
        } else {
            in9Var = this;
            in9Var.U4(xk0Var, t37Var, str2, rr6Var.b, rr6Var.F, rr6Var.G, rr6Var.E);
        }
        vl9 vl9Var2 = in9Var.R3;
        if (vl9Var2 != null) {
            vl9Var2.h();
        }
        in9Var.p3.onContentChanged();
    }

    public final void g3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            er9 er9Var = (er9) I1;
            er9Var.A();
            xk9 editText = er9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (I1 instanceof lk9) {
            lk9 lk9Var = (lk9) I1;
            lk9Var.d.O();
            xk9 editText2 = lk9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void g4() {
        int length;
        int w;
        int g;
        int length2;
        int w2;
        int g2;
        int length3;
        int w3;
        int g3;
        int length4;
        int w4;
        int g4;
        xk9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        gn9 gn9Var = this.p3;
        wm9 wm9Var = this.v3;
        if (N3) {
            int i = wm9Var.p0;
            int i2 = wm9Var.q0;
            if (i2 != wm9Var.t0 || (W4 = W4(i, i2)) == null || (w5 = nm9.w(wm9Var.r0, wm9Var.u0, (length5 = W4.length()), 0)) >= (g5 = nm9.g(wm9Var.r0, wm9Var.u0, length5, 0))) {
                return;
            }
            boolean h = gr9.h(W4.getText(), w5, g5);
            vl9 vl9Var = this.R3;
            if (h) {
                if (vl9Var != null) {
                    vl9Var.d();
                }
                gr9.n(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                gn9Var.d();
                v4();
                return;
            }
            if (vl9Var != null) {
                vl9Var.d();
            }
            if (gr9.g(W4.getText(), w5, g5)) {
                gr9.m(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                vl9 vl9Var3 = this.R3;
                if (vl9Var3 != null) {
                    vl9Var3.h();
                }
                v4();
            }
            W4.V1 = w5;
            W4.W1 = g5;
            q3(false);
            M4(W4);
            return;
        }
        if (A3()) {
            int i3 = wm9Var.p0;
            xk9 K2 = K2(i3);
            if (K2 == null || (w4 = nm9.w(wm9Var.r0, wm9Var.u0, (length4 = K2.length()), 0)) >= (g4 = nm9.g(wm9Var.r0, wm9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = gr9.h(K2.getText(), w4, g4);
            vl9 vl9Var4 = this.R3;
            if (h2) {
                if (vl9Var4 != null) {
                    vl9Var4.d();
                }
                gr9.n(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                vl9 vl9Var5 = this.R3;
                if (vl9Var5 != null) {
                    vl9Var5.h();
                }
                gn9Var.d();
                v4();
                return;
            }
            if (vl9Var4 != null) {
                vl9Var4.d();
            }
            if (gr9.g(K2.getText(), w4, g4)) {
                gr9.m(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                vl9 vl9Var6 = this.R3;
                if (vl9Var6 != null) {
                    vl9Var6.h();
                }
                v4();
            }
            K2.V1 = w4;
            K2.W1 = g4;
            q3(false);
            M4(K2);
            return;
        }
        if (y3()) {
            int i4 = wm9Var.p0;
            xk9 u2 = u2(i4);
            if (u2 == null || (w3 = nm9.w(wm9Var.r0, wm9Var.u0, (length3 = u2.length()), 0)) >= (g3 = nm9.g(wm9Var.r0, wm9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = gr9.h(u2.getText(), w3, g3);
            vl9 vl9Var7 = this.R3;
            if (h3) {
                if (vl9Var7 != null) {
                    vl9Var7.d();
                }
                gr9.n(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                vl9 vl9Var8 = this.R3;
                if (vl9Var8 != null) {
                    vl9Var8.h();
                }
                gn9Var.d();
                v4();
                return;
            }
            if (vl9Var7 != null) {
                vl9Var7.d();
            }
            if (gr9.g(u2.getText(), w3, g3)) {
                gr9.m(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                vl9 vl9Var9 = this.R3;
                if (vl9Var9 != null) {
                    vl9Var9.h();
                }
                v4();
            }
            u2.V1 = w3;
            u2.W1 = g3;
            q3(false);
            M4(u2);
            return;
        }
        if (I3()) {
            int i5 = wm9Var.p0;
            xk9 q4 = q4(i5);
            if (q4 == null || (w2 = nm9.w(wm9Var.r0, wm9Var.u0, (length2 = q4.length()), 0)) >= (g2 = nm9.g(wm9Var.r0, wm9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = gr9.h(q4.getText(), w2, g2);
            vl9 vl9Var10 = this.R3;
            if (h4) {
                if (vl9Var10 != null) {
                    vl9Var10.d();
                }
                gr9.n(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                vl9 vl9Var11 = this.R3;
                if (vl9Var11 != null) {
                    vl9Var11.h();
                }
                gn9Var.d();
                v4();
                return;
            }
            if (vl9Var10 != null) {
                vl9Var10.d();
            }
            if (gr9.g(q4.getText(), w2, g2)) {
                gr9.m(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                vl9 vl9Var12 = this.R3;
                if (vl9Var12 != null) {
                    vl9Var12.h();
                }
                v4();
            }
            q4.V1 = w2;
            q4.W1 = g2;
            q3(false);
            M4(q4);
            return;
        }
        er9 O4 = O4();
        if (O4 == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = gr9.h(O4.getEditText().getText(), w, g);
        vl9 vl9Var13 = this.R3;
        if (h5) {
            if (vl9Var13 != null) {
                vl9Var13.d();
            }
            gr9.n(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            vl9 vl9Var14 = this.R3;
            if (vl9Var14 != null) {
                vl9Var14.h();
            }
            gn9Var.d();
            v4();
            return;
        }
        if (vl9Var13 != null) {
            vl9Var13.d();
        }
        if (gr9.g(O4.getEditText().getText(), w, g)) {
            gr9.m(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            vl9 vl9Var15 = this.R3;
            if (vl9Var15 != null) {
                vl9Var15.h();
            }
            v4();
        }
        xk9 editText = O4.getEditText();
        editText.V1 = w;
        editText.W1 = g;
        q3(false);
        M4(O4.getEditText());
    }

    public final xk0 g5() {
        wm9 wm9Var;
        int i;
        xk0 S2 = S2();
        return (S2 == null && (wm9Var = this.v3) != null && wm9Var.w() && (i = wm9Var.p0) == wm9Var.s0) ? G4(i) : S2;
    }

    public xk9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof xk9) {
            return (xk9) findFocus;
        }
        return null;
    }

    public xn9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public grb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(rq9 rq9Var) {
        rq9 rq9Var2 = this.q4;
        if (rq9Var2 != null && rq9Var2 != rq9Var) {
            LinkedHashSet linkedHashSet = rq9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                rq9Var2.w.invalidate();
                rq9Var2.v();
            }
        }
        this.q4 = rq9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        rq9Var.setCellSelectionListener(this.u4);
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w()) {
            wm9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void h3(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof er9) {
            er9 er9Var = (er9) I1;
            er9Var.A();
            er9Var.getEditText().setSelection(0);
        } else if (I1 instanceof lk9) {
            lk9 lk9Var = (lk9) I1;
            lk9Var.d.O();
            lk9Var.getEditText().setSelection(0);
        }
    }

    public final void h4() {
        xk9 editText;
        Runnable yl9Var;
        int length;
        final int w;
        final int g;
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (N3()) {
            int i = wm9Var.p0;
            int i2 = wm9Var.q0;
            if (i2 != wm9Var.t0) {
                return;
            }
            editText = W4(i, i2);
            yl9Var = new fm9(this, i, i2, (byte) 1);
        } else if (A3()) {
            int i3 = wm9Var.p0;
            editText = K2(i3);
            yl9Var = new xl9(this, i3, b2);
        } else if (y3()) {
            int i4 = wm9Var.p0;
            editText = u2(i4);
            yl9Var = new xl9(this, i4, b);
        } else if (I3()) {
            int i5 = wm9Var.p0;
            editText = q4(i5);
            yl9Var = new xl9(this, i5, (byte) 2);
        } else {
            er9 O4 = O4();
            if (O4 == null) {
                return;
            }
            editText = O4.getEditText();
            yl9Var = new yl9(O4, b2);
        }
        final xk9 xk9Var = editText;
        final Runnable runnable = yl9Var;
        if (xk9Var == null || (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = xk9Var.length()), 0)) > (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
            return;
        }
        Editable text = xk9Var.getText();
        int i6 = so6.h;
        String str = null;
        if (text != null) {
            so6[] so6VarArr = (so6[]) text.getSpans(w, g, so6.class);
            if (so6VarArr.length > 0) {
                str = so6VarArr[0].a;
            }
        }
        if (str == null) {
            str = xk9Var.getText().subSequence(w, g).toString();
        }
        final float M = gl.M(wja.S0 + 4);
        int i7 = etb.G6;
        atb atbVar = this.o3;
        final int v0 = etb.v0(i7, atbVar);
        w82.o0(getContext(), str, new vhc() { // from class: km9
            @Override // vhc
            public final void a(Object obj) {
                so6 a;
                String str2 = (String) obj;
                in9 in9Var = in9.this;
                in9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = so6.a(str2, v0, M)) == null) {
                    return;
                }
                vl9 vl9Var = in9Var.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                wm9 wm9Var2 = in9Var.v3;
                if (wm9Var2 != null) {
                    wm9Var2.e(false);
                }
                xk9 xk9Var2 = xk9Var;
                xk9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = xk9Var2.getText();
                int max = Math.max(0, Math.min(w, text2.length()));
                text2.replace(max, Math.max(max, Math.min(g, text2.length())), spannableString);
                runnable.run();
                vl9 vl9Var2 = in9Var.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
                in9Var.p3.onContentChanged();
                int min = Math.min(max + 1, xk9Var2.length());
                xk9Var2.O();
                in9Var.post(new jm9(xk9Var2, min, (byte) 3));
            }
        }, atbVar);
    }

    public final void h5(float f, float f2) {
        TL_iv.pageTableCell o;
        rq9 rq9Var = this.q4;
        if (!this.J3 || rq9Var == null || this.F3 != rq9Var || (o = rq9Var.o((int) ((f - rq9Var.getLeft()) - getLeft()), (int) ((f2 - rq9Var.getTop()) - getTop()))) == null || o == this.M3) {
            return;
        }
        this.M3 = o;
        rq9Var.y(this.L3, o);
    }

    public final zm9 i2() {
        int i;
        int i2;
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w() || I3()) {
            return null;
        }
        xk0 G4 = G4(wm9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(wm9Var.s0));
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
            xk0 xk0Var = (xk0) arrayList.get(i3);
            if (xk0Var.i || z3(xk0Var)) {
                return null;
            }
        }
        return new zm9(this, i, i2, wm9Var.r0, wm9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        in9 in9Var;
        HashMap hashMap;
        ArrayList D4;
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
            wm9 wm9Var = this.v3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    D4 = D4(pn9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    in9Var = this;
                }
                if (!D4.isEmpty()) {
                    ArrayList arrayList = this.t3;
                    in9Var = this;
                    try {
                        if (in9Var.R4(arrayList.indexOf(G4(wm9Var.p0)), arrayList.indexOf(G4(wm9Var.s0)), wm9Var.r0, wm9Var.u0, D4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            in9Var.u3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        zd4.g(e, true);
                        coerceToText = itemAt.coerceToText(in9Var.getContext());
                        if (coerceToText == null) {
                        }
                        in9Var.Y1(wm9Var.p0, wm9Var.r0, wm9Var.s0, wm9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(in9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    in9Var.Y1(wm9Var.p0, wm9Var.r0, wm9Var.s0, wm9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            in9Var = this;
            coerceToText = itemAt.coerceToText(in9Var.getContext());
            if (coerceToText == null) {
            }
            in9Var.Y1(wm9Var.p0, wm9Var.r0, wm9Var.s0, wm9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        wm9 wm9Var2 = this.v3;
        if (!isEmpty) {
        }
        in9Var = this;
        coerceToText = itemAt.coerceToText(in9Var.getContext());
        if (coerceToText == null) {
        }
        in9Var.Y1(wm9Var2.p0, wm9Var2.r0, wm9Var2.s0, wm9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void i5() {
        er9 er9Var;
        xk0 xk0Var;
        br9 br9Var;
        hc9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof er9) && (xk0Var = (er9Var = (er9) childAt).y) != null && (br9Var = er9Var.E) != null) {
                er9Var.d(xk0Var, br9Var, er9Var.F);
            }
        }
        post(new dm9(this, itemAnimator, b));
    }

    public final int j2(int i) {
        xk9 K2 = K2(i);
        if (K2 != null) {
            return K2.length();
        }
        er9 w2 = w2(i);
        if (w2 != null) {
            return w2.getEditText().length();
        }
        xk0 G4 = G4(i);
        if (G4 == null) {
            return 0;
        }
        return er9.y(G4.b).length();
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
    public final boolean j3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        rq9 W2;
        int i2;
        rq9 rq9Var;
        jq9 jq9Var;
        xk0 xk0Var;
        int indexOf;
        boolean z2;
        int i3;
        xk9 U3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        er9 er9Var;
        xk0 X3;
        int i5;
        boolean z3;
        int i6;
        int p4;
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
        xk0 S2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        vl9 vl9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        wm9 wm9Var = this.v3;
        boolean w = wm9Var.w();
        if (isCtrlPressed && !isAltPressed && (vl9Var = this.R3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    vl9Var.k();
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
                    g4();
                    return true;
                }
                if (i23 != 0) {
                    e4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            wm9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = wm9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                l5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = wm9Var.q();
                if (q2 != null && q2.length() > 0) {
                    l5(q2);
                }
                G2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                i4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                G2();
                return true;
            }
            if (keyCode == 66) {
                A4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                A4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.t3;
        if (!w && isShiftPressed && x3(keyCode) && (S2 = S2()) != null && (indexOf2 = arrayList2.indexOf(S2)) >= 0) {
            View I1 = I1(S2);
            if (I1 instanceof er9) {
                er9 er9Var2 = (er9) I1;
                xk9 editText = er9Var2.getEditText();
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
                                    xk0 xk0Var2 = (xk0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        wm9Var.W(i22, er9.y(((xk0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (wm9Var.i0(er9Var2, 0, max, length2)) {
                                                KeyEvent.Callback I12 = I1(xk0Var2);
                                                if (I12 instanceof frb) {
                                                    wm9Var.a0(0, 0, (frb) I12);
                                                    break;
                                                } else {
                                                    z0(i21);
                                                    post(new cm9(this, xk0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (wm9Var.i0(er9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback I13 = I1(xk0Var2);
                                            if (I13 instanceof frb) {
                                                wm9Var.a0(0, I13 instanceof er9 ? ((er9) I13).getEditText().length() : 0, (frb) I13);
                                                break;
                                            } else {
                                                z0(i21);
                                                post(new cm9(this, xk0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && x3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = wm9Var.B0;
                                        int i26 = wm9Var.D0;
                                        int i27 = wm9Var.C0;
                                        int i28 = wm9Var.p0;
                                        int i29 = wm9Var.q0;
                                        int i30 = wm9Var.r0;
                                        int i31 = wm9Var.s0;
                                        int i32 = wm9Var.t0;
                                        int i33 = wm9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View I4 = I4(i28);
                                        if (I4 != null) {
                                            if (I4 instanceof rq9) {
                                                rq9 rq9Var2 = (rq9) I4;
                                                eob model = rq9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        xk9 n = rq9Var2.n(i34);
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
                                                                            i16 = p4(i17);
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
                                                                                    xk9 n2 = rq9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = rq9Var2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, eob.o(pagetablecell2)) + b4;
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
                                                                                i16 = p4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            xk9 n3 = rq9Var2.n(i40);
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
                                                if (I4 instanceof er9) {
                                                    Layout layout7 = ((er9) I4).getEditText().getLayout();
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
                                                                        p4 = p4(i6);
                                                                        int i43 = p4;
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
                                                                    i8 = p4(i9);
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
                                                    if ((I4 instanceof pk9) || (I4 instanceof fo9) || (I4 instanceof sj9) || (I4 instanceof zn9) || (I4 instanceof bo9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    p4 = p4(i6);
                                                                    int i432 = p4;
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
                                                    z0(i11);
                                                }
                                                KeyEvent.Callback I42 = I4(i11);
                                                if (I42 instanceof frb) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = wm9Var.a0(i12, i10, (frb) I42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new km2(this, i11, i12, i10, (byte) 2));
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
                                    if (!w && !isShiftPressed && !z && !isAltPressed && x3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.x3 = z6 ? wm9Var.s0 : wm9Var.p0;
                                        this.y3 = z6 ? wm9Var.u0 : wm9Var.r0;
                                        this.z3 = z6 ? wm9Var.t0 : wm9Var.q0;
                                        wm9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!wm9Var.Z() && !b5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof rq9) {
                                                        rq9Var = (rq9) childAt;
                                                        if (!rq9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    rq9Var = null;
                                                }
                                            }
                                            qec qecVar = this.g3;
                                            if (rq9Var == null) {
                                                int indexOf3 = arrayList.indexOf(rq9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!rq9Var.t()) {
                                                            int V2 = V2(indexOf3 + 1, 1);
                                                            if (V2 < 0) {
                                                                xk0 xk0Var3 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(xk0Var3);
                                                                qecVar.O(false);
                                                                post(new cm9(this, xk0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new cm9(this, (xk0) arrayList.get(V2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int V22 = V2(indexOf3 - 1, -1);
                                                        if (V22 >= 0) {
                                                            post(new cm9(this, (xk0) arrayList.get(V22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof jq9) {
                                                            jq9Var = (jq9) childAt2;
                                                            if (!jq9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        jq9Var = null;
                                                    }
                                                }
                                                if (jq9Var != null) {
                                                    xk9 xk9Var = jq9Var.r;
                                                    int indexOf4 = this.x4.indexOf(jq9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = xk9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(xk9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            xk0 X32 = X3(indexOf4 + i5, i5);
                                                            if (X32 == null) {
                                                                xk0 xk0Var4 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(xk0Var4);
                                                                qecVar.O(false);
                                                                post(new cm9(this, xk0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new cm9(this, X32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (X3 = X3(indexOf4 - 1, -1)) != null) {
                                                            post(new cm9(this, X3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof er9) {
                                                                er9Var = (er9) childAt3;
                                                                if (er9Var.getEditText().isFocused() || (er9Var.l() && er9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof ek9) {
                                                                ek9 ek9Var = (ek9) childAt3;
                                                                if (ek9Var.getCaptionEditText().isFocused()) {
                                                                    xk0Var = ek9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof lk9) {
                                                                    lk9 lk9Var = (lk9) childAt3;
                                                                    if (lk9Var.getEditText().isFocused()) {
                                                                        xk0Var = lk9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            xk0Var = null;
                                                        }
                                                    }
                                                    xk0Var = er9Var.getRow();
                                                    if (xk0Var != null && (indexOf = arrayList.indexOf(xk0Var)) >= 0) {
                                                        View I14 = I1(xk0Var);
                                                        boolean z8 = I14 instanceof er9;
                                                        if (z8) {
                                                            final er9 er9Var3 = (er9) I14;
                                                            xk9 xk9Var2 = er9Var3.f;
                                                            xk9 xk9Var3 = er9Var3.h;
                                                            if (er9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!xk9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = er9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = xk9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(xk9Var2.getSelectionEnd(), xk9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (xk9Var3.getVisibility() != 0) {
                                                                            xk9Var3.setVisibility(i4);
                                                                            er9Var3.requestLayout();
                                                                        }
                                                                        xk9Var3.O();
                                                                        final byte b5 = 1;
                                                                        xk9Var3.post(new Runnable() { // from class: vq9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                er9 er9Var4 = er9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        xk9 xk9Var4 = er9Var4.f;
                                                                                        Layout layout11 = xk9Var4.getLayout();
                                                                                        int length5 = xk9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        xk9Var4.setSelection(Math.max(0, Math.min(length5, xk9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        xk9 xk9Var5 = er9Var4.h;
                                                                                        Layout layout12 = xk9Var5.getLayout();
                                                                                        int length6 = xk9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        xk9Var5.setSelection(Math.max(0, Math.min(length6, xk9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (xk9Var3.isFocused() && ((layout2 = er9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(er9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = xk9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(xk9Var3.getSelectionEnd(), xk9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        xk9Var2.O();
                                                                        xk9Var2.post(new Runnable() { // from class: vq9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                er9 er9Var4 = er9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        xk9 xk9Var4 = er9Var4.f;
                                                                                        Layout layout112 = xk9Var4.getLayout();
                                                                                        int length5 = xk9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        xk9Var4.setSelection(Math.max(0, Math.min(length5, xk9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        xk9 xk9Var5 = er9Var4.h;
                                                                                        Layout layout12 = xk9Var5.getLayout();
                                                                                        int length6 = xk9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        xk9Var5.setSelection(Math.max(0, Math.min(length6, xk9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    U3 = U3(I14);
                                                                } else {
                                                                    er9 er9Var4 = (er9) I14;
                                                                    U3 = (er9Var4.l() && er9Var4.h.isFocused()) ? er9Var4.getAuthorEditText() : er9Var4.getEditText();
                                                                }
                                                                if (U3 != null && (layout = U3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(U3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            xk0 X1 = X1(xk0Var, -1);
                                                                            if (X1 != null) {
                                                                                post(new cm9(this, X1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int V23 = V2(i3 - 1, -1);
                                                                                if (V23 >= 0) {
                                                                                    post(new cm9(this, (xk0) arrayList.get(V23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        xk0 X12 = X1(xk0Var, 1);
                                                                        if (X12 != null) {
                                                                            post(new cm9(this, X12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int V24 = V2(i3 + 1, 1);
                                                                            if (V24 < 0) {
                                                                                xk0 xk0Var5 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(xk0Var5);
                                                                                qecVar.O(false);
                                                                                post(new cm9(this, xk0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new cm9(this, (xk0) arrayList.get(V24), (byte) 11));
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
                                                        if (U3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(U3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof xk9) {
                                                if ((W2 = W2((r3 = (xk9) findFocus))) != null) {
                                                    if (findFocus != W2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = wm9Var.p0;
                                            int i47 = wm9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    xk0 G4 = G4(i46);
                                                    if (G4 != null) {
                                                        b4(G4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(G4(i46));
                                                    int indexOf6 = arrayList.indexOf(G4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        t4(indexOf5, indexOf6, isShiftPressed);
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
                                    xk0 xk0Var22 = (xk0) arrayList2.get(i21);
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
                                        qec qecVar2 = this.g3;
                                        if (rq9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof xk9) && (W2 = W2((r3 = (xk9) findFocus))) != null) {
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

    public final void j4(int i) {
        KeyEvent.Callback I4 = I4(i);
        if (I4 instanceof ek9) {
            ((ek9) I4).b();
        }
    }

    public final void j5(xk0 xk0Var, String str) {
        xk0 xk0Var2;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                pageblockpreformatted.language = str;
                er9 w2 = w2(this.t3.indexOf(xk0Var));
                if (w2 != null && (xk0Var2 = w2.y) != null) {
                    w2.J(xk0Var2.b, true);
                    w2.I = null;
                    w2.B();
                }
                vl9 vl9Var2 = this.R3;
                if (vl9Var2 != null) {
                    vl9Var2.h();
                }
            }
        }
    }

    public final TL_iv.RichMessage k2() {
        if (!m3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> b3 = b3();
        if (b3.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = b3;
        richMessage.photos = D2();
        richMessage.documents = A2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0428  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k3(MotionEvent motionEvent) {
        boolean z;
        xk0 row;
        int i;
        rq9 rq9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        wm9 wm9Var = this.v3;
        View view = null;
        if (action == 0) {
            this.D3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.E3 = y;
            this.H3 = false;
            this.I3 = false;
            int i2 = (int) this.D3;
            int top = ((int) y) - getTop();
            rq9 rq9Var2 = this.q4;
            if (rq9Var2 == null) {
                rq9Var2 = T2();
            }
            if (rq9Var2 != null && rq9Var2.getParent() == this) {
                int left = i2 - rq9Var2.getLeft();
                int top2 = top - rq9Var2.getTop();
                if (rq9Var2.r(left, top2) >= 0 || rq9Var2.p(left, top2) >= 0) {
                    view = rq9Var2;
                    this.F3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = wm9Var.w() && eventTime - this.N3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.D3 - this.O3) <= ((float) gl.M(24.0f)) && Math.abs(this.E3 - this.P3) <= ((float) gl.M(24.0f));
                    this.N3 = eventTime;
                    float f = this.D3;
                    this.O3 = f;
                    float f2 = this.E3;
                    this.P3 = f2;
                    if (!z && c5(this.F3, f, f2)) {
                        this.I3 = true;
                        this.N3 = 0L;
                        pbb pbbVar = wm9Var.m0;
                        if (!wm9Var.w()) {
                            return true;
                        }
                        wm9Var.i = false;
                        wm9Var.R = false;
                        wm9Var.k = false;
                        rrb rrbVar = wm9Var.C;
                        if (rrbVar != null) {
                            rrbVar.invalidate();
                        }
                        gl.r(pbbVar);
                        gl.d3(pbbVar);
                        return true;
                    }
                    if (this.F3 != null) {
                        Runnable runnable = this.G3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        o82 o82Var = new o82(this, b);
                        this.G3 = o82Var;
                        postDelayed(o82Var, ViewConfiguration.getLongPressTimeout());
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
            this.F3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (wm9Var.w()) {
            }
            this.N3 = eventTime2;
            float f3 = this.D3;
            this.O3 = f3;
            float f22 = this.E3;
            this.P3 = f22;
            if (!z) {
            }
            if (this.F3 != null) {
            }
        } else {
            if (action == 1) {
                Runnable runnable2 = this.G3;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.G3 = null;
                }
                if (this.J3) {
                    h5(motionEvent.getX(), motionEvent.getY());
                    rq9 rq9Var3 = this.q4;
                    if (this.J3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.J3 = false;
                    this.L3 = null;
                    this.M3 = null;
                    this.K3 = rq9Var3 != null && rq9Var3.getSelectedCells().size() > 1;
                    if (rq9Var3 != null && !rq9Var3.I.isEmpty()) {
                        N4(rq9Var3);
                    }
                    this.F3 = null;
                    this.I3 = false;
                    return true;
                }
                if (!this.H3 && !this.I3) {
                    View view2 = this.F3;
                    if (view2 instanceof rq9) {
                        if (l3((rq9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.F3 = null;
                            this.I3 = false;
                            return false;
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (rq9Var = this.q4) != null) {
                    View view3 = this.F3;
                    if (view3 == rq9Var) {
                        rq9 rq9Var4 = (rq9) view3;
                        TL_iv.pageTableCell o = rq9Var4.o((int) ((motionEvent.getX() - rq9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - rq9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.s4 >= 0 || this.t4 >= 0) {
                                O2();
                            } else {
                                LinkedHashSet linkedHashSet = rq9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                rq9Var4.w.invalidate();
                                rq9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        O2();
                    }
                }
                boolean z2 = this.H3;
                qec qecVar = this.g3;
                ArrayList arrayList = this.t3;
                if (!z2 && !this.I3 && this.F3 == null && !wm9Var.w() && this.q4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int y3 = rw6.y(60.0f, view4.getHeight(), Math.max(Math.max(this.Y3, this.W3), this.X3));
                        if (y2 >= paddingTop && y2 <= y3) {
                            xk0 xk0Var = arrayList.isEmpty() ? null : (xk0) m00.g(1, arrayList);
                            if (xk0Var == null || !xk0Var.k.isEmpty() || G3(xk0Var.b) || xk0Var.i || z3(xk0Var) || M2(xk0Var.b)) {
                                vl9 vl9Var = this.R3;
                                if (vl9Var != null) {
                                    vl9Var.d();
                                }
                                xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(xk0Var2);
                                qecVar.O(false);
                                vl9 vl9Var2 = this.R3;
                                if (vl9Var2 != null) {
                                    vl9Var2.h();
                                }
                                post(new cm9(this, xk0Var2, (byte) 18));
                            } else {
                                g3(xk0Var);
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && this.F3 == null && !wm9Var.w() && this.q4 == null) {
                    float x2 = motionEvent.getX();
                    float y4 = motionEvent.getY();
                    if (this.Z3 && x2 >= getLeft() && x2 <= getRight()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= getChildCount()) {
                                i = Integer.MAX_VALUE;
                                break;
                            }
                            View childAt2 = getChildAt(i5);
                            if (RecyclerView.S(childAt2) == 0) {
                                i = childAt2.getTop() + getTop();
                                break;
                            }
                            i5++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y4 >= gl.M(60.0f) + getTop() && y4 <= i) {
                                xk0 xk0Var3 = arrayList.isEmpty() ? null : (xk0) arrayList.get(0);
                                if (xk0Var3 == null || G3(xk0Var3.b) || xk0Var3.i || z3(xk0Var3) || M2(xk0Var3.b)) {
                                    vl9 vl9Var3 = this.R3;
                                    if (vl9Var3 != null) {
                                        vl9Var3.d();
                                    }
                                    xk0 xk0Var4 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, xk0Var4);
                                    qecVar.O(false);
                                    vl9 vl9Var4 = this.R3;
                                    if (vl9Var4 != null) {
                                        vl9Var4.h();
                                    }
                                    post(new cm9(this, xk0Var4, (byte) 15));
                                } else {
                                    h3(xk0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (this.F3 instanceof bo9) && !wm9Var.w() && this.q4 == null && (row = ((bo9) this.F3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        w82.o0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new z55(this, pageblockmath, (byte) 29), this.o3);
                    }
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
            if (action == 2) {
                if (this.J3 && this.F3 == this.q4) {
                    h5(motionEvent.getX(), motionEvent.getY());
                    this.H3 = true;
                    return true;
                }
                float x3 = motionEvent.getX() - this.D3;
                float y5 = motionEvent.getY() - this.E3;
                if ((y5 * y5) + (x3 * x3) > gl.M(8.0f) * gl.M(8.0f)) {
                    this.H3 = true;
                    Runnable runnable3 = this.G3;
                    if (runnable3 != null) {
                        removeCallbacks(runnable3);
                        this.G3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable4 = this.G3;
                if (runnable4 != null) {
                    removeCallbacks(runnable4);
                    this.G3 = null;
                }
                if (this.J3) {
                    O2();
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
        }
        return false;
    }

    public final void k4(int i) {
        xk0 G4 = G4(i);
        xk9 K2 = K2(i);
        if (!z3(G4) || K2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) G4.b).title = gr9.f(K2.getText());
    }

    public final TL_iv.PageBlock l2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        xk0 xk0Var;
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
            in9 in9Var = this;
            ArrayList arrayList2 = in9Var.t3;
            xk0 xk0Var2 = (xk0) arrayList2.get(i9);
            if (xk0Var2.k.size() > i8 || (i5 = xk0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((xk0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean G3 = G3(xk0Var2.b);
            if (G3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = xk0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (G3) {
                L2(xk0Var2, arrayList3);
            }
            while (i11 < i7) {
                xk0 xk0Var3 = (xk0) arrayList2.get(i11);
                if (xk0Var3.k.size() > i8) {
                    break;
                }
                xk0Var = xk0Var2;
                int i12 = xk0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (xk0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        in9 in9Var2 = in9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock l2 = in9Var2.l2(i6, i12, i7, i8, z2, iArr2);
                        if (l2 != null) {
                            arrayList.add(l2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        in9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        xk0Var2 = xk0Var;
                        arrayList3 = arrayList;
                    } else if (G3(xk0Var3.b)) {
                        L2(xk0Var3, arrayList3);
                        i11++;
                        xk0Var2 = xk0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            xk0Var = xk0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (G3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!G3) {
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
                    tL_pageListOrderedItemBlocks.num = pp1.n(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = xk0Var.e;
                    tL_pageListOrderedItemBlocks.checked = xk0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = xk0Var.e;
                    tL_pageListItemBlocks.checked = xk0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = pp1.n(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = xk0Var.e;
                tL_pageListOrderedItemText.checked = xk0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = xk0Var.e;
                tL_pageListItemText.checked = xk0Var.f;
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
    public final boolean l3(rq9 rq9Var, int i, int i2) {
        eob eobVar;
        eob eobVar2;
        int r = rq9Var.r(i, i2);
        LinkedHashSet linkedHashSet = rq9Var.I;
        tq9 tq9Var = rq9Var.w;
        if (r >= 0) {
            int r2 = (tq9Var.v() && r == tq9Var.k()) ? tq9Var.r() : r;
            if (rq9Var == this.q4 && (eobVar2 = rq9Var.G) != null && r >= 0 && r2 >= r && r2 < eobVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        eob eobVar3 = rq9Var.G;
                        if (i4 < eobVar3.c) {
                            if (!linkedHashSet.contains(eobVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                N4(rq9Var);
                return true;
            }
            h2(rq9Var);
            eob eobVar4 = rq9Var.G;
            if (eobVar4 != null && r >= 0 && r2 >= r && r2 < eobVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        eob eobVar5 = rq9Var.G;
                        if (i6 < eobVar5.c) {
                            TL_iv.pageTableCell pagetablecell = eobVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                tq9Var.invalidate();
                rq9Var.v();
            }
            this.s4 = r;
            return true;
        }
        int p = rq9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (tq9Var.u() && p == tq9Var.j()) ? tq9Var.q() : p;
        if (rq9Var == this.q4 && (eobVar = rq9Var.G) != null && p >= 0 && q >= p && q < eobVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    eob eobVar6 = rq9Var.G;
                    if (i8 < eobVar6.b) {
                        if (!linkedHashSet.contains(eobVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            N4(rq9Var);
            return true;
        }
        h2(rq9Var);
        eob eobVar7 = rq9Var.G;
        if (eobVar7 != null && p >= 0 && q >= p && q < eobVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    eob eobVar8 = rq9Var.G;
                    if (i10 < eobVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = eobVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            tq9Var.invalidate();
            rq9Var.v();
        }
        this.t4 = p;
        return true;
    }

    public final void l4(int i) {
        View I4 = I4(i);
        if (I4 instanceof er9) {
            ((er9) I4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        zd4.g(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #1 {Exception -> 0x007b, blocks: (B:15:0x005f, B:17:0x006f), top: B:14:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        wm9 wm9Var = this.v3;
        xk0 G4 = G4(wm9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(wm9Var.s0));
        int i4 = wm9Var.r0;
        int i5 = wm9Var.u0;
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
                    HashMap hashMap = this.u3;
                    StringBuilder sb = new StringBuilder();
                    xm8 xm8Var = new xm8((byte) 9);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    pn9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, xm8Var, false, 0, hashMap);
                    xm8Var.q(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        go9.a(C2(i2, i7), B2(i2, i7));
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
                HashMap hashMap2 = this.u3;
                StringBuilder sb2 = new StringBuilder();
                xm8 xm8Var2 = new xm8((byte) 9);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                pn9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, xm8Var2, false, 0, hashMap2);
                xm8Var2.q(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            zd4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean m2() {
        xk9 editText;
        int length;
        int w;
        int g;
        Editable text;
        wm9 wm9Var = this.v3;
        if (wm9Var != null && wm9Var.w() && wm9Var.p0 == wm9Var.s0) {
            if (N3()) {
                int i = wm9Var.p0;
                int i2 = wm9Var.q0;
                if (i2 == wm9Var.t0) {
                    editText = W4(i, i2);
                    if (editText != null && (w = nm9.w(wm9Var.r0, wm9Var.u0, (length = editText.length()), 0)) < (g = nm9.g(wm9Var.r0, wm9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && w < g) {
                            for (wn9 wn9Var : (wn9[]) text.getSpans(w, g, wn9.class)) {
                                if (text.getSpanStart(wn9Var) >= g || text.getSpanEnd(wn9Var) <= w) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (A3()) {
                    editText = K2(wm9Var.p0);
                } else if (y3()) {
                    editText = u2(wm9Var.p0);
                } else if (I3()) {
                    editText = q4(wm9Var.p0);
                } else {
                    er9 O4 = O4();
                    if (O4 != null) {
                        editText = O4.getEditText();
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
    public final boolean m3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (!er9.y(xk0Var.b).isEmpty()) {
                break;
            }
            if (!F3(xk0Var.b)) {
                TL_iv.PageBlock pageBlock = xk0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (t37 t37Var : T3(xk0Var)) {
                if (t37Var.b() || t37Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = xk0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = xk0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = zn9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && X4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = xk0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void m4(int i, int i2) {
        uq9 m;
        View I4 = I4(i);
        if (I4 instanceof rq9) {
            rq9 rq9Var = (rq9) I4;
            if (i2 == 0) {
                rq9Var.w();
                return;
            }
            TL_iv.pageTableCell g = rq9Var.g(i2);
            if (g == null || (m = rq9Var.getGrid().m(g)) == null) {
                return;
            }
            eob.d(g, m.a.getText());
        }
    }

    public final boolean n2() {
        int[] L4 = L4();
        if (L4 == null) {
            return o2(F2());
        }
        for (int i = L4[0]; i <= L4[1]; i++) {
            if (o2((xk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean o2(xk0 xk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (xk0Var == null || (indexOf = (arrayList = this.t3).indexOf(xk0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        xk0 xk0Var2 = (xk0) arrayList.get(indexOf);
        if (xk0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = xk0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !p2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((xk0) arrayList.get(indexOf - 1)).c < xk0Var2.c) {
            return false;
        }
        return r3(indexOf);
    }

    public final boolean o3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = T3((xk0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((t37) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void o4(xk9 xk9Var) {
        if (xk9Var == null) {
            return;
        }
        xk9Var.d2 = this.r3;
        xk9Var.setInlineButtonContext(this.n3);
        xk9Var.setInlineButtonClickListener(new hm9(this));
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.S3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View G = findFocus == null ? null : G(findFocus);
            if (G != null) {
                int M = (gl.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new xl9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.t3;
        return i < arrayList.size() && G3(((xk0) arrayList.get(i)).b) && ((xk0) arrayList.get(i - 1)).c >= 1;
    }

    public final void p3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof er9) {
                er9 er9Var = (er9) childAt;
                er9Var.f.m();
                er9Var.h.m();
            } else if (childAt instanceof rq9) {
                rq9 rq9Var = (rq9) childAt;
                tq9 tq9Var = rq9Var.w;
                rq9Var.r.m();
                for (int i2 = 0; i2 < tq9Var.getChildCount(); i2++) {
                    View childAt2 = tq9Var.getChildAt(i2);
                    if (childAt2 instanceof uq9) {
                        ((uq9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ek9) {
                ((ek9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof lk9) {
                ((lk9) childAt).getEditText().m();
            }
        }
    }

    public final int p4(int i) {
        Layout layout;
        View I4 = I4(i);
        if (!(I4 instanceof er9) || (layout = ((er9) I4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean q2() {
        int[] L4 = L4();
        if (L4 == null) {
            return r2(F2());
        }
        for (int i = L4[0]; i <= L4[1]; i++) {
            if (r2((xk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void q3(boolean z) {
        wm9 wm9Var = this.v3;
        if (wm9Var != null) {
            if (z) {
                wm9Var.e(false);
            } else {
                gl.r(wm9Var.m0);
                wm9Var.t();
            }
        }
        if (z) {
            X2();
        } else {
            p3();
        }
    }

    public final xk9 q4(int i) {
        View I4 = I4(i);
        if (I4 instanceof er9) {
            return ((er9) I4).getAuthorEditText();
        }
        return null;
    }

    public final boolean r2(xk0 xk0Var) {
        ArrayList arrayList;
        int indexOf;
        return xk0Var != null && (indexOf = (arrayList = this.t3).indexOf(xk0Var)) >= 0 && xk0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((xk0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean r3(int i) {
        return ((xk0) this.t3.get(i)).c + 1 <= fg7.s1(this.n3).l4.i0.f() + (-6);
    }

    public final boolean s2() {
        vl9 vl9Var = this.R3;
        if (vl9Var != null) {
            return vl9Var.e || !vl9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean s3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                xk0 xk0Var = (xk0) arrayList.get(i);
                if (z) {
                    if (xk0Var.c > 0) {
                        v2(i);
                        return true;
                    }
                } else if (xk0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = xk0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || E3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || p2(i)) && r3(i)) {
                        xk0 xk0Var2 = i > 0 ? (xk0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            xk0Var.c = xk0Var2.c;
                            xk0Var.d = xk0Var2.d > 0 ? 1 : 0;
                            xk0Var.e = false;
                            xk0Var.f = false;
                            return true;
                        }
                        xk0Var.c = 1;
                        if (xk0Var2 != null && xk0Var2.d > 0) {
                            i2 = 1;
                        }
                        xk0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((xk0) arrayList.get(i - 1)).c >= xk0Var.c)) && r3(i)) {
                    xk0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(z77 z77Var) {
        this.q3 = z77Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        Y2(arrayList, oo9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((xk0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final void t2(xk0 xk0Var, t37 t37Var) {
        gn9 gn9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (t37Var != null) {
            mo9 mo9Var = (mo9) identityHashMap2.remove(t37Var);
            if (mo9Var != null) {
                mo9Var.b();
            }
            ho9 ho9Var = (ho9) identityHashMap.remove(t37Var);
            if (ho9Var != null) {
                ho9Var.a();
            }
            vl9 vl9Var = this.R3;
            if (vl9Var != null) {
                vl9Var.d();
            }
            x4(xk0Var, t37Var);
            vl9 vl9Var2 = this.R3;
            if (vl9Var2 != null) {
                vl9Var2.h();
            }
            gn9Var.onContentChanged();
            return;
        }
        for (t37 t37Var2 : T3(xk0Var)) {
            mo9 mo9Var2 = (mo9) identityHashMap2.remove(t37Var2);
            if (mo9Var2 != null) {
                mo9Var2.b();
            }
            ho9 ho9Var2 = (ho9) identityHashMap.remove(t37Var2);
            if (ho9Var2 != null) {
                ho9Var2.a();
            }
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0) {
            vl9 vl9Var3 = this.R3;
            if (vl9Var3 != null) {
                vl9Var3.d();
            }
            arrayList.remove(indexOf);
            this.g3.O(true);
            vl9 vl9Var4 = this.R3;
            if (vl9Var4 != null) {
                vl9Var4.h();
            }
        }
        gn9Var.onContentChanged();
    }

    public final void t3(boolean z) {
        xk0 F2;
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i != i2) {
                t4(i, i2, z);
                return;
            }
            F2 = (xk0) this.t3.get(i);
        } else {
            F2 = F2();
        }
        if (F2 != null) {
            b4(F2, z);
        }
    }

    public final boolean t4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                vl9 vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (s3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    xk0 xk0Var = (xk0) arrayList.get(i);
                    if (xk0Var.c >= 1 && (i == 0 || ((xk0) arrayList.get(i - 1)).c < xk0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (s3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    z4();
                    if (findFocus() instanceof xk9) {
                        Z1();
                    } else {
                        this.g3.O(false);
                    }
                    vl9 vl9Var2 = this.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final xk9 u2(int i) {
        KeyEvent.Callback I4 = I4(i);
        if (I4 instanceof ek9) {
            return ((ek9) I4).getCaptionEditText();
        }
        return null;
    }

    public final void u3(xk0 xk0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = xk0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.u3.containsKey(l))) {
                xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                xk0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    xk0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = iq9.b;
                hdc L = hdc.L(iq9.class);
                L.H = xk0Var2;
                L.I = this.n4;
                arrayList2.add(L);
                this.x4.add(xk0Var2);
            }
        }
    }

    public final void u4(xk0 xk0Var) {
        View I1 = I1(xk0Var);
        if (I1 instanceof fo9) {
            fo9 fo9Var = (fo9) I1;
            ArrayList arrayList = fo9Var.E;
            if (fo9Var.a != null) {
                fo9Var.p();
                if (fo9Var.a0 >= arrayList.size()) {
                    fo9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                fo9Var.q(false);
                fo9Var.requestLayout();
                fo9Var.invalidate();
            }
        }
    }

    public final void v2(int i) {
        xk0 xk0Var;
        int i2;
        ArrayList arrayList = this.t3;
        xk0 xk0Var2 = (xk0) arrayList.get(i);
        int i3 = xk0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        xk0Var2.c = i4;
        if (i4 == 0) {
            xk0Var2.d = 0;
            xk0Var2.e = false;
            xk0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (xk0Var = (xk0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                xk0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v3() {
        vl9 vl9Var;
        vl9 vl9Var2 = this.R3;
        if (vl9Var2 != null) {
            vl9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        xk0 xk0Var = new xk0(pageblockdetails, 0, 0);
        xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        xk0 xk0Var3 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        xk0Var3.i = true;
        xk0 S2 = S2();
        ArrayList arrayList = this.t3;
        int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
        if (S2 != null) {
            TL_iv.PageBlock pageBlock = S2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && S2.g == null && !S2.i && er9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, xk0Var3);
                arrayList.add(indexOf, xk0Var2);
                arrayList.add(indexOf, xk0Var);
                this.g3.O(false);
                vl9Var = this.R3;
                if (vl9Var != null) {
                    vl9Var.h();
                }
                post(new cm9(this, xk0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, xk0Var3);
        arrayList.add(indexOf, xk0Var2);
        arrayList.add(indexOf, xk0Var);
        this.g3.O(false);
        vl9Var = this.R3;
        if (vl9Var != null) {
        }
        post(new cm9(this, xk0Var, (byte) 19));
    }

    public final void v4() {
        post(new o82(this, (byte) 3));
    }

    public final er9 w2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (m instanceof er9) {
            return (er9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3(xk0 xk0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = xk0Var.k;
        xk0 S2 = S2();
        if (S2 == null) {
            S2 = this.k4;
        }
        ArrayList arrayList2 = this.t3;
        int indexOf3 = S2 != null ? arrayList2.indexOf(S2) : -1;
        if (indexOf3 < 0 || !(S2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = hk9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) S2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            S2.k.add(Long.valueOf(a));
            S2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !S2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(S2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = S2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && S2.g == null && er9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, xk0Var);
                this.k4 = xk0Var;
                indexOf = arrayList2.indexOf(xk0Var);
                if (indexOf < arrayList2.size() - 1 || G3(((xk0) arrayList2.get(indexOf + 1)).b)) {
                    xk0 xk0Var2 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        xk0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, xk0Var2);
                }
                this.g3.O(!z);
                indexOf2 = arrayList2.indexOf(xk0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || G3(((xk0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new cm9(this, (xk0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, xk0Var);
        } else {
            arrayList2.add(xk0Var);
        }
        this.k4 = xk0Var;
        indexOf = arrayList2.indexOf(xk0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        xk0 xk0Var22 = new xk0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, xk0Var22);
        this.g3.O(!z);
        indexOf2 = arrayList2.indexOf(xk0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void w4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            xk0 xk0Var = (xk0) arrayList.get(max);
            if (xk0Var.c > 0) {
                View I1 = I1(xk0Var);
                if (I1 instanceof er9) {
                    ((er9) I1).F();
                }
            }
        }
    }

    public final void x2() {
        I2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new vl9(this.w4);
        H4();
        this.R3.j();
        gn9 gn9Var = this.p3;
        if (gn9Var != null) {
            gn9Var.E();
        }
    }

    public final void x4(xk0 xk0Var, t37 t37Var) {
        if (xk0Var == null) {
            return;
        }
        if (!D3(xk0Var.b)) {
            y4(xk0Var);
            return;
        }
        ArrayList i3 = i3(xk0Var.b);
        ArrayList arrayList = xk0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(t37Var) : -1;
        if (indexOf >= 0) {
            xk0Var.h.remove(indexOf);
            if (i3 != null && indexOf < i3.size()) {
                i3.remove(indexOf);
            }
        }
        if (xk0Var.h.isEmpty()) {
            y4(xk0Var);
            return;
        }
        int size = xk0Var.h.size();
        qec qecVar = this.g3;
        if (size != 1) {
            qecVar.O(true);
            u4(xk0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = xk0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) i3.get(0);
        xk0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        xk0Var.g = (t37) xk0Var.h.get(0);
        xk0Var.h = null;
        qecVar.O(true);
        u4(xk0Var);
    }

    public final boolean y3() {
        int i;
        wm9 wm9Var = this.v3;
        if (wm9Var == null || !wm9Var.w() || (i = wm9Var.p0) != wm9Var.s0 || i < 0 || i >= this.x4.size()) {
            return false;
        }
        return I4(i) instanceof ek9;
    }

    public final void y4(xk0 xk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(xk0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean z2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            boolean z = xk0Var.i;
            ArrayList arrayList2 = xk0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new k01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            xk0 xk0Var2 = (xk0) arrayList.get(i3);
            ArrayList arrayList3 = xk0Var2.k;
            if (arrayList3.size() == 1 && (xk0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = xk0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    xk0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void z4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            xk0 xk0Var = (xk0) arrayList.get(i);
            if (xk0Var.c > 0 && xk0Var.d > 0 && !G3(xk0Var.b)) {
                int i2 = xk0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    xk0 xk0Var2 = (xk0) arrayList.get(i4);
                    int i5 = xk0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !G3(xk0Var2.b)) {
                        if (xk0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                xk0Var.d = i3;
            }
            i++;
        }
    }
}
