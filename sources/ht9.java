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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ht9 extends pmc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public d92 G3;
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
    public wr9 R3;
    public int S3;
    public wq9 T3;
    public final f92 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public vl0 a4;
    public boolean b4;
    public final zs9 c4;
    public final hs9 d4;
    public final at9 e4;
    public final bt9 f4;
    public final ct9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public vl0 j4;
    public vl0 k4;
    public final dt9 l4;
    public final ns9 m4;
    public final int n3;
    public final os9 n4;
    public final k0c o3;
    public final ps9 o4;
    public final ft9 p3;
    public final qs9 p4;
    public fc7 q3;
    public qw9 q4;
    public boolean r3;
    public g16 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final is9 u4;
    public final vs9 v3;
    public final rs9 v4;
    public final bzb w3;
    public final oq9 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public yl9 y4;
    public int z3;
    public int z4;

    public ht9(Context context, int i, k0c k0cVar, ft9 ft9Var) {
        super(context, i, 0, false, new ys8(r1, (byte) 14), new gh9((Object) r1, (byte) 6), null, k0cVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new f92(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new zs9(this);
        this.d4 = new hs9(this);
        this.e4 = new at9(this);
        this.f4 = new bt9(this);
        this.g4 = new ct9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new dt9(this);
        this.m4 = new ns9(this);
        this.n4 = new os9(this);
        this.o4 = new ps9(this);
        this.p4 = new qs9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new is9(this);
        this.v4 = new rs9(this);
        oq9 oq9Var = new oq9((Object) this, (byte) 1);
        this.w4 = oq9Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        ht9[] ht9VarArr = {this};
        this.n3 = i;
        this.o3 = k0cVar;
        this.p3 = ft9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        M1(new ys8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        H1(true);
        vs9 vs9Var = new vs9(this, ft9Var);
        this.v3 = vs9Var;
        vs9Var.Q(this);
        vs9Var.z0 = this.f3;
        bzb m = vs9Var.m(context);
        this.w3 = m;
        bm.F2(m);
        vs9Var.D = new xs9(this, ft9Var);
        l(new lk1(this, ft9Var, (byte) 11));
        this.R3 = new wr9(oq9Var);
    }

    public static int A2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public static boolean B3(vl0 vl0Var) {
        return vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || I3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !dx9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return (I3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || F3(pageBlock);
    }

    public static boolean I3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean J3(vl0 vl0Var) {
        return vl0Var != null && !vl0Var.i && !B3(vl0Var) && (vl0Var.b instanceof TL_iv.pageBlockParagraph) && vl0Var.c == 0 && vl0Var.d == 0 && !vl0Var.e && vl0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N2(vl0 vl0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            a87 a87Var = vl0Var.g;
            if (a87Var == null || !a87Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = vl0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    vl0Var.b.caption.text = new TL_iv.textEmpty();
                    vl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(vl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            a87 a87Var2 = vl0Var.g;
            if (a87Var2 == null || !a87Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = vl0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    vl0Var.b.caption.text = new TL_iv.textEmpty();
                    vl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(vl0Var.b);
                return;
            }
            return;
        }
        boolean F3 = F3(pageBlock);
        TL_iv.PageBlock pageBlock4 = vl0Var.b;
        if (F3) {
            ArrayList k3 = k3(pageBlock4);
            List V3 = V3(vl0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; k3 != null && i < k3.size() && i < V3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) k3.get(i);
                if (((a87) V3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        bq9.d(pageBlock5);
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
            if (vl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = vl0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = vl0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            bq9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            a87 a87Var3 = vl0Var.g;
            if (a87Var3 == null || !a87Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = vl0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    vl0Var.b.caption.text = new TL_iv.textEmpty();
                    vl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(vl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            a87 a87Var4 = vl0Var.g;
            if (a87Var4 != null && (document = a87Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (a87Var4 == null || !a87Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = vl0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                bq9.d(pageBlock7);
                arrayList.add(vl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = yt9.N;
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
            arrayList.add(vl0Var.b);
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
                TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i3);
                if (pagetablerow.cells != null) {
                    for (int i4 = 0; i4 < pagetablerow.cells.size(); i4++) {
                        TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i4);
                        if (pagetablecell.text == null) {
                            pvb.c(pagetablecell, "");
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
        if (Z4(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean O2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void P2(TL_iv.PageBlock pageBlock) {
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

    public static void R2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        W1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    S2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new vl0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        W1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        vl0 vl0Var = new vl0(pageBlock, i, i2);
                        vl0Var.e = z2;
                        vl0Var.f = z3;
                        arrayList.add(vl0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        W1(arrayList, null, i, i2, z2, z3);
    }

    public static TL_iv.PageBlock R3(vl0 vl0Var, a87 a87Var) {
        boolean F3 = F3(vl0Var.b);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (!F3) {
            return pageBlock;
        }
        ArrayList k3 = k3(pageBlock);
        ArrayList arrayList = vl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(a87Var) : -1;
        if (indexOf < 0 || k3 == null || indexOf >= k3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) k3.get(indexOf);
    }

    public static void S2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    W1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    R2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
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
                W1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                R2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
    public static void S3(ht9[] ht9VarArr, ArrayList arrayList, jmc jmcVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        ht9 ht9Var = ht9VarArr[0];
        if (ht9Var != null) {
            ArrayList arrayList3 = ht9Var.t3;
            ht9Var.d2();
            ArrayList arrayList4 = ht9Var.x4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                vl0 vl0Var = (vl0) arrayList3.get(i4);
                boolean z3 = vl0Var.i;
                ArrayList arrayList5 = vl0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new e11((byte) 1));
                    }
                    if (vl0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            vl0 vl0Var2 = null;
            while (i8 < arrayList3.size()) {
                vl0 vl0Var3 = (vl0) arrayList3.get(i8);
                boolean z5 = vl0Var3.i;
                ArrayList arrayList7 = vl0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        ho4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                jmcVar.L();
                                i9 = 0;
                            }
                            int i12 = kq9.b;
                            ykc M = ykc.M(kq9.class);
                            M.H = vl0Var3;
                            arrayList.add(M);
                            arrayList4.add(vl0Var3);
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
                    if (B3(vl0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) vl0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    jmcVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                jmcVar.M();
                                i9 = i;
                            }
                            qs9 qs9Var = ht9Var.p4;
                            int i14 = iq9.b;
                            ykc M2 = ykc.M(iq9.class);
                            M2.H = vl0Var3;
                            M2.I = qs9Var;
                            arrayList.add(M2);
                            arrayList4.add(vl0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(vl0Var3);
                    } else if (i13 == 0) {
                        if (vl0Var2 != null) {
                            ArrayList arrayList8 = vl0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || ht9Var.u3.containsKey(l)) {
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
                        if (vl0Var2 != null) {
                            ht9Var.w3(vl0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                jmcVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            jmcVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = vl0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            hs9 hs9Var = ht9Var.d4;
                            int i17 = mq9.b;
                            ykc M3 = ykc.M(mq9.class);
                            M3.H = vl0Var3;
                            M3.I = hs9Var;
                            arrayList.add(M3);
                        } else if (H3(pageBlock)) {
                            at9 at9Var = ht9Var.e4;
                            int i18 = du9.b;
                            ykc M4 = ykc.M(du9.class);
                            M4.d = (int) vl0Var3.a;
                            M4.H = vl0Var3;
                            M4.I = at9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = vl0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                bt9 bt9Var = ht9Var.f4;
                                int i19 = qp9.b;
                                ykc M5 = ykc.M(qp9.class);
                                M5.H = vl0Var3;
                                M5.I = bt9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                ct9 ct9Var = ht9Var.g4;
                                int i20 = pq9.b;
                                ykc M6 = ykc.M(pq9.class);
                                M6.H = vl0Var3;
                                M6.I = ct9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                dt9 dt9Var = ht9Var.l4;
                                int i21 = xt9.b;
                                ykc M7 = ykc.M(xt9.class);
                                M7.H = vl0Var3;
                                M7.I = dt9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                ns9 ns9Var = ht9Var.m4;
                                int i22 = zt9.b;
                                ykc M8 = ykc.M(zt9.class);
                                M8.H = vl0Var3;
                                M8.I = ns9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                ps9 ps9Var = ht9Var.o4;
                                int i23 = ow9.b;
                                ykc M9 = ykc.M(ow9.class);
                                M9.H = vl0Var3;
                                M9.I = ps9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                zs9 zs9Var = ht9Var.c4;
                                int i24 = xp9.b;
                                ykc M10 = ykc.M(xp9.class);
                                M10.H = vl0Var3;
                                M10.I = zs9Var;
                                arrayList.add(M10);
                            } else {
                                vl0Var3.p = i8 == 0;
                                vl0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (vl0Var3.b instanceof TL_iv.pageBlockParagraph) && (((vl0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        rs9 rs9Var = ht9Var.v4;
                                        int i25 = bx9.b;
                                        ykc M11 = ykc.M(bx9.class);
                                        M11.H = vl0Var3;
                                        M11.I = rs9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(vl0Var3);
                                        vl0Var2 = vl0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                rs9 rs9Var2 = ht9Var.v4;
                                int i252 = bx9.b;
                                ykc M112 = ykc.M(bx9.class);
                                M112.H = vl0Var3;
                                M112.I = rs9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(vl0Var3);
                                vl0Var2 = vl0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(vl0Var3);
                        vl0Var2 = vl0Var3;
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
                jmcVar.L();
            }
            if (vl0Var2 != null) {
                ht9Var.w3(vl0Var2, A4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                vl0 vl0Var4 = (vl0) arrayList4.get(i27);
                vl0Var4.n = false;
                vl0Var4.o = false;
                vl0Var4.l = 0;
                vl0Var4.m = 0;
                int size2 = vl0Var4.k.size();
                if (size2 != 0) {
                    vl0 vl0Var5 = i27 > 0 ? (vl0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    vl0 vl0Var6 = i28 < arrayList4.size() ? (vl0) arrayList4.get(i28) : null;
                    vl0Var4.l = size2 - u4(vl0Var4, vl0Var5);
                    int u4 = size2 - u4(vl0Var4, vl0Var6);
                    vl0Var4.m = u4;
                    vl0Var4.n = vl0Var4.l > 0 ? i26 : 0;
                    vl0Var4.o = u4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List V3(vl0 vl0Var) {
        if (vl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (F3(vl0Var.b)) {
            ArrayList arrayList = vl0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        a87 a87Var = vl0Var.g;
        return a87Var != null ? Collections.singletonList(a87Var) : Collections.EMPTY_LIST;
    }

    public static void W1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        vl0 vl0Var = new vl0(pageblockparagraph, i, i2);
        vl0Var.e = z;
        vl0Var.f = z2;
        arrayList.add(vl0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wq9 W3(View view) {
        if (view instanceof dx9) {
            return ((dx9) view).getEditText();
        }
        if (view instanceof cq9) {
            return ((cq9) view).getCaptionEditText();
        }
        if (view instanceof jq9) {
            return ((jq9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock X3(TL_iv.PageBlock pageBlock) {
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

    public static qw9 Y2(wq9 wq9Var) {
        for (ViewParent parent = wq9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof qw9) {
                return (qw9) parent;
            }
        }
        return null;
    }

    public static a87 Y3(xv6 xv6Var, String str) {
        a87 a87Var = new a87();
        a87Var.b = xv6Var.b;
        a87Var.e = str;
        a87Var.j = xv6Var.F;
        a87Var.k = xv6Var.G;
        String str2 = xv6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        a87Var.l = z ? 0 : xv6Var.J;
        a87Var.m = z ? 0 : xv6Var.K;
        a87Var.a = (byte) 1;
        a87Var.f = 0.0f;
        return a87Var;
    }

    public static boolean Z4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(fx9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!pvb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a3(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    S2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new vl0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    a3(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    vl0 vl0Var = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    vl0Var.i = true;
                    arrayList.add(vl0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = fq9.a();
                    a3(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((vl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new vl0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout a5(qw9 qw9Var, boolean z) {
        tw9 m;
        pvb model = qw9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : qw9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (pvb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = qw9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return qw9Var;
    }

    public static ArrayList b3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        a3(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList k3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] m5(qw9 qw9Var) {
        pvb pvbVar = qw9Var.G;
        for (int size = pvbVar != null ? pvbVar.g.size() : 0; size >= 0; size--) {
            wq9 n = qw9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean p3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || H3(pageBlock);
    }

    public static boolean p4(wq9 wq9Var, float f, float f2) {
        if (wq9Var != null && wq9Var.getVisibility() == 0) {
            wq9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= wq9Var.getWidth() && f4 <= wq9Var.getHeight()) {
                int offsetForPosition = wq9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                wq9Var.Q();
                wq9Var.setSelection(Math.max(0, Math.min(offsetForPosition, wq9Var.length())));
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
            if (childAt instanceof dx9) {
                ((dx9) childAt).setLocked(z);
            } else if (childAt instanceof qw9) {
                ((qw9) childAt).setLocked(z);
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).setLocked(z);
            } else if (childAt instanceof nq9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(int i, vl0 vl0Var, boolean z) {
        if (vl0Var == null) {
            return bm.M(2.0f);
        }
        return nu9.y(16.0f, Math.max(0, i - (vl0Var.k.size() - (z ? vl0Var.l : vl0Var.m))), bm.M(2.0f));
    }

    public static int u4(vl0 vl0Var, vl0 vl0Var2) {
        ArrayList arrayList = vl0Var.k;
        int i = 0;
        if (vl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = vl0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public static boolean z3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public final boolean A3() {
        int i;
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w() || (i = vs9Var.p0) != vs9Var.s0 || i < 0 || i >= this.x4.size()) {
            return false;
        }
        return K4(i) instanceof cq9;
    }

    public final void A4(vl0 vl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean B2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            boolean z = vl0Var.i;
            ArrayList arrayList2 = vl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new e11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            vl0 vl0Var2 = (vl0) arrayList.get(i3);
            ArrayList arrayList3 = vl0Var2.k;
            if (arrayList3.size() == 1 && (vl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = vl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    vl0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void B4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (vl0Var.c > 0 && vl0Var.d > 0 && !I3(vl0Var.b)) {
                int i2 = vl0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    vl0 vl0Var2 = (vl0) arrayList.get(i4);
                    int i5 = vl0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !I3(vl0Var2.b)) {
                        if (vl0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                vl0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList C2() {
        TLRPC.Document document;
        a87 a87Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            vl0 vl0Var = (vl0) arrayList2.get(i);
            if ((vl0Var.b instanceof TL_iv.pageBlockDocument) && (a87Var = vl0Var.g) != null && a87Var.b() && (document2 = vl0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) vl0Var.b).document_id = document2.id;
            }
            for (a87 a87Var2 : V3(vl0Var)) {
                if (a87Var2.b() && (document = a87Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(a87Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean C3() {
        int i;
        vs9 vs9Var = this.v3;
        return vs9Var != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0 && B3(I4(i));
    }

    public final void C4(String str) {
        vs9 vs9Var = this.v3;
        a2(vs9Var.p0, vs9Var.r0, vs9Var.s0, vs9Var.u0, str.split("\n", -1));
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                if (a87Var.b() && (document = a87Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(a87Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final a87 D4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document W2 = W2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (W2 != null) {
                a87 a87Var = new a87();
                a87Var.c = true;
                a87Var.a = (byte) 2;
                a87Var.h = W2;
                a87Var.i = W2;
                return a87Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document W22 = W2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (W22 != null) {
                a87 a87Var2 = new a87();
                a87Var2.d = true;
                a87Var2.a = (byte) 2;
                a87Var2.h = W22;
                return a87Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document W23 = W2(pageblockvideo.video_id);
                if (W23 != null) {
                    a87 a87Var3 = new a87();
                    a87Var3.b = true;
                    a87Var3.a = (byte) 2;
                    a87Var3.h = W23;
                    a87Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < W23.attributes.size(); i++) {
                        if (W23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) W23.attributes.get(i);
                            a87Var3.j = tL_documentAttributeVideo.w;
                            a87Var3.k = tL_documentAttributeVideo.h;
                            return a87Var3;
                        }
                    }
                    return a87Var3;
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
                            for (a87 a87Var4 : V3((vl0) this.t3.get(i2))) {
                                if (a87Var4 != null && (photo = a87Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = fu9.a;
                            synchronized (fu9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) fu9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    a87 a87Var5 = new a87();
                    a87Var5.a = (byte) 2;
                    a87Var5.g = photo;
                    a87Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                    if (y != null) {
                        a87Var5.j = y.w;
                        a87Var5.k = y.h;
                    }
                    return a87Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList E2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                if (a87Var.b() && (photo = a87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(a87Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void E4(vl0 vl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 == null || vl0Var == null || (pageBlock = vl0Var.b) == null) {
            return;
        }
        boolean F3 = F3(pageBlock);
        TL_iv.PageBlock pageBlock2 = vl0Var.b;
        if (!F3) {
            a87 D4 = D4(pageBlock2);
            if (D4 != null) {
                vl0Var.g = D4;
                return;
            }
            return;
        }
        ArrayList k3 = k3(pageBlock2);
        vl0Var.h = new ArrayList();
        if (k3 != null) {
            for (int i = 0; i < k3.size(); i++) {
                a87 D42 = D4((TL_iv.PageBlock) k3.get(i));
                ArrayList arrayList = vl0Var.h;
                if (D42 == null) {
                    D42 = new a87();
                }
                arrayList.add(D42);
            }
        }
    }

    public final ArrayList F2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (a87 a87Var : V3((vl0) arrayList2.get(i))) {
                if (a87Var.b() && (photo = a87Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(a87Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList F4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vl0 vl0Var = (vl0) obj;
            boolean F3 = F3(vl0Var.b);
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (F3) {
                ArrayList k3 = k3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (k3 != null) {
                    int size2 = k3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = k3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        a87 D4 = D4(pageBlock2);
                        if (D4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(D4);
                        }
                    }
                    k3.clear();
                    k3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    vl0Var.h = arrayList4;
                    arrayList2.add(vl0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                a87 D42 = D4(pageBlock);
                if (D42 != null) {
                    vl0Var.g = D42;
                    arrayList2.add(vl0Var);
                }
            } else {
                arrayList2.add(vl0Var);
            }
        }
        return arrayList2;
    }

    public final void G2() {
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = mu9.g(arrayList);
        K2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        a3(arrayList, mu9.b(g), hashMap);
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.onContentChanged();
            ft9Var.Z();
        }
    }

    public final void G4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.f3.m(i);
            if (m instanceof dx9) {
                dx9 dx9Var = (dx9) m;
                wq9 authorEditText = (i2 == 1 && dx9Var.l()) ? dx9Var.getAuthorEditText() : dx9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof qw9)) {
                if (m instanceof cq9) {
                    wq9 captionEditText = ((cq9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            qw9 qw9Var = (qw9) m;
            wq9 n = qw9Var.n(i2);
            if (n == null) {
                n = qw9Var.n(0);
            }
            if (n != null) {
                n.Q();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final vl0 H2() {
        int i;
        vl0 I4;
        vl0 U2 = U2();
        if (U2 != null) {
            return U2;
        }
        vs9 vs9Var = this.v3;
        if (vs9Var == null || (i = vs9Var.p0) < 0 || (I4 = I4(i)) == null) {
            return null;
        }
        return I4;
    }

    public final void H4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof sp9) {
                sp9 sp9Var = (sp9) childAt;
                sp9Var.b.a(sp9Var.a, new gh9((Object) sp9Var, (byte) 3));
            }
        }
        invalidate();
    }

    public final void I2() {
        ArrayList arrayList;
        vs9 vs9Var = this.v3;
        int i = vs9Var.p0;
        int i2 = vs9Var.r0;
        int i3 = vs9Var.s0;
        if (a2(i, i2, i3, vs9Var.u0, new String[]{""})) {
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
            vl0 vl0Var = (vl0) arrayList3.get(max);
            if (vl0Var.t == 0 && arrayList.indexOf(vl0Var) >= 0) {
                arrayList2.add(vl0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.u3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((vl0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        B2();
        a4();
        B4();
        vs9Var.e(false);
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        post(new ds9(this, (vl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final vl0 I4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.x4;
        if (i < arrayList.size()) {
            return (vl0) arrayList.get(i);
        }
        return null;
    }

    public final boolean J2() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            vs9Var.e(false);
            return true;
        }
        if (this.q4 == null) {
            return false;
        }
        Q2();
        return true;
    }

    public final void J4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new vl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void K2() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null) {
            vs9Var.e(true);
        }
        Q2();
        r3();
        IdentityHashMap identityHashMap = this.h4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((ku9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((gu9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean K3() {
        int i;
        vl0 I4;
        vs9 vs9Var = this.v3;
        return vs9Var != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0 && i >= 0 && i < this.x4.size() && vs9Var.q0 == 1 && vs9Var.t0 == 1 && (I4 = I4(i)) != null && dx9.n(I4.b);
    }

    public final View K4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override // pmc
    public final boolean L1() {
        return this.b4;
    }

    public final int L2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (B3((vl0) arrayList.get(i3))) {
                i2++;
            } else if (((vl0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean L3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (!vl0Var.i && !B3(vl0Var)) {
                        if (!vl0Var.k.isEmpty() || dx9.n(vl0Var.b)) {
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

    public final int[] L4() {
        ArrayList arrayList = this.t3;
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w()) {
            vl0 U2 = U2();
            int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(I4(vs9Var.p0));
        int indexOf3 = arrayList.indexOf(I4(vs9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final wq9 M2(int i) {
        if (!B3(I4(i))) {
            return null;
        }
        View K4 = K4(i);
        if (K4 instanceof jq9) {
            return ((jq9) K4).getEditText();
        }
        return null;
    }

    public final boolean M3() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            int i = vs9Var.p0;
            int i2 = vs9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    vl0 I4 = I4(i);
                    if (I4 != null) {
                        if (G3(I4.b)) {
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

    public final boolean M4() {
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            if (P3()) {
                int i = vs9Var.p0;
                int i2 = vs9Var.q0;
                int i3 = vs9Var.t0;
                int i4 = vs9Var.r0;
                int i5 = vs9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    wq9 Y4 = Y4(i, i6);
                    if (Y4 != null) {
                        int length = Y4.length();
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
            } else if (C3()) {
                wq9 M2 = M2(vs9Var.p0);
                if (M2 != null && Math.max(0, Math.min(Math.min(vs9Var.r0, vs9Var.u0), M2.length())) < Math.max(0, Math.min(Math.max(vs9Var.r0, vs9Var.u0), M2.length()))) {
                    return true;
                }
            } else if (A3()) {
                wq9 w2 = w2(vs9Var.p0);
                if (w2 != null) {
                    int i9 = vs9Var.r0;
                    int i10 = vs9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), w2.length())) < Math.max(0, Math.min(Math.max(i9, i10), w2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean K3 = K3();
                int i11 = vs9Var.p0;
                if (K3) {
                    wq9 s4 = s4(i11);
                    if (s4 != null) {
                        int i12 = vs9Var.r0;
                        int i13 = vs9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), s4.length())) < Math.max(0, Math.min(Math.max(i12, i13), s4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = vs9Var.s0;
                    int i15 = vs9Var.r0;
                    int i16 = vs9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.x4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            vl0 I4 = I4(i17);
                            if (I4 != null) {
                                if (I4.t == 0) {
                                    TL_iv.PageBlock pageBlock = I4.b;
                                    if (!E3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int l2 = l2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, l2)) < Math.max(0, Math.min(i17 == i14 ? i16 : l2, l2))) {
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

    @Override // pmc
    public final void N1() {
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int B;
        int A;
        int max;
        int max2;
        if (C3()) {
            wq9 M2 = M2(i2);
            return (M2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), M2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), M2.length()))) || (M2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!K3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                vl0 I4 = I4(i6);
                if (I4 != null) {
                    TL_iv.PageBlock pageBlock = I4.b;
                    if (E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int l2 = l2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : l2;
                        int max3 = Math.max(0, Math.min(i7, l2));
                        int max4 = Math.max(0, Math.min(i8, l2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            dx9 y2 = y2(i6);
                            if (y2 != null ? (y2.getStyleDelegate().c(max3, max4) & i) != 0 : fx9.i(max3, max4, i, dx9.z(I4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        wq9 s4 = s4(i2);
        if (s4 == null || (B = j47.B(i3, i5, (length = s4.length()), 0)) >= (A = j47.A(i3, i5, length, 0)) || (s4.c(B, A) & i) == 0) {
        }
    }

    public final int[] N4() {
        vs9 vs9Var = this.v3;
        if (vs9Var == null) {
            return null;
        }
        int i = vs9Var.p0;
        int i2 = vs9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        vl0 I4 = I4(i);
        vl0 I42 = I4(i2);
        if (I4 == null || I42 == null) {
            return null;
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // pmc
    public final void O1() {
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.W();
        }
        H4();
    }

    public final boolean O3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            wq9 Y4 = Y4(i2, i7);
            if (Y4 != null) {
                int length = Y4.length();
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
                    if ((Y4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void O4(wq9 wq9Var) {
        wq9Var.d2 = this.r3;
        wq9Var.E(new d92(this, (byte) 4));
    }

    @Override // pmc
    public final void P1(cj9 cj9Var) {
        ft9 ft9Var = this.p3;
        if (ft9Var == null || cj9Var == null) {
            return;
        }
        View view = cj9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.b4 = ft9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean P3() {
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w()) {
            return false;
        }
        int i = vs9Var.p0;
        int i2 = vs9Var.s0;
        vl0 I4 = I4(i);
        return i == i2 && I4 != null && (I4.b instanceof TL_iv.pageBlockTable);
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
    public final void P4(qw9 qw9Var) {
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
        g16 g16Var;
        int i8;
        int M;
        int i9;
        int[] iArr;
        FrameLayout a5;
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
        final qw9 qw9Var2 = qw9Var;
        final pvb model = qw9Var2.getModel();
        LinkedHashSet linkedHashSet = qw9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = qw9Var2.getSelectedCells();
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
                    int o = pvb.o(pagetablecell);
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
                        if (pvb.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= pk7.u1(this.n3).n4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                g16Var = this.r4;
                                                i8 = i;
                                                if (g16Var != null) {
                                                    this.r4 = null;
                                                    g16Var.v();
                                                }
                                                M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout a52 = a5(qw9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                a52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                                    a5 = a52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    a5 = a5(qw9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final g16 X = this.p3.X(a5);
                                                X.s = (short) 0;
                                                X.t = false;
                                                X.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(bm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                ho4.u(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = p0c.s6;
                                                k0c k0cVar = this.o3;
                                                r1c.X(textView, i33, k0cVar);
                                                linearLayout.addView(textView, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, o6f.r(-2, -2, 17));
                                                or9 or9Var = new or9(R.drawable.iv_align_horiz_left, k0cVar, getContext());
                                                or9Var.e = (byte) 4;
                                                or9Var.updateColors();
                                                or9Var.b();
                                                int i34 = p0c.A8;
                                                or9Var.c(i34);
                                                linearLayout2.addView(or9Var, o6f.o(32, 32));
                                                or9 or9Var2 = new or9(R.drawable.iv_align_horiz_middle, k0cVar, getContext());
                                                or9Var2.e = (byte) 4;
                                                or9Var2.updateColors();
                                                or9Var2.b();
                                                or9Var2.c(i34);
                                                linearLayout2.addView(or9Var2, o6f.o(32, 32));
                                                or9 or9Var3 = new or9(R.drawable.iv_align_horiz_right, k0cVar, getContext());
                                                or9Var3.e = (byte) 4;
                                                or9Var3.updateColors();
                                                or9Var3.b();
                                                or9Var3.c(i34);
                                                final or9[] or9VarArr = {or9Var, or9Var2, or9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(or9Var3, o6f.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), o6f.o(8, 0));
                                                or9 or9Var4 = new or9(R.drawable.iv_align_vert_top, k0cVar, getContext());
                                                or9Var4.e = (byte) 4;
                                                or9Var4.updateColors();
                                                or9Var4.b();
                                                or9Var4.c(i34);
                                                linearLayout2.addView(or9Var4, o6f.o(32, 32));
                                                or9 or9Var5 = new or9(R.drawable.iv_align_vert_middle, k0cVar, getContext());
                                                or9Var5.e = (byte) 4;
                                                or9Var5.updateColors();
                                                or9Var5.b();
                                                or9Var5.c(i34);
                                                linearLayout2.addView(or9Var5, o6f.o(32, 32));
                                                or9 or9Var6 = new or9(R.drawable.iv_align_vert_bottom, k0cVar, getContext());
                                                or9Var6.e = (byte) 4;
                                                or9Var6.updateColors();
                                                or9Var6.b();
                                                or9Var6.c(i34);
                                                final or9[] or9VarArr2 = {or9Var4, or9Var5, or9Var6};
                                                linearLayout2.addView(or9Var6, o6f.o(32, 32));
                                                X.q(linearLayout);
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
                                                    or9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    or9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    or9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: as9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            or9[] or9VarArr3 = or9VarArr;
                                                            int i37 = i16;
                                                            qw9 qw9Var3 = qw9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    sw9 sw9Var = qw9Var3.w;
                                                                    Iterator it9 = qw9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        pvb.k(pagetablecell4, i37);
                                                                        tw9 m = sw9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    sw9Var.invalidate();
                                                                    ps9 ps9Var = qw9Var3.F;
                                                                    if (ps9Var != null && qw9Var3.a != null) {
                                                                        ps9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        or9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    sw9 sw9Var2 = qw9Var3.w;
                                                                    Iterator it10 = qw9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        pvb.m(pagetablecell5, i37);
                                                                        tw9 m2 = sw9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    sw9Var2.invalidate();
                                                                    ps9 ps9Var2 = qw9Var3.F;
                                                                    if (ps9Var2 != null && qw9Var3.a != null) {
                                                                        ps9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        or9VarArr3[i39].setSelected(i39 == i37);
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
                                                    or9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: as9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            or9[] or9VarArr3 = or9VarArr2;
                                                            int i37 = i17;
                                                            qw9 qw9Var3 = qw9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    sw9 sw9Var = qw9Var3.w;
                                                                    Iterator it9 = qw9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        pvb.k(pagetablecell4, i37);
                                                                        tw9 m = sw9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    sw9Var.invalidate();
                                                                    ps9 ps9Var = qw9Var3.F;
                                                                    if (ps9Var != null && qw9Var3.a != null) {
                                                                        ps9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        or9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    sw9 sw9Var2 = qw9Var3.w;
                                                                    Iterator it10 = qw9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        pvb.m(pagetablecell5, i37);
                                                                        tw9 m2 = sw9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    sw9Var2.invalidate();
                                                                    ps9 ps9Var2 = qw9Var3.F;
                                                                    if (ps9Var2 != null && qw9Var3.a != null) {
                                                                        ps9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        or9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                X.o(true);
                                                X.j0 = xw7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = wi6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = wi6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = wi6.M0(i18, str);
                                                    }
                                                    X.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        X.b(R.drawable.iv_table_merge, wi6.M0(2131753985, null), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = pvbVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        X.b(R.drawable.iv_table_unmerge, wi6.M0(2131753977, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        X.b(R.drawable.iv_table_insert_left, wi6.M0(2131753995, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        X.b(R.drawable.iv_table_insert_right, wi6.M0(2131753994, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    final byte b8 = 6;
                                                    if (i7 != 0) {
                                                        X.b(R.drawable.iv_table_insert_top, wi6.M0(2131753997, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        X.b(R.drawable.iv_table_insert_bottom, wi6.M0(2131753996, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b10, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = wi6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b102, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r6 = 1;
                                                        X.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r6 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        X.b(R.drawable.iv_table_remove, wi6.M0(2131754020, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b102, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                    }
                                                    if (z5) {
                                                        X.b(R.drawable.iv_table_remove, wi6.M0(2131754019, str2), new Runnable(this) { // from class: bs9
                                                            public final /* synthetic */ ht9 b;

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
                                                                ht9 ht9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                ht9 ht9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = qw9Var3.I;
                                                                        if (qw9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            ht9Var = ht9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = qw9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            pvb pvbVar = qw9Var3.G;
                                                                            pvbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ht9Var = ht9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[pvbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < pvbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[pvbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < pvbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    pvbVar.a.rows.clear();
                                                                                    pvbVar.i();
                                                                                    ht9Var = ht9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = pvbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = pvbVar.b(pagetablecell4);
                                                                                        int a2 = pvbVar.a(pagetablecell4);
                                                                                        int o2 = pvb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ht9 ht9Var3 = ht9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < pvbVar.b; i44++) {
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
                                                                                        ht9Var2 = ht9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ht9Var = ht9Var2;
                                                                                    pvbVar.j(identityHashMap, i38);
                                                                                    pvbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z10) {
                                                                                qw9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ht9Var.Q2();
                                                                        break;
                                                                    case 1:
                                                                        vl0 row = qw9Var3.getRow();
                                                                        ht9Var2.Q2();
                                                                        if (row != null) {
                                                                            wr9 wr9Var = ht9Var2.R3;
                                                                            if (wr9Var != null) {
                                                                                wr9Var.d();
                                                                            }
                                                                            ht9Var2.A4(row);
                                                                            wr9 wr9Var2 = ht9Var2.R3;
                                                                            if (wr9Var2 != null) {
                                                                                wr9Var2.h();
                                                                            }
                                                                            ft9 ft9Var = ht9Var2.p3;
                                                                            if (ft9Var != null) {
                                                                                ft9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = qw9Var3.I;
                                                                        if (qw9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, qw9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, qw9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                pvb pvbVar2 = qw9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = pvbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = pvbVar2.a(pagetablecell6);
                                                                                        int o3 = pvb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < pvbVar2.b && i53 < pvbVar2.c) {
                                                                                                    hashSet9.add(pvbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new p01(pvbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = pvb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = pvbVar2.d[i47][i48];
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
                                                                                            pvb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = pvbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            pvbVar2.i();
                                                                                            qw9Var3.x();
                                                                                            qw9Var3.w.invalidate();
                                                                                            qw9Var3.s(i45, i46);
                                                                                            qw9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (pvb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = qw9Var3.G.b(pagetablecell9);
                                                                            int a4 = qw9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (qw9Var3.G.p(pagetablecell9)) {
                                                                                qw9Var3.x();
                                                                                qw9Var3.w.invalidate();
                                                                                qw9Var3.s(b102, a4);
                                                                                qw9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        qw9Var3.i(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        qw9Var3.i(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        qw9Var3.k(true);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        qw9Var3.k(false);
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = qw9Var3.I;
                                                                        if (qw9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = qw9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            pvb pvbVar3 = qw9Var3.G;
                                                                            pvbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[pvbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < pvbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[pvbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < pvbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    pvbVar3.a.rows.clear();
                                                                                    pvbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = pvbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = pvbVar3.b(pagetablecell10);
                                                                                        int a7 = pvbVar3.a(pagetablecell10);
                                                                                        int o4 = pvb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < pvbVar3.c; i67++) {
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
                                                                                    pvbVar3.j(identityHashMap2, pvbVar3.b);
                                                                                    pvbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            qw9Var3.x();
                                                                            if (z11) {
                                                                                qw9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ht9Var2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                        X.o(r6);
                                                        final byte b12 = 0;
                                                        X.h(new Runnable() { // from class: cs9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                c8[] c8VarArr = r4;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                pvb pvbVar = model;
                                                                g16 g16Var2 = X;
                                                                switch (b13) {
                                                                    case 0:
                                                                        g16Var2.G0 = true;
                                                                        boolean z10 = !pvbVar.a.bordered;
                                                                        pvb pvbVar2 = qw9Var3.G;
                                                                        if (pvbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                qw9Var3.w.invalidate();
                                                                                ps9 ps9Var = qw9Var3.F;
                                                                                if (ps9Var != null && qw9Var3.a != null) {
                                                                                    ps9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        g16Var2.G0 = true;
                                                                        boolean z11 = !pvbVar.a.compact;
                                                                        pvb pvbVar3 = qw9Var3.G;
                                                                        if (pvbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = pvbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                sw9 sw9Var = qw9Var3.w;
                                                                                if (sw9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < sw9Var.getChildCount(); i37++) {
                                                                                        View childAt = sw9Var.getChildAt(i37);
                                                                                        if (childAt instanceof tw9) {
                                                                                            ((tw9) childAt).setCompact(sw9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    sw9Var.requestLayout();
                                                                                    sw9Var.invalidate();
                                                                                }
                                                                                qw9Var3.x.requestLayout();
                                                                                qw9Var3.requestLayout();
                                                                                ps9 ps9Var2 = qw9Var3.F;
                                                                                if (ps9Var2 != null && qw9Var3.a != null) {
                                                                                    ps9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, wi6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        qw9Var2 = qw9Var;
                                                        X.h(new Runnable() { // from class: cs9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                c8[] c8VarArr = r4;
                                                                qw9 qw9Var3 = qw9Var2;
                                                                pvb pvbVar = model;
                                                                g16 g16Var2 = X;
                                                                switch (b132) {
                                                                    case 0:
                                                                        g16Var2.G0 = true;
                                                                        boolean z10 = !pvbVar.a.bordered;
                                                                        pvb pvbVar2 = qw9Var3.G;
                                                                        if (pvbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = pvbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                qw9Var3.w.invalidate();
                                                                                ps9 ps9Var = qw9Var3.F;
                                                                                if (ps9Var != null && qw9Var3.a != null) {
                                                                                    ps9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        g16Var2.G0 = true;
                                                                        boolean z11 = !pvbVar.a.compact;
                                                                        pvb pvbVar3 = qw9Var3.G;
                                                                        if (pvbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = pvbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                sw9 sw9Var = qw9Var3.w;
                                                                                if (sw9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < sw9Var.getChildCount(); i37++) {
                                                                                        View childAt = sw9Var.getChildAt(i37);
                                                                                        if (childAt instanceof tw9) {
                                                                                            ((tw9) childAt).setCompact(sw9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    sw9Var.requestLayout();
                                                                                    sw9Var.invalidate();
                                                                                }
                                                                                qw9Var3.x.requestLayout();
                                                                                qw9Var3.requestLayout();
                                                                                ps9 ps9Var2 = qw9Var3.F;
                                                                                if (ps9Var2 != null && qw9Var3.a != null) {
                                                                                    ps9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, wi6.M0(2131753975, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {X.B(), X.B()};
                                                    }
                                                    X.p = new za9(this, X, qw9Var2, b8);
                                                    this.r4 = X;
                                                    X.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                X.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                                                if (i8 == 0) {
                                                }
                                                if (i10 != 0) {
                                                }
                                                if (i6 != 0) {
                                                }
                                                final byte b82 = 6;
                                                if (i7 != 0) {
                                                }
                                                if (i9 == 0) {
                                                }
                                                if (i11 != 0) {
                                                }
                                                if (z5) {
                                                }
                                                X.p = new za9(this, X, qw9Var2, b82);
                                                this.r4 = X;
                                                X.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        g16Var = this.r4;
                                        i8 = i;
                                        if (g16Var != null) {
                                        }
                                        M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout a522 = a5(qw9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        a522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                        }
                                        final g16 X2 = this.p3.X(a5);
                                        X2.s = (short) 0;
                                        X2.t = false;
                                        X2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(bm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        ho4.u(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = p0c.s6;
                                        k0c k0cVar2 = this.o3;
                                        r1c.X(textView2, i332, k0cVar2);
                                        linearLayout3.addView(textView2, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, o6f.r(-2, -2, 17));
                                        or9 or9Var7 = new or9(R.drawable.iv_align_horiz_left, k0cVar2, getContext());
                                        or9Var7.e = (byte) 4;
                                        or9Var7.updateColors();
                                        or9Var7.b();
                                        int i342 = p0c.A8;
                                        or9Var7.c(i342);
                                        linearLayout22.addView(or9Var7, o6f.o(32, 32));
                                        or9 or9Var22 = new or9(R.drawable.iv_align_horiz_middle, k0cVar2, getContext());
                                        or9Var22.e = (byte) 4;
                                        or9Var22.updateColors();
                                        or9Var22.b();
                                        or9Var22.c(i342);
                                        linearLayout22.addView(or9Var22, o6f.o(32, 32));
                                        or9 or9Var32 = new or9(R.drawable.iv_align_horiz_right, k0cVar2, getContext());
                                        or9Var32.e = (byte) 4;
                                        or9Var32.updateColors();
                                        or9Var32.b();
                                        or9Var32.c(i342);
                                        final or9[] or9VarArr3 = {or9Var7, or9Var22, or9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(or9Var32, o6f.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), o6f.o(8, 0));
                                        or9 or9Var42 = new or9(R.drawable.iv_align_vert_top, k0cVar2, getContext());
                                        or9Var42.e = (byte) 4;
                                        or9Var42.updateColors();
                                        or9Var42.b();
                                        or9Var42.c(i342);
                                        linearLayout22.addView(or9Var42, o6f.o(32, 32));
                                        or9 or9Var52 = new or9(R.drawable.iv_align_vert_middle, k0cVar2, getContext());
                                        or9Var52.e = (byte) 4;
                                        or9Var52.updateColors();
                                        or9Var52.b();
                                        or9Var52.c(i342);
                                        linearLayout22.addView(or9Var52, o6f.o(32, 32));
                                        or9 or9Var62 = new or9(R.drawable.iv_align_vert_bottom, k0cVar2, getContext());
                                        or9Var62.e = (byte) 4;
                                        or9Var62.updateColors();
                                        or9Var62.b();
                                        or9Var62.c(i342);
                                        final or9[] or9VarArr22 = {or9Var42, or9Var52, or9Var62};
                                        linearLayout22.addView(or9Var62, o6f.o(32, 32));
                                        X2.q(linearLayout3);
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
                                        X2.o(true);
                                        X2.j0 = xw7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        X2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                                        if (i8 == 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if (i6 != 0) {
                                        }
                                        final byte b822 = 6;
                                        if (i7 != 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if (i11 != 0) {
                                        }
                                        if (z5) {
                                        }
                                        X2.p = new za9(this, X2, qw9Var2, b822);
                                        this.r4 = X2;
                                        X2.c0();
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
                                g16Var = this.r4;
                                i8 = i;
                                if (g16Var != null) {
                                }
                                M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout a5222 = a5(qw9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                a5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                }
                                final g16 X22 = this.p3.X(a5);
                                X22.s = (short) 0;
                                X22.t = false;
                                X22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(bm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                ho4.u(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = p0c.s6;
                                k0c k0cVar22 = this.o3;
                                r1c.X(textView22, i3322, k0cVar22);
                                linearLayout32.addView(textView22, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, o6f.r(-2, -2, 17));
                                or9 or9Var72 = new or9(R.drawable.iv_align_horiz_left, k0cVar22, getContext());
                                or9Var72.e = (byte) 4;
                                or9Var72.updateColors();
                                or9Var72.b();
                                int i3422 = p0c.A8;
                                or9Var72.c(i3422);
                                linearLayout222.addView(or9Var72, o6f.o(32, 32));
                                or9 or9Var222 = new or9(R.drawable.iv_align_horiz_middle, k0cVar22, getContext());
                                or9Var222.e = (byte) 4;
                                or9Var222.updateColors();
                                or9Var222.b();
                                or9Var222.c(i3422);
                                linearLayout222.addView(or9Var222, o6f.o(32, 32));
                                or9 or9Var322 = new or9(R.drawable.iv_align_horiz_right, k0cVar22, getContext());
                                or9Var322.e = (byte) 4;
                                or9Var322.updateColors();
                                or9Var322.b();
                                or9Var322.c(i3422);
                                final or9[] or9VarArr32 = {or9Var72, or9Var222, or9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(or9Var322, o6f.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), o6f.o(8, 0));
                                or9 or9Var422 = new or9(R.drawable.iv_align_vert_top, k0cVar22, getContext());
                                or9Var422.e = (byte) 4;
                                or9Var422.updateColors();
                                or9Var422.b();
                                or9Var422.c(i3422);
                                linearLayout222.addView(or9Var422, o6f.o(32, 32));
                                or9 or9Var522 = new or9(R.drawable.iv_align_vert_middle, k0cVar22, getContext());
                                or9Var522.e = (byte) 4;
                                or9Var522.updateColors();
                                or9Var522.b();
                                or9Var522.c(i3422);
                                linearLayout222.addView(or9Var522, o6f.o(32, 32));
                                or9 or9Var622 = new or9(R.drawable.iv_align_vert_bottom, k0cVar22, getContext());
                                or9Var622.e = (byte) 4;
                                or9Var622.updateColors();
                                or9Var622.b();
                                or9Var622.c(i3422);
                                final or9[] or9VarArr222 = {or9Var422, or9Var522, or9Var622};
                                linearLayout222.addView(or9Var622, o6f.o(32, 32));
                                X22.q(linearLayout32);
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
                                X22.o(true);
                                X22.j0 = xw7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                X22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                final byte b8222 = 6;
                                if (i7 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (z5) {
                                }
                                X22.p = new za9(this, X22, qw9Var2, b8222);
                                this.r4 = X22;
                                X22.c0();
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
                            g16Var = this.r4;
                            i8 = i;
                            if (g16Var != null) {
                            }
                            M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout a52222 = a5(qw9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            a52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                            }
                            final g16 X222 = this.p3.X(a5);
                            X222.s = (short) 0;
                            X222.t = false;
                            X222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(bm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            ho4.u(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = p0c.s6;
                            k0c k0cVar222 = this.o3;
                            r1c.X(textView222, i33222, k0cVar222);
                            linearLayout322.addView(textView222, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, o6f.r(-2, -2, 17));
                            or9 or9Var722 = new or9(R.drawable.iv_align_horiz_left, k0cVar222, getContext());
                            or9Var722.e = (byte) 4;
                            or9Var722.updateColors();
                            or9Var722.b();
                            int i34222 = p0c.A8;
                            or9Var722.c(i34222);
                            linearLayout2222.addView(or9Var722, o6f.o(32, 32));
                            or9 or9Var2222 = new or9(R.drawable.iv_align_horiz_middle, k0cVar222, getContext());
                            or9Var2222.e = (byte) 4;
                            or9Var2222.updateColors();
                            or9Var2222.b();
                            or9Var2222.c(i34222);
                            linearLayout2222.addView(or9Var2222, o6f.o(32, 32));
                            or9 or9Var3222 = new or9(R.drawable.iv_align_horiz_right, k0cVar222, getContext());
                            or9Var3222.e = (byte) 4;
                            or9Var3222.updateColors();
                            or9Var3222.b();
                            or9Var3222.c(i34222);
                            final or9[] or9VarArr322 = {or9Var722, or9Var2222, or9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(or9Var3222, o6f.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), o6f.o(8, 0));
                            or9 or9Var4222 = new or9(R.drawable.iv_align_vert_top, k0cVar222, getContext());
                            or9Var4222.e = (byte) 4;
                            or9Var4222.updateColors();
                            or9Var4222.b();
                            or9Var4222.c(i34222);
                            linearLayout2222.addView(or9Var4222, o6f.o(32, 32));
                            or9 or9Var5222 = new or9(R.drawable.iv_align_vert_middle, k0cVar222, getContext());
                            or9Var5222.e = (byte) 4;
                            or9Var5222.updateColors();
                            or9Var5222.b();
                            or9Var5222.c(i34222);
                            linearLayout2222.addView(or9Var5222, o6f.o(32, 32));
                            or9 or9Var6222 = new or9(R.drawable.iv_align_vert_bottom, k0cVar222, getContext());
                            or9Var6222.e = (byte) 4;
                            or9Var6222.updateColors();
                            or9Var6222.b();
                            or9Var6222.c(i34222);
                            final or9[] or9VarArr2222 = {or9Var4222, or9Var5222, or9Var6222};
                            linearLayout2222.addView(or9Var6222, o6f.o(32, 32));
                            X222.q(linearLayout322);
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
                            X222.o(true);
                            X222.j0 = xw7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            X222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            final byte b82222 = 6;
                            if (i7 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (z5) {
                            }
                            X222.p = new za9(this, X222, qw9Var2, b82222);
                            this.r4 = X222;
                            X222.c0();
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
                        g16Var = this.r4;
                        i8 = i;
                        if (g16Var != null) {
                        }
                        M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout a522222 = a5(qw9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        a522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                        }
                        final g16 X2222 = this.p3.X(a5);
                        X2222.s = (short) 0;
                        X2222.t = false;
                        X2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(bm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        ho4.u(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = p0c.s6;
                        k0c k0cVar2222 = this.o3;
                        r1c.X(textView2222, i332222, k0cVar2222);
                        linearLayout3222.addView(textView2222, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, o6f.r(-2, -2, 17));
                        or9 or9Var7222 = new or9(R.drawable.iv_align_horiz_left, k0cVar2222, getContext());
                        or9Var7222.e = (byte) 4;
                        or9Var7222.updateColors();
                        or9Var7222.b();
                        int i342222 = p0c.A8;
                        or9Var7222.c(i342222);
                        linearLayout22222.addView(or9Var7222, o6f.o(32, 32));
                        or9 or9Var22222 = new or9(R.drawable.iv_align_horiz_middle, k0cVar2222, getContext());
                        or9Var22222.e = (byte) 4;
                        or9Var22222.updateColors();
                        or9Var22222.b();
                        or9Var22222.c(i342222);
                        linearLayout22222.addView(or9Var22222, o6f.o(32, 32));
                        or9 or9Var32222 = new or9(R.drawable.iv_align_horiz_right, k0cVar2222, getContext());
                        or9Var32222.e = (byte) 4;
                        or9Var32222.updateColors();
                        or9Var32222.b();
                        or9Var32222.c(i342222);
                        final or9[] or9VarArr3222 = {or9Var7222, or9Var22222, or9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(or9Var32222, o6f.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), o6f.o(8, 0));
                        or9 or9Var42222 = new or9(R.drawable.iv_align_vert_top, k0cVar2222, getContext());
                        or9Var42222.e = (byte) 4;
                        or9Var42222.updateColors();
                        or9Var42222.b();
                        or9Var42222.c(i342222);
                        linearLayout22222.addView(or9Var42222, o6f.o(32, 32));
                        or9 or9Var52222 = new or9(R.drawable.iv_align_vert_middle, k0cVar2222, getContext());
                        or9Var52222.e = (byte) 4;
                        or9Var52222.updateColors();
                        or9Var52222.b();
                        or9Var52222.c(i342222);
                        linearLayout22222.addView(or9Var52222, o6f.o(32, 32));
                        or9 or9Var62222 = new or9(R.drawable.iv_align_vert_bottom, k0cVar2222, getContext());
                        or9Var62222.e = (byte) 4;
                        or9Var62222.updateColors();
                        or9Var62222.b();
                        or9Var62222.c(i342222);
                        final or9[] or9VarArr22222 = {or9Var42222, or9Var52222, or9Var62222};
                        linearLayout22222.addView(or9Var62222, o6f.o(32, 32));
                        X2222.q(linearLayout3222);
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
                        X2222.o(true);
                        X2222.j0 = xw7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        X2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        final byte b822222 = 6;
                        if (i7 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (z5) {
                        }
                        X2222.p = new za9(this, X2222, qw9Var2, b822222);
                        this.r4 = X2222;
                        X2222.c0();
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
                    g16Var = this.r4;
                    i8 = i;
                    if (g16Var != null) {
                    }
                    M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout a5222222 = a5(qw9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    a5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                    }
                    final g16 X22222 = this.p3.X(a5);
                    X22222.s = (short) 0;
                    X22222.t = false;
                    X22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(bm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    ho4.u(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = p0c.s6;
                    k0c k0cVar22222 = this.o3;
                    r1c.X(textView22222, i3322222, k0cVar22222);
                    linearLayout32222.addView(textView22222, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, o6f.r(-2, -2, 17));
                    or9 or9Var72222 = new or9(R.drawable.iv_align_horiz_left, k0cVar22222, getContext());
                    or9Var72222.e = (byte) 4;
                    or9Var72222.updateColors();
                    or9Var72222.b();
                    int i3422222 = p0c.A8;
                    or9Var72222.c(i3422222);
                    linearLayout222222.addView(or9Var72222, o6f.o(32, 32));
                    or9 or9Var222222 = new or9(R.drawable.iv_align_horiz_middle, k0cVar22222, getContext());
                    or9Var222222.e = (byte) 4;
                    or9Var222222.updateColors();
                    or9Var222222.b();
                    or9Var222222.c(i3422222);
                    linearLayout222222.addView(or9Var222222, o6f.o(32, 32));
                    or9 or9Var322222 = new or9(R.drawable.iv_align_horiz_right, k0cVar22222, getContext());
                    or9Var322222.e = (byte) 4;
                    or9Var322222.updateColors();
                    or9Var322222.b();
                    or9Var322222.c(i3422222);
                    final or9[] or9VarArr32222 = {or9Var72222, or9Var222222, or9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(or9Var322222, o6f.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), o6f.o(8, 0));
                    or9 or9Var422222 = new or9(R.drawable.iv_align_vert_top, k0cVar22222, getContext());
                    or9Var422222.e = (byte) 4;
                    or9Var422222.updateColors();
                    or9Var422222.b();
                    or9Var422222.c(i3422222);
                    linearLayout222222.addView(or9Var422222, o6f.o(32, 32));
                    or9 or9Var522222 = new or9(R.drawable.iv_align_vert_middle, k0cVar22222, getContext());
                    or9Var522222.e = (byte) 4;
                    or9Var522222.updateColors();
                    or9Var522222.b();
                    or9Var522222.c(i3422222);
                    linearLayout222222.addView(or9Var522222, o6f.o(32, 32));
                    or9 or9Var622222 = new or9(R.drawable.iv_align_vert_bottom, k0cVar22222, getContext());
                    or9Var622222.e = (byte) 4;
                    or9Var622222.updateColors();
                    or9Var622222.b();
                    or9Var622222.c(i3422222);
                    final or9[] or9VarArr222222 = {or9Var422222, or9Var522222, or9Var622222};
                    linearLayout222222.addView(or9Var622222, o6f.o(32, 32));
                    X22222.q(linearLayout32222);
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
                    X22222.o(true);
                    X22222.j0 = xw7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    X22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    final byte b8222222 = 6;
                    if (i7 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (z5) {
                    }
                    X22222.p = new za9(this, X22222, qw9Var2, b8222222);
                    this.r4 = X22222;
                    X22222.c0();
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
            g16Var = this.r4;
            i8 = i;
            if (g16Var != null) {
            }
            M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout a52222222 = a5(qw9Var2, false);
            i9 = i5;
            iArr = new int[2];
            a52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
            }
            final g16 X222222 = this.p3.X(a5);
            X222222.s = (short) 0;
            X222222.t = false;
            X222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(bm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            ho4.u(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = p0c.s6;
            k0c k0cVar222222 = this.o3;
            r1c.X(textView222222, i33222222, k0cVar222222);
            linearLayout322222.addView(textView222222, o6f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, o6f.r(-2, -2, 17));
            or9 or9Var722222 = new or9(R.drawable.iv_align_horiz_left, k0cVar222222, getContext());
            or9Var722222.e = (byte) 4;
            or9Var722222.updateColors();
            or9Var722222.b();
            int i34222222 = p0c.A8;
            or9Var722222.c(i34222222);
            linearLayout2222222.addView(or9Var722222, o6f.o(32, 32));
            or9 or9Var2222222 = new or9(R.drawable.iv_align_horiz_middle, k0cVar222222, getContext());
            or9Var2222222.e = (byte) 4;
            or9Var2222222.updateColors();
            or9Var2222222.b();
            or9Var2222222.c(i34222222);
            linearLayout2222222.addView(or9Var2222222, o6f.o(32, 32));
            or9 or9Var3222222 = new or9(R.drawable.iv_align_horiz_right, k0cVar222222, getContext());
            or9Var3222222.e = (byte) 4;
            or9Var3222222.updateColors();
            or9Var3222222.b();
            or9Var3222222.c(i34222222);
            final or9[] or9VarArr322222 = {or9Var722222, or9Var2222222, or9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(or9Var3222222, o6f.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), o6f.o(8, 0));
            or9 or9Var4222222 = new or9(R.drawable.iv_align_vert_top, k0cVar222222, getContext());
            or9Var4222222.e = (byte) 4;
            or9Var4222222.updateColors();
            or9Var4222222.b();
            or9Var4222222.c(i34222222);
            linearLayout2222222.addView(or9Var4222222, o6f.o(32, 32));
            or9 or9Var5222222 = new or9(R.drawable.iv_align_vert_middle, k0cVar222222, getContext());
            or9Var5222222.e = (byte) 4;
            or9Var5222222.updateColors();
            or9Var5222222.b();
            or9Var5222222.c(i34222222);
            linearLayout2222222.addView(or9Var5222222, o6f.o(32, 32));
            or9 or9Var6222222 = new or9(R.drawable.iv_align_vert_bottom, k0cVar222222, getContext());
            or9Var6222222.e = (byte) 4;
            or9Var6222222.updateColors();
            or9Var6222222.b();
            or9Var6222222.c(i34222222);
            final or9[] or9VarArr2222222 = {or9Var4222222, or9Var5222222, or9Var6222222};
            linearLayout2222222.addView(or9Var6222222, o6f.o(32, 32));
            X222222.q(linearLayout322222);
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
            X222222.o(true);
            X222222.j0 = xw7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            X222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new kz6((Object) this, (Object) qw9Var2, z6, (byte) 18), false);
            if (i8 == 0) {
            }
            if (i10 != 0) {
            }
            if (i6 != 0) {
            }
            final byte b82222222 = 6;
            if (i7 != 0) {
            }
            if (i9 == 0) {
            }
            if (i11 != 0) {
            }
            if (z5) {
            }
            X222222.p = new za9(this, X222222, qw9Var2, b82222222);
            this.r4 = X222222;
            X222222.c0();
        }
    }

    @Override // pmc
    public final void Q1(cj9 cj9Var) {
        vl0 vl0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (vl0Var == null) {
            if (cj9Var != null) {
                View view = cj9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        A4(vl0Var);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.onContentChanged();
        }
    }

    public final void Q2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        g16 g16Var = this.r4;
        if (g16Var != null) {
            this.r4 = null;
            g16Var.v();
        }
        qw9 qw9Var = this.q4;
        if (qw9Var != null) {
            LinkedHashSet linkedHashSet = qw9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                qw9Var.w.invalidate();
                qw9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean Q3() {
        gs gsVar = pk7.u1(this.n3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += V3((vl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList d3 = d3();
        xr9 xr9Var = new xr9();
        xr9Var.d = i2;
        xr9Var.b = d3.size() + xr9Var.b;
        for (int i3 = 0; i3 < d3.size(); i3++) {
            xr9.b((TL_iv.PageBlock) d3.get(i3), 1, xr9Var);
        }
        return xr9Var.a <= gsVar.n0.f() && xr9Var.b <= gsVar.o0.f() && xr9Var.c <= gsVar.p0.f() && xr9Var.d <= gsVar.q0.f() && xr9Var.e <= gsVar.r0.f();
    }

    public final dx9 Q4() {
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w()) {
            return null;
        }
        int i = vs9Var.p0;
        int i2 = vs9Var.s0;
        vl0 I4 = I4(i);
        if (i == i2 && I4 != null && E3(I4.b)) {
            return y2(i);
        }
        return null;
    }

    @Override // pmc
    public final void R1(cj9 cj9Var) {
        int b;
        ykc G;
        vl0 vl0Var = null;
        if (cj9Var != null && (b = cj9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof vl0) {
                vl0Var = (vl0) obj;
            }
        }
        this.a4 = vl0Var;
        this.b4 = false;
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.w();
        }
    }

    public final Editable R4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (B3(I4(i))) {
            wq9 M2 = M2(i);
            if (M2 != null) {
                return M2.getText();
            }
            return null;
        }
        if (K3()) {
            wq9 s4 = s4(i);
            if (s4 != null) {
                return s4.getText();
            }
            return null;
        }
        vl0 I4 = I4(i);
        if (I4 == null || !E3(I4.b)) {
            return null;
        }
        int l2 = l2(i);
        if (j47.B(i2, i4, l2, 0) >= j47.A(i2, i4, l2, 0)) {
            return null;
        }
        dx9 y2 = y2(i);
        return y2 != null ? y2.getEditText().getText() : dx9.z(I4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock S4(vl0 vl0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!E3(vl0Var.b)) {
            return null;
        }
        Editable X4 = X4(vl0Var);
        int length = X4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock != null) {
            try {
                P2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        dx9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final wq9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return (wq9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                return ((dx9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] T3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, dx9.y(((vl0) this.V3.get(size2)).b).length()};
            }
            int length = dx9.y(((vl0) arrayList.get(i2)).b).length();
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
    public final boolean T4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        vl0 vl0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        wr9 wr9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        wr9 wr9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.t3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        vl0 vl0Var2 = (vl0) arrayList3.get(i5);
                        if (!vl0Var2.i && !B3(vl0Var2) && !I3(vl0Var2.b) && !p3(vl0Var2.b) && !(vl0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    vl0Var = (vl0) arrayList3.get(i);
                    vl0 vl0Var3 = (vl0) arrayList3.get(i2);
                    z = dx9.z(vl0Var.b);
                    z2 = i != i2 ? z : dx9.z(vl0Var3.b);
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
                    wr9Var = this.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !J3((vl0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock X3 = X3(vl0Var.b);
                            dx9.b(X3, subSequence);
                            arrayList2.add(0, new vl0(X3, vl0Var.c, vl0Var.d));
                        }
                        vl0Var = (vl0) o40.h(1, arrayList);
                        if (vl0Var != null) {
                            boolean B3 = B3(vl0Var);
                            TL_iv.PageBlock pageBlock = vl0Var.b;
                            if (B3) {
                                i6 = fx9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || G3(pageBlock)) && (z3 = dx9.z(vl0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock X32 = X3(vl0Var3.b);
                                dx9.b(X32, subSequence2);
                                arrayList2.add(new vl0(X32, vl0Var3.c, vl0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (vl0) arrayList2.get(i7));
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
                        CharSequence z4 = dx9.z(((vl0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        dx9.b(vl0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    B4();
                    this.v3.e(false);
                    this.g3.O(false);
                    wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    post(new fs9(this, vl0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                vl0Var = (vl0) arrayList3.get(i);
                vl0 vl0Var32 = (vl0) arrayList3.get(i2);
                z = dx9.z(vl0Var.b);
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
                wr9Var = this.R3;
                if (wr9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                vl0Var = (vl0) o40.h(1, arrayList);
                if (vl0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                B4();
                this.v3.e(false);
                this.g3.O(false);
                wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                }
                post(new fs9(this, vl0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean U1(vl0 vl0Var, vl0 vl0Var2, int i) {
        if (E3(vl0Var.b)) {
            TL_iv.PageBlock pageBlock = vl0Var2.b;
            ArrayList arrayList = vl0Var2.k;
            if (E3(pageBlock)) {
                View K1 = K1(vl0Var2);
                if (K1 instanceof dx9) {
                    wq9 editText = ((dx9) K1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = sy3.n(dx9.z(vl0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, G3(vl0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        dx9.b(vl0Var.b, editText.getText());
                        vl0Var2.b = vl0Var.b;
                        vl0Var2.c = vl0Var.c;
                        vl0Var2.d = vl0Var.d;
                        vl0Var2.e = vl0Var.e;
                        vl0Var2.f = vl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(vl0Var.k);
                        this.t3.remove(i - 1);
                        B2();
                        B4();
                        k5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final vl0 U2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                if (dx9Var.getEditText().isFocused() || (dx9Var.l() && dx9Var.h.isFocused())) {
                    return dx9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int U3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            vl0 vl0Var = (vl0) arrayList.get(i3);
            if (B3(vl0Var)) {
                i2++;
            } else if (vl0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void U4(View view) {
        cj9 W;
        int b;
        if (view == null || this.h3 == null || !this.k3 || (W = W(view)) == null || (b = W.b()) < 0 || this.g3.H(b) < 0) {
            return;
        }
        this.I3 = true;
        vs9 vs9Var = this.v3;
        if (vs9Var.w()) {
            vs9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.h3.s(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(TL_iv.PageBlock pageBlock) {
        wr9 wr9Var;
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.d();
        }
        vl0 U2 = U2();
        if (U2 == null) {
            U2 = this.k4;
        }
        ArrayList arrayList = this.t3;
        int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
        if (indexOf >= 0 && (U2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = fq9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) U2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            U2.k.add(Long.valueOf(a));
            U2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !U2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = U2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && U2.g == null && dx9.y(pageBlock2).isEmpty()) {
                U2.b = pageBlock;
                this.k4 = U2;
                if (p3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(U2) + 1;
                    if (indexOf2 >= arrayList.size() || I3(((vl0) arrayList.get(indexOf2)).b)) {
                        vl0 vl0Var = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            vl0Var.k.addAll(U2.k);
                        }
                        arrayList.add(indexOf2, vl0Var);
                        U2 = vl0Var;
                    } else {
                        U2 = (vl0) arrayList.get(indexOf2);
                    }
                }
                this.g3.O(false);
                wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.h();
                }
                post(new ds9(this, U2, b));
            }
        }
        vl0 vl0Var2 = new vl0(pageBlock, 0, 0);
        if (z) {
            vl0Var2.k.addAll(U2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, vl0Var2);
        } else {
            arrayList.add(vl0Var2);
        }
        U2 = vl0Var2;
        this.k4 = U2;
        if (p3(pageBlock)) {
        }
        this.g3.O(false);
        wr9Var = this.R3;
        if (wr9Var != null) {
        }
        post(new ds9(this, U2, b));
    }

    public final qw9 V2() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return Y2((wq9) findFocus);
        }
        return null;
    }

    public final void V4(vl0 vl0Var, a87 a87Var, xv6 xv6Var) {
        ku9 ku9Var = (ku9) this.h4.remove(a87Var);
        if (ku9Var != null) {
            ku9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        gu9 gu9Var = (gu9) identityHashMap.remove(a87Var);
        if (gu9Var != null) {
            gu9Var.a();
        }
        a87Var.a = (byte) 1;
        a87Var.f = 0.0f;
        gu9 gu9Var2 = new gu9(this.n3, xv6Var, new on9(this, a87Var, vl0Var, false, (byte) 2));
        identityHashMap.put(a87Var, gu9Var2);
        if (gu9Var2.f || gu9Var2.h || gu9Var2.n) {
            return;
        }
        gu9Var2.f = true;
        int i = xv6Var.F;
        int i2 = xv6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(xv6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        fsc fscVar = null;
        r4 = null;
        ArrayList arrayList = null;
        fscVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = xv6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            fsc fscVar2 = new fsc();
            fscVar2.a = 0L;
            fscVar2.d = 0.0f;
            long j = 3000;
            fscVar2.b = Math.min(3000L, xv6Var.t);
            while (true) {
                long j2 = fscVar2.b;
                if (j2 <= 0) {
                    fscVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    fscVar2.b = j2 << 1;
                }
            }
            fscVar2.e = j;
            fscVar2.f = 1;
            fscVar2.g = 0;
            fscVar2.o = xv6Var.I;
            fscVar2.q = (int) ((r9 / 1000.0f) * 115200.0f);
            fscVar2.r = j;
            fscVar2.n = 30;
            fscVar2.v = j;
            fscVar2.A = xv6Var.o;
            String str = xv6Var.k;
            if (str != null) {
                fscVar2.B = str;
                ArrayList arrayList2 = xv6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = xv6Var.q;
                }
                fscVar2.G = arrayList;
            } else {
                fscVar2.B = xv6Var.j;
                fscVar2.G = xv6Var.p;
            }
            fscVar2.I = true;
            ov6 ov6Var = xv6Var.A;
            if (ov6Var != null) {
                int i5 = ov6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * ov6Var.e);
                i2 = (int) (i2 * ov6Var.f);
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
            fscVar2.k = i7;
            fscVar2.h = i7;
            fscVar2.l = i8;
            fscVar2.i = i8;
            fscVar2.m = -1;
            fscVar2.t = true;
            fscVar2.c = 0L;
            fscVar = fscVar2;
        }
        gu9Var2.d = fscVar;
        if (fscVar == null || !fscVar.b()) {
            gu9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(uf4.B(4), "rich_anim_" + hqa.p() + ".mp4").getAbsolutePath();
        gu9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        fc7 fc7Var = new fc7(gu9Var2.a, tL_message, null, false, false);
        gu9Var2.c = fc7Var;
        fc7Var.r0 = gu9Var2.d;
        xw7 f3 = xw7.f(gu9Var2.a);
        f3.a(gu9Var2, xw7.c2);
        f3.a(gu9Var2, xw7.d2);
        f3.a(gu9Var2, xw7.e2);
        MediaController.y().e0(gu9Var2.c, false, false, false);
    }

    public final TLRPC.Document W2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.t3.size(); i2++) {
            for (a87 a87Var : V3((vl0) this.t3.get(i2))) {
                if (a87Var != null && (document2 = a87Var.h) != null && document2.id == j) {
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
        HashMap hashMap = fu9.a;
        synchronized (fu9.class) {
            document = j != 0 ? (TLRPC.Document) fu9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void W4(vl0 vl0Var, a87 a87Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        ku9 ku9Var = (ku9) identityHashMap.remove(a87Var);
        if (ku9Var != null) {
            ku9Var.b();
        }
        ku9 ku9Var2 = new ku9(this.n3, str, z, i, i2, i3, new us9(this, a87Var, vl0Var));
        identityHashMap.put(a87Var, ku9Var2);
        ku9Var2.d();
    }

    public final void X1(vl0 vl0Var, xv6 xv6Var) {
        ht9 ht9Var;
        if (vl0Var == null || !H3(vl0Var.b)) {
            return;
        }
        String str = xv6Var.h;
        if (str == null) {
            str = xv6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        a87 Y3 = Y3(xv6Var, str2);
        boolean c = gu9.c(xv6Var);
        TL_iv.PageBlock pageblockvideo = (xv6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (F3(vl0Var.b)) {
            k3(vl0Var.b).add(pageblockvideo);
            ArrayList arrayList = vl0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                vl0Var.h = arrayList;
            }
            arrayList.add(Y3);
        } else {
            a87 a87Var = vl0Var.g;
            if (a87Var == null || a87Var.a == 0) {
                vl0Var.b = pageblockvideo;
                vl0Var.g = Y3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = vl0Var.b.caption;
                bq9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(vl0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                vl0Var.h = arrayList3;
                arrayList3.add(vl0Var.g);
                vl0Var.h.add(Y3);
                vl0Var.g = null;
                vl0Var.b = pageblockcollage;
            }
        }
        this.g3.O(false);
        w4(vl0Var);
        if (c) {
            V4(vl0Var, Y3, xv6Var);
            ht9Var = this;
        } else {
            ht9Var = this;
            ht9Var.W4(vl0Var, Y3, str2, xv6Var.b, xv6Var.F, xv6Var.G, xv6Var.E);
        }
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ht9Var.p3.onContentChanged();
    }

    public final int X2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!vl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    vl0 vl0Var2 = (vl0) arrayList.get(i5);
                    if (B3(vl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) vl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (vl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (!I3(pageBlock) || p3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable X4(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        return K1 instanceof dx9 ? ((dx9) K1).getEditText().getText() : dx9.z(vl0Var.b);
    }

    public final void Y1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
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
        a3(arrayList4, richMessage.blocks, this.u3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            E4((vl0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.t3;
        int size = arrayList5.size();
        vl0 U2 = U2();
        if (U2 != null && (indexOf = arrayList5.indexOf(U2)) >= 0) {
            TL_iv.PageBlock pageBlock = U2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && dx9.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        a4();
        B4();
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.onContentChanged();
        }
    }

    public final wq9 Y4(int i, int i2) {
        View K4 = K4(i);
        if (K4 instanceof qw9) {
            return ((qw9) K4).n(i2);
        }
        return null;
    }

    public final vl0 Z1(vl0 vl0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        vl0 vl0Var2 = (vl0) arrayList.get(i2);
        if (vl0Var2.t != 0) {
            return vl0Var2;
        }
        return null;
    }

    public final void Z2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                dx9Var.f.L();
                dx9Var.h.L();
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).getEditText().L();
            }
        }
    }

    public final vl0 Z3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i >= arrayList.size()) {
                return null;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!vl0Var.i) {
                if (vl0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (I3(pageBlock) && !p3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return vl0Var;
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
    public final boolean a2(int i, int i2, int i3, int i4, String[] strArr) {
        jmc jmcVar;
        String str;
        qw9 qw9Var;
        pvb model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        wr9 wr9Var;
        int i6 = i2;
        int i7 = i4;
        vl0 I4 = I4(i);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        vl0 vl0Var = (vl0) arrayList.get(indexOf);
        vl0 vl0Var2 = (vl0) arrayList.get(indexOf2);
        vs9 vs9Var = this.v3;
        int i8 = 1;
        if (indexOf == indexOf2 && B3(vl0Var)) {
            View K1 = K1(vl0Var);
            if (!(K1 instanceof jq9) || !(vl0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            wq9 editText = ((jq9) K1).getEditText();
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.d();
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
            int B = j47.B(i6, i7, length4, 0);
            spannableStringBuilder.replace(B, j47.A(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) vl0Var.b).title = fx9.f(spannableStringBuilder);
            int length5 = sb2.length() + B;
            vs9Var.e(false);
            wr9 wr9Var3 = this.R3;
            if (wr9Var3 != null) {
                wr9Var3.h();
            }
            post(new ks9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            jmcVar = this.g3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                wr9 wr9Var4 = this.R3;
                if (wr9Var4 != null) {
                    wr9Var4.d();
                }
                TL_iv.PageBlock pageBlock = vl0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = vl0Var2.b instanceof TL_iv.pageBlockTable;
                ft9 ft9Var = this.p3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = vs9Var.q0;
                        int i13 = vs9Var.t0;
                        View K12 = K1(vl0Var);
                        if ((K12 instanceof qw9) && (model = (qw9Var = (qw9) K12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = vl0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    wr9 wr9Var5 = this.R3;
                                    if (wr9Var5 != null) {
                                        wr9Var5.d();
                                    }
                                    String l = fx9.l(pageblocktable.title);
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
                                    wq9 titleEditText = qw9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    vs9Var.e(false);
                                    wr9 wr9Var6 = this.R3;
                                    if (wr9Var6 != null) {
                                        wr9Var6.h();
                                    }
                                    ft9Var.onContentChanged();
                                    post(new ks9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    wr9 wr9Var7 = this.R3;
                                    if (wr9Var7 != null) {
                                        wr9Var7.d();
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
                                        String g = pvb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        pvb.c(pagetablecell, str3);
                                        tw9 m = qw9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = pvb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        pvb.c(pagetablecell, concat);
                                        tw9 m2 = qw9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            pvb.c(pagetablecell3, "");
                                            tw9 m3 = qw9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = pvb.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        pvb.c(pagetablecell2, substring);
                                        tw9 m4 = qw9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    vs9Var.e(false);
                                    wr9 wr9Var8 = this.R3;
                                    if (wr9Var8 != null) {
                                        wr9Var8.h();
                                    }
                                    post(new b29((Object) qw9Var, (Object) pagetablecell, i19, (byte) 6));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean p3 = p3(pageBlock);
                    boolean p32 = p3(vl0Var2.b);
                    if (p3) {
                        if (p32 && indexOf == indexOf2) {
                            View K13 = K1(vl0Var);
                            if (K13 instanceof cq9) {
                                cq9 cq9Var = (cq9) K13;
                                wq9 captionEditText = cq9Var.getCaptionEditText();
                                wr9 wr9Var9 = this.R3;
                                if (wr9Var9 != null) {
                                    wr9Var9.d();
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
                                int B2 = j47.B(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(B2, j47.A(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                cq9Var.b();
                                int length8 = sb8.length() + B2;
                                vs9Var.e(false);
                                wr9 wr9Var10 = this.R3;
                                if (wr9Var10 != null) {
                                    wr9Var10.h();
                                }
                                post(new ks9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!p32) {
                        if (indexOf == indexOf2 && dx9.n(vl0Var.b) && vs9Var.q0 == i11 && vs9Var.t0 == i11) {
                            View K14 = K1(vl0Var);
                            if (K14 instanceof dx9) {
                                dx9 dx9Var = (dx9) K14;
                                wq9 authorEditText = dx9Var.getAuthorEditText();
                                wr9 wr9Var11 = this.R3;
                                if (wr9Var11 != null) {
                                    wr9Var11.d();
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
                                int B3 = j47.B(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(B3, j47.A(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                dx9Var.v();
                                int length10 = sb10.length() + B3;
                                vs9Var.e(false);
                                wr9 wr9Var12 = this.R3;
                                if (wr9Var12 != null) {
                                    wr9Var12.h();
                                }
                                ft9Var.onContentChanged();
                                post(new ks9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = dx9.z(vl0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : dx9.z(vl0Var2.b);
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
                            dx9.b(vl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            dx9.b(vl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = vl0Var.c;
                                int i25 = vl0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new vl0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            dx9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = vl0Var.c;
                            int i27 = vl0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new vl0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        B4();
                        vl0 vl0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (vl0) arrayList.get(indexOf);
                        byte b2 = 0;
                        vs9Var.e(false);
                        jmcVar.O(false);
                        wr9 wr9Var13 = this.R3;
                        if (wr9Var13 != null) {
                            wr9Var13.h();
                        }
                        post(new fs9(this, vl0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((vl0) arrayList.get(i10)).i || B3((vl0) arrayList.get(i10))) {
                break;
            }
            i10++;
            i8 = z ? 1 : 0;
        }
        int i28 = indexOf;
        while (i28 > 0 && L2(i28) > 0) {
            i28--;
        }
        int i29 = indexOf2;
        while (true) {
            i5 = i29 + 1;
            if (i5 >= arrayList.size() || L2(i5) <= 0) {
                break;
            }
            i29 = i5;
        }
        vl0 vl0Var4 = (vl0) arrayList.get(indexOf);
        vl0 vl0Var5 = (vl0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || B3(vl0Var4) || vl0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || B3(vl0Var5) || vl0Var5.i) ? z ? 1 : 0 : false;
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
        wr9 wr9Var14 = this.R3;
        if (wr9Var14 != null) {
            wr9Var14.d();
        }
        if (!z8) {
            String y = dx9.y(vl0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = dx9.y(vl0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            dx9.c(vl0Var4.b, substring2 + sb12 + str);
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
                vl0Var4 = new vl0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), vl0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    vl0Var4 = new vl0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(vl0Var4);
                    length3 = r6;
                }
                B4();
                vs9Var.e(r6);
                jmcVar.O(r6);
                wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.h();
                }
                post(new fs9(this, vl0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = dx9.y(vl0Var5.b);
            dx9.c(vl0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            vl0Var4 = vl0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        B4();
        vs9Var.e(r6);
        jmcVar.O(r6);
        wr9Var = this.R3;
        if (wr9Var != null) {
        }
        post(new fs9(this, vl0Var4, length3, (byte) 3));
        return z;
    }

    public final void a4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!vl0Var.k.isEmpty() && dx9.n(vl0Var.b)) {
                long a = fq9.a();
                TL_iv.RichText h = dx9.h(vl0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.u3.put(Long.valueOf(a), h);
                }
                vl0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = vl0Var.b.text;
                vl0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void b2() {
        dx9 dx9Var;
        vl0 vl0Var;
        ax9 ax9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof dx9) && (vl0Var = (dx9Var = (dx9) childAt).y) != null && (ax9Var = dx9Var.E) != null) {
                dx9Var.d(vl0Var, ax9Var, dx9Var.F);
            }
        }
    }

    public final void b4(vl0 vl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        vl0Var2.k.addAll(vl0Var.k);
        arrayList.add(indexOf + 1, vl0Var2);
        B4();
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        post(new ds9(this, vl0Var2, (byte) 24));
    }

    public final void b5() {
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (L3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        vl0 vl0Var = (vl0) arrayList.get(i3);
                        boolean z = vl0Var.i;
                        ArrayList arrayList2 = vl0Var.k;
                        if (!z && !B3(vl0Var)) {
                            if (dx9.n(vl0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = vl0Var.b.text;
                                vl0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                ho4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = fq9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        vl0 vl0Var2 = (vl0) arrayList.get(i4);
                        boolean z2 = vl0Var2.i;
                        ArrayList arrayList3 = vl0Var2.k;
                        if (!z2 && !B3(vl0Var2)) {
                            if (dx9.n(vl0Var2.b)) {
                                long a2 = fq9.a();
                                TL_iv.RichText h = dx9.h(vl0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.u3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = vl0Var2.b.text;
                                vl0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                B2();
                a4();
                B4();
                vs9 vs9Var = this.v3;
                boolean z3 = vs9Var != null && vs9Var.w();
                vl0 vl0Var3 = (vl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                vl0 vl0Var4 = (vl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.g3.O(false);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                if (z3) {
                    post(new za9(this, vl0Var3, vl0Var4, (byte) 7));
                } else {
                    post(new ds9(this, vl0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean c2(int i, int i2) {
        vs9 vs9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] T3 = T3(max);
            int[] T32 = T3(max2);
            vl0 vl0Var = (vl0) this.V3.get(T3[0]);
            if (T3[0] == T32[0] || max == max2) {
                View K1 = K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    wq9 editText = dx9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(T3[1], length), Math.min(T32[1], length));
                }
            } else {
                View K12 = K1(vl0Var);
                View K13 = K1(this.V3.get(T32[0]));
                if ((K12 instanceof dx9) && (K13 instanceof dx9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        vs9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        vs9Var.W(i3, dx9.y(((vl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    dx9 dx9Var2 = (dx9) K12;
                    int length2 = dx9Var2.getEditText().length();
                    if (T3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!vs9Var.i0(dx9Var2, 0, T3[1], length2)) {
                        dx9Var2.A();
                        return true;
                    }
                    vs9Var.a0(0, T32[1], (dx9) K13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList c3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        ht9 ht9Var;
        int i4;
        int i5;
        ht9 ht9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            vl0 vl0Var = (vl0) arrayList2.get(i6);
            boolean z3 = vl0Var.i;
            ArrayList arrayList3 = vl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    vl0 vl0Var2 = (vl0) arrayList2.get(i7);
                    if (vl0Var2.k.size() <= i3 || ((Long) vl0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> c3 = this.c3(i6, i7, i3 + 1, true);
                if (c3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (c3.size() == 1 && (c3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = c3.get(0).text != null ? c3.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = c3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (B3(vl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int U3 = this.U3(i6);
                pageblockdetails.blocks = this.c3(i6 + 1, Math.min(U3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = U3 + 1;
            } else {
                int i8 = vl0Var.c;
                if (i8 <= 0) {
                    N2(vl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    ht9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (vl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        ht9Var = this;
                    } else {
                        z2 = false;
                        ht9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock n2 = ht9Var.n2(i6, i8, i4, i5, z2, iArr);
                    ht9Var2 = ht9Var;
                    if (n2 != null) {
                        arrayList.add(n2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = ht9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) o40.h(1, arrayList))) {
                ho4.v(1, arrayList);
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
    public final boolean c4(vl0 vl0Var, boolean z) {
        int i;
        boolean z2;
        wq9 editText;
        Editable text;
        int i2;
        wr9 wr9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            ArrayList arrayList2 = vl0Var.k;
            byte b = 1;
            if (G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                f5(vl0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = vl0Var.c;
            byte b2 = 2;
            int i4 = -1;
            jmc jmcVar = this.g3;
            if (i3 > 0) {
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.d();
                }
                View K1 = K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    if (dx9Var.getEditText().isFocused()) {
                        i4 = dx9Var.getEditText().getSelectionEnd();
                    }
                }
                x2(indexOf);
                B4();
                if (!(findFocus() instanceof wq9)) {
                    jmcVar.O(false);
                    wr9 wr9Var3 = this.R3;
                    if (wr9Var3 != null) {
                        wr9Var3.h();
                    }
                    post(new ms9(this, vl0Var, b));
                    return true;
                }
                b2();
                wr9 wr9Var4 = this.R3;
                if (wr9Var4 != null) {
                    wr9Var4.h();
                }
                if (i4 >= 0) {
                    post(new fs9(this, vl0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((vl0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            vl0 vl0Var2 = (vl0) arrayList.get(indexOf - 1);
                            if (vl0Var2.k.size() > size) {
                            }
                        }
                        wr9Var = this.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        B2();
                        B4();
                        if (findFocus() instanceof wq9) {
                            jmcVar.O(false);
                            wr9 wr9Var5 = this.R3;
                            if (wr9Var5 != null) {
                                wr9Var5.h();
                            }
                            post(new ms9(this, vl0Var, b2));
                            return true;
                        }
                        k5();
                        wr9 wr9Var6 = this.R3;
                        if (wr9Var6 != null) {
                            wr9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((vl0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            vl0 vl0Var3 = (vl0) arrayList.get(i5);
                            if (vl0Var3.k.size() > size2) {
                            }
                        }
                    }
                    wr9Var = this.R3;
                    if (wr9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    B2();
                    B4();
                    if (findFocus() instanceof wq9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    vl0 vl0Var4 = (vl0) arrayList.get(i6);
                    if (vl0Var4.i && E3(vl0Var.b)) {
                        View K12 = K1(vl0Var);
                        if ((K12 instanceof dx9) && ((dx9) K12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                vl0 vl0Var5 = (vl0) arrayList.get(i8);
                                if (!vl0Var5.i) {
                                    if (B3(vl0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                wr9 wr9Var7 = this.R3;
                                if (wr9Var7 != null) {
                                    wr9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((vl0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, vl0Var);
                                vl0 vl0Var6 = (vl0) arrayList.get(indexOf - 2);
                                if (B3(vl0Var6) || vl0Var6.i || !U1(vl0Var6, vl0Var, i6)) {
                                    B4();
                                    k5();
                                }
                                wr9 wr9Var8 = this.R3;
                                if (wr9Var8 != null) {
                                    wr9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (B3(vl0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((vl0) arrayList.get(i2)).i && E3(vl0Var.b)) {
                        View K13 = K1(vl0Var);
                        if ((K13 instanceof dx9) && ((dx9) K13).getEditText().isFocused()) {
                            wr9 wr9Var9 = this.R3;
                            if (wr9Var9 != null) {
                                wr9Var9.d();
                            }
                            wq9 editText2 = ((dx9) K1(vl0Var)).getEditText();
                            CharSequence m = sy3.m(fx9.r(((TL_iv.pageBlockDetails) vl0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            dx9.b(vl0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            B4();
                            k5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            wr9 wr9Var10 = this.R3;
                            if (wr9Var10 != null) {
                                wr9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (B3(vl0Var4) || vl0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (B3(vl0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((vl0) arrayList.get(i)).i)) {
                            return true;
                        }
                        wr9 wr9Var11 = this.R3;
                        if (wr9Var11 != null) {
                            wr9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        B4();
                        jmcVar.O(false);
                        wr9 wr9Var12 = this.R3;
                        if (wr9Var12 != null) {
                            wr9Var12.h();
                        }
                        post(new ms9(this, vl0Var4, (byte) 3));
                        return true;
                    }
                    boolean I3 = I3(vl0Var4.b);
                    wr9 wr9Var13 = this.R3;
                    byte b3 = 4;
                    if (I3) {
                        if (wr9Var13 != null) {
                            wr9Var13.d();
                        }
                        arrayList.remove(i6);
                        B4();
                        if (!(findFocus() instanceof wq9)) {
                            jmcVar.O(false);
                            wr9 wr9Var14 = this.R3;
                            if (wr9Var14 != null) {
                                wr9Var14.h();
                            }
                            post(new ms9(this, vl0Var, b3));
                            return true;
                        }
                        k5();
                        wr9 wr9Var15 = this.R3;
                        if (wr9Var15 != null) {
                            wr9Var15.h();
                            return true;
                        }
                    } else {
                        if (wr9Var13 != null) {
                            wr9Var13.d();
                        }
                        if (!U1(vl0Var4, vl0Var, indexOf)) {
                            View K14 = K1(vl0Var4);
                            ArrayList arrayList5 = this.x4;
                            int indexOf2 = arrayList5.indexOf(vl0Var);
                            if (!(K14 instanceof dx9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = dx9.z(vl0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) dx9.z(vl0Var.b));
                                dx9.b(vl0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                B2();
                                B4();
                                jmcVar.O(false);
                                wr9 wr9Var16 = this.R3;
                                if (wr9Var16 != null) {
                                    wr9Var16.h();
                                }
                                post(new fs9(this, vl0Var4, length2, (byte) 5));
                                return true;
                            }
                            dx9 dx9Var2 = (dx9) K14;
                            wq9 editText3 = dx9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = dx9.z(vl0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            dx9.b(vl0Var4.b, editText3.getText());
                            View K15 = K1(vl0Var);
                            if (!(K15 instanceof dx9) || (text = (editText = ((dx9) K15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            dx9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean B2 = B2();
                            B4();
                            if (B2) {
                                jmcVar.O(false);
                                wr9 wr9Var17 = this.R3;
                                if (wr9Var17 != null) {
                                    wr9Var17.h();
                                }
                                post(new fs9(this, vl0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            jmcVar.T();
                            y4(indexOf);
                            li9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            jmcVar.s(indexOf2);
                            if ((vl0Var4.d > 0 || vl0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                jmcVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new es9(this, itemAnimator, (byte) 2));
                            wr9 wr9Var18 = this.R3;
                            if (wr9Var18 == null) {
                                return z2;
                            }
                            wr9Var18.h();
                            return z2;
                        }
                        wr9 wr9Var19 = this.R3;
                        if (wr9Var19 != null) {
                            wr9Var19.h();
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
    public final void c5(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        vl0 vl0Var2;
        wr9 wr9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.d();
            }
            vl0Var.b = pageBlock;
            vl0Var.c = i;
            vl0Var.d = i2;
            vl0Var.e = z;
            vl0Var.f = z2;
            B4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || I3(((vl0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new vl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (I3(pageBlock)) {
                if (H3(pageBlock) && vl0Var.g == null) {
                    vl0Var.g = new a87();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || I3(((vl0) arrayList.get(i4)).b)) {
                    vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, vl0Var2);
                } else {
                    vl0Var2 = (vl0) arrayList.get(i4);
                }
                if (vl0Var2 == vl0Var || z3 || I3(pageBlock) || !(findFocus() instanceof wq9)) {
                    this.g3.O(false);
                    wr9Var = this.R3;
                    if (wr9Var != null) {
                        wr9Var.h();
                    }
                    post(new ds9(this, vl0Var2, (byte) 17));
                }
                b2();
                wr9 wr9Var3 = this.R3;
                if (wr9Var3 != null) {
                    wr9Var3.h();
                }
                View K1 = K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(dx9Var.getEditText().length());
                    return;
                }
                return;
            }
            vl0Var2 = vl0Var;
            if (vl0Var2 == vl0Var) {
            }
            this.g3.O(false);
            wr9Var = this.R3;
            if (wr9Var != null) {
            }
            post(new ds9(this, vl0Var2, (byte) 17));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d2() {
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
            vl0 vl0Var = (vl0) arrayList6.get(i6);
            ArrayList arrayList7 = vl0Var.j;
            ArrayList arrayList8 = vl0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (vl0Var.i) {
                if (!arrayList.isEmpty()) {
                    ho4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new fq9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((fq9) arrayList.get(i9));
                }
                int max = Math.max(i5, vl0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = vl0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(fq9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !I3(vl0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(vl0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new fq9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new fq9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (B3(vl0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) vl0Var.b).open;
                    fq9.a();
                    arrayList.add(new fq9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (dx9.n(vl0Var.b)) {
                    fq9.a();
                    arrayList7.add(new fq9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList d3() {
        return c3(0, this.t3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d4(vl0 vl0Var, boolean z) {
        int i;
        wr9 wr9Var;
        int indexOf = this.t3.indexOf(vl0Var);
        if (indexOf >= 0) {
            View K1 = K1(vl0Var);
            if (K1 instanceof dx9) {
                dx9 dx9Var = (dx9) K1;
                if (dx9Var.getEditText().isFocused()) {
                    i = dx9Var.getEditText().getSelectionEnd();
                    wr9Var = this.R3;
                    if (wr9Var != null) {
                        wr9Var.d();
                    }
                    if (u3(indexOf, z, false)) {
                        B4();
                        if (findFocus() instanceof wq9) {
                            b2();
                        } else {
                            this.g3.O(false);
                        }
                        wr9 wr9Var2 = this.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new fs9(this, vl0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            wr9Var = this.R3;
            if (wr9Var != null) {
            }
            if (u3(indexOf, z, false)) {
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
    public final boolean d5() {
        qw9 qw9Var;
        int[] m5;
        int[] m52;
        ArrayList arrayList;
        boolean z;
        int length;
        cq9 cq9Var;
        dx9 dx9Var;
        int l;
        if (this.t3.isEmpty()) {
            return false;
        }
        vs9 vs9Var = this.v3;
        boolean w = vs9Var.w();
        SparseIntArray sparseIntArray = vs9Var.y0;
        eyb eybVar = vs9Var.m0;
        pyb pybVar = null;
        if (w) {
            int i = vs9Var.p0;
            if (i == vs9Var.s0) {
                View K4 = K4(i);
                if ((K4 instanceof qw9) && (((m5 = m5((qw9Var = (qw9) K4))) == null || vs9Var.q0 != 0 || vs9Var.r0 != 0 || vs9Var.t0 != m5[0] || vs9Var.u0 != m5[1]) && (m52 = m5(qw9Var)) != null)) {
                    int i2 = m52[0];
                    int i3 = m52[1];
                    ArrayList arrayList2 = vs9Var.A0;
                    int c0 = vs9Var.c0(qw9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        vs9Var.W = qw9Var;
                        vs9Var.s0 = c0;
                        vs9Var.p0 = c0;
                        vs9Var.q0 = 0;
                        vs9Var.t0 = i2;
                        vs9Var.r0 = 0;
                        vs9Var.u0 = i3;
                        vs9Var.u = 0;
                        vs9Var.v = i3;
                        vs9Var.B0 = c0;
                        vs9Var.D0 = 0;
                        vs9Var.C0 = 0;
                        vs9Var.g0(qw9Var, c0);
                        arrayList2.clear();
                        qw9Var.j(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            vs9Var.a = ((azb) arrayList2.get(0)).getX();
                            vs9Var.b = ((azb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            vs9Var.a = ((azb) arrayList2.get(0)).getX();
                            vs9Var.b = ((azb) arrayList2.get(0)).getY();
                        }
                        bzb bzbVar = vs9Var.C;
                        if (bzbVar != null) {
                            bzbVar.setVisibility(0);
                        }
                        vs9Var.S();
                        vs9Var.v();
                        vs9Var.t();
                        bm.r(eybVar);
                        bm.g3(eybVar);
                        uef uefVar = vs9Var.D;
                        if (uefVar != null) {
                            uefVar.a(true);
                        }
                        qw9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            wq9 T2 = T2();
            if (T2 != 0 && T2.getText() != null && (length = T2.getText().length()) > 0) {
                qw9 Y2 = Y2(T2);
                if (Y2 != null) {
                    if (T2 == Y2.getTitleEditText()) {
                        l = 0;
                    } else {
                        tw9 q = Y2.q(T2);
                        l = q != null ? Y2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        T2.setSelection(T2.getSelectionEnd());
                        z = vs9Var.i0(Y2, l, 0, length);
                    }
                } else {
                    if (!(T2 instanceof cq9)) {
                        ViewParent parent = T2.getParent();
                        while (true) {
                            if (parent == null) {
                                cq9Var = null;
                                break;
                            }
                            if (parent instanceof cq9) {
                                cq9Var = (cq9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        cq9Var = (cq9) T2;
                    }
                    if (cq9Var instanceof pyb) {
                        T2.setSelection(T2.getSelectionEnd());
                        z = vs9Var.i0((pyb) cq9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = T2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                dx9Var = null;
                                break;
                            }
                            if (parent2 instanceof dx9) {
                                dx9Var = (dx9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (dx9Var != null) {
                            int i4 = T2 == dx9Var.getAuthorEditText() ? 1 : 0;
                            T2.setSelection(T2.getSelectionEnd());
                            z = vs9Var.i0(dx9Var, i4, 0, length);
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
            vl0 vl0Var = (vl0) arrayList.get(i5);
            long j = vl0Var.t;
            if (j != 0) {
                vs9Var.W(i5, fx9.l((TL_iv.RichText) this.u3.get(Long.valueOf(j))));
            } else {
                vs9Var.W(i5, dx9.y(vl0Var.b));
                if (dx9.n(vl0Var.b)) {
                    String l2 = fx9.l(dx9.h(vl0Var.b));
                    if (!l2.isEmpty()) {
                        vs9Var.w0.put(65536 + i5, qyb.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        vl0 vl0Var2 = (vl0) arrayList.get(size);
        String l3 = (vl0Var2.t == 0 && dx9.n(vl0Var2.b)) ? fx9.l(dx9.h(vl0Var2.b)) : "";
        if (l3.isEmpty()) {
            vs9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (vs9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= vs9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = vs9Var.F.getChildAt(i6);
                    if (childAt instanceof pyb) {
                        pyb pybVar2 = (pyb) childAt;
                        if (vs9Var.c0(pybVar2) == size) {
                            pybVar = pybVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            vs9Var.W = pybVar;
            vs9Var.u = 0;
            vs9Var.v = length2;
            vs9Var.p0 = 0;
            vs9Var.s0 = size;
            vs9Var.q0 = 0;
            vs9Var.t0 = 1;
            vs9Var.r0 = 0;
            vs9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            vs9Var.B0 = 0;
            vs9Var.D0 = 0;
            vs9Var.C0 = 0;
            bzb bzbVar2 = vs9Var.C;
            if (bzbVar2 != null) {
                bzbVar2.setVisibility(0);
            }
            vs9Var.S();
            vs9Var.v();
            vs9Var.t();
            bm.r(eybVar);
            bm.g3(eybVar);
            uef uefVar2 = vs9Var.D;
            if (uefVar2 != null) {
                uefVar2.a(true);
            }
        }
        return true;
    }

    @Override // pmc, bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        vl0 vl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        vl0 vl0Var2;
        vl0 vl0Var3;
        float f;
        vl0 vl0Var4;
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
                int U = RecyclerView.U(getChildAt(i4));
                vl0 vl0Var5 = (U < 0 || U >= arrayList.size()) ? null : (vl0) arrayList.get(U);
                if (vl0Var5 != null) {
                    ArrayList arrayList3 = vl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    yl9 yl9Var = new yl9(this);
                    this.y4 = yl9Var;
                    yl9Var.a(null, null, null, this.o3, 1);
                    mcf.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    vl0 vl0Var6 = null;
                    vl0 vl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            vl0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (vl0) arrayList.get(U2);
                            if (vl0Var != null) {
                                ArrayList arrayList4 = vl0Var.k;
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
                            vl0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            vl0Var2 = vl0Var6;
                            vl0Var3 = vl0Var7;
                            f = f3;
                        } else {
                            int t4 = t4(i6, vl0Var6, true);
                            l2 = l;
                            int t42 = t4(i6, vl0Var7, false);
                            if (f4 - f2 <= bm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = bm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = bm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = j47.x(16.0f, getWidth(), M);
                                if (x - M2 > bm.M(8.0f)) {
                                    float floor = (float) Math.floor(hqa.V0 / 3.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(M2, t4 + f2, x, f4 - t42);
                                    vl0Var2 = vl0Var6;
                                    vl0Var3 = vl0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            vl0Var2 = vl0Var6;
                            vl0Var3 = vl0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            vl0Var7 = vl0Var3;
                            f3 = f;
                            vl0Var4 = vl0Var2;
                        } else {
                            if (z2) {
                                vl0Var4 = vl0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                vl0Var4 = vl0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (vl0Var == null || vl0Var != this.a4) {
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
                            vl0Var7 = vl0Var;
                        }
                        i7++;
                        vl0Var6 = vl0Var4;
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

    public final void e2(fc7 fc7Var) {
        TLRPC.Document I0;
        if (fc7Var == null || (I0 = fc7Var.I0()) == null) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        vl0 vl0Var = new vl0(pageblockaudio, 0, 0);
        a87 a87Var = new a87();
        vl0Var.g = a87Var;
        a87Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            TLRPC.Message message = fc7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a87 a87Var2 = vl0Var.g;
            a87Var2.i = I0;
            a87Var2.e = str;
            a87Var2.a = (byte) 1;
            a87Var2.f = 0.0f;
        } else {
            a87Var.h = I0;
            a87Var.i = I0;
            a87Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        y3(vl0Var);
        if (z) {
            a87 a87Var3 = vl0Var.g;
            String str2 = a87Var3.e;
            IdentityHashMap identityHashMap = this.h4;
            ku9 ku9Var = (ku9) identityHashMap.remove(a87Var3);
            if (ku9Var != null) {
                ku9Var.b();
            }
            ku9 ku9Var2 = new ku9(this.n3, str2, I0, new ts9(this, a87Var3, vl0Var));
            identityHashMap.put(a87Var3, ku9Var2);
            ku9Var2.d();
        }
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        this.p3.onContentChanged();
    }

    public final boolean e3() {
        ArrayList arrayList = this.t3;
        vl0 vl0Var = arrayList.isEmpty() ? null : (vl0) o40.h(1, arrayList);
        if (vl0Var != null && !I3(vl0Var.b) && !vl0Var.i && !B3(vl0Var) && !O2(vl0Var.b)) {
            if (!(K1(vl0Var) instanceof dx9)) {
                return false;
            }
            i3(vl0Var);
            return true;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(vl0Var2);
        this.g3.O(false);
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        post(new ds9(this, vl0Var2, (byte) 20));
        return true;
    }

    public final void e4() {
        if (this.Q3) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.h();
        }
        this.p3.r();
        x4();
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
    public final boolean e5(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        tw9 m;
        int lineForVertical3;
        if (view != 0) {
            vs9 vs9Var = this.v3;
            if (!vs9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof dx9) {
                    dx9 dx9Var = (dx9) view;
                    wq9 wq9Var = dx9Var.h;
                    wq9 wq9Var2 = dx9Var.f;
                    LinearLayout linearLayout = dx9Var.b;
                    if (dx9.x(wq9Var2, wq9Var2.getLeft() + linearLayout.getLeft(), wq9Var2.getTop() + linearLayout.getTop(), left, top) || (wq9Var.getVisibility() == 0 && dx9.x(wq9Var, wq9Var.getLeft(), wq9Var.getTop(), left, top))) {
                        vs9Var.j0(dx9Var, left, top);
                        vs9Var.k0();
                        return true;
                    }
                } else if (view instanceof qw9) {
                    qw9 qw9Var = (qw9) view;
                    pw9 pw9Var = qw9Var.x;
                    lt9 lt9Var = qw9Var.s;
                    sw9 sw9Var = qw9Var.w;
                    TL_iv.pageTableCell o = qw9Var.o(left, top);
                    if (o != null && (m = sw9Var.m(o)) != null) {
                        wq9 wq9Var3 = m.a;
                        int scrollX = lt9Var.getScrollX() + (((left - lt9Var.getLeft()) - pw9Var.getLeft()) - sw9Var.getLeft());
                        int top2 = ((top - lt9Var.getTop()) - pw9Var.getTop()) - sw9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - wq9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - wq9Var3.getTop();
                        Layout layout = wq9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - wq9Var3.getPaddingTop();
                            int paddingLeft = left2 - wq9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    wq9 wq9Var4 = qw9Var.r;
                    Layout layout2 = wq9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (wq9Var4.getPaddingLeft() + wq9Var4.getLeft());
                        int paddingTop2 = top - (wq9Var4.getPaddingTop() + wq9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof cq9) {
                    if (((cq9) view).a(left, top)) {
                        vs9Var.j0(view, left, top);
                        vs9Var.k0();
                        return true;
                    }
                } else if (view instanceof jq9) {
                    jq9 jq9Var = (jq9) view;
                    wq9 wq9Var5 = jq9Var.d;
                    Layout layout3 = wq9Var5.getLayout();
                    if (layout3 != null && wq9Var5.length() != 0) {
                        int paddingLeft3 = left - (wq9Var5.getPaddingLeft() + wq9Var5.getLeft());
                        int paddingTop3 = top - (wq9Var5.getPaddingTop() + wq9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = bm.M(24.0f);
                            int max = Math.max(0, (wq9Var5.getWidth() - wq9Var5.getPaddingLeft()) - wq9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                vs9Var.j0(jq9Var, left, top);
                                vs9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof au9) {
                    au9 au9Var = (au9) view;
                    if (au9Var.x != null) {
                        int[] iArr = new int[4];
                        au9Var.i(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            vs9Var.j0(view, left, top);
                            vs9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void f2(String str) {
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
            g2(tL_document, str);
        }
    }

    public final void f3(vl0 vl0Var, boolean z) {
        View K1 = K1(vl0Var);
        if (!(K1 instanceof iw9)) {
            g3(vl0Var, z);
            return;
        }
        wq9 wq9Var = ((iw9) K1).r;
        wq9Var.P();
        wq9Var.setSelection(z ? wq9Var.length() : 0);
    }

    public final void f4() {
        int length;
        int B;
        int A;
        int length2;
        int B2;
        int A2;
        int length3;
        int B3;
        int A3;
        int length4;
        int B4;
        int A5;
        wq9 Y4;
        int length5;
        int B5;
        int A6;
        boolean P3 = P3();
        vs9 vs9Var = this.v3;
        if (P3) {
            int i = vs9Var.p0;
            int i2 = vs9Var.q0;
            if (i2 != vs9Var.t0 || (Y4 = Y4(i, i2)) == null || (B5 = j47.B(vs9Var.r0, vs9Var.u0, (length5 = Y4.length()), 0)) >= (A6 = j47.A(vs9Var.r0, vs9Var.u0, length5, 0))) {
                return;
            }
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            if (fx9.h(Y4.getText(), B5, A6)) {
                fx9.n(Y4.getText(), B5, A6);
                Y4.f();
                o4(i, i2);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                x4();
            }
            Y4.V1 = B5;
            Y4.W1 = A6;
            Y4.D();
            return;
        }
        if (C3()) {
            int i3 = vs9Var.p0;
            wq9 M2 = M2(i3);
            if (M2 == null || (B4 = j47.B(vs9Var.r0, vs9Var.u0, (length4 = M2.length()), 0)) >= (A5 = j47.A(vs9Var.r0, vs9Var.u0, length4, 0))) {
                return;
            }
            wr9 wr9Var3 = this.R3;
            if (wr9Var3 != null) {
                wr9Var3.d();
            }
            if (fx9.h(M2.getText(), B4, A5)) {
                fx9.n(M2.getText(), B4, A5);
                M2.f();
                m4(i3);
                wr9 wr9Var4 = this.R3;
                if (wr9Var4 != null) {
                    wr9Var4.h();
                }
                x4();
            }
            M2.V1 = B4;
            M2.W1 = A5;
            M2.D();
            return;
        }
        if (A3()) {
            int i4 = vs9Var.p0;
            wq9 w2 = w2(i4);
            if (w2 == null || (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = w2.length()), 0)) >= (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                return;
            }
            wr9 wr9Var5 = this.R3;
            if (wr9Var5 != null) {
                wr9Var5.d();
            }
            if (fx9.h(w2.getText(), B3, A3)) {
                fx9.n(w2.getText(), B3, A3);
                w2.f();
                l4(i4);
                wr9 wr9Var6 = this.R3;
                if (wr9Var6 != null) {
                    wr9Var6.h();
                }
                x4();
            }
            w2.V1 = B3;
            w2.W1 = A3;
            w2.D();
            return;
        }
        if (K3()) {
            int i5 = vs9Var.p0;
            wq9 s4 = s4(i5);
            if (s4 == null || (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = s4.length()), 0)) >= (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                return;
            }
            wr9 wr9Var7 = this.R3;
            if (wr9Var7 != null) {
                wr9Var7.d();
            }
            if (fx9.h(s4.getText(), B2, A2)) {
                fx9.n(s4.getText(), B2, A2);
                s4.f();
                n4(i5);
                wr9 wr9Var8 = this.R3;
                if (wr9Var8 != null) {
                    wr9Var8.h();
                }
                x4();
            }
            s4.V1 = B2;
            s4.W1 = A2;
            s4.D();
            return;
        }
        dx9 Q4 = Q4();
        if (Q4 == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = Q4.getEditText().length()), 0)) >= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
            return;
        }
        wr9 wr9Var9 = this.R3;
        if (wr9Var9 != null) {
            wr9Var9.d();
        }
        if (fx9.h(Q4.getEditText().getText(), B, A)) {
            fx9.n(Q4.getEditText().getText(), B, A);
            Q4.getEditText().f();
            Q4.w();
            wr9 wr9Var10 = this.R3;
            if (wr9Var10 != null) {
                wr9Var10.h();
            }
            x4();
        }
        wq9 editText = Q4.getEditText();
        editText.V1 = B;
        editText.W1 = A;
        Q4.getEditText().D();
    }

    public final void f5(vl0 vl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.t3;
        if (arrayList.indexOf(vl0Var2) < 0 || B3(vl0Var2) || vl0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = vl0Var2.b;
        if (pageBlock != pageBlock2 && E3(pageBlock2) && E3(pageBlock)) {
            dx9 y2 = y2(arrayList.indexOf(vl0Var2));
            dx9.b(pageBlock, y2 != null ? y2.getEditText().getText() : dx9.z(vl0Var2.b));
            TL_iv.RichText h = dx9.h(vl0Var2.b);
            if (h != null && dx9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        c5(vl0Var2, pageBlock, i, i2, z, z2);
    }

    public final void g2(TLRPC.Document document, String str) {
        if (document != null) {
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            vl0 vl0Var = new vl0(pageblockdocument, 0, 0);
            a87 a87Var = new a87();
            vl0Var.g = a87Var;
            a87Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                a87Var.h = document;
                a87Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !xr1.u(str)) {
                    return;
                }
                a87 a87Var2 = vl0Var.g;
                a87Var2.h = document;
                a87Var2.e = str;
                a87Var2.a = (byte) 1;
                a87Var2.f = 0.0f;
            }
            y3(vl0Var);
            if (z) {
                a87 a87Var3 = vl0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                ku9 ku9Var = (ku9) identityHashMap.remove(a87Var3);
                if (ku9Var != null) {
                    ku9Var.b();
                }
                ku9 ku9Var2 = new ku9(this.n3, str, document, new ss9(this, a87Var3, vl0Var, str));
                identityHashMap.put(a87Var3, ku9Var2);
                ku9Var2.d();
            }
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void g3(vl0 vl0Var, boolean z) {
        View K1 = K1(vl0Var);
        if (!(K1 instanceof qw9)) {
            if (z && (K1 instanceof dx9)) {
                dx9 dx9Var = (dx9) K1;
                if (dx9Var.l()) {
                    dx9Var.f();
                    return;
                }
            }
            wq9 W3 = W3(K1);
            if (W3 == null) {
                h3(vl0Var);
                return;
            }
            W3.P();
            if (z) {
                W3.setSelection(W3.length());
                return;
            }
            return;
        }
        qw9 qw9Var = (qw9) K1;
        wq9 wq9Var = qw9Var.r;
        pvb pvbVar = qw9Var.G;
        if (pvbVar != null) {
            if (!z) {
                wq9Var.P();
                wq9Var.setSelection(0);
            } else {
                if (pvbVar.g.isEmpty()) {
                    return;
                }
                tw9 m = qw9Var.w.m((TL_iv.pageTableCell) o40.h(1, qw9Var.G.g));
                if (m != null) {
                    wq9 wq9Var2 = m.a;
                    wq9Var2.P();
                    wq9Var2.setSelection(wq9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g4(int i) {
        wr9 wr9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int B;
        int A;
        int length2;
        int B2;
        int A2;
        int length3;
        int B3;
        int A3;
        wr9 wr9Var2;
        int i4;
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w()) {
            return;
        }
        boolean P3 = P3();
        ft9 ft9Var = this.p3;
        int i5 = 0;
        if (P3) {
            int i6 = vs9Var.p0;
            int i7 = vs9Var.q0;
            int i8 = vs9Var.t0;
            int i9 = vs9Var.r0;
            int i10 = vs9Var.u0;
            boolean O3 = O3(i, i6, i7, i9, i8, i10);
            int A22 = !O3 ? A2(i) : 0;
            wr9 wr9Var3 = this.R3;
            if (wr9Var3 != null) {
                wr9Var3.d();
            }
            this.Q3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                wq9 Y4 = Y4(i6, i11);
                if (Y4 == null) {
                    i4 = i7;
                } else {
                    int length4 = Y4.length();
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
                        if (O3) {
                            Y4.b(i, max, max2);
                        } else {
                            if (A22 != 0) {
                                Y4.b(A22, max, max2);
                            }
                            Y4.a(i, max, max2);
                        }
                        Y4.f();
                        Y4.requestLayout();
                        o4(i6, i11);
                        z2 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.Q3 = false;
            if (z2 && (wr9Var2 = this.R3) != null) {
                wr9Var2.h();
            }
            ft9Var.r();
            if (z2) {
                x4();
                return;
            }
            return;
        }
        if (C3()) {
            int i15 = vs9Var.p0;
            wq9 M2 = M2(i15);
            if (M2 == null || (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = M2.length()), 0)) >= (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (M2.c(B3, A3) & i) == 0;
            wr9 wr9Var4 = this.R3;
            if (wr9Var4 != null) {
                wr9Var4.d();
            }
            this.Q3 = true;
            if (z3) {
                int A23 = A2(i);
                if (A23 != 0) {
                    M2.b(A23, B3, A3);
                }
                M2.a(i, B3, A3);
            } else {
                M2.b(i, B3, A3);
            }
            this.Q3 = false;
            m4(i15);
            M2.f();
            M2.requestLayout();
            wr9 wr9Var5 = this.R3;
            if (wr9Var5 != null) {
                wr9Var5.h();
            }
            ft9Var.r();
            x4();
            return;
        }
        if (A3()) {
            int i16 = vs9Var.p0;
            wq9 w2 = w2(i16);
            if (w2 == null || (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = w2.length()), 0)) >= (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (w2.c(B2, A2) & i) == 0;
            int A24 = z4 ? A2(i) : 0;
            wr9 wr9Var6 = this.R3;
            if (wr9Var6 != null) {
                wr9Var6.d();
            }
            this.Q3 = true;
            if (z4) {
                if (A24 != 0) {
                    w2.b(A24, B2, A2);
                }
                w2.a(i, B2, A2);
            } else {
                w2.b(i, B2, A2);
            }
            w2.f();
            w2.requestLayout();
            l4(i16);
            this.Q3 = false;
            wr9 wr9Var7 = this.R3;
            if (wr9Var7 != null) {
                wr9Var7.h();
            }
            ft9Var.r();
            x4();
            return;
        }
        boolean K3 = K3();
        int i17 = vs9Var.p0;
        if (K3) {
            wq9 s4 = s4(i17);
            if (s4 == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = s4.length()), 0)) >= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (s4.c(B, A) & i) == 0;
            int A25 = z5 ? A2(i) : 0;
            wr9 wr9Var8 = this.R3;
            if (wr9Var8 != null) {
                wr9Var8.d();
            }
            this.Q3 = true;
            if (z5) {
                if (A25 != 0) {
                    s4.b(A25, B, A);
                }
                s4.a(i, B, A);
            } else {
                s4.b(i, B, A);
            }
            s4.f();
            s4.requestLayout();
            n4(i17);
            this.Q3 = false;
            wr9 wr9Var9 = this.R3;
            if (wr9Var9 != null) {
                wr9Var9.h();
            }
            ft9Var.r();
            x4();
            return;
        }
        int i18 = vs9Var.s0;
        int i19 = vs9Var.r0;
        int i20 = vs9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.x4.size()) {
            return;
        }
        int i21 = i;
        boolean N3 = N3(i21, i17, i19, i18, i20);
        boolean z6 = !N3;
        int A26 = !N3 ? A2(i21) : 0;
        wr9 wr9Var10 = this.R3;
        if (wr9Var10 != null) {
            wr9Var10.d();
        }
        this.Q3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            vl0 I4 = I4(i22);
            if (I4 != null) {
                TL_iv.PageBlock pageBlock = I4.b;
                if (E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    int l2 = l2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z7;
                    int i24 = i22 == i18 ? i20 : l2;
                    int max3 = Math.max(i5, Math.min(i23, l2));
                    int max4 = Math.max(i5, Math.min(i24, l2));
                    if (max3 >= max4) {
                        i2 = A26;
                        z7 = z;
                        i22++;
                        i21 = i;
                        A26 = i2;
                        i5 = 0;
                    } else {
                        dx9 y2 = y2(i22);
                        if (y2 != null) {
                            hq4 styleDelegate = y2.getStyleDelegate();
                            if (N3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (A26 != 0) {
                                    styleDelegate.b(A26, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            y2.getEditText().f();
                            y2.getEditText().requestLayout();
                            y2.w();
                            i2 = A26;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(dx9.z(I4.b));
                            if (N3 || A26 == 0) {
                                i2 = A26;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = A26;
                                i3 = max3;
                                fx9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            fx9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            dx9.b(I4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        A26 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = A26;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            A26 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.Q3 = i5;
        if (z8 && (wr9Var = this.R3) != null) {
            wr9Var.h();
        }
        ft9Var.r();
        if (z8) {
            x4();
        }
    }

    public final void g5(vl0 vl0Var, TL_iv.PageBlock pageBlock) {
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        f5(vl0Var2, pageBlock, vl0Var2.c, vl0Var2.d, vl0Var2.e, vl0Var2.f);
    }

    public wq9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof wq9) {
            return (wq9) findFocus;
        }
        return null;
    }

    public wt9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public qyb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(Uri uri) {
        if (uri != null) {
            vl0 vl0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.b(new x85(this, uri, startsWith, str2, i, vl0Var));
        }
    }

    public final void h3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            ((dx9) K1).A();
        } else if (K1 instanceof jq9) {
            ((jq9) K1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h4(View view) {
        ht9 ht9Var;
        wq9 editText;
        wq9 wq9Var;
        gt9 gt9Var = null;
        if (o2()) {
            boolean P3 = P3();
            vs9 vs9Var = this.v3;
            if (P3) {
                int i = vs9Var.p0;
                int i2 = vs9Var.q0;
                if (i2 == vs9Var.t0) {
                    editText = Y4(i, i2);
                    wq9Var = editText;
                    if (wq9Var != null) {
                        int length = wq9Var.length();
                        ht9Var = this;
                        gt9Var = new gt9(ht9Var, wq9Var, j47.B(vs9Var.r0, vs9Var.u0, length, 0), j47.A(vs9Var.r0, vs9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(vs9Var.p0);
                } else if (A3()) {
                    editText = w2(vs9Var.p0);
                } else if (K3()) {
                    editText = s4(vs9Var.p0);
                } else {
                    dx9 Q4 = Q4();
                    if (Q4 != null) {
                        editText = Q4.getEditText();
                    }
                }
                wq9Var = editText;
                if (wq9Var != null) {
                }
            }
            if (gt9Var == null) {
                ht9Var.s3(false);
                ht9Var.p3.R(gt9Var, view);
                return;
            }
            return;
        }
        ht9Var = this;
        if (gt9Var == null) {
        }
    }

    public final void h5(vl0 vl0Var, int i) {
        if (vl0Var == null) {
            vl0Var = i5();
        }
        vl0 vl0Var2 = vl0Var;
        if (vl0Var2 == null) {
            return;
        }
        if (i == 0) {
            f5(vl0Var2, vl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, vl0Var2.c);
        int max2 = i == 2 ? Math.max(1, vl0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = vl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        f5(vl0Var2, pageBlock, max, max2, z, z && vl0Var2.f);
    }

    public final void i2(xv6 xv6Var) {
        ht9 ht9Var;
        String str = xv6Var.h;
        if (str == null) {
            str = xv6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        boolean c = gu9.c(xv6Var);
        vl0 vl0Var = new vl0((xv6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        vl0Var.g = Y3(xv6Var, str2);
        y3(vl0Var);
        a87 a87Var = vl0Var.g;
        if (c) {
            V4(vl0Var, a87Var, xv6Var);
            ht9Var = this;
        } else {
            ht9Var = this;
            ht9Var.W4(vl0Var, a87Var, str2, xv6Var.b, xv6Var.F, xv6Var.G, xv6Var.E);
        }
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        ht9Var.p3.onContentChanged();
    }

    public final void i3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.A();
            wq9 editText = dx9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (K1 instanceof jq9) {
            jq9 jq9Var = (jq9) K1;
            jq9Var.d.P();
            wq9 editText2 = jq9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void i4() {
        int length;
        int B;
        int A;
        int length2;
        int B2;
        int A2;
        int length3;
        int B3;
        int A3;
        int length4;
        int B4;
        int A5;
        wq9 Y4;
        int length5;
        int B5;
        int A6;
        boolean P3 = P3();
        ft9 ft9Var = this.p3;
        vs9 vs9Var = this.v3;
        if (P3) {
            int i = vs9Var.p0;
            int i2 = vs9Var.q0;
            if (i2 != vs9Var.t0 || (Y4 = Y4(i, i2)) == null || (B5 = j47.B(vs9Var.r0, vs9Var.u0, (length5 = Y4.length()), 0)) >= (A6 = j47.A(vs9Var.r0, vs9Var.u0, length5, 0))) {
                return;
            }
            boolean h = fx9.h(Y4.getText(), B5, A6);
            wr9 wr9Var = this.R3;
            if (h) {
                if (wr9Var != null) {
                    wr9Var.d();
                }
                fx9.n(Y4.getText(), B5, A6);
                Y4.f();
                o4(i, i2);
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                ft9Var.r();
                x4();
                return;
            }
            if (wr9Var != null) {
                wr9Var.d();
            }
            if (fx9.g(Y4.getText(), B5, A6)) {
                fx9.m(Y4.getText(), B5, A6);
                Y4.f();
                o4(i, i2);
                wr9 wr9Var3 = this.R3;
                if (wr9Var3 != null) {
                    wr9Var3.h();
                }
                x4();
            }
            Y4.V1 = B5;
            Y4.W1 = A6;
            s3(false);
            O4(Y4);
            return;
        }
        if (C3()) {
            int i3 = vs9Var.p0;
            wq9 M2 = M2(i3);
            if (M2 == null || (B4 = j47.B(vs9Var.r0, vs9Var.u0, (length4 = M2.length()), 0)) >= (A5 = j47.A(vs9Var.r0, vs9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = fx9.h(M2.getText(), B4, A5);
            wr9 wr9Var4 = this.R3;
            if (h2) {
                if (wr9Var4 != null) {
                    wr9Var4.d();
                }
                fx9.n(M2.getText(), B4, A5);
                M2.f();
                m4(i3);
                wr9 wr9Var5 = this.R3;
                if (wr9Var5 != null) {
                    wr9Var5.h();
                }
                ft9Var.r();
                x4();
                return;
            }
            if (wr9Var4 != null) {
                wr9Var4.d();
            }
            if (fx9.g(M2.getText(), B4, A5)) {
                fx9.m(M2.getText(), B4, A5);
                M2.f();
                m4(i3);
                wr9 wr9Var6 = this.R3;
                if (wr9Var6 != null) {
                    wr9Var6.h();
                }
                x4();
            }
            M2.V1 = B4;
            M2.W1 = A5;
            s3(false);
            O4(M2);
            return;
        }
        if (A3()) {
            int i4 = vs9Var.p0;
            wq9 w2 = w2(i4);
            if (w2 == null || (B3 = j47.B(vs9Var.r0, vs9Var.u0, (length3 = w2.length()), 0)) >= (A3 = j47.A(vs9Var.r0, vs9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = fx9.h(w2.getText(), B3, A3);
            wr9 wr9Var7 = this.R3;
            if (h3) {
                if (wr9Var7 != null) {
                    wr9Var7.d();
                }
                fx9.n(w2.getText(), B3, A3);
                w2.f();
                l4(i4);
                wr9 wr9Var8 = this.R3;
                if (wr9Var8 != null) {
                    wr9Var8.h();
                }
                ft9Var.r();
                x4();
                return;
            }
            if (wr9Var7 != null) {
                wr9Var7.d();
            }
            if (fx9.g(w2.getText(), B3, A3)) {
                fx9.m(w2.getText(), B3, A3);
                w2.f();
                l4(i4);
                wr9 wr9Var9 = this.R3;
                if (wr9Var9 != null) {
                    wr9Var9.h();
                }
                x4();
            }
            w2.V1 = B3;
            w2.W1 = A3;
            s3(false);
            O4(w2);
            return;
        }
        if (K3()) {
            int i5 = vs9Var.p0;
            wq9 s4 = s4(i5);
            if (s4 == null || (B2 = j47.B(vs9Var.r0, vs9Var.u0, (length2 = s4.length()), 0)) >= (A2 = j47.A(vs9Var.r0, vs9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = fx9.h(s4.getText(), B2, A2);
            wr9 wr9Var10 = this.R3;
            if (h4) {
                if (wr9Var10 != null) {
                    wr9Var10.d();
                }
                fx9.n(s4.getText(), B2, A2);
                s4.f();
                n4(i5);
                wr9 wr9Var11 = this.R3;
                if (wr9Var11 != null) {
                    wr9Var11.h();
                }
                ft9Var.r();
                x4();
                return;
            }
            if (wr9Var10 != null) {
                wr9Var10.d();
            }
            if (fx9.g(s4.getText(), B2, A2)) {
                fx9.m(s4.getText(), B2, A2);
                s4.f();
                n4(i5);
                wr9 wr9Var12 = this.R3;
                if (wr9Var12 != null) {
                    wr9Var12.h();
                }
                x4();
            }
            s4.V1 = B2;
            s4.W1 = A2;
            s3(false);
            O4(s4);
            return;
        }
        dx9 Q4 = Q4();
        if (Q4 == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = Q4.getEditText().length()), 0)) >= (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = fx9.h(Q4.getEditText().getText(), B, A);
        wr9 wr9Var13 = this.R3;
        if (h5) {
            if (wr9Var13 != null) {
                wr9Var13.d();
            }
            fx9.n(Q4.getEditText().getText(), B, A);
            Q4.getEditText().f();
            Q4.w();
            wr9 wr9Var14 = this.R3;
            if (wr9Var14 != null) {
                wr9Var14.h();
            }
            ft9Var.r();
            x4();
            return;
        }
        if (wr9Var13 != null) {
            wr9Var13.d();
        }
        if (fx9.g(Q4.getEditText().getText(), B, A)) {
            fx9.m(Q4.getEditText().getText(), B, A);
            Q4.getEditText().f();
            Q4.w();
            wr9 wr9Var15 = this.R3;
            if (wr9Var15 != null) {
                wr9Var15.h();
            }
            x4();
        }
        wq9 editText = Q4.getEditText();
        editText.V1 = B;
        editText.W1 = A;
        s3(false);
        O4(Q4.getEditText());
    }

    public final vl0 i5() {
        vs9 vs9Var;
        int i;
        vl0 U2 = U2();
        return (U2 == null && (vs9Var = this.v3) != null && vs9Var.w() && (i = vs9Var.p0) == vs9Var.s0) ? I4(i) : U2;
    }

    public final void j2(qw9 qw9Var) {
        qw9 qw9Var2 = this.q4;
        if (qw9Var2 != null && qw9Var2 != qw9Var) {
            LinkedHashSet linkedHashSet = qw9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                qw9Var2.w.invalidate();
                qw9Var2.v();
            }
        }
        this.q4 = qw9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        qw9Var.setCellSelectionListener(this.u4);
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w()) {
            vs9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void j3(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.A();
            dx9Var.getEditText().setSelection(0);
        } else if (K1 instanceof jq9) {
            jq9 jq9Var = (jq9) K1;
            jq9Var.d.P();
            jq9Var.getEditText().setSelection(0);
        }
    }

    public final void j4() {
        wq9 editText;
        Runnable zr9Var;
        int length;
        final int B;
        final int A;
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (P3()) {
            int i = vs9Var.p0;
            int i2 = vs9Var.q0;
            if (i2 != vs9Var.t0) {
                return;
            }
            editText = Y4(i, i2);
            zr9Var = new gs9(this, i, i2, (byte) 1);
        } else if (C3()) {
            int i3 = vs9Var.p0;
            editText = M2(i3);
            zr9Var = new yr9(this, i3, b2);
        } else if (A3()) {
            int i4 = vs9Var.p0;
            editText = w2(i4);
            zr9Var = new yr9(this, i4, b);
        } else if (K3()) {
            int i5 = vs9Var.p0;
            editText = s4(i5);
            zr9Var = new yr9(this, i5, (byte) 2);
        } else {
            dx9 Q4 = Q4();
            if (Q4 == null) {
                return;
            }
            editText = Q4.getEditText();
            zr9Var = new zr9(Q4, b2);
        }
        final wq9 wq9Var = editText;
        final Runnable runnable = zr9Var;
        if (wq9Var == null || (B = j47.B(vs9Var.r0, vs9Var.u0, (length = wq9Var.length()), 0)) > (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
            return;
        }
        Editable text = wq9Var.getText();
        int i6 = lt6.h;
        String str = null;
        if (text != null) {
            lt6[] lt6VarArr = (lt6[]) text.getSpans(B, A, lt6.class);
            if (lt6VarArr.length > 0) {
                str = lt6VarArr[0].a;
            }
        }
        if (str == null) {
            str = wq9Var.getText().subSequence(B, A).toString();
        }
        final float M = bm.M(hqa.T0 + 4);
        int i7 = p0c.A6;
        k0c k0cVar = this.o3;
        final int u0 = p0c.u0(i7, k0cVar);
        l92.p0(getContext(), str, new cqc() { // from class: ls9
            @Override // cqc
            public final void a(Object obj) {
                lt6 a;
                String str2 = (String) obj;
                ht9 ht9Var = ht9.this;
                ht9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = lt6.a(str2, u0, M)) == null) {
                    return;
                }
                wr9 wr9Var = ht9Var.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                vs9 vs9Var2 = ht9Var.v3;
                if (vs9Var2 != null) {
                    vs9Var2.e(false);
                }
                wq9 wq9Var2 = wq9Var;
                wq9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = wq9Var2.getText();
                int max = Math.max(0, Math.min(B, text2.length()));
                text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                runnable.run();
                wr9 wr9Var2 = ht9Var.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
                ht9Var.p3.onContentChanged();
                int min = Math.min(max + 1, wq9Var2.length());
                wq9Var2.P();
                ht9Var.post(new ks9(wq9Var2, min, (byte) 3));
            }
        }, k0cVar);
    }

    public final void j5(float f, float f2) {
        TL_iv.pageTableCell o;
        qw9 qw9Var = this.q4;
        if (!this.J3 || qw9Var == null || this.F3 != qw9Var || (o = qw9Var.o((int) ((f - qw9Var.getLeft()) - getLeft()), (int) ((f2 - qw9Var.getTop()) - getTop()))) == null || o == this.M3) {
            return;
        }
        this.M3 = o;
        qw9Var.y(this.L3, o);
    }

    public final ys9 k2() {
        int i;
        int i2;
        vs9 vs9Var = this.v3;
        if (vs9Var == null || !vs9Var.w() || K3()) {
            return null;
        }
        vl0 I4 = I4(vs9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(vs9Var.s0));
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
            vl0 vl0Var = (vl0) arrayList.get(i3);
            if (vl0Var.i || B3(vl0Var)) {
                return null;
            }
        }
        return new ys9(this, i, i2, vs9Var.r0, vs9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        ht9 ht9Var;
        HashMap hashMap;
        ArrayList F4;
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
            vs9 vs9Var = this.v3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    F4 = F4(ot9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    ht9Var = this;
                }
                if (!F4.isEmpty()) {
                    ArrayList arrayList = this.t3;
                    ht9Var = this;
                    try {
                        if (ht9Var.T4(arrayList.indexOf(I4(vs9Var.p0)), arrayList.indexOf(I4(vs9Var.s0)), vs9Var.r0, vs9Var.u0, F4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ht9Var.u3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        zf4.g(e, true);
                        coerceToText = itemAt.coerceToText(ht9Var.getContext());
                        if (coerceToText == null) {
                        }
                        ht9Var.a2(vs9Var.p0, vs9Var.r0, vs9Var.s0, vs9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(ht9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    ht9Var.a2(vs9Var.p0, vs9Var.r0, vs9Var.s0, vs9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            ht9Var = this;
            coerceToText = itemAt.coerceToText(ht9Var.getContext());
            if (coerceToText == null) {
            }
            ht9Var.a2(vs9Var.p0, vs9Var.r0, vs9Var.s0, vs9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        vs9 vs9Var2 = this.v3;
        if (!isEmpty) {
        }
        ht9Var = this;
        coerceToText = itemAt.coerceToText(ht9Var.getContext());
        if (coerceToText == null) {
        }
        ht9Var.a2(vs9Var2.p0, vs9Var2.r0, vs9Var2.s0, vs9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void k5() {
        dx9 dx9Var;
        vl0 vl0Var;
        ax9 ax9Var;
        li9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof dx9) && (vl0Var = (dx9Var = (dx9) childAt).y) != null && (ax9Var = dx9Var.E) != null) {
                dx9Var.d(vl0Var, ax9Var, dx9Var.F);
            }
        }
        post(new es9(this, itemAnimator, b));
    }

    public final int l2(int i) {
        wq9 M2 = M2(i);
        if (M2 != null) {
            return M2.length();
        }
        dx9 y2 = y2(i);
        if (y2 != null) {
            return y2.getEditText().length();
        }
        vl0 I4 = I4(i);
        if (I4 == null) {
            return 0;
        }
        return dx9.y(I4.b).length();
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
    public final boolean l3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        qw9 Y2;
        int i2;
        qw9 qw9Var;
        iw9 iw9Var;
        vl0 vl0Var;
        int indexOf;
        boolean z2;
        int i3;
        wq9 W3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        dx9 dx9Var;
        vl0 Z3;
        int i5;
        boolean z3;
        int i6;
        int r4;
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
        vl0 U2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        wr9 wr9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        vs9 vs9Var = this.v3;
        boolean w = vs9Var.w();
        if (isCtrlPressed && !isAltPressed && (wr9Var = this.R3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    wr9Var.k();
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
                    i4();
                    return true;
                }
                if (i23 != 0) {
                    g4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            vs9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = vs9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                n5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = vs9Var.q();
                if (q2 != null && q2.length() > 0) {
                    n5(q2);
                }
                I2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                k4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                I2();
                return true;
            }
            if (keyCode == 66) {
                C4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                C4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.t3;
        if (!w && isShiftPressed && z3(keyCode) && (U2 = U2()) != null && (indexOf2 = arrayList2.indexOf(U2)) >= 0) {
            View K1 = K1(U2);
            if (K1 instanceof dx9) {
                dx9 dx9Var2 = (dx9) K1;
                wq9 editText = dx9Var2.getEditText();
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
                                    vl0 vl0Var2 = (vl0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        vs9Var.W(i22, dx9.y(((vl0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (vs9Var.i0(dx9Var2, 0, max, length2)) {
                                                KeyEvent.Callback K12 = K1(vl0Var2);
                                                if (K12 instanceof pyb) {
                                                    vs9Var.a0(0, 0, (pyb) K12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new ds9(this, vl0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (vs9Var.i0(dx9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback K13 = K1(vl0Var2);
                                            if (K13 instanceof pyb) {
                                                vs9Var.a0(0, K13 instanceof dx9 ? ((dx9) K13).getEditText().length() : 0, (pyb) K13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new ds9(this, vl0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && z3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = vs9Var.B0;
                                        int i26 = vs9Var.D0;
                                        int i27 = vs9Var.C0;
                                        int i28 = vs9Var.p0;
                                        int i29 = vs9Var.q0;
                                        int i30 = vs9Var.r0;
                                        int i31 = vs9Var.s0;
                                        int i32 = vs9Var.t0;
                                        int i33 = vs9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View K4 = K4(i28);
                                        if (K4 != null) {
                                            if (K4 instanceof qw9) {
                                                qw9 qw9Var2 = (qw9) K4;
                                                pvb model = qw9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        wq9 n = qw9Var2.n(i34);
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
                                                                            i16 = r4(i17);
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
                                                                                    wq9 n2 = qw9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = qw9Var2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, pvb.o(pagetablecell2)) + b4;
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
                                                                                i16 = r4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            wq9 n3 = qw9Var2.n(i40);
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
                                                if (K4 instanceof dx9) {
                                                    Layout layout7 = ((dx9) K4).getEditText().getLayout();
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
                                                                        r4 = r4(i6);
                                                                        int i43 = r4;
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
                                                                    i8 = r4(i9);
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
                                                    if ((K4 instanceof nq9) || (K4 instanceof eu9) || (K4 instanceof rp9) || (K4 instanceof yt9) || (K4 instanceof au9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    r4 = r4(i6);
                                                                    int i432 = r4;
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
                                                KeyEvent.Callback K42 = K4(i11);
                                                if (K42 instanceof pyb) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = vs9Var.a0(i12, i10, (pyb) K42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new rn2(this, i11, i12, i10, (byte) 2));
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
                                    if (!w && !isShiftPressed && !z && !isAltPressed && z3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.x3 = z6 ? vs9Var.s0 : vs9Var.p0;
                                        this.y3 = z6 ? vs9Var.u0 : vs9Var.r0;
                                        this.z3 = z6 ? vs9Var.t0 : vs9Var.q0;
                                        vs9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!vs9Var.Z() && !d5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof qw9) {
                                                        qw9Var = (qw9) childAt;
                                                        if (!qw9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    qw9Var = null;
                                                }
                                            }
                                            jmc jmcVar = this.g3;
                                            if (qw9Var == null) {
                                                int indexOf3 = arrayList.indexOf(qw9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!qw9Var.t()) {
                                                            int X2 = X2(indexOf3 + 1, 1);
                                                            if (X2 < 0) {
                                                                vl0 vl0Var3 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(vl0Var3);
                                                                jmcVar.O(false);
                                                                post(new ds9(this, vl0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new ds9(this, (vl0) arrayList.get(X2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int X22 = X2(indexOf3 - 1, -1);
                                                        if (X22 >= 0) {
                                                            post(new ds9(this, (vl0) arrayList.get(X22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof iw9) {
                                                            iw9Var = (iw9) childAt2;
                                                            if (!iw9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        iw9Var = null;
                                                    }
                                                }
                                                if (iw9Var != null) {
                                                    wq9 wq9Var = iw9Var.r;
                                                    int indexOf4 = this.x4.indexOf(iw9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = wq9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(wq9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            vl0 Z32 = Z3(indexOf4 + i5, i5);
                                                            if (Z32 == null) {
                                                                vl0 vl0Var4 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(vl0Var4);
                                                                jmcVar.O(false);
                                                                post(new ds9(this, vl0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new ds9(this, Z32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (Z3 = Z3(indexOf4 - 1, -1)) != null) {
                                                            post(new ds9(this, Z3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof dx9) {
                                                                dx9Var = (dx9) childAt3;
                                                                if (dx9Var.getEditText().isFocused() || (dx9Var.l() && dx9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof cq9) {
                                                                cq9 cq9Var = (cq9) childAt3;
                                                                if (cq9Var.getCaptionEditText().isFocused()) {
                                                                    vl0Var = cq9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof jq9) {
                                                                    jq9 jq9Var = (jq9) childAt3;
                                                                    if (jq9Var.getEditText().isFocused()) {
                                                                        vl0Var = jq9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            vl0Var = null;
                                                        }
                                                    }
                                                    vl0Var = dx9Var.getRow();
                                                    if (vl0Var != null && (indexOf = arrayList.indexOf(vl0Var)) >= 0) {
                                                        View K14 = K1(vl0Var);
                                                        boolean z8 = K14 instanceof dx9;
                                                        if (z8) {
                                                            final dx9 dx9Var3 = (dx9) K14;
                                                            wq9 wq9Var2 = dx9Var3.f;
                                                            wq9 wq9Var3 = dx9Var3.h;
                                                            if (dx9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!wq9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = dx9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = wq9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(wq9Var2.getSelectionEnd(), wq9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (wq9Var3.getVisibility() != 0) {
                                                                            wq9Var3.setVisibility(i4);
                                                                            dx9Var3.requestLayout();
                                                                        }
                                                                        wq9Var3.P();
                                                                        final byte b5 = 1;
                                                                        wq9Var3.post(new Runnable() { // from class: uw9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                dx9 dx9Var4 = dx9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        wq9 wq9Var4 = dx9Var4.f;
                                                                                        Layout layout11 = wq9Var4.getLayout();
                                                                                        int length5 = wq9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        wq9Var4.setSelection(Math.max(0, Math.min(length5, wq9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        wq9 wq9Var5 = dx9Var4.h;
                                                                                        Layout layout12 = wq9Var5.getLayout();
                                                                                        int length6 = wq9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        wq9Var5.setSelection(Math.max(0, Math.min(length6, wq9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (wq9Var3.isFocused() && ((layout2 = dx9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(dx9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = wq9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(wq9Var3.getSelectionEnd(), wq9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        wq9Var2.P();
                                                                        wq9Var2.post(new Runnable() { // from class: uw9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                dx9 dx9Var4 = dx9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        wq9 wq9Var4 = dx9Var4.f;
                                                                                        Layout layout112 = wq9Var4.getLayout();
                                                                                        int length5 = wq9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        wq9Var4.setSelection(Math.max(0, Math.min(length5, wq9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        wq9 wq9Var5 = dx9Var4.h;
                                                                                        Layout layout12 = wq9Var5.getLayout();
                                                                                        int length6 = wq9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        wq9Var5.setSelection(Math.max(0, Math.min(length6, wq9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    W3 = W3(K14);
                                                                } else {
                                                                    dx9 dx9Var4 = (dx9) K14;
                                                                    W3 = (dx9Var4.l() && dx9Var4.h.isFocused()) ? dx9Var4.getAuthorEditText() : dx9Var4.getEditText();
                                                                }
                                                                if (W3 != null && (layout = W3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(W3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            vl0 Z1 = Z1(vl0Var, -1);
                                                                            if (Z1 != null) {
                                                                                post(new ds9(this, Z1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int X23 = X2(i3 - 1, -1);
                                                                                if (X23 >= 0) {
                                                                                    post(new ds9(this, (vl0) arrayList.get(X23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        vl0 Z12 = Z1(vl0Var, 1);
                                                                        if (Z12 != null) {
                                                                            post(new ds9(this, Z12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int X24 = X2(i3 + 1, 1);
                                                                            if (X24 < 0) {
                                                                                vl0 vl0Var5 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(vl0Var5);
                                                                                jmcVar.O(false);
                                                                                post(new ds9(this, vl0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new ds9(this, (vl0) arrayList.get(X24), (byte) 11));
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
                                                        if (W3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(W3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof wq9) {
                                                if ((Y2 = Y2((r3 = (wq9) findFocus))) != null) {
                                                    if (findFocus != Y2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = vs9Var.p0;
                                            int i47 = vs9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    vl0 I4 = I4(i46);
                                                    if (I4 != null) {
                                                        d4(I4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(I4(i46));
                                                    int indexOf6 = arrayList.indexOf(I4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        v4(indexOf5, indexOf6, isShiftPressed);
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
                                    vl0 vl0Var22 = (vl0) arrayList2.get(i21);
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
                                        jmc jmcVar2 = this.g3;
                                        if (qw9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof wq9) && (Y2 = Y2((r3 = (wq9) findFocus))) != null) {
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

    public final void l4(int i) {
        KeyEvent.Callback K4 = K4(i);
        if (K4 instanceof cq9) {
            ((cq9) K4).b();
        }
    }

    public final void l5(vl0 vl0Var, String str) {
        vl0 vl0Var2;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                pageblockpreformatted.language = str;
                dx9 y2 = y2(this.t3.indexOf(vl0Var));
                if (y2 != null && (vl0Var2 = y2.y) != null) {
                    y2.J(vl0Var2.b, true);
                    y2.I = null;
                    y2.B();
                }
                wr9 wr9Var2 = this.R3;
                if (wr9Var2 != null) {
                    wr9Var2.h();
                }
            }
        }
    }

    public final TL_iv.RichMessage m2() {
        if (!o3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> d3 = d3();
        if (d3.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = d3;
        richMessage.photos = F2();
        richMessage.documents = C2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0427  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m3(MotionEvent motionEvent) {
        boolean z;
        vl0 row;
        int i;
        qw9 qw9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        vs9 vs9Var = this.v3;
        View view = null;
        if (action == 0) {
            this.D3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.E3 = y;
            this.H3 = false;
            this.I3 = false;
            int i2 = (int) this.D3;
            int top = ((int) y) - getTop();
            qw9 qw9Var2 = this.q4;
            if (qw9Var2 == null) {
                qw9Var2 = V2();
            }
            if (qw9Var2 != null && qw9Var2.getParent() == this) {
                int left = i2 - qw9Var2.getLeft();
                int top2 = top - qw9Var2.getTop();
                if (qw9Var2.r(left, top2) >= 0 || qw9Var2.p(left, top2) >= 0) {
                    view = qw9Var2;
                    this.F3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = vs9Var.w() && eventTime - this.N3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.D3 - this.O3) <= ((float) bm.M(24.0f)) && Math.abs(this.E3 - this.P3) <= ((float) bm.M(24.0f));
                    this.N3 = eventTime;
                    float f = this.D3;
                    this.O3 = f;
                    float f2 = this.E3;
                    this.P3 = f2;
                    if (!z && e5(this.F3, f, f2)) {
                        this.I3 = true;
                        this.N3 = 0L;
                        eyb eybVar = vs9Var.m0;
                        if (!vs9Var.w()) {
                            return true;
                        }
                        vs9Var.i = false;
                        vs9Var.R = false;
                        vs9Var.k = false;
                        bzb bzbVar = vs9Var.C;
                        if (bzbVar != null) {
                            bzbVar.invalidate();
                        }
                        bm.r(eybVar);
                        bm.g3(eybVar);
                        return true;
                    }
                    if (this.F3 != null) {
                        Runnable runnable = this.G3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        d92 d92Var = new d92(this, b);
                        this.G3 = d92Var;
                        postDelayed(d92Var, ViewConfiguration.getLongPressTimeout());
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
            if (vs9Var.w()) {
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
                    j5(motionEvent.getX(), motionEvent.getY());
                    qw9 qw9Var3 = this.q4;
                    if (this.J3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.J3 = false;
                    this.L3 = null;
                    this.M3 = null;
                    this.K3 = qw9Var3 != null && qw9Var3.getSelectedCells().size() > 1;
                    if (qw9Var3 != null && !qw9Var3.I.isEmpty()) {
                        P4(qw9Var3);
                    }
                    this.F3 = null;
                    this.I3 = false;
                    return true;
                }
                if (!this.H3 && !this.I3) {
                    View view2 = this.F3;
                    if (view2 instanceof qw9) {
                        if (n3((qw9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.F3 = null;
                            this.I3 = false;
                            return false;
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (qw9Var = this.q4) != null) {
                    View view3 = this.F3;
                    if (view3 == qw9Var) {
                        qw9 qw9Var4 = (qw9) view3;
                        TL_iv.pageTableCell o = qw9Var4.o((int) ((motionEvent.getX() - qw9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - qw9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.s4 >= 0 || this.t4 >= 0) {
                                Q2();
                            } else {
                                LinkedHashSet linkedHashSet = qw9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                qw9Var4.w.invalidate();
                                qw9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        Q2();
                    }
                }
                boolean z2 = this.H3;
                jmc jmcVar = this.g3;
                ArrayList arrayList = this.t3;
                if (!z2 && !this.I3 && this.F3 == null && !vs9Var.w() && this.q4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int x2 = j47.x(60.0f, view4.getHeight(), Math.max(Math.max(this.Y3, this.W3), this.X3));
                        if (y2 >= paddingTop && y2 <= x2) {
                            vl0 vl0Var = arrayList.isEmpty() ? null : (vl0) o40.h(1, arrayList);
                            if (vl0Var == null || !vl0Var.k.isEmpty() || I3(vl0Var.b) || vl0Var.i || B3(vl0Var) || O2(vl0Var.b)) {
                                wr9 wr9Var = this.R3;
                                if (wr9Var != null) {
                                    wr9Var.d();
                                }
                                vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(vl0Var2);
                                jmcVar.O(false);
                                wr9 wr9Var2 = this.R3;
                                if (wr9Var2 != null) {
                                    wr9Var2.h();
                                }
                                post(new ds9(this, vl0Var2, (byte) 18));
                            } else {
                                i3(vl0Var);
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && this.F3 == null && !vs9Var.w() && this.q4 == null) {
                    float x3 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (this.Z3 && x3 >= getLeft() && x3 <= getRight()) {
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
                            if (y3 >= bm.M(60.0f) + getTop() && y3 <= i) {
                                vl0 vl0Var3 = arrayList.isEmpty() ? null : (vl0) arrayList.get(0);
                                if (vl0Var3 == null || I3(vl0Var3.b) || vl0Var3.i || B3(vl0Var3) || O2(vl0Var3.b)) {
                                    wr9 wr9Var3 = this.R3;
                                    if (wr9Var3 != null) {
                                        wr9Var3.d();
                                    }
                                    vl0 vl0Var4 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, vl0Var4);
                                    jmcVar.O(false);
                                    wr9 wr9Var4 = this.R3;
                                    if (wr9Var4 != null) {
                                        wr9Var4.h();
                                    }
                                    post(new ds9(this, vl0Var4, (byte) 15));
                                } else {
                                    j3(vl0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (this.F3 instanceof au9) && !vs9Var.w() && this.q4 == null && (row = ((au9) this.F3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        l92.p0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new co9(this, pageblockmath, (byte) 4), this.o3);
                    }
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
            if (action == 2) {
                if (this.J3 && this.F3 == this.q4) {
                    j5(motionEvent.getX(), motionEvent.getY());
                    this.H3 = true;
                    return true;
                }
                float x4 = motionEvent.getX() - this.D3;
                float y4 = motionEvent.getY() - this.E3;
                if ((y4 * y4) + (x4 * x4) > bm.M(8.0f) * bm.M(8.0f)) {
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
                    Q2();
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
        }
        return false;
    }

    public final void m4(int i) {
        vl0 I4 = I4(i);
        wq9 M2 = M2(i);
        if (!B3(I4) || M2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) I4.b).title = fx9.f(M2.getText());
    }

    public final TL_iv.PageBlock n2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        vl0 vl0Var;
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
            ht9 ht9Var = this;
            ArrayList arrayList2 = ht9Var.t3;
            vl0 vl0Var2 = (vl0) arrayList2.get(i9);
            if (vl0Var2.k.size() > i8 || (i5 = vl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((vl0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean I3 = I3(vl0Var2.b);
            if (I3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = vl0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (I3) {
                N2(vl0Var2, arrayList3);
            }
            while (i11 < i7) {
                vl0 vl0Var3 = (vl0) arrayList2.get(i11);
                if (vl0Var3.k.size() > i8) {
                    break;
                }
                vl0Var = vl0Var2;
                int i12 = vl0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (vl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        ht9 ht9Var2 = ht9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock n2 = ht9Var2.n2(i6, i12, i7, i8, z2, iArr2);
                        if (n2 != null) {
                            arrayList.add(n2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        ht9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        vl0Var2 = vl0Var;
                        arrayList3 = arrayList;
                    } else if (I3(vl0Var3.b)) {
                        N2(vl0Var3, arrayList3);
                        i11++;
                        vl0Var2 = vl0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            vl0Var = vl0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (I3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!I3) {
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
                    tL_pageListOrderedItemBlocks.num = xr1.q(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = vl0Var.e;
                    tL_pageListOrderedItemBlocks.checked = vl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = vl0Var.e;
                    tL_pageListItemBlocks.checked = vl0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = xr1.q(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = vl0Var.e;
                tL_pageListOrderedItemText.checked = vl0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = vl0Var.e;
                tL_pageListItemText.checked = vl0Var.f;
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
    public final boolean n3(qw9 qw9Var, int i, int i2) {
        pvb pvbVar;
        pvb pvbVar2;
        int r = qw9Var.r(i, i2);
        LinkedHashSet linkedHashSet = qw9Var.I;
        sw9 sw9Var = qw9Var.w;
        if (r >= 0) {
            int r2 = (sw9Var.v() && r == sw9Var.k()) ? sw9Var.r() : r;
            if (qw9Var == this.q4 && (pvbVar2 = qw9Var.G) != null && r >= 0 && r2 >= r && r2 < pvbVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        pvb pvbVar3 = qw9Var.G;
                        if (i4 < pvbVar3.c) {
                            if (!linkedHashSet.contains(pvbVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                P4(qw9Var);
                return true;
            }
            j2(qw9Var);
            pvb pvbVar4 = qw9Var.G;
            if (pvbVar4 != null && r >= 0 && r2 >= r && r2 < pvbVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        pvb pvbVar5 = qw9Var.G;
                        if (i6 < pvbVar5.c) {
                            TL_iv.pageTableCell pagetablecell = pvbVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                sw9Var.invalidate();
                qw9Var.v();
            }
            this.s4 = r;
            return true;
        }
        int p = qw9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (sw9Var.u() && p == sw9Var.j()) ? sw9Var.q() : p;
        if (qw9Var == this.q4 && (pvbVar = qw9Var.G) != null && p >= 0 && q >= p && q < pvbVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    pvb pvbVar6 = qw9Var.G;
                    if (i8 < pvbVar6.b) {
                        if (!linkedHashSet.contains(pvbVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            P4(qw9Var);
            return true;
        }
        j2(qw9Var);
        pvb pvbVar7 = qw9Var.G;
        if (pvbVar7 != null && p >= 0 && q >= p && q < pvbVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    pvb pvbVar8 = qw9Var.G;
                    if (i10 < pvbVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = pvbVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            sw9Var.invalidate();
            qw9Var.v();
        }
        this.t4 = p;
        return true;
    }

    public final void n4(int i) {
        View K4 = K4(i);
        if (K4 instanceof dx9) {
            ((dx9) K4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        zf4.g(r0, r3);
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
    public final void n5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        vs9 vs9Var = this.v3;
        vl0 I4 = I4(vs9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(vs9Var.s0));
        int i4 = vs9Var.r0;
        int i5 = vs9Var.u0;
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
                    eo4 eo4Var = new eo4((byte) 1);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    ot9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, eo4Var, false, 0, hashMap);
                    eo4Var.b(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        fu9.a(E2(i2, i7), D2(i2, i7));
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
                eo4 eo4Var2 = new eo4((byte) 1);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                ot9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, eo4Var2, false, 0, hashMap2);
                eo4Var2.b(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            zf4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean o2() {
        wq9 editText;
        int length;
        int B;
        int A;
        Editable text;
        vs9 vs9Var = this.v3;
        if (vs9Var != null && vs9Var.w() && vs9Var.p0 == vs9Var.s0) {
            if (P3()) {
                int i = vs9Var.p0;
                int i2 = vs9Var.q0;
                if (i2 == vs9Var.t0) {
                    editText = Y4(i, i2);
                    if (editText != null && (B = j47.B(vs9Var.r0, vs9Var.u0, (length = editText.length()), 0)) < (A = j47.A(vs9Var.r0, vs9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && B < A) {
                            for (vt9 vt9Var : (vt9[]) text.getSpans(B, A, vt9.class)) {
                                if (text.getSpanStart(vt9Var) >= A || text.getSpanEnd(vt9Var) <= B) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(vs9Var.p0);
                } else if (A3()) {
                    editText = w2(vs9Var.p0);
                } else if (K3()) {
                    editText = s4(vs9Var.p0);
                } else {
                    dx9 Q4 = Q4();
                    if (Q4 != null) {
                        editText = Q4.getEditText();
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
    public final boolean o3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            vl0 vl0Var = (vl0) arrayList.get(i);
            if (!dx9.y(vl0Var.b).isEmpty()) {
                break;
            }
            if (!H3(vl0Var.b)) {
                TL_iv.PageBlock pageBlock = vl0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (a87 a87Var : V3(vl0Var)) {
                if (a87Var.b() || a87Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = vl0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = vl0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = yt9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && Z4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = vl0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void o4(int i, int i2) {
        tw9 m;
        View K4 = K4(i);
        if (K4 instanceof qw9) {
            qw9 qw9Var = (qw9) K4;
            if (i2 == 0) {
                qw9Var.w();
                return;
            }
            TL_iv.pageTableCell g = qw9Var.g(i2);
            if (g == null || (m = qw9Var.getGrid().m(g)) == null) {
                return;
            }
            pvb.d(g, m.a.getText());
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.S3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (bm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new yr9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2() {
        int[] N4 = N4();
        if (N4 == null) {
            return q2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (q2((vl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean q2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (vl0Var == null || (indexOf = (arrayList = this.t3).indexOf(vl0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        vl0 vl0Var2 = (vl0) arrayList.get(indexOf);
        if (vl0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = vl0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !r2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((vl0) arrayList.get(indexOf - 1)).c < vl0Var2.c) {
            return false;
        }
        return t3(indexOf);
    }

    public final boolean q3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = V3((vl0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((a87) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void q4(wq9 wq9Var) {
        if (wq9Var == null) {
            return;
        }
        wq9Var.d2 = this.r3;
        wq9Var.setInlineButtonContext(this.n3);
        wq9Var.setInlineButtonClickListener(new is9(this));
    }

    public final boolean r2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.t3;
        return i < arrayList.size() && I3(((vl0) arrayList.get(i)).b) && ((vl0) arrayList.get(i - 1)).c >= 1;
    }

    public final void r3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof dx9) {
                dx9 dx9Var = (dx9) childAt;
                dx9Var.f.m();
                dx9Var.h.m();
            } else if (childAt instanceof qw9) {
                qw9 qw9Var = (qw9) childAt;
                sw9 sw9Var = qw9Var.w;
                qw9Var.r.m();
                for (int i2 = 0; i2 < sw9Var.getChildCount(); i2++) {
                    View childAt2 = sw9Var.getChildAt(i2);
                    if (childAt2 instanceof tw9) {
                        ((tw9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof cq9) {
                ((cq9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof jq9) {
                ((jq9) childAt).getEditText().m();
            }
        }
    }

    public final int r4(int i) {
        Layout layout;
        View K4 = K4(i);
        if (!(K4 instanceof dx9) || (layout = ((dx9) K4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean s2() {
        int[] N4 = N4();
        if (N4 == null) {
            return t2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (t2((vl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void s3(boolean z) {
        vs9 vs9Var = this.v3;
        if (vs9Var != null) {
            if (z) {
                vs9Var.e(false);
            } else {
                bm.r(vs9Var.m0);
                vs9Var.t();
            }
        }
        if (z) {
            Z2();
        } else {
            r3();
        }
    }

    public final wq9 s4(int i) {
        View K4 = K4(i);
        if (K4 instanceof dx9) {
            return ((dx9) K4).getAuthorEditText();
        }
        return null;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(fc7 fc7Var) {
        this.q3 = fc7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        a3(arrayList, mu9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((vl0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final boolean t2(vl0 vl0Var) {
        ArrayList arrayList;
        int indexOf;
        return vl0Var != null && (indexOf = (arrayList = this.t3).indexOf(vl0Var)) >= 0 && vl0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((vl0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean t3(int i) {
        return ((vl0) this.t3.get(i)).c + 1 <= pk7.u1(this.n3).n4.p0.f() + (-6);
    }

    public final boolean u2() {
        wr9 wr9Var = this.R3;
        if (wr9Var != null) {
            return wr9Var.e || !wr9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean u3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                vl0 vl0Var = (vl0) arrayList.get(i);
                if (z) {
                    if (vl0Var.c > 0) {
                        x2(i);
                        return true;
                    }
                } else if (vl0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || r2(i)) && t3(i)) {
                        vl0 vl0Var2 = i > 0 ? (vl0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            vl0Var.c = vl0Var2.c;
                            vl0Var.d = vl0Var2.d > 0 ? 1 : 0;
                            vl0Var.e = false;
                            vl0Var.f = false;
                            return true;
                        }
                        vl0Var.c = 1;
                        if (vl0Var2 != null && vl0Var2.d > 0) {
                            i2 = 1;
                        }
                        vl0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((vl0) arrayList.get(i - 1)).c >= vl0Var.c)) && t3(i)) {
                    vl0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void v2(vl0 vl0Var, a87 a87Var) {
        ft9 ft9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (a87Var != null) {
            ku9 ku9Var = (ku9) identityHashMap2.remove(a87Var);
            if (ku9Var != null) {
                ku9Var.b();
            }
            gu9 gu9Var = (gu9) identityHashMap.remove(a87Var);
            if (gu9Var != null) {
                gu9Var.a();
            }
            wr9 wr9Var = this.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            z4(vl0Var, a87Var);
            wr9 wr9Var2 = this.R3;
            if (wr9Var2 != null) {
                wr9Var2.h();
            }
            ft9Var.onContentChanged();
            return;
        }
        for (a87 a87Var2 : V3(vl0Var)) {
            ku9 ku9Var2 = (ku9) identityHashMap2.remove(a87Var2);
            if (ku9Var2 != null) {
                ku9Var2.b();
            }
            gu9 gu9Var2 = (gu9) identityHashMap.remove(a87Var2);
            if (gu9Var2 != null) {
                gu9Var2.a();
            }
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf >= 0) {
            wr9 wr9Var3 = this.R3;
            if (wr9Var3 != null) {
                wr9Var3.d();
            }
            arrayList.remove(indexOf);
            this.g3.O(true);
            wr9 wr9Var4 = this.R3;
            if (wr9Var4 != null) {
                wr9Var4.h();
            }
        }
        ft9Var.onContentChanged();
    }

    public final void v3(boolean z) {
        vl0 H2;
        int[] N4 = N4();
        if (N4 != null) {
            int i = N4[0];
            int i2 = N4[1];
            if (i != i2) {
                v4(i, i2, z);
                return;
            }
            H2 = (vl0) this.t3.get(i);
        } else {
            H2 = H2();
        }
        if (H2 != null) {
            d4(H2, z);
        }
    }

    public final boolean v4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                wr9 wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (u3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    vl0 vl0Var = (vl0) arrayList.get(i);
                    if (vl0Var.c >= 1 && (i == 0 || ((vl0) arrayList.get(i - 1)).c < vl0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (u3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    B4();
                    if (findFocus() instanceof wq9) {
                        b2();
                    } else {
                        this.g3.O(false);
                    }
                    wr9 wr9Var2 = this.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final wq9 w2(int i) {
        KeyEvent.Callback K4 = K4(i);
        if (K4 instanceof cq9) {
            return ((cq9) K4).getCaptionEditText();
        }
        return null;
    }

    public final void w3(vl0 vl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = vl0Var.k;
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
                vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                vl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    vl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = hw9.b;
                ykc M = ykc.M(hw9.class);
                M.H = vl0Var2;
                M.I = this.n4;
                arrayList2.add(M);
                this.x4.add(vl0Var2);
            }
        }
    }

    public final void w4(vl0 vl0Var) {
        View K1 = K1(vl0Var);
        if (K1 instanceof eu9) {
            eu9 eu9Var = (eu9) K1;
            ArrayList arrayList = eu9Var.E;
            if (eu9Var.a != null) {
                eu9Var.p();
                if (eu9Var.a0 >= arrayList.size()) {
                    eu9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                eu9Var.q(false);
                eu9Var.requestLayout();
                eu9Var.invalidate();
            }
        }
    }

    public final void x2(int i) {
        vl0 vl0Var;
        int i2;
        ArrayList arrayList = this.t3;
        vl0 vl0Var2 = (vl0) arrayList.get(i);
        int i3 = vl0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        vl0Var2.c = i4;
        if (i4 == 0) {
            vl0Var2.d = 0;
            vl0Var2.e = false;
            vl0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (vl0Var = (vl0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                vl0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x3() {
        wr9 wr9Var;
        wr9 wr9Var2 = this.R3;
        if (wr9Var2 != null) {
            wr9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        vl0 vl0Var = new vl0(pageblockdetails, 0, 0);
        vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        vl0 vl0Var3 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        vl0Var3.i = true;
        vl0 U2 = U2();
        ArrayList arrayList = this.t3;
        int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
        if (U2 != null) {
            TL_iv.PageBlock pageBlock = U2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && U2.g == null && !U2.i && dx9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, vl0Var3);
                arrayList.add(indexOf, vl0Var2);
                arrayList.add(indexOf, vl0Var);
                this.g3.O(false);
                wr9Var = this.R3;
                if (wr9Var != null) {
                    wr9Var.h();
                }
                post(new ds9(this, vl0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, vl0Var3);
        arrayList.add(indexOf, vl0Var2);
        arrayList.add(indexOf, vl0Var);
        this.g3.O(false);
        wr9Var = this.R3;
        if (wr9Var != null) {
        }
        post(new ds9(this, vl0Var, (byte) 19));
    }

    public final void x4() {
        post(new d92(this, (byte) 3));
    }

    public final dx9 y2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (m instanceof dx9) {
            return (dx9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3(vl0 vl0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = vl0Var.k;
        vl0 U2 = U2();
        if (U2 == null) {
            U2 = this.k4;
        }
        ArrayList arrayList2 = this.t3;
        int indexOf3 = U2 != null ? arrayList2.indexOf(U2) : -1;
        if (indexOf3 < 0 || !(U2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = fq9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) U2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            U2.k.add(Long.valueOf(a));
            U2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !U2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(U2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = U2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && U2.g == null && dx9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, vl0Var);
                this.k4 = vl0Var;
                indexOf = arrayList2.indexOf(vl0Var);
                if (indexOf < arrayList2.size() - 1 || I3(((vl0) arrayList2.get(indexOf + 1)).b)) {
                    vl0 vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        vl0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, vl0Var2);
                }
                this.g3.O(!z);
                indexOf2 = arrayList2.indexOf(vl0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || I3(((vl0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new ds9(this, (vl0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, vl0Var);
        } else {
            arrayList2.add(vl0Var);
        }
        this.k4 = vl0Var;
        indexOf = arrayList2.indexOf(vl0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        vl0 vl0Var22 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, vl0Var22);
        this.g3.O(!z);
        indexOf2 = arrayList2.indexOf(vl0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void y4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            vl0 vl0Var = (vl0) arrayList.get(max);
            if (vl0Var.c > 0) {
                View K1 = K1(vl0Var);
                if (K1 instanceof dx9) {
                    ((dx9) K1).F();
                }
            }
        }
    }

    public final void z2() {
        K2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new wr9(this.w4);
        J4();
        this.R3.j();
        ft9 ft9Var = this.p3;
        if (ft9Var != null) {
            ft9Var.Z();
        }
    }

    public final void z4(vl0 vl0Var, a87 a87Var) {
        if (vl0Var == null) {
            return;
        }
        if (!F3(vl0Var.b)) {
            A4(vl0Var);
            return;
        }
        ArrayList k3 = k3(vl0Var.b);
        ArrayList arrayList = vl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(a87Var) : -1;
        if (indexOf >= 0) {
            vl0Var.h.remove(indexOf);
            if (k3 != null && indexOf < k3.size()) {
                k3.remove(indexOf);
            }
        }
        if (vl0Var.h.isEmpty()) {
            A4(vl0Var);
            return;
        }
        int size = vl0Var.h.size();
        jmc jmcVar = this.g3;
        if (size != 1) {
            jmcVar.O(true);
            w4(vl0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = vl0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) k3.get(0);
        vl0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        vl0Var.g = (a87) vl0Var.h.get(0);
        vl0Var.h = null;
        jmcVar.O(true);
        w4(vl0Var);
    }
}
