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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class b0a extends yuc {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public ss9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public ib2 J3;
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
    public py9 U3;
    public int V3;
    public px9 W3;
    public final kb2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public nn0 d4;
    public boolean e4;
    public final tz9 f4;
    public final az9 g4;
    public final uz9 h4;
    public final vz9 i4;
    public final wz9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public nn0 m4;
    public nn0 n4;
    public final xz9 o4;
    public final hz9 p4;
    public final int q3;
    public final iz9 q4;
    public final h8c r3;
    public final jz9 r4;
    public final zz9 s3;
    public final kz9 s4;
    public fi7 t3;
    public j3a t4;
    public boolean u3;
    public g76 u4;
    public TL_iv.RichMessage v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final bz9 x4;
    public final pz9 y3;
    public final lz9 y4;
    public final x6c z3;
    public final r39 z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b0a(Context context, int i, h8c h8cVar, zz9 zz9Var) {
        super(context, i, 0, false, new mz8(r2, (byte) 14), new jk9(r2, r12), null, h8cVar);
        byte b = 8;
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new kb2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new tz9(this);
        this.g4 = new az9(this);
        this.h4 = new uz9(this);
        this.i4 = new vz9(this);
        this.j4 = new wz9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new xz9(this);
        this.p4 = new hz9(this);
        this.q4 = new iz9(this);
        this.r4 = new jz9(this);
        this.s4 = new kz9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new bz9(this);
        this.y4 = new lz9(this);
        r39 r39Var = new r39(this, b);
        this.z4 = r39Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        b0a[] b0aVarArr = {this};
        this.q3 = i;
        this.r3 = h8cVar;
        this.s3 = zz9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        M1(new mz8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        H1(true);
        pz9 pz9Var = new pz9(this, zz9Var);
        this.y3 = pz9Var;
        pz9Var.Q(this);
        pz9Var.z0 = this.i3;
        x6c m = pz9Var.m(context);
        this.z3 = m;
        cn.F2(m);
        pz9Var.D = new rz9(this, zz9Var);
        l(new im1(this, zz9Var, (byte) 11));
        this.U3 = new py9(r39Var);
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

    public static boolean B3(nn0 nn0Var) {
        return nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || I3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !w3a.y(pageBlock).isEmpty()) ? false : true;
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

    public static boolean J3(nn0 nn0Var) {
        return nn0Var != null && !nn0Var.i && !B3(nn0Var) && (nn0Var.b instanceof TL_iv.pageBlockParagraph) && nn0Var.c == 0 && nn0Var.d == 0 && !nn0Var.e && nn0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N2(nn0 nn0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ae7 ae7Var = nn0Var.g;
            if (ae7Var == null || !ae7Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = nn0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    nn0Var.b.caption.text = new TL_iv.textEmpty();
                    nn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            ae7 ae7Var2 = nn0Var.g;
            if (ae7Var2 == null || !ae7Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = nn0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    nn0Var.b.caption.text = new TL_iv.textEmpty();
                    nn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nn0Var.b);
                return;
            }
            return;
        }
        boolean F3 = F3(pageBlock);
        TL_iv.PageBlock pageBlock4 = nn0Var.b;
        if (F3) {
            ArrayList k3 = k3(pageBlock4);
            List V3 = V3(nn0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; k3 != null && i < k3.size() && i < V3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) k3.get(i);
                if (((ae7) V3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        vw9.d(pageBlock5);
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
            if (nn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = nn0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = nn0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            vw9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            ae7 ae7Var3 = nn0Var.g;
            if (ae7Var3 == null || !ae7Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = nn0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    nn0Var.b.caption.text = new TL_iv.textEmpty();
                    nn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(nn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            ae7 ae7Var4 = nn0Var.g;
            if (ae7Var4 != null && (document = ae7Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (ae7Var4 == null || !ae7Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = nn0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                vw9.d(pageBlock7);
                arrayList.add(nn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = s0a.Q;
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
            arrayList.add(nn0Var.b);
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
                            l3c.c(pagetablecell, "");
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
                    arrayList.add(new nn0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        W1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        nn0 nn0Var = new nn0(pageBlock, i, i2);
                        nn0Var.e = z2;
                        nn0Var.f = z3;
                        arrayList.add(nn0Var);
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

    public static TL_iv.PageBlock R3(nn0 nn0Var, ae7 ae7Var) {
        boolean F3 = F3(nn0Var.b);
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (!F3) {
            return pageBlock;
        }
        ArrayList k3 = k3(pageBlock);
        ArrayList arrayList = nn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ae7Var) : -1;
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
    public static void S3(b0a[] b0aVarArr, ArrayList arrayList, suc sucVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        b0a b0aVar = b0aVarArr[0];
        if (b0aVar != null) {
            ArrayList arrayList3 = b0aVar.w3;
            b0aVar.d2();
            ArrayList arrayList4 = b0aVar.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                nn0 nn0Var = (nn0) arrayList3.get(i4);
                boolean z3 = nn0Var.i;
                ArrayList arrayList5 = nn0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new x21((byte) 1));
                    }
                    if (nn0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            nn0 nn0Var2 = null;
            while (i8 < arrayList3.size()) {
                nn0 nn0Var3 = (nn0) arrayList3.get(i8);
                boolean z5 = nn0Var3.i;
                ArrayList arrayList7 = nn0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        rl4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                sucVar.L();
                                i9 = 0;
                            }
                            int i12 = ex9.b;
                            htc M = htc.M(ex9.class);
                            M.H = nn0Var3;
                            arrayList.add(M);
                            arrayList4.add(nn0Var3);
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
                    if (B3(nn0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) nn0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    sucVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                sucVar.M();
                                i9 = i;
                            }
                            kz9 kz9Var = b0aVar.s4;
                            int i14 = cx9.b;
                            htc M2 = htc.M(cx9.class);
                            M2.H = nn0Var3;
                            M2.I = kz9Var;
                            arrayList.add(M2);
                            arrayList4.add(nn0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(nn0Var3);
                    } else if (i13 == 0) {
                        if (nn0Var2 != null) {
                            ArrayList arrayList8 = nn0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || b0aVar.x3.containsKey(l)) {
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
                        if (nn0Var2 != null) {
                            b0aVar.w3(nn0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                sucVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            sucVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = nn0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            az9 az9Var = b0aVar.g4;
                            int i17 = gx9.b;
                            htc M3 = htc.M(gx9.class);
                            M3.H = nn0Var3;
                            M3.I = az9Var;
                            arrayList.add(M3);
                        } else if (H3(pageBlock)) {
                            uz9 uz9Var = b0aVar.h4;
                            int i18 = x0a.b;
                            htc M4 = htc.M(x0a.class);
                            M4.d = (int) nn0Var3.a;
                            M4.H = nn0Var3;
                            M4.I = uz9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = nn0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                vz9 vz9Var = b0aVar.i4;
                                int i19 = kw9.b;
                                htc M5 = htc.M(kw9.class);
                                M5.H = nn0Var3;
                                M5.I = vz9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                wz9 wz9Var = b0aVar.j4;
                                int i20 = ix9.b;
                                htc M6 = htc.M(ix9.class);
                                M6.H = nn0Var3;
                                M6.I = wz9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                xz9 xz9Var = b0aVar.o4;
                                int i21 = r0a.b;
                                htc M7 = htc.M(r0a.class);
                                M7.H = nn0Var3;
                                M7.I = xz9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                hz9 hz9Var = b0aVar.p4;
                                int i22 = t0a.b;
                                htc M8 = htc.M(t0a.class);
                                M8.H = nn0Var3;
                                M8.I = hz9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                jz9 jz9Var = b0aVar.r4;
                                int i23 = h3a.b;
                                htc M9 = htc.M(h3a.class);
                                M9.H = nn0Var3;
                                M9.I = jz9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                tz9 tz9Var = b0aVar.f4;
                                int i24 = rw9.b;
                                htc M10 = htc.M(rw9.class);
                                M10.H = nn0Var3;
                                M10.I = tz9Var;
                                arrayList.add(M10);
                            } else {
                                nn0Var3.p = i8 == 0;
                                nn0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (nn0Var3.b instanceof TL_iv.pageBlockParagraph) && (((nn0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        lz9 lz9Var = b0aVar.y4;
                                        int i25 = u3a.b;
                                        htc M11 = htc.M(u3a.class);
                                        M11.H = nn0Var3;
                                        M11.I = lz9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(nn0Var3);
                                        nn0Var2 = nn0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                lz9 lz9Var2 = b0aVar.y4;
                                int i252 = u3a.b;
                                htc M112 = htc.M(u3a.class);
                                M112.H = nn0Var3;
                                M112.I = lz9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(nn0Var3);
                                nn0Var2 = nn0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(nn0Var3);
                        nn0Var2 = nn0Var3;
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
                sucVar.L();
            }
            if (nn0Var2 != null) {
                b0aVar.w3(nn0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                nn0 nn0Var4 = (nn0) arrayList4.get(i27);
                nn0Var4.n = false;
                nn0Var4.o = false;
                nn0Var4.l = 0;
                nn0Var4.m = 0;
                int size2 = nn0Var4.k.size();
                if (size2 != 0) {
                    nn0 nn0Var5 = i27 > 0 ? (nn0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    nn0 nn0Var6 = i28 < arrayList4.size() ? (nn0) arrayList4.get(i28) : null;
                    nn0Var4.l = size2 - u4(nn0Var4, nn0Var5);
                    int u4 = size2 - u4(nn0Var4, nn0Var6);
                    nn0Var4.m = u4;
                    nn0Var4.n = nn0Var4.l > 0 ? i26 : 0;
                    nn0Var4.o = u4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List V3(nn0 nn0Var) {
        if (nn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (F3(nn0Var.b)) {
            ArrayList arrayList = nn0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        ae7 ae7Var = nn0Var.g;
        return ae7Var != null ? Collections.singletonList(ae7Var) : Collections.EMPTY_LIST;
    }

    public static void W1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        nn0 nn0Var = new nn0(pageblockparagraph, i, i2);
        nn0Var.e = z;
        nn0Var.f = z2;
        arrayList.add(nn0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static px9 W3(View view) {
        if (view instanceof w3a) {
            return ((w3a) view).getEditText();
        }
        if (view instanceof ww9) {
            return ((ww9) view).getCaptionEditText();
        }
        if (view instanceof dx9) {
            return ((dx9) view).getEditText();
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

    public static j3a Y2(px9 px9Var) {
        for (ViewParent parent = px9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof j3a) {
                return (j3a) parent;
            }
        }
        return null;
    }

    public static ae7 Y3(a27 a27Var, String str) {
        ae7 ae7Var = new ae7();
        ae7Var.b = a27Var.b;
        ae7Var.e = str;
        ae7Var.j = a27Var.F;
        ae7Var.k = a27Var.G;
        String str2 = a27Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        ae7Var.l = z ? 0 : a27Var.J;
        ae7Var.m = z ? 0 : a27Var.K;
        ae7Var.a = (byte) 1;
        ae7Var.f = 0.0f;
        return ae7Var;
    }

    public static boolean Z4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(y3a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!l3c.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                    arrayList.add(new nn0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    a3(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    nn0 nn0Var = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    nn0Var.i = true;
                    arrayList.add(nn0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = zw9.a();
                    a3(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((nn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new nn0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout a5(j3a j3aVar, boolean z) {
        m3a m;
        l3c model = j3aVar.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : j3aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (l3c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = j3aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return j3aVar;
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

    public static int[] m5(j3a j3aVar) {
        l3c l3cVar = j3aVar.J;
        for (int size = l3cVar != null ? l3cVar.g.size() : 0; size >= 0; size--) {
            px9 m = j3aVar.m(size);
            int length = m != null ? m.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean p3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || H3(pageBlock);
    }

    public static boolean p4(px9 px9Var, float f, float f2) {
        if (px9Var != null && px9Var.getVisibility() == 0) {
            px9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= px9Var.getWidth() && f4 <= px9Var.getHeight()) {
                int offsetForPosition = px9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                px9Var.Q();
                px9Var.setSelection(Math.max(0, Math.min(offsetForPosition, px9Var.length())));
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
            if (childAt instanceof w3a) {
                ((w3a) childAt).setLocked(z);
            } else if (childAt instanceof j3a) {
                ((j3a) childAt).setLocked(z);
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).setLocked(z);
            } else if (childAt instanceof hx9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(int i, nn0 nn0Var, boolean z) {
        if (nn0Var == null) {
            return cn.M(2.0f);
        }
        return dg9.y(16.0f, Math.max(0, i - (nn0Var.k.size() - (z ? nn0Var.l : nn0Var.m))), cn.M(2.0f));
    }

    public static int u4(nn0 nn0Var, nn0 nn0Var2) {
        ArrayList arrayList = nn0Var.k;
        int i = 0;
        if (nn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = nn0Var2.k;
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
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w() || (i = pz9Var.p0) != pz9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return K4(i) instanceof ww9;
    }

    public final void A4(nn0 nn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.j3.O(true);
        }
    }

    public final boolean B2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            boolean z = nn0Var.i;
            ArrayList arrayList2 = nn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new x21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            nn0 nn0Var2 = (nn0) arrayList.get(i3);
            ArrayList arrayList3 = nn0Var2.k;
            if (arrayList3.size() == 1 && (nn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = nn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    nn0Var2.b = pageblockblockquote;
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
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (nn0Var.c > 0 && nn0Var.d > 0 && !I3(nn0Var.b)) {
                int i2 = nn0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    nn0 nn0Var2 = (nn0) arrayList.get(i4);
                    int i5 = nn0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !I3(nn0Var2.b)) {
                        if (nn0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                nn0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList C2() {
        TLRPC.Document document;
        ae7 ae7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            nn0 nn0Var = (nn0) arrayList2.get(i);
            if ((nn0Var.b instanceof TL_iv.pageBlockDocument) && (ae7Var = nn0Var.g) != null && ae7Var.b() && (document2 = nn0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) nn0Var.b).document_id = document2.id;
            }
            for (ae7 ae7Var2 : V3(nn0Var)) {
                if (ae7Var2.b() && (document = ae7Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(ae7Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean C3() {
        int i;
        pz9 pz9Var = this.y3;
        return pz9Var != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0 && B3(I4(i));
    }

    public final void C4(String str) {
        pz9 pz9Var = this.y3;
        a2(pz9Var.p0, pz9Var.r0, pz9Var.s0, pz9Var.u0, str.split("\n", -1));
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                if (ae7Var.b() && (document = ae7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(ae7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final ae7 D4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document W2 = W2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (W2 != null) {
                ae7 ae7Var = new ae7();
                ae7Var.c = true;
                ae7Var.a = (byte) 2;
                ae7Var.h = W2;
                ae7Var.i = W2;
                return ae7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document W22 = W2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (W22 != null) {
                ae7 ae7Var2 = new ae7();
                ae7Var2.d = true;
                ae7Var2.a = (byte) 2;
                ae7Var2.h = W22;
                return ae7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document W23 = W2(pageblockvideo.video_id);
                if (W23 != null) {
                    ae7 ae7Var3 = new ae7();
                    ae7Var3.b = true;
                    ae7Var3.a = (byte) 2;
                    ae7Var3.h = W23;
                    ae7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < W23.attributes.size(); i++) {
                        if (W23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) W23.attributes.get(i);
                            ae7Var3.j = tL_documentAttributeVideo.w;
                            ae7Var3.k = tL_documentAttributeVideo.h;
                            return ae7Var3;
                        }
                    }
                    return ae7Var3;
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
                            for (ae7 ae7Var4 : V3((nn0) this.w3.get(i2))) {
                                if (ae7Var4 != null && (photo = ae7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            TL_iv.RichMessage richMessage = this.v3;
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
                            HashMap hashMap = z0a.a;
                            synchronized (z0a.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) z0a.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    ae7 ae7Var5 = new ae7();
                    ae7Var5.a = (byte) 2;
                    ae7Var5.g = photo;
                    ae7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
                    if (y != null) {
                        ae7Var5.j = y.w;
                        ae7Var5.k = y.h;
                    }
                    return ae7Var5;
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
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                if (ae7Var.b() && (photo = ae7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ae7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void E4(nn0 nn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 == null || nn0Var == null || (pageBlock = nn0Var.b) == null) {
            return;
        }
        boolean F3 = F3(pageBlock);
        TL_iv.PageBlock pageBlock2 = nn0Var.b;
        if (!F3) {
            ae7 D42 = D4(pageBlock2);
            if (D42 != null) {
                nn0Var.g = D42;
                return;
            }
            return;
        }
        ArrayList k3 = k3(pageBlock2);
        nn0Var.h = new ArrayList();
        if (k3 != null) {
            for (int i = 0; i < k3.size(); i++) {
                ae7 D43 = D4((TL_iv.PageBlock) k3.get(i));
                ArrayList arrayList = nn0Var.h;
                if (D43 == null) {
                    D43 = new ae7();
                }
                arrayList.add(D43);
            }
        }
    }

    public final ArrayList F2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (ae7 ae7Var : V3((nn0) arrayList2.get(i))) {
                if (ae7Var.b() && (photo = ae7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ae7Var.g);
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
            nn0 nn0Var = (nn0) obj;
            boolean F3 = F3(nn0Var.b);
            TL_iv.PageBlock pageBlock = nn0Var.b;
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
                        ae7 D42 = D4(pageBlock2);
                        if (D42 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(D42);
                        }
                    }
                    k3.clear();
                    k3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    nn0Var.h = arrayList4;
                    arrayList2.add(nn0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                ae7 D43 = D4(pageBlock);
                if (D43 != null) {
                    nn0Var.g = D43;
                    arrayList2.add(nn0Var);
                }
            } else {
                arrayList2.add(nn0Var);
            }
        }
        return arrayList2;
    }

    public final void G2() {
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = g1a.g(arrayList);
        K2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        a3(arrayList, g1a.b(g), hashMap);
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.onContentChanged();
            zz9Var.Y();
        }
    }

    public final void G4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof w3a) {
                w3a w3aVar = (w3a) m;
                px9 authorEditText = (i2 == 1 && w3aVar.l()) ? w3aVar.getAuthorEditText() : w3aVar.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof j3a)) {
                if (m instanceof ww9) {
                    px9 captionEditText = ((ww9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            j3a j3aVar = (j3a) m;
            px9 m2 = j3aVar.m(i2);
            if (m2 == null) {
                m2 = j3aVar.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final nn0 H2() {
        int i;
        nn0 I4;
        nn0 U2 = U2();
        if (U2 != null) {
            return U2;
        }
        pz9 pz9Var = this.y3;
        if (pz9Var == null || (i = pz9Var.p0) < 0 || (I4 = I4(i)) == null) {
            return null;
        }
        return I4;
    }

    public final void H4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof mw9) {
                mw9 mw9Var = (mw9) childAt;
                mw9Var.b.a(mw9Var.a, new jk9((Object) mw9Var, (byte) 5));
            }
        }
        invalidate();
    }

    public final void I2() {
        ArrayList arrayList;
        pz9 pz9Var = this.y3;
        int i = pz9Var.p0;
        int i2 = pz9Var.r0;
        int i3 = pz9Var.s0;
        if (a2(i, i2, i3, pz9Var.u0, new String[]{""})) {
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
            nn0 nn0Var = (nn0) arrayList3.get(max);
            if (nn0Var.t == 0 && arrayList.indexOf(nn0Var) >= 0) {
                arrayList2.add(nn0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((nn0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        B2();
        a4();
        B4();
        pz9Var.e(false);
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        post(new wy9(this, (nn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final nn0 I4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (nn0) arrayList.get(i);
        }
        return null;
    }

    public final boolean J2() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            pz9Var.e(false);
            return true;
        }
        if (this.t4 == null) {
            return false;
        }
        Q2();
        return true;
    }

    public final void J4() {
        ArrayList arrayList = this.w3;
        arrayList.clear();
        arrayList.add(new nn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void K2() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null) {
            pz9Var.e(true);
        }
        Q2();
        r3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((e1a) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((a1a) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean K3() {
        int i;
        nn0 I4;
        pz9 pz9Var = this.y3;
        return pz9Var != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0 && i >= 0 && i < this.A4.size() && pz9Var.q0 == 1 && pz9Var.t0 == 1 && (I4 = I4(i)) != null && w3a.n(I4.b);
    }

    public final View K4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // yuc
    public final boolean L1() {
        return this.e4;
    }

    public final int L2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (B3((nn0) arrayList.get(i3))) {
                i2++;
            } else if (((nn0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean L3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    nn0 nn0Var = (nn0) arrayList.get(i);
                    if (!nn0Var.i && !B3(nn0Var)) {
                        if (!nn0Var.k.isEmpty() || w3a.n(nn0Var.b)) {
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
        ArrayList arrayList = this.w3;
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w()) {
            nn0 U2 = U2();
            int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(I4(pz9Var.p0));
        int indexOf3 = arrayList.indexOf(I4(pz9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final px9 M2(int i) {
        if (!B3(I4(i))) {
            return null;
        }
        View K4 = K4(i);
        if (K4 instanceof dx9) {
            return ((dx9) K4).getEditText();
        }
        return null;
    }

    public final boolean M3() {
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            int i = pz9Var.p0;
            int i2 = pz9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    nn0 I4 = I4(i);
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
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            if (P3()) {
                int i = pz9Var.p0;
                int i2 = pz9Var.q0;
                int i3 = pz9Var.t0;
                int i4 = pz9Var.r0;
                int i5 = pz9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    px9 Y4 = Y4(i, i6);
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
                px9 M2 = M2(pz9Var.p0);
                if (M2 != null && Math.max(0, Math.min(Math.min(pz9Var.r0, pz9Var.u0), M2.length())) < Math.max(0, Math.min(Math.max(pz9Var.r0, pz9Var.u0), M2.length()))) {
                    return true;
                }
            } else if (A3()) {
                px9 w2 = w2(pz9Var.p0);
                if (w2 != null) {
                    int i9 = pz9Var.r0;
                    int i10 = pz9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), w2.length())) < Math.max(0, Math.min(Math.max(i9, i10), w2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean K3 = K3();
                int i11 = pz9Var.p0;
                if (K3) {
                    px9 s4 = s4(i11);
                    if (s4 != null) {
                        int i12 = pz9Var.r0;
                        int i13 = pz9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), s4.length())) < Math.max(0, Math.min(Math.max(i12, i13), s4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = pz9Var.s0;
                    int i15 = pz9Var.r0;
                    int i16 = pz9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            nn0 I4 = I4(i17);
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

    @Override // yuc
    public final void N1() {
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int x;
        int g;
        int max;
        int max2;
        if (C3()) {
            px9 M2 = M2(i2);
            return (M2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), M2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), M2.length()))) || (M2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!K3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                nn0 I4 = I4(i6);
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
                            w3a y2 = y2(i6);
                            if (y2 != null ? (y2.getStyleDelegate().c(max3, max4) & i) != 0 : y3a.i(max3, max4, i, w3a.z(I4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        px9 s4 = s4(i2);
        if (s4 == null || (x = dg9.x(i3, i5, (length = s4.length()), 0)) >= (g = dg9.g(i3, i5, length, 0)) || (s4.c(x, g) & i) == 0) {
        }
    }

    public final int[] N4() {
        pz9 pz9Var = this.y3;
        if (pz9Var == null) {
            return null;
        }
        int i = pz9Var.p0;
        int i2 = pz9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        nn0 I4 = I4(i);
        nn0 I42 = I4(i2);
        if (I4 == null || I42 == null) {
            return null;
        }
        ArrayList arrayList = this.w3;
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

    @Override // yuc
    public final void O1() {
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.T();
        }
        H4();
    }

    public final boolean O3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            px9 Y4 = Y4(i2, i7);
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

    public final void O4(px9 px9Var) {
        px9Var.g2 = this.u3;
        px9Var.E(new ib2(this, (byte) 4));
    }

    @Override // yuc
    public final void P1(vp9 vp9Var) {
        zz9 zz9Var = this.s3;
        if (zz9Var == null || vp9Var == null) {
            return;
        }
        View view = vp9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = zz9Var.d(view.getHeight() + r1[1]);
    }

    public final boolean P3() {
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w()) {
            return false;
        }
        int i = pz9Var.p0;
        int i2 = pz9Var.s0;
        nn0 I4 = I4(i);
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
    /* JADX WARN: Removed duplicated region for block: B:246:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05eb  */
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
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P4(j3a j3aVar) {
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
        g76 g76Var;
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
        final byte b;
        int i19;
        int i20;
        HashSet hashSet3;
        Iterator<TL_iv.pageTableCell> it5;
        boolean equals;
        final j3a j3aVar2 = j3aVar;
        final l3c model = j3aVar2.getModel();
        LinkedHashSet linkedHashSet = j3aVar2.L;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = j3aVar2.getSelectedCells();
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
                    int b2 = model.b(pagetablecell);
                    int a = model.a(pagetablecell);
                    int o = l3c.o(pagetablecell);
                    int i26 = pagetablecell.colspan;
                    if (i26 == 0) {
                        i26 = 1;
                    }
                    i22 = Math.min(i22, b2);
                    i23 = Math.min(i23, a);
                    i24 = Math.max(i24, (b2 + o) - 1);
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
                        if (l3c.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= pq7.v1(this.q3).r4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                g76Var = this.u4;
                                                i8 = i;
                                                if (g76Var != null) {
                                                    this.u4 = null;
                                                    g76Var.v();
                                                }
                                                M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout a52 = a5(j3aVar2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                a52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                                    a5 = a52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    a5 = a5(j3aVar2, z7);
                                                    r1 = z7;
                                                }
                                                final g76 W = this.s3.W(a5);
                                                W.s = (short) 0;
                                                W.t = false;
                                                W.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(cn.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                rl4.u(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = l8c.s6;
                                                h8c h8cVar = this.r3;
                                                n9c.X(textView, i33, h8cVar);
                                                linearLayout.addView(textView, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, mgf.r(-2, -2, 17));
                                                gy9 gy9Var = new gy9(R.drawable.iv_align_horiz_left, h8cVar, getContext());
                                                gy9Var.e = (byte) 4;
                                                gy9Var.updateColors();
                                                gy9Var.b();
                                                int i34 = l8c.A8;
                                                gy9Var.c(i34);
                                                linearLayout2.addView(gy9Var, mgf.o(32, 32));
                                                gy9 gy9Var2 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar, getContext());
                                                gy9Var2.e = (byte) 4;
                                                gy9Var2.updateColors();
                                                gy9Var2.b();
                                                gy9Var2.c(i34);
                                                linearLayout2.addView(gy9Var2, mgf.o(32, 32));
                                                gy9 gy9Var3 = new gy9(R.drawable.iv_align_horiz_right, h8cVar, getContext());
                                                gy9Var3.e = (byte) 4;
                                                gy9Var3.updateColors();
                                                gy9Var3.b();
                                                gy9Var3.c(i34);
                                                final gy9[] gy9VarArr = {gy9Var, gy9Var2, gy9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(gy9Var3, mgf.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), mgf.o(8, 0));
                                                gy9 gy9Var4 = new gy9(R.drawable.iv_align_vert_top, h8cVar, getContext());
                                                gy9Var4.e = (byte) 4;
                                                gy9Var4.updateColors();
                                                gy9Var4.b();
                                                gy9Var4.c(i34);
                                                linearLayout2.addView(gy9Var4, mgf.o(32, 32));
                                                gy9 gy9Var5 = new gy9(R.drawable.iv_align_vert_middle, h8cVar, getContext());
                                                gy9Var5.e = (byte) 4;
                                                gy9Var5.updateColors();
                                                gy9Var5.b();
                                                gy9Var5.c(i34);
                                                linearLayout2.addView(gy9Var5, mgf.o(32, 32));
                                                gy9 gy9Var6 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar, getContext());
                                                gy9Var6.e = (byte) 4;
                                                gy9Var6.updateColors();
                                                gy9Var6.b();
                                                gy9Var6.c(i34);
                                                final gy9[] gy9VarArr2 = {gy9Var4, gy9Var5, gy9Var6};
                                                linearLayout2.addView(gy9Var6, mgf.o(32, 32));
                                                W.q(linearLayout);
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
                                                    gy9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    gy9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b3 = 0;
                                                    gy9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: ty9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b4 = b3;
                                                            gy9[] gy9VarArr3 = gy9VarArr;
                                                            int i37 = i16;
                                                            j3a j3aVar3 = j3aVar2;
                                                            switch (b4) {
                                                                case 0:
                                                                    l3a l3aVar = j3aVar3.w;
                                                                    Iterator it9 = j3aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        l3c.k(pagetablecell4, i37);
                                                                        m3a m = l3aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    l3aVar.invalidate();
                                                                    jz9 jz9Var = j3aVar3.I;
                                                                    if (jz9Var != null && j3aVar3.a != null) {
                                                                        jz9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        gy9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    l3a l3aVar2 = j3aVar3.w;
                                                                    Iterator it10 = j3aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        l3c.m(pagetablecell5, i37);
                                                                        m3a m2 = l3aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    l3aVar2.invalidate();
                                                                    jz9 jz9Var2 = j3aVar3.I;
                                                                    if (jz9Var2 != null && j3aVar3.a != null) {
                                                                        jz9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        gy9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                }
                                                i17 = 0;
                                                for (i14 = 3; i17 < i14; i14 = 3) {
                                                    final byte b4 = 1;
                                                    gy9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: ty9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b42 = b4;
                                                            gy9[] gy9VarArr3 = gy9VarArr2;
                                                            int i37 = i17;
                                                            j3a j3aVar3 = j3aVar2;
                                                            switch (b42) {
                                                                case 0:
                                                                    l3a l3aVar = j3aVar3.w;
                                                                    Iterator it9 = j3aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        l3c.k(pagetablecell4, i37);
                                                                        m3a m = l3aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    l3aVar.invalidate();
                                                                    jz9 jz9Var = j3aVar3.I;
                                                                    if (jz9Var != null && j3aVar3.a != null) {
                                                                        jz9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        gy9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    l3a l3aVar2 = j3aVar3.w;
                                                                    Iterator it10 = j3aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        l3c.m(pagetablecell5, i37);
                                                                        m3a m2 = l3aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    l3aVar2.invalidate();
                                                                    jz9 jz9Var2 = j3aVar3.I;
                                                                    if (jz9Var2 != null && j3aVar3.a != null) {
                                                                        jz9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        gy9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                W.o(true);
                                                W.j0 = j38.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = xo6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = xo6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = xo6.M0(i18, str);
                                                    }
                                                    W.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b5 = 2;
                                                        W.b(R.drawable.iv_table_merge, xo6.M0(2131753953, null), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b6 = l3cVar2.b(pagetablecell8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        W.b(R.drawable.iv_table_unmerge, xo6.M0(2131753945, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        W.b(R.drawable.iv_table_insert_left, xo6.M0(2131753963, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        W.b(R.drawable.iv_table_insert_right, xo6.M0(2131753962, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b9 = 6;
                                                        W.b(R.drawable.iv_table_insert_top, xo6.M0(2131753965, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b10 = 7;
                                                        W.b(R.drawable.iv_table_insert_bottom, xo6.M0(2131753964, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        b = 8;
                                                        r6 = 1;
                                                        W.b(R.drawable.iv_table_remove, xo6.M0(2131753992, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b11, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, true);
                                                    } else {
                                                        r6 = 1;
                                                        b = 8;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        W.b(R.drawable.iv_table_remove, xo6.M0(2131753988, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b112, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                    }
                                                    if (z5) {
                                                        W.b(R.drawable.iv_table_remove, xo6.M0(2131753987, str2), new Runnable(this) { // from class: uy9
                                                            public final /* synthetic */ b0a b;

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
                                                                b0a b0aVar;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                j3a j3aVar3 = j3aVar2;
                                                                b0a b0aVar2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = j3aVar3.L;
                                                                        if (j3aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            b0aVar = b0aVar2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = j3aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            l3c l3cVar = j3aVar3.J;
                                                                            l3cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                b0aVar = b0aVar2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[l3cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < l3cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[l3cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < l3cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    l3cVar.a.rows.clear();
                                                                                    l3cVar.i();
                                                                                    b0aVar = b0aVar2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = l3cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = l3cVar.b(pagetablecell4);
                                                                                        int a2 = l3cVar.a(pagetablecell4);
                                                                                        int o2 = l3c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        b0a b0aVar3 = b0aVar2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < l3cVar.b; i44++) {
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
                                                                                        b0aVar2 = b0aVar3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    b0aVar = b0aVar2;
                                                                                    l3cVar.j(identityHashMap, i38);
                                                                                    l3cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z10) {
                                                                                j3aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        b0aVar.Q2();
                                                                        break;
                                                                    case 1:
                                                                        nn0 row = j3aVar3.getRow();
                                                                        b0aVar2.Q2();
                                                                        if (row != null) {
                                                                            py9 py9Var = b0aVar2.U3;
                                                                            if (py9Var != null) {
                                                                                py9Var.d();
                                                                            }
                                                                            b0aVar2.A4(row);
                                                                            py9 py9Var2 = b0aVar2.U3;
                                                                            if (py9Var2 != null) {
                                                                                py9Var2.h();
                                                                            }
                                                                            zz9 zz9Var = b0aVar2.s3;
                                                                            if (zz9Var != null) {
                                                                                zz9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = j3aVar3.L;
                                                                        if (j3aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, j3aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, j3aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                l3c l3cVar2 = j3aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = l3cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = l3cVar2.a(pagetablecell6);
                                                                                        int o3 = l3c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < l3cVar2.b && i53 < l3cVar2.c) {
                                                                                                    hashSet9.add(l3cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i21(l3cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = l3c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = l3cVar2.d[i47][i48];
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
                                                                                            l3c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = l3cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            l3cVar2.i();
                                                                                            j3aVar3.x();
                                                                                            j3aVar3.w.invalidate();
                                                                                            j3aVar3.s(i45, i46);
                                                                                            j3aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (l3c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = j3aVar3.J.b(pagetablecell9);
                                                                            int a4 = j3aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (j3aVar3.J.p(pagetablecell9)) {
                                                                                j3aVar3.x();
                                                                                j3aVar3.w.invalidate();
                                                                                j3aVar3.s(b112, a4);
                                                                                j3aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 4:
                                                                        j3aVar3.j(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 5:
                                                                        j3aVar3.j(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 6:
                                                                        j3aVar3.k(true);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    case 7:
                                                                        j3aVar3.k(false);
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = j3aVar3.L;
                                                                        if (j3aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a6 = j3aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a6));
                                                                                i37 = Math.min(i37, a6);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            l3c l3cVar3 = j3aVar3.J;
                                                                            l3cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[l3cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < l3cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[l3cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < l3cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    l3cVar3.a.rows.clear();
                                                                                    l3cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = l3cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = l3cVar3.b(pagetablecell10);
                                                                                        int a7 = l3cVar3.a(pagetablecell10);
                                                                                        int o4 = l3c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a7; i67 < a7 + i64 && i67 < l3cVar3.c; i67++) {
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
                                                                                    l3cVar3.j(identityHashMap2, l3cVar3.b);
                                                                                    l3cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            j3aVar3.x();
                                                                            if (z11) {
                                                                                j3aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        b0aVar2.Q2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                        W.o(r6);
                                                        final byte b12 = 0;
                                                        W.h(new Runnable() { // from class: vy9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                c8[] c8VarArr = r4;
                                                                j3a j3aVar3 = j3aVar2;
                                                                l3c l3cVar = model;
                                                                g76 g76Var2 = W;
                                                                switch (b13) {
                                                                    case 0:
                                                                        g76Var2.G0 = true;
                                                                        boolean z10 = !l3cVar.a.bordered;
                                                                        l3c l3cVar2 = j3aVar3.J;
                                                                        if (l3cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                j3aVar3.w.invalidate();
                                                                                jz9 jz9Var = j3aVar3.I;
                                                                                if (jz9Var != null && j3aVar3.a != null) {
                                                                                    jz9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        g76Var2.G0 = true;
                                                                        boolean z11 = !l3cVar.a.compact;
                                                                        l3c l3cVar3 = j3aVar3.J;
                                                                        if (l3cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = l3cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                l3a l3aVar = j3aVar3.w;
                                                                                if (l3aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < l3aVar.getChildCount(); i37++) {
                                                                                        View childAt = l3aVar.getChildAt(i37);
                                                                                        if (childAt instanceof m3a) {
                                                                                            ((m3a) childAt).setCompact(l3aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    l3aVar.requestLayout();
                                                                                    l3aVar.invalidate();
                                                                                }
                                                                                j3aVar3.x.requestLayout();
                                                                                j3aVar3.requestLayout();
                                                                                jz9 jz9Var2 = j3aVar3.I;
                                                                                if (jz9Var2 != null && j3aVar3.a != null) {
                                                                                    jz9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, xo6.M0(2131753944, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        j3aVar2 = j3aVar;
                                                        W.h(new Runnable() { // from class: vy9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                c8[] c8VarArr = r4;
                                                                j3a j3aVar3 = j3aVar2;
                                                                l3c l3cVar = model;
                                                                g76 g76Var2 = W;
                                                                switch (b132) {
                                                                    case 0:
                                                                        g76Var2.G0 = true;
                                                                        boolean z10 = !l3cVar.a.bordered;
                                                                        l3c l3cVar2 = j3aVar3.J;
                                                                        if (l3cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = l3cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                j3aVar3.w.invalidate();
                                                                                jz9 jz9Var = j3aVar3.I;
                                                                                if (jz9Var != null && j3aVar3.a != null) {
                                                                                    jz9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        g76Var2.G0 = true;
                                                                        boolean z11 = !l3cVar.a.compact;
                                                                        l3c l3cVar3 = j3aVar3.J;
                                                                        if (l3cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = l3cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                l3a l3aVar = j3aVar3.w;
                                                                                if (l3aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < l3aVar.getChildCount(); i37++) {
                                                                                        View childAt = l3aVar.getChildAt(i37);
                                                                                        if (childAt instanceof m3a) {
                                                                                            ((m3a) childAt).setCompact(l3aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    l3aVar.requestLayout();
                                                                                    l3aVar.invalidate();
                                                                                }
                                                                                j3aVar3.x.requestLayout();
                                                                                j3aVar3.requestLayout();
                                                                                jz9 jz9Var2 = j3aVar3.I;
                                                                                if (jz9Var2 != null && j3aVar3.a != null) {
                                                                                    jz9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, xo6.M0(2131753943, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {W.B(), W.B()};
                                                    }
                                                    W.p = new dd9(this, W, j3aVar2, b);
                                                    this.u4 = W;
                                                    W.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                W.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                                                W.p = new dd9(this, W, j3aVar2, b);
                                                this.u4 = W;
                                                W.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        g76Var = this.u4;
                                        i8 = i;
                                        if (g76Var != null) {
                                        }
                                        M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout a522 = a5(j3aVar2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        a522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                        }
                                        final g76 W2 = this.s3.W(a5);
                                        W2.s = (short) 0;
                                        W2.t = false;
                                        W2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(cn.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        rl4.u(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = l8c.s6;
                                        h8c h8cVar2 = this.r3;
                                        n9c.X(textView2, i332, h8cVar2);
                                        linearLayout3.addView(textView2, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, mgf.r(-2, -2, 17));
                                        gy9 gy9Var7 = new gy9(R.drawable.iv_align_horiz_left, h8cVar2, getContext());
                                        gy9Var7.e = (byte) 4;
                                        gy9Var7.updateColors();
                                        gy9Var7.b();
                                        int i342 = l8c.A8;
                                        gy9Var7.c(i342);
                                        linearLayout22.addView(gy9Var7, mgf.o(32, 32));
                                        gy9 gy9Var22 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar2, getContext());
                                        gy9Var22.e = (byte) 4;
                                        gy9Var22.updateColors();
                                        gy9Var22.b();
                                        gy9Var22.c(i342);
                                        linearLayout22.addView(gy9Var22, mgf.o(32, 32));
                                        gy9 gy9Var32 = new gy9(R.drawable.iv_align_horiz_right, h8cVar2, getContext());
                                        gy9Var32.e = (byte) 4;
                                        gy9Var32.updateColors();
                                        gy9Var32.b();
                                        gy9Var32.c(i342);
                                        final gy9[] gy9VarArr3 = {gy9Var7, gy9Var22, gy9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(gy9Var32, mgf.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), mgf.o(8, 0));
                                        gy9 gy9Var42 = new gy9(R.drawable.iv_align_vert_top, h8cVar2, getContext());
                                        gy9Var42.e = (byte) 4;
                                        gy9Var42.updateColors();
                                        gy9Var42.b();
                                        gy9Var42.c(i342);
                                        linearLayout22.addView(gy9Var42, mgf.o(32, 32));
                                        gy9 gy9Var52 = new gy9(R.drawable.iv_align_vert_middle, h8cVar2, getContext());
                                        gy9Var52.e = (byte) 4;
                                        gy9Var52.updateColors();
                                        gy9Var52.b();
                                        gy9Var52.c(i342);
                                        linearLayout22.addView(gy9Var52, mgf.o(32, 32));
                                        gy9 gy9Var62 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar2, getContext());
                                        gy9Var62.e = (byte) 4;
                                        gy9Var62.updateColors();
                                        gy9Var62.b();
                                        gy9Var62.c(i342);
                                        final gy9[] gy9VarArr22 = {gy9Var42, gy9Var52, gy9Var62};
                                        linearLayout22.addView(gy9Var62, mgf.o(32, 32));
                                        W2.q(linearLayout3);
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
                                        W2.o(true);
                                        W2.j0 = j38.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        W2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                                        W2.p = new dd9(this, W2, j3aVar2, b);
                                        this.u4 = W2;
                                        W2.c0();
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
                                g76Var = this.u4;
                                i8 = i;
                                if (g76Var != null) {
                                }
                                M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout a5222 = a5(j3aVar2, false);
                                i9 = i5;
                                iArr = new int[2];
                                a5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                }
                                final g76 W22 = this.s3.W(a5);
                                W22.s = (short) 0;
                                W22.t = false;
                                W22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(cn.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                rl4.u(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = l8c.s6;
                                h8c h8cVar22 = this.r3;
                                n9c.X(textView22, i3322, h8cVar22);
                                linearLayout32.addView(textView22, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, mgf.r(-2, -2, 17));
                                gy9 gy9Var72 = new gy9(R.drawable.iv_align_horiz_left, h8cVar22, getContext());
                                gy9Var72.e = (byte) 4;
                                gy9Var72.updateColors();
                                gy9Var72.b();
                                int i3422 = l8c.A8;
                                gy9Var72.c(i3422);
                                linearLayout222.addView(gy9Var72, mgf.o(32, 32));
                                gy9 gy9Var222 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar22, getContext());
                                gy9Var222.e = (byte) 4;
                                gy9Var222.updateColors();
                                gy9Var222.b();
                                gy9Var222.c(i3422);
                                linearLayout222.addView(gy9Var222, mgf.o(32, 32));
                                gy9 gy9Var322 = new gy9(R.drawable.iv_align_horiz_right, h8cVar22, getContext());
                                gy9Var322.e = (byte) 4;
                                gy9Var322.updateColors();
                                gy9Var322.b();
                                gy9Var322.c(i3422);
                                final gy9[] gy9VarArr32 = {gy9Var72, gy9Var222, gy9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(gy9Var322, mgf.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), mgf.o(8, 0));
                                gy9 gy9Var422 = new gy9(R.drawable.iv_align_vert_top, h8cVar22, getContext());
                                gy9Var422.e = (byte) 4;
                                gy9Var422.updateColors();
                                gy9Var422.b();
                                gy9Var422.c(i3422);
                                linearLayout222.addView(gy9Var422, mgf.o(32, 32));
                                gy9 gy9Var522 = new gy9(R.drawable.iv_align_vert_middle, h8cVar22, getContext());
                                gy9Var522.e = (byte) 4;
                                gy9Var522.updateColors();
                                gy9Var522.b();
                                gy9Var522.c(i3422);
                                linearLayout222.addView(gy9Var522, mgf.o(32, 32));
                                gy9 gy9Var622 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar22, getContext());
                                gy9Var622.e = (byte) 4;
                                gy9Var622.updateColors();
                                gy9Var622.b();
                                gy9Var622.c(i3422);
                                final gy9[] gy9VarArr222 = {gy9Var422, gy9Var522, gy9Var622};
                                linearLayout222.addView(gy9Var622, mgf.o(32, 32));
                                W22.q(linearLayout32);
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
                                W22.o(true);
                                W22.j0 = j38.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                W22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                                W22.p = new dd9(this, W22, j3aVar2, b);
                                this.u4 = W22;
                                W22.c0();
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
                            g76Var = this.u4;
                            i8 = i;
                            if (g76Var != null) {
                            }
                            M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout a52222 = a5(j3aVar2, false);
                            i9 = i5;
                            iArr = new int[2];
                            a52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                            }
                            final g76 W222 = this.s3.W(a5);
                            W222.s = (short) 0;
                            W222.t = false;
                            W222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(cn.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            rl4.u(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = l8c.s6;
                            h8c h8cVar222 = this.r3;
                            n9c.X(textView222, i33222, h8cVar222);
                            linearLayout322.addView(textView222, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, mgf.r(-2, -2, 17));
                            gy9 gy9Var722 = new gy9(R.drawable.iv_align_horiz_left, h8cVar222, getContext());
                            gy9Var722.e = (byte) 4;
                            gy9Var722.updateColors();
                            gy9Var722.b();
                            int i34222 = l8c.A8;
                            gy9Var722.c(i34222);
                            linearLayout2222.addView(gy9Var722, mgf.o(32, 32));
                            gy9 gy9Var2222 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar222, getContext());
                            gy9Var2222.e = (byte) 4;
                            gy9Var2222.updateColors();
                            gy9Var2222.b();
                            gy9Var2222.c(i34222);
                            linearLayout2222.addView(gy9Var2222, mgf.o(32, 32));
                            gy9 gy9Var3222 = new gy9(R.drawable.iv_align_horiz_right, h8cVar222, getContext());
                            gy9Var3222.e = (byte) 4;
                            gy9Var3222.updateColors();
                            gy9Var3222.b();
                            gy9Var3222.c(i34222);
                            final gy9[] gy9VarArr322 = {gy9Var722, gy9Var2222, gy9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(gy9Var3222, mgf.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), mgf.o(8, 0));
                            gy9 gy9Var4222 = new gy9(R.drawable.iv_align_vert_top, h8cVar222, getContext());
                            gy9Var4222.e = (byte) 4;
                            gy9Var4222.updateColors();
                            gy9Var4222.b();
                            gy9Var4222.c(i34222);
                            linearLayout2222.addView(gy9Var4222, mgf.o(32, 32));
                            gy9 gy9Var5222 = new gy9(R.drawable.iv_align_vert_middle, h8cVar222, getContext());
                            gy9Var5222.e = (byte) 4;
                            gy9Var5222.updateColors();
                            gy9Var5222.b();
                            gy9Var5222.c(i34222);
                            linearLayout2222.addView(gy9Var5222, mgf.o(32, 32));
                            gy9 gy9Var6222 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar222, getContext());
                            gy9Var6222.e = (byte) 4;
                            gy9Var6222.updateColors();
                            gy9Var6222.b();
                            gy9Var6222.c(i34222);
                            final gy9[] gy9VarArr2222 = {gy9Var4222, gy9Var5222, gy9Var6222};
                            linearLayout2222.addView(gy9Var6222, mgf.o(32, 32));
                            W222.q(linearLayout322);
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
                            W222.o(true);
                            W222.j0 = j38.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            W222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                            W222.p = new dd9(this, W222, j3aVar2, b);
                            this.u4 = W222;
                            W222.c0();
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
                        g76Var = this.u4;
                        i8 = i;
                        if (g76Var != null) {
                        }
                        M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout a522222 = a5(j3aVar2, false);
                        i9 = i5;
                        iArr = new int[2];
                        a522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                        }
                        final g76 W2222 = this.s3.W(a5);
                        W2222.s = (short) 0;
                        W2222.t = false;
                        W2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(cn.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        rl4.u(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = l8c.s6;
                        h8c h8cVar2222 = this.r3;
                        n9c.X(textView2222, i332222, h8cVar2222);
                        linearLayout3222.addView(textView2222, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, mgf.r(-2, -2, 17));
                        gy9 gy9Var7222 = new gy9(R.drawable.iv_align_horiz_left, h8cVar2222, getContext());
                        gy9Var7222.e = (byte) 4;
                        gy9Var7222.updateColors();
                        gy9Var7222.b();
                        int i342222 = l8c.A8;
                        gy9Var7222.c(i342222);
                        linearLayout22222.addView(gy9Var7222, mgf.o(32, 32));
                        gy9 gy9Var22222 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar2222, getContext());
                        gy9Var22222.e = (byte) 4;
                        gy9Var22222.updateColors();
                        gy9Var22222.b();
                        gy9Var22222.c(i342222);
                        linearLayout22222.addView(gy9Var22222, mgf.o(32, 32));
                        gy9 gy9Var32222 = new gy9(R.drawable.iv_align_horiz_right, h8cVar2222, getContext());
                        gy9Var32222.e = (byte) 4;
                        gy9Var32222.updateColors();
                        gy9Var32222.b();
                        gy9Var32222.c(i342222);
                        final gy9[] gy9VarArr3222 = {gy9Var7222, gy9Var22222, gy9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(gy9Var32222, mgf.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), mgf.o(8, 0));
                        gy9 gy9Var42222 = new gy9(R.drawable.iv_align_vert_top, h8cVar2222, getContext());
                        gy9Var42222.e = (byte) 4;
                        gy9Var42222.updateColors();
                        gy9Var42222.b();
                        gy9Var42222.c(i342222);
                        linearLayout22222.addView(gy9Var42222, mgf.o(32, 32));
                        gy9 gy9Var52222 = new gy9(R.drawable.iv_align_vert_middle, h8cVar2222, getContext());
                        gy9Var52222.e = (byte) 4;
                        gy9Var52222.updateColors();
                        gy9Var52222.b();
                        gy9Var52222.c(i342222);
                        linearLayout22222.addView(gy9Var52222, mgf.o(32, 32));
                        gy9 gy9Var62222 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar2222, getContext());
                        gy9Var62222.e = (byte) 4;
                        gy9Var62222.updateColors();
                        gy9Var62222.b();
                        gy9Var62222.c(i342222);
                        final gy9[] gy9VarArr22222 = {gy9Var42222, gy9Var52222, gy9Var62222};
                        linearLayout22222.addView(gy9Var62222, mgf.o(32, 32));
                        W2222.q(linearLayout3222);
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
                        W2222.o(true);
                        W2222.j0 = j38.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        W2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                        W2222.p = new dd9(this, W2222, j3aVar2, b);
                        this.u4 = W2222;
                        W2222.c0();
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
                    g76Var = this.u4;
                    i8 = i;
                    if (g76Var != null) {
                    }
                    M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout a5222222 = a5(j3aVar2, false);
                    i9 = i5;
                    iArr = new int[2];
                    a5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                    }
                    final g76 W22222 = this.s3.W(a5);
                    W22222.s = (short) 0;
                    W22222.t = false;
                    W22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(cn.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    rl4.u(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = l8c.s6;
                    h8c h8cVar22222 = this.r3;
                    n9c.X(textView22222, i3322222, h8cVar22222);
                    linearLayout32222.addView(textView22222, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, mgf.r(-2, -2, 17));
                    gy9 gy9Var72222 = new gy9(R.drawable.iv_align_horiz_left, h8cVar22222, getContext());
                    gy9Var72222.e = (byte) 4;
                    gy9Var72222.updateColors();
                    gy9Var72222.b();
                    int i3422222 = l8c.A8;
                    gy9Var72222.c(i3422222);
                    linearLayout222222.addView(gy9Var72222, mgf.o(32, 32));
                    gy9 gy9Var222222 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar22222, getContext());
                    gy9Var222222.e = (byte) 4;
                    gy9Var222222.updateColors();
                    gy9Var222222.b();
                    gy9Var222222.c(i3422222);
                    linearLayout222222.addView(gy9Var222222, mgf.o(32, 32));
                    gy9 gy9Var322222 = new gy9(R.drawable.iv_align_horiz_right, h8cVar22222, getContext());
                    gy9Var322222.e = (byte) 4;
                    gy9Var322222.updateColors();
                    gy9Var322222.b();
                    gy9Var322222.c(i3422222);
                    final gy9[] gy9VarArr32222 = {gy9Var72222, gy9Var222222, gy9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(gy9Var322222, mgf.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), mgf.o(8, 0));
                    gy9 gy9Var422222 = new gy9(R.drawable.iv_align_vert_top, h8cVar22222, getContext());
                    gy9Var422222.e = (byte) 4;
                    gy9Var422222.updateColors();
                    gy9Var422222.b();
                    gy9Var422222.c(i3422222);
                    linearLayout222222.addView(gy9Var422222, mgf.o(32, 32));
                    gy9 gy9Var522222 = new gy9(R.drawable.iv_align_vert_middle, h8cVar22222, getContext());
                    gy9Var522222.e = (byte) 4;
                    gy9Var522222.updateColors();
                    gy9Var522222.b();
                    gy9Var522222.c(i3422222);
                    linearLayout222222.addView(gy9Var522222, mgf.o(32, 32));
                    gy9 gy9Var622222 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar22222, getContext());
                    gy9Var622222.e = (byte) 4;
                    gy9Var622222.updateColors();
                    gy9Var622222.b();
                    gy9Var622222.c(i3422222);
                    final gy9[] gy9VarArr222222 = {gy9Var422222, gy9Var522222, gy9Var622222};
                    linearLayout222222.addView(gy9Var622222, mgf.o(32, 32));
                    W22222.q(linearLayout32222);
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
                    W22222.o(true);
                    W22222.j0 = j38.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    W22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
                    W22222.p = new dd9(this, W22222, j3aVar2, b);
                    this.u4 = W22222;
                    W22222.c0();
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
            g76Var = this.u4;
            i8 = i;
            if (g76Var != null) {
            }
            M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout a52222222 = a5(j3aVar2, false);
            i9 = i5;
            iArr = new int[2];
            a52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
            }
            final g76 W222222 = this.s3.W(a5);
            W222222.s = (short) 0;
            W222222.t = false;
            W222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(cn.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            rl4.u(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = l8c.s6;
            h8c h8cVar222222 = this.r3;
            n9c.X(textView222222, i33222222, h8cVar222222);
            linearLayout322222.addView(textView222222, mgf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, mgf.r(-2, -2, 17));
            gy9 gy9Var722222 = new gy9(R.drawable.iv_align_horiz_left, h8cVar222222, getContext());
            gy9Var722222.e = (byte) 4;
            gy9Var722222.updateColors();
            gy9Var722222.b();
            int i34222222 = l8c.A8;
            gy9Var722222.c(i34222222);
            linearLayout2222222.addView(gy9Var722222, mgf.o(32, 32));
            gy9 gy9Var2222222 = new gy9(R.drawable.iv_align_horiz_middle, h8cVar222222, getContext());
            gy9Var2222222.e = (byte) 4;
            gy9Var2222222.updateColors();
            gy9Var2222222.b();
            gy9Var2222222.c(i34222222);
            linearLayout2222222.addView(gy9Var2222222, mgf.o(32, 32));
            gy9 gy9Var3222222 = new gy9(R.drawable.iv_align_horiz_right, h8cVar222222, getContext());
            gy9Var3222222.e = (byte) 4;
            gy9Var3222222.updateColors();
            gy9Var3222222.b();
            gy9Var3222222.c(i34222222);
            final gy9[] gy9VarArr322222 = {gy9Var722222, gy9Var2222222, gy9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(gy9Var3222222, mgf.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), mgf.o(8, 0));
            gy9 gy9Var4222222 = new gy9(R.drawable.iv_align_vert_top, h8cVar222222, getContext());
            gy9Var4222222.e = (byte) 4;
            gy9Var4222222.updateColors();
            gy9Var4222222.b();
            gy9Var4222222.c(i34222222);
            linearLayout2222222.addView(gy9Var4222222, mgf.o(32, 32));
            gy9 gy9Var5222222 = new gy9(R.drawable.iv_align_vert_middle, h8cVar222222, getContext());
            gy9Var5222222.e = (byte) 4;
            gy9Var5222222.updateColors();
            gy9Var5222222.b();
            gy9Var5222222.c(i34222222);
            linearLayout2222222.addView(gy9Var5222222, mgf.o(32, 32));
            gy9 gy9Var6222222 = new gy9(R.drawable.iv_align_vert_bottom, h8cVar222222, getContext());
            gy9Var6222222.e = (byte) 4;
            gy9Var6222222.updateColors();
            gy9Var6222222.b();
            gy9Var6222222.c(i34222222);
            final gy9[] gy9VarArr2222222 = {gy9Var4222222, gy9Var5222222, gy9Var6222222};
            linearLayout2222222.addView(gy9Var6222222, mgf.o(32, 32));
            W222222.q(linearLayout322222);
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
            W222222.o(true);
            W222222.j0 = j38.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            W222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new f57((Object) this, (Object) j3aVar2, z6, (byte) 19), false);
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
            W222222.p = new dd9(this, W222222, j3aVar2, b);
            this.u4 = W222222;
            W222222.c0();
        }
    }

    @Override // yuc
    public final void Q1(vp9 vp9Var) {
        nn0 nn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (nn0Var == null) {
            if (vp9Var != null) {
                View view = vp9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        A4(nn0Var);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.onContentChanged();
        }
    }

    public final void Q2() {
        if (this.M3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.M3 = false;
        this.N3 = false;
        this.O3 = null;
        this.P3 = null;
        g76 g76Var = this.u4;
        if (g76Var != null) {
            this.u4 = null;
            g76Var.v();
        }
        j3a j3aVar = this.t4;
        if (j3aVar != null) {
            LinkedHashSet linkedHashSet = j3aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                j3aVar.w.invalidate();
                j3aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean Q3() {
        ht htVar = pq7.v1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += V3((nn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList d3 = d3();
        qy9 qy9Var = new qy9();
        qy9Var.d = i2;
        qy9Var.b = d3.size() + qy9Var.b;
        for (int i3 = 0; i3 < d3.size(); i3++) {
            qy9.b((TL_iv.PageBlock) d3.get(i3), 1, qy9Var);
        }
        return qy9Var.a <= htVar.n0.f() && qy9Var.b <= htVar.o0.f() && qy9Var.c <= htVar.p0.f() && qy9Var.d <= htVar.q0.f() && qy9Var.e <= htVar.r0.f();
    }

    public final w3a Q4() {
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w()) {
            return null;
        }
        int i = pz9Var.p0;
        int i2 = pz9Var.s0;
        nn0 I4 = I4(i);
        if (i == i2 && I4 != null && E3(I4.b)) {
            return y2(i);
        }
        return null;
    }

    @Override // yuc
    public final void R1(vp9 vp9Var) {
        int b;
        htc G;
        nn0 nn0Var = null;
        if (vp9Var != null && (b = vp9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof nn0) {
                nn0Var = (nn0) obj;
            }
        }
        this.d4 = nn0Var;
        this.e4 = false;
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.A();
        }
    }

    public final Editable R4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (B3(I4(i))) {
            px9 M2 = M2(i);
            if (M2 != null) {
                return M2.getText();
            }
            return null;
        }
        if (K3()) {
            px9 s4 = s4(i);
            if (s4 != null) {
                return s4.getText();
            }
            return null;
        }
        nn0 I4 = I4(i);
        if (I4 == null || !E3(I4.b)) {
            return null;
        }
        int l2 = l2(i);
        if (dg9.x(i2, i4, l2, 0) >= dg9.g(i2, i4, l2, 0)) {
            return null;
        }
        w3a y2 = y2(i);
        return y2 != null ? y2.getEditText().getText() : w3a.z(I4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock S4(nn0 nn0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!E3(nn0Var.b)) {
            return null;
        }
        Editable X4 = X4(nn0Var);
        int length = X4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = nn0Var.b;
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
                tk4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        w3a.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final px9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return (px9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                return ((w3a) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] T3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Y3.size();
            ArrayList arrayList = this.Y3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, w3a.y(((nn0) this.Y3.get(size2)).b).length()};
            }
            int length = w3a.y(((nn0) arrayList.get(i2)).b).length();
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
        nn0 nn0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        py9 py9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        py9 py9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        nn0 nn0Var2 = (nn0) arrayList3.get(i5);
                        if (!nn0Var2.i && !B3(nn0Var2) && !I3(nn0Var2.b) && !p3(nn0Var2.b) && !(nn0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    nn0Var = (nn0) arrayList3.get(i);
                    nn0 nn0Var3 = (nn0) arrayList3.get(i2);
                    z = w3a.z(nn0Var.b);
                    z2 = i != i2 ? z : w3a.z(nn0Var3.b);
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
                    py9Var = this.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !J3((nn0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock X3 = X3(nn0Var.b);
                            w3a.b(X3, subSequence);
                            arrayList2.add(0, new nn0(X3, nn0Var.c, nn0Var.d));
                        }
                        nn0Var = (nn0) y50.g(1, arrayList);
                        if (nn0Var != null) {
                            boolean B3 = B3(nn0Var);
                            TL_iv.PageBlock pageBlock = nn0Var.b;
                            if (B3) {
                                i6 = y3a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || G3(pageBlock)) && (z3 = w3a.z(nn0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock X32 = X3(nn0Var3.b);
                                w3a.b(X32, subSequence2);
                                arrayList2.add(new nn0(X32, nn0Var3.c, nn0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (nn0) arrayList2.get(i7));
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
                        CharSequence z4 = w3a.z(((nn0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        w3a.b(nn0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    B4();
                    this.y3.e(false);
                    this.j3.O(false);
                    py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                    post(new yy9(this, nn0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                nn0Var = (nn0) arrayList3.get(i);
                nn0 nn0Var32 = (nn0) arrayList3.get(i2);
                z = w3a.z(nn0Var.b);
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
                py9Var = this.U3;
                if (py9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                nn0Var = (nn0) y50.g(1, arrayList);
                if (nn0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                B4();
                this.y3.e(false);
                this.j3.O(false);
                py9Var2 = this.U3;
                if (py9Var2 != null) {
                }
                post(new yy9(this, nn0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean U1(nn0 nn0Var, nn0 nn0Var2, int i) {
        if (E3(nn0Var.b)) {
            TL_iv.PageBlock pageBlock = nn0Var2.b;
            ArrayList arrayList = nn0Var2.k;
            if (E3(pageBlock)) {
                View K1 = K1(nn0Var2);
                if (K1 instanceof w3a) {
                    px9 editText = ((w3a) K1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = u24.n(w3a.z(nn0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, G3(nn0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        w3a.b(nn0Var.b, editText.getText());
                        nn0Var2.b = nn0Var.b;
                        nn0Var2.c = nn0Var.c;
                        nn0Var2.d = nn0Var.d;
                        nn0Var2.e = nn0Var.e;
                        nn0Var2.f = nn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(nn0Var.k);
                        this.w3.remove(i - 1);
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

    public final nn0 U2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                if (w3aVar.getEditText().isFocused() || (w3aVar.l() && w3aVar.h.isFocused())) {
                    return w3aVar.getRow();
                }
            }
        }
        return null;
    }

    public final int U3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            nn0 nn0Var = (nn0) arrayList.get(i3);
            if (B3(nn0Var)) {
                i2++;
            } else if (nn0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void U4(View view) {
        vp9 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        pz9 pz9Var = this.y3;
        if (pz9Var.w()) {
            pz9Var.e(false);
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
    public final void V1(TL_iv.PageBlock pageBlock) {
        py9 py9Var;
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.d();
        }
        nn0 U2 = U2();
        if (U2 == null) {
            U2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
        if (indexOf >= 0 && (U2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = zw9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) U2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.x3.put(Long.valueOf(a), richText);
            }
            U2.k.add(Long.valueOf(a));
            U2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !U2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = U2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && U2.g == null && w3a.y(pageBlock2).isEmpty()) {
                U2.b = pageBlock;
                this.n4 = U2;
                if (p3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(U2) + 1;
                    if (indexOf2 >= arrayList.size() || I3(((nn0) arrayList.get(indexOf2)).b)) {
                        nn0 nn0Var = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            nn0Var.k.addAll(U2.k);
                        }
                        arrayList.add(indexOf2, nn0Var);
                        U2 = nn0Var;
                    } else {
                        U2 = (nn0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.h();
                }
                post(new wy9(this, U2, b));
            }
        }
        nn0 nn0Var2 = new nn0(pageBlock, 0, 0);
        if (z) {
            nn0Var2.k.addAll(U2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, nn0Var2);
        } else {
            arrayList.add(nn0Var2);
        }
        U2 = nn0Var2;
        this.n4 = U2;
        if (p3(pageBlock)) {
        }
        this.j3.O(false);
        py9Var = this.U3;
        if (py9Var != null) {
        }
        post(new wy9(this, U2, b));
    }

    public final j3a V2() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return Y2((px9) findFocus);
        }
        return null;
    }

    public final void V4(nn0 nn0Var, ae7 ae7Var, a27 a27Var) {
        e1a e1aVar = (e1a) this.k4.remove(ae7Var);
        if (e1aVar != null) {
            e1aVar.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        a1a a1aVar = (a1a) identityHashMap.remove(ae7Var);
        if (a1aVar != null) {
            a1aVar.a();
        }
        ae7Var.a = (byte) 1;
        ae7Var.f = 0.0f;
        a1a a1aVar2 = new a1a(this.q3, a27Var, new xh8((Object) this, (Object) ae7Var, (Object) nn0Var, (byte) 6));
        identityHashMap.put(ae7Var, a1aVar2);
        if (a1aVar2.f || a1aVar2.h || a1aVar2.n) {
            return;
        }
        a1aVar2.f = true;
        int i = a27Var.F;
        int i2 = a27Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(a27Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        n0d n0dVar = null;
        r8 = null;
        ArrayList arrayList = null;
        n0dVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = a27Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            n0d n0dVar2 = new n0d();
            n0dVar2.a = 0L;
            n0dVar2.d = 0.0f;
            long j = 3000;
            n0dVar2.b = Math.min(3000L, a27Var.t);
            while (true) {
                long j2 = n0dVar2.b;
                if (j2 <= 0) {
                    n0dVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    n0dVar2.b = j2 << 1;
                }
            }
            n0dVar2.e = j;
            n0dVar2.f = 1;
            n0dVar2.g = 0;
            n0dVar2.o = a27Var.I;
            n0dVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            n0dVar2.r = j;
            n0dVar2.n = 30;
            n0dVar2.w = j;
            n0dVar2.B = a27Var.o;
            String str = a27Var.k;
            if (str != null) {
                n0dVar2.C = str;
                ArrayList arrayList2 = a27Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = a27Var.q;
                }
                n0dVar2.H = arrayList;
            } else {
                n0dVar2.C = a27Var.j;
                n0dVar2.H = a27Var.p;
            }
            n0dVar2.J = true;
            s17 s17Var = a27Var.A;
            if (s17Var != null) {
                int i5 = s17Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * s17Var.e);
                i2 = (int) (i2 * s17Var.f);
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
                i7 = dg9.e(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = dg9.e(i8, 16.0f, 1) << 4;
            }
            n0dVar2.k = i7;
            n0dVar2.h = i7;
            n0dVar2.l = i8;
            n0dVar2.i = i8;
            n0dVar2.m = -1;
            n0dVar2.u = true;
            n0dVar2.c = 0L;
            n0dVar = n0dVar2;
        }
        a1aVar2.d = n0dVar;
        if (n0dVar == null || !n0dVar.b()) {
            a1aVar2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(ok4.B(4), "rich_anim_" + yxa.p() + ".mp4").getAbsolutePath();
        a1aVar2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        fi7 fi7Var = new fi7(a1aVar2.a, tL_message, null, false, false);
        a1aVar2.c = fi7Var;
        fi7Var.r0 = a1aVar2.d;
        j38 f3 = j38.f(a1aVar2.a);
        f3.a(a1aVar2, j38.c2);
        f3.a(a1aVar2, j38.d2);
        f3.a(a1aVar2, j38.e2);
        MediaController.x().e0(a1aVar2.c, false, false, false);
    }

    public final TLRPC.Document W2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.w3.size(); i2++) {
            for (ae7 ae7Var : V3((nn0) this.w3.get(i2))) {
                if (ae7Var != null && (document2 = ae7Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.v3;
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
        HashMap hashMap = z0a.a;
        synchronized (z0a.class) {
            document = j != 0 ? (TLRPC.Document) z0a.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void W4(nn0 nn0Var, ae7 ae7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        e1a e1aVar = (e1a) identityHashMap.remove(ae7Var);
        if (e1aVar != null) {
            e1aVar.b();
        }
        e1a e1aVar2 = new e1a(this.q3, str, z, i, i2, i3, new oz9(this, ae7Var, nn0Var));
        identityHashMap.put(ae7Var, e1aVar2);
        e1aVar2.d();
    }

    public final void X1(nn0 nn0Var, a27 a27Var) {
        b0a b0aVar;
        if (nn0Var == null || !H3(nn0Var.b)) {
            return;
        }
        String str = a27Var.h;
        if (str == null) {
            str = a27Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        ae7 Y3 = Y3(a27Var, str2);
        boolean c = a1a.c(a27Var);
        TL_iv.PageBlock pageblockvideo = (a27Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (F3(nn0Var.b)) {
            k3(nn0Var.b).add(pageblockvideo);
            ArrayList arrayList = nn0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                nn0Var.h = arrayList;
            }
            arrayList.add(Y3);
        } else {
            ae7 ae7Var = nn0Var.g;
            if (ae7Var == null || ae7Var.a == 0) {
                nn0Var.b = pageblockvideo;
                nn0Var.g = Y3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = nn0Var.b.caption;
                vw9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(nn0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                nn0Var.h = arrayList3;
                arrayList3.add(nn0Var.g);
                nn0Var.h.add(Y3);
                nn0Var.g = null;
                nn0Var.b = pageblockcollage;
            }
        }
        this.j3.O(false);
        w4(nn0Var);
        if (c) {
            V4(nn0Var, Y3, a27Var);
            b0aVar = this;
        } else {
            b0aVar = this;
            b0aVar.W4(nn0Var, Y3, str2, a27Var.b, a27Var.F, a27Var.G, a27Var.E);
        }
        py9 py9Var2 = b0aVar.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        b0aVar.s3.onContentChanged();
    }

    public final int X2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (!nn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    nn0 nn0Var2 = (nn0) arrayList.get(i5);
                    if (B3(nn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) nn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (nn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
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

    public final Editable X4(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        return K1 instanceof w3a ? ((w3a) K1).getEditText().getText() : w3a.z(nn0Var.b);
    }

    public final void Y1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        TL_iv.RichMessage richMessage2 = this.v3;
        if (richMessage2 == null) {
            this.v3 = richMessage;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null) {
                richMessage2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null) {
                this.v3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        a3(arrayList4, richMessage.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            E4((nn0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        nn0 U2 = U2();
        if (U2 != null && (indexOf = arrayList5.indexOf(U2)) >= 0) {
            TL_iv.PageBlock pageBlock = U2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && w3a.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        a4();
        B4();
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.onContentChanged();
        }
    }

    public final px9 Y4(int i, int i2) {
        View K4 = K4(i);
        if (K4 instanceof j3a) {
            return ((j3a) K4).m(i2);
        }
        return null;
    }

    public final nn0 Z1(nn0 nn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        nn0 nn0Var2 = (nn0) arrayList.get(i2);
        if (nn0Var2.t != 0) {
            return nn0Var2;
        }
        return null;
    }

    public final void Z2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                w3aVar.f.L();
                w3aVar.h.L();
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).getEditText().L();
            }
        }
    }

    public final nn0 Z3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (!nn0Var.i) {
                if (nn0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    if (I3(pageBlock) && !p3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return nn0Var;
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
        suc sucVar;
        String str;
        j3a j3aVar;
        l3c model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        py9 py9Var;
        int i6 = i2;
        int i7 = i4;
        nn0 I4 = I4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        nn0 nn0Var = (nn0) arrayList.get(indexOf);
        nn0 nn0Var2 = (nn0) arrayList.get(indexOf2);
        pz9 pz9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && B3(nn0Var)) {
            View K1 = K1(nn0Var);
            if (!(K1 instanceof dx9) || !(nn0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            px9 editText = ((dx9) K1).getEditText();
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.d();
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
            int x = dg9.x(i6, i7, length4, 0);
            spannableStringBuilder.replace(x, dg9.g(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) nn0Var.b).title = y3a.f(spannableStringBuilder);
            int length5 = sb2.length() + x;
            pz9Var.e(false);
            py9 py9Var3 = this.U3;
            if (py9Var3 != null) {
                py9Var3.h();
            }
            post(new dz9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            sucVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                py9 py9Var4 = this.U3;
                if (py9Var4 != null) {
                    py9Var4.d();
                }
                TL_iv.PageBlock pageBlock = nn0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = nn0Var2.b instanceof TL_iv.pageBlockTable;
                zz9 zz9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = pz9Var.q0;
                        int i13 = pz9Var.t0;
                        View K12 = K1(nn0Var);
                        if ((K12 instanceof j3a) && (model = (j3aVar = (j3a) K12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = nn0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    py9 py9Var5 = this.U3;
                                    if (py9Var5 != null) {
                                        py9Var5.d();
                                    }
                                    String l = y3a.l(pageblocktable.title);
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
                                    px9 titleEditText = j3aVar.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    pz9Var.e(false);
                                    py9 py9Var6 = this.U3;
                                    if (py9Var6 != null) {
                                        py9Var6.h();
                                    }
                                    zz9Var.onContentChanged();
                                    post(new dz9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    py9 py9Var7 = this.U3;
                                    if (py9Var7 != null) {
                                        py9Var7.d();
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
                                        String g = l3c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        l3c.c(pagetablecell, str3);
                                        m3a m = j3aVar.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = l3c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        l3c.c(pagetablecell, concat);
                                        m3a m2 = j3aVar.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            l3c.c(pagetablecell3, "");
                                            m3a m3 = j3aVar.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = l3c.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        l3c.c(pagetablecell2, substring);
                                        m3a m4 = j3aVar.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    pz9Var.e(false);
                                    py9 py9Var8 = this.U3;
                                    if (py9Var8 != null) {
                                        py9Var8.h();
                                    }
                                    post(new s89((Object) j3aVar, (Object) pagetablecell, i19, (byte) 6));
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
                    boolean p32 = p3(nn0Var2.b);
                    if (p3) {
                        if (p32 && indexOf == indexOf2) {
                            View K13 = K1(nn0Var);
                            if (K13 instanceof ww9) {
                                ww9 ww9Var = (ww9) K13;
                                px9 captionEditText = ww9Var.getCaptionEditText();
                                py9 py9Var9 = this.U3;
                                if (py9Var9 != null) {
                                    py9Var9.d();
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
                                int x2 = dg9.x(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(x2, dg9.g(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                ww9Var.b();
                                int length8 = sb8.length() + x2;
                                pz9Var.e(false);
                                py9 py9Var10 = this.U3;
                                if (py9Var10 != null) {
                                    py9Var10.h();
                                }
                                post(new dz9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!p32) {
                        if (indexOf == indexOf2 && w3a.n(nn0Var.b) && pz9Var.q0 == i11 && pz9Var.t0 == i11) {
                            View K14 = K1(nn0Var);
                            if (K14 instanceof w3a) {
                                w3a w3aVar = (w3a) K14;
                                px9 authorEditText = w3aVar.getAuthorEditText();
                                py9 py9Var11 = this.U3;
                                if (py9Var11 != null) {
                                    py9Var11.d();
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
                                int x3 = dg9.x(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(x3, dg9.g(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                w3aVar.v();
                                int length10 = sb10.length() + x3;
                                pz9Var.e(false);
                                py9 py9Var12 = this.U3;
                                if (py9Var12 != null) {
                                    py9Var12.h();
                                }
                                zz9Var.onContentChanged();
                                post(new dz9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = w3a.z(nn0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : w3a.z(nn0Var2.b);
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
                            w3a.b(nn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            w3a.b(nn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = nn0Var.c;
                                int i25 = nn0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new nn0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            w3a.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = nn0Var.c;
                            int i27 = nn0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new nn0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        B4();
                        nn0 nn0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (nn0) arrayList.get(indexOf);
                        byte b2 = 0;
                        pz9Var.e(false);
                        sucVar.O(false);
                        py9 py9Var13 = this.U3;
                        if (py9Var13 != null) {
                            py9Var13.h();
                        }
                        post(new yy9(this, nn0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((nn0) arrayList.get(i10)).i || B3((nn0) arrayList.get(i10))) {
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
        nn0 nn0Var4 = (nn0) arrayList.get(indexOf);
        nn0 nn0Var5 = (nn0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || B3(nn0Var4) || nn0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || B3(nn0Var5) || nn0Var5.i) ? z ? 1 : 0 : false;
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
        py9 py9Var14 = this.U3;
        if (py9Var14 != null) {
            py9Var14.d();
        }
        if (!z8) {
            String y = w3a.y(nn0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = w3a.y(nn0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            w3a.c(nn0Var4.b, substring2 + sb12 + str);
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
                nn0Var4 = new nn0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), nn0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    nn0Var4 = new nn0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(nn0Var4);
                    length3 = r6;
                }
                B4();
                pz9Var.e(r6);
                sucVar.O(r6);
                py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.h();
                }
                post(new yy9(this, nn0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = w3a.y(nn0Var5.b);
            w3a.c(nn0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            nn0Var4 = nn0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        B4();
        pz9Var.e(r6);
        sucVar.O(r6);
        py9Var = this.U3;
        if (py9Var != null) {
        }
        post(new yy9(this, nn0Var4, length3, (byte) 3));
        return z;
    }

    public final void a4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (!nn0Var.k.isEmpty() && w3a.n(nn0Var.b)) {
                long a = zw9.a();
                TL_iv.RichText i2 = w3a.i(nn0Var.b);
                if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                    this.x3.put(Long.valueOf(a), i2);
                }
                nn0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = nn0Var.b.text;
                nn0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void b2() {
        w3a w3aVar;
        nn0 nn0Var;
        t3a t3aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof w3a) && (nn0Var = (w3aVar = (w3a) childAt).y) != null && (t3aVar = w3aVar.H) != null) {
                w3aVar.d(nn0Var, t3aVar, w3aVar.I);
            }
        }
    }

    public final void b4(nn0 nn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf < 0) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        nn0Var2.k.addAll(nn0Var.k);
        arrayList.add(indexOf + 1, nn0Var2);
        B4();
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        post(new wy9(this, nn0Var2, (byte) 24));
    }

    public final void b5() {
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i >= 0) {
                ArrayList arrayList = this.w3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                if (L3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        nn0 nn0Var = (nn0) arrayList.get(i3);
                        boolean z = nn0Var.i;
                        ArrayList arrayList2 = nn0Var.k;
                        if (!z && !B3(nn0Var)) {
                            if (w3a.n(nn0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = nn0Var.b.text;
                                nn0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                rl4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = zw9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        nn0 nn0Var2 = (nn0) arrayList.get(i4);
                        boolean z2 = nn0Var2.i;
                        ArrayList arrayList3 = nn0Var2.k;
                        if (!z2 && !B3(nn0Var2)) {
                            if (w3a.n(nn0Var2.b)) {
                                long a2 = zw9.a();
                                TL_iv.RichText i5 = w3a.i(nn0Var2.b);
                                if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                    this.x3.put(Long.valueOf(a2), i5);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = nn0Var2.b.text;
                                nn0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                B2();
                a4();
                B4();
                pz9 pz9Var = this.y3;
                boolean z3 = pz9Var != null && pz9Var.w();
                nn0 nn0Var3 = (nn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                nn0 nn0Var4 = (nn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                if (z3) {
                    post(new dd9(this, nn0Var3, nn0Var4, (byte) 9));
                } else {
                    post(new wy9(this, nn0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean c2(int i, int i2) {
        pz9 pz9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] T3 = T3(max);
            int[] T32 = T3(max2);
            nn0 nn0Var = (nn0) this.Y3.get(T3[0]);
            if (T3[0] == T32[0] || max == max2) {
                View K1 = K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    px9 editText = w3aVar.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(T3[1], length), Math.min(T32[1], length));
                }
            } else {
                View K12 = K1(nn0Var);
                View K13 = K1(this.Y3.get(T32[0]));
                if ((K12 instanceof w3a) && (K13 instanceof w3a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        pz9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        pz9Var.W(i3, w3a.y(((nn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    w3a w3aVar2 = (w3a) K12;
                    int length2 = w3aVar2.getEditText().length();
                    if (T3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!pz9Var.i0(w3aVar2, 0, T3[1], length2)) {
                        w3aVar2.A();
                        return true;
                    }
                    pz9Var.a0(0, T32[1], (w3a) K13);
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
        b0a b0aVar;
        int i4;
        int i5;
        b0a b0aVar2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            nn0 nn0Var = (nn0) arrayList2.get(i6);
            boolean z3 = nn0Var.i;
            ArrayList arrayList3 = nn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    nn0 nn0Var2 = (nn0) arrayList2.get(i7);
                    if (nn0Var2.k.size() <= i3 || ((Long) nn0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> c3 = this.c3(i6, i7, i3 + 1, true);
                if (c3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.x3.get(l);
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
            } else if (B3(nn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int U3 = this.U3(i6);
                pageblockdetails.blocks = this.c3(i6 + 1, Math.min(U3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = U3 + 1;
            } else {
                int i8 = nn0Var.c;
                if (i8 <= 0) {
                    N2(nn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    b0aVar2 = this;
                } else {
                    int[] iArr = {i6};
                    if (nn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        b0aVar = this;
                    } else {
                        z2 = false;
                        b0aVar = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock n2 = b0aVar.n2(i6, i8, i4, i5, z2, iArr);
                    b0aVar2 = b0aVar;
                    if (n2 != null) {
                        arrayList.add(n2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = b0aVar2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && D3((TL_iv.PageBlock) y50.g(1, arrayList))) {
                rl4.v(1, arrayList);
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
    public final boolean c4(nn0 nn0Var, boolean z) {
        int i;
        boolean z2;
        px9 editText;
        Editable text;
        int i2;
        py9 py9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            ArrayList arrayList2 = nn0Var.k;
            byte b = 1;
            if (G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                f5(nn0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = nn0Var.c;
            byte b2 = 2;
            int i4 = -1;
            suc sucVar = this.j3;
            if (i3 > 0) {
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.d();
                }
                View K1 = K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    if (w3aVar.getEditText().isFocused()) {
                        i4 = w3aVar.getEditText().getSelectionEnd();
                    }
                }
                x2(indexOf);
                B4();
                if (!(findFocus() instanceof px9)) {
                    sucVar.O(false);
                    py9 py9Var3 = this.U3;
                    if (py9Var3 != null) {
                        py9Var3.h();
                    }
                    post(new gz9(this, nn0Var, b));
                    return true;
                }
                b2();
                py9 py9Var4 = this.U3;
                if (py9Var4 != null) {
                    py9Var4.h();
                }
                if (i4 >= 0) {
                    post(new yy9(this, nn0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((nn0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            nn0 nn0Var2 = (nn0) arrayList.get(indexOf - 1);
                            if (nn0Var2.k.size() > size) {
                            }
                        }
                        py9Var = this.U3;
                        if (py9Var != null) {
                            py9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        B2();
                        B4();
                        if (findFocus() instanceof px9) {
                            sucVar.O(false);
                            py9 py9Var5 = this.U3;
                            if (py9Var5 != null) {
                                py9Var5.h();
                            }
                            post(new gz9(this, nn0Var, b2));
                            return true;
                        }
                        k5();
                        py9 py9Var6 = this.U3;
                        if (py9Var6 != null) {
                            py9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((nn0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            nn0 nn0Var3 = (nn0) arrayList.get(i5);
                            if (nn0Var3.k.size() > size2) {
                            }
                        }
                    }
                    py9Var = this.U3;
                    if (py9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    B2();
                    B4();
                    if (findFocus() instanceof px9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    nn0 nn0Var4 = (nn0) arrayList.get(i6);
                    if (nn0Var4.i && E3(nn0Var.b)) {
                        View K12 = K1(nn0Var);
                        if ((K12 instanceof w3a) && ((w3a) K12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                nn0 nn0Var5 = (nn0) arrayList.get(i8);
                                if (!nn0Var5.i) {
                                    if (B3(nn0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                py9 py9Var7 = this.U3;
                                if (py9Var7 != null) {
                                    py9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((nn0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, nn0Var);
                                nn0 nn0Var6 = (nn0) arrayList.get(indexOf - 2);
                                if (B3(nn0Var6) || nn0Var6.i || !U1(nn0Var6, nn0Var, i6)) {
                                    B4();
                                    k5();
                                }
                                py9 py9Var8 = this.U3;
                                if (py9Var8 != null) {
                                    py9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (B3(nn0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((nn0) arrayList.get(i2)).i && E3(nn0Var.b)) {
                        View K13 = K1(nn0Var);
                        if ((K13 instanceof w3a) && ((w3a) K13).getEditText().isFocused()) {
                            py9 py9Var9 = this.U3;
                            if (py9Var9 != null) {
                                py9Var9.d();
                            }
                            px9 editText2 = ((w3a) K1(nn0Var)).getEditText();
                            CharSequence m = u24.m(y3a.r(((TL_iv.pageBlockDetails) nn0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            w3a.b(nn0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            B4();
                            k5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            py9 py9Var10 = this.U3;
                            if (py9Var10 != null) {
                                py9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (B3(nn0Var4) || nn0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (B3(nn0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((nn0) arrayList.get(i)).i)) {
                            return true;
                        }
                        py9 py9Var11 = this.U3;
                        if (py9Var11 != null) {
                            py9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        B4();
                        sucVar.O(false);
                        py9 py9Var12 = this.U3;
                        if (py9Var12 != null) {
                            py9Var12.h();
                        }
                        post(new gz9(this, nn0Var4, (byte) 3));
                        return true;
                    }
                    boolean I3 = I3(nn0Var4.b);
                    py9 py9Var13 = this.U3;
                    byte b3 = 4;
                    if (I3) {
                        if (py9Var13 != null) {
                            py9Var13.d();
                        }
                        arrayList.remove(i6);
                        B4();
                        if (!(findFocus() instanceof px9)) {
                            sucVar.O(false);
                            py9 py9Var14 = this.U3;
                            if (py9Var14 != null) {
                                py9Var14.h();
                            }
                            post(new gz9(this, nn0Var, b3));
                            return true;
                        }
                        k5();
                        py9 py9Var15 = this.U3;
                        if (py9Var15 != null) {
                            py9Var15.h();
                            return true;
                        }
                    } else {
                        if (py9Var13 != null) {
                            py9Var13.d();
                        }
                        if (!U1(nn0Var4, nn0Var, indexOf)) {
                            View K14 = K1(nn0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(nn0Var);
                            if (!(K14 instanceof w3a) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = w3a.z(nn0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) w3a.z(nn0Var.b));
                                w3a.b(nn0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                B2();
                                B4();
                                sucVar.O(false);
                                py9 py9Var16 = this.U3;
                                if (py9Var16 != null) {
                                    py9Var16.h();
                                }
                                post(new yy9(this, nn0Var4, length2, (byte) 5));
                                return true;
                            }
                            w3a w3aVar2 = (w3a) K14;
                            px9 editText3 = w3aVar2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = w3a.z(nn0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            w3a.b(nn0Var4.b, editText3.getText());
                            View K15 = K1(nn0Var);
                            if (!(K15 instanceof w3a) || (text = (editText = ((w3a) K15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            w3aVar2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean B2 = B2();
                            B4();
                            if (B2) {
                                sucVar.O(false);
                                py9 py9Var17 = this.U3;
                                if (py9Var17 != null) {
                                    py9Var17.h();
                                }
                                post(new yy9(this, nn0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            sucVar.T();
                            y4(indexOf);
                            ep9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            sucVar.s(indexOf2);
                            if ((nn0Var4.d > 0 || nn0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                sucVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new xy9(this, itemAnimator, (byte) 2));
                            py9 py9Var18 = this.U3;
                            if (py9Var18 == null) {
                                return z2;
                            }
                            py9Var18.h();
                            return z2;
                        }
                        py9 py9Var19 = this.U3;
                        if (py9Var19 != null) {
                            py9Var19.h();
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
    public final void c5(nn0 nn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        nn0 nn0Var2;
        py9 py9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0) {
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.d();
            }
            nn0Var.b = pageBlock;
            nn0Var.c = i;
            nn0Var.d = i2;
            nn0Var.e = z;
            nn0Var.f = z2;
            B4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || I3(((nn0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new nn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (I3(pageBlock)) {
                if (H3(pageBlock) && nn0Var.g == null) {
                    nn0Var.g = new ae7();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || I3(((nn0) arrayList.get(i4)).b)) {
                    nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, nn0Var2);
                } else {
                    nn0Var2 = (nn0) arrayList.get(i4);
                }
                if (nn0Var2 == nn0Var || z3 || I3(pageBlock) || !(findFocus() instanceof px9)) {
                    this.j3.O(false);
                    py9Var = this.U3;
                    if (py9Var != null) {
                        py9Var.h();
                    }
                    post(new wy9(this, nn0Var2, (byte) 17));
                }
                b2();
                py9 py9Var3 = this.U3;
                if (py9Var3 != null) {
                    py9Var3.h();
                }
                View K1 = K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(w3aVar.getEditText().length());
                    return;
                }
                return;
            }
            nn0Var2 = nn0Var;
            if (nn0Var2 == nn0Var) {
            }
            this.j3.O(false);
            py9Var = this.U3;
            if (py9Var != null) {
            }
            post(new wy9(this, nn0Var2, (byte) 17));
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
            ArrayList arrayList6 = this.w3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            nn0 nn0Var = (nn0) arrayList6.get(i6);
            ArrayList arrayList7 = nn0Var.j;
            ArrayList arrayList8 = nn0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (nn0Var.i) {
                if (!arrayList.isEmpty()) {
                    rl4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new zw9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((zw9) arrayList.get(i9));
                }
                int max = Math.max(i5, nn0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = nn0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(zw9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !I3(nn0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(nn0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new zw9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new zw9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (B3(nn0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) nn0Var.b).open;
                    zw9.a();
                    arrayList.add(new zw9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (w3a.n(nn0Var.b)) {
                    zw9.a();
                    arrayList7.add(new zw9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList d3() {
        return c3(0, this.w3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d4(nn0 nn0Var, boolean z) {
        int i;
        py9 py9Var;
        int indexOf = this.w3.indexOf(nn0Var);
        if (indexOf >= 0) {
            View K1 = K1(nn0Var);
            if (K1 instanceof w3a) {
                w3a w3aVar = (w3a) K1;
                if (w3aVar.getEditText().isFocused()) {
                    i = w3aVar.getEditText().getSelectionEnd();
                    py9Var = this.U3;
                    if (py9Var != null) {
                        py9Var.d();
                    }
                    if (u3(indexOf, z, false)) {
                        B4();
                        if (findFocus() instanceof px9) {
                            b2();
                        } else {
                            this.j3.O(false);
                        }
                        py9 py9Var2 = this.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new yy9(this, nn0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            py9Var = this.U3;
            if (py9Var != null) {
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
        j3a j3aVar;
        int[] m5;
        int[] m52;
        ArrayList arrayList;
        boolean z;
        int length;
        ww9 ww9Var;
        w3a w3aVar;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        pz9 pz9Var = this.y3;
        boolean w = pz9Var.w();
        SparseIntArray sparseIntArray = pz9Var.y0;
        vub vubVar = pz9Var.m0;
        l6c l6cVar = null;
        if (w) {
            int i = pz9Var.p0;
            if (i == pz9Var.s0) {
                View K4 = K4(i);
                if ((K4 instanceof j3a) && (((m5 = m5((j3aVar = (j3a) K4))) == null || pz9Var.q0 != 0 || pz9Var.r0 != 0 || pz9Var.t0 != m5[0] || pz9Var.u0 != m5[1]) && (m52 = m5(j3aVar)) != null)) {
                    int i2 = m52[0];
                    int i3 = m52[1];
                    ArrayList arrayList2 = pz9Var.A0;
                    int c0 = pz9Var.c0(j3aVar);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        pz9Var.W = j3aVar;
                        pz9Var.s0 = c0;
                        pz9Var.p0 = c0;
                        pz9Var.q0 = 0;
                        pz9Var.t0 = i2;
                        pz9Var.r0 = 0;
                        pz9Var.u0 = i3;
                        pz9Var.u = 0;
                        pz9Var.v = i3;
                        pz9Var.B0 = c0;
                        pz9Var.D0 = 0;
                        pz9Var.C0 = 0;
                        pz9Var.g0(j3aVar, c0);
                        arrayList2.clear();
                        j3aVar.g(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            pz9Var.a = ((w6c) arrayList2.get(0)).getX();
                            pz9Var.b = ((w6c) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            pz9Var.a = ((w6c) arrayList2.get(0)).getX();
                            pz9Var.b = ((w6c) arrayList2.get(0)).getY();
                        }
                        x6c x6cVar = pz9Var.C;
                        if (x6cVar != null) {
                            x6cVar.setVisibility(0);
                        }
                        pz9Var.S();
                        pz9Var.v();
                        pz9Var.t();
                        cn.r(vubVar);
                        cn.g3(vubVar);
                        npf npfVar = pz9Var.D;
                        if (npfVar != null) {
                            npfVar.a(true);
                        }
                        j3aVar.invalidate();
                        return true;
                    }
                }
            }
        } else {
            px9 T2 = T2();
            if (T2 != 0 && T2.getText() != null && (length = T2.getText().length()) > 0) {
                j3a Y2 = Y2(T2);
                if (Y2 != null) {
                    if (T2 == Y2.getTitleEditText()) {
                        l = 0;
                    } else {
                        m3a q = Y2.q(T2);
                        l = q != null ? Y2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        T2.setSelection(T2.getSelectionEnd());
                        z = pz9Var.i0(Y2, l, 0, length);
                    }
                } else {
                    if (!(T2 instanceof ww9)) {
                        ViewParent parent = T2.getParent();
                        while (true) {
                            if (parent == null) {
                                ww9Var = null;
                                break;
                            }
                            if (parent instanceof ww9) {
                                ww9Var = (ww9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        ww9Var = (ww9) T2;
                    }
                    if (ww9Var instanceof l6c) {
                        T2.setSelection(T2.getSelectionEnd());
                        z = pz9Var.i0((l6c) ww9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = T2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                w3aVar = null;
                                break;
                            }
                            if (parent2 instanceof w3a) {
                                w3aVar = (w3a) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (w3aVar != null) {
                            int i4 = T2 == w3aVar.getAuthorEditText() ? 1 : 0;
                            T2.setSelection(T2.getSelectionEnd());
                            z = pz9Var.i0(w3aVar, i4, 0, length);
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
            nn0 nn0Var = (nn0) arrayList.get(i5);
            long j = nn0Var.t;
            if (j != 0) {
                pz9Var.W(i5, y3a.l((TL_iv.RichText) this.x3.get(Long.valueOf(j))));
            } else {
                pz9Var.W(i5, w3a.y(nn0Var.b));
                if (w3a.n(nn0Var.b)) {
                    String l2 = y3a.l(w3a.i(nn0Var.b));
                    if (!l2.isEmpty()) {
                        pz9Var.w0.put(65536 + i5, m6c.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        nn0 nn0Var2 = (nn0) arrayList.get(size);
        String l3 = (nn0Var2.t == 0 && w3a.n(nn0Var2.b)) ? y3a.l(w3a.i(nn0Var2.b)) : "";
        if (l3.isEmpty()) {
            pz9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (pz9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= pz9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = pz9Var.F.getChildAt(i6);
                    if (childAt instanceof l6c) {
                        l6c l6cVar2 = (l6c) childAt;
                        if (pz9Var.c0(l6cVar2) == size) {
                            l6cVar = l6cVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            pz9Var.W = l6cVar;
            pz9Var.u = 0;
            pz9Var.v = length2;
            pz9Var.p0 = 0;
            pz9Var.s0 = size;
            pz9Var.q0 = 0;
            pz9Var.t0 = 1;
            pz9Var.r0 = 0;
            pz9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            pz9Var.B0 = 0;
            pz9Var.D0 = 0;
            pz9Var.C0 = 0;
            x6c x6cVar2 = pz9Var.C;
            if (x6cVar2 != null) {
                x6cVar2.setVisibility(0);
            }
            pz9Var.S();
            pz9Var.v();
            pz9Var.t();
            cn.r(vubVar);
            cn.g3(vubVar);
            npf npfVar2 = pz9Var.D;
            if (npfVar2 != null) {
                npfVar2.a(true);
            }
        }
        return true;
    }

    @Override // yuc, uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        nn0 nn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        nn0 nn0Var2;
        nn0 nn0Var3;
        float f;
        nn0 nn0Var4;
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
                nn0 nn0Var5 = (U < 0 || U >= arrayList.size()) ? null : (nn0) arrayList.get(U);
                if (nn0Var5 != null) {
                    ArrayList arrayList3 = nn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    ss9 ss9Var = new ss9(this);
                    this.B4 = ss9Var;
                    ss9Var.a(null, null, null, this.r3, 1);
                    kmf.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    nn0 nn0Var6 = null;
                    nn0 nn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            nn0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (nn0) arrayList.get(U2);
                            if (nn0Var != null) {
                                ArrayList arrayList4 = nn0Var.k;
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
                            nn0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            nn0Var2 = nn0Var6;
                            nn0Var3 = nn0Var7;
                            f = f3;
                        } else {
                            int t4 = t4(i6, nn0Var6, true);
                            l2 = l;
                            int t42 = t4(i6, nn0Var7, false);
                            if (f4 - f2 <= cn.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = cn.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = cn.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = yz6.y(16.0f, getWidth(), M);
                                if (y - M2 > cn.M(8.0f)) {
                                    float floor = (float) Math.floor(yxa.U0 / 3.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(M2, t4 + f2, y, f4 - t42);
                                    nn0Var2 = nn0Var6;
                                    nn0Var3 = nn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            nn0Var2 = nn0Var6;
                            nn0Var3 = nn0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            nn0Var7 = nn0Var3;
                            f3 = f;
                            nn0Var4 = nn0Var2;
                        } else {
                            if (z2) {
                                nn0Var4 = nn0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                nn0Var4 = nn0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (nn0Var == null || nn0Var != this.d4) {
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
                            nn0Var7 = nn0Var;
                        }
                        i7++;
                        nn0Var6 = nn0Var4;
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

    public final void e2(fi7 fi7Var) {
        TLRPC.Document I0;
        if (fi7Var == null || (I0 = fi7Var.I0()) == null) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        nn0 nn0Var = new nn0(pageblockaudio, 0, 0);
        ae7 ae7Var = new ae7();
        nn0Var.g = ae7Var;
        ae7Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            TLRPC.Message message = fi7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ae7 ae7Var2 = nn0Var.g;
            ae7Var2.i = I0;
            ae7Var2.e = str;
            ae7Var2.a = (byte) 1;
            ae7Var2.f = 0.0f;
        } else {
            ae7Var.h = I0;
            ae7Var.i = I0;
            ae7Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        y3(nn0Var);
        if (z) {
            ae7 ae7Var3 = nn0Var.g;
            String str2 = ae7Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            e1a e1aVar = (e1a) identityHashMap.remove(ae7Var3);
            if (e1aVar != null) {
                e1aVar.b();
            }
            e1a e1aVar2 = new e1a(this.q3, str2, I0, new nz9(this, ae7Var3, nn0Var));
            identityHashMap.put(ae7Var3, e1aVar2);
            e1aVar2.d();
        }
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean e3() {
        ArrayList arrayList = this.w3;
        nn0 nn0Var = arrayList.isEmpty() ? null : (nn0) y50.g(1, arrayList);
        if (nn0Var != null && !I3(nn0Var.b) && !nn0Var.i && !B3(nn0Var) && !O2(nn0Var.b)) {
            if (!(K1(nn0Var) instanceof w3a)) {
                return false;
            }
            i3(nn0Var);
            return true;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(nn0Var2);
        this.j3.O(false);
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        post(new wy9(this, nn0Var2, (byte) 20));
        return true;
    }

    public final void e4() {
        if (this.T3) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.h();
        }
        this.s3.y();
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
        m3a m;
        int lineForVertical3;
        if (view != 0) {
            pz9 pz9Var = this.y3;
            if (!pz9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof w3a) {
                    w3a w3aVar = (w3a) view;
                    px9 px9Var = w3aVar.h;
                    px9 px9Var2 = w3aVar.f;
                    LinearLayout linearLayout = w3aVar.b;
                    if (w3a.x(px9Var2, px9Var2.getLeft() + linearLayout.getLeft(), px9Var2.getTop() + linearLayout.getTop(), left, top) || (px9Var.getVisibility() == 0 && w3a.x(px9Var, px9Var.getLeft(), px9Var.getTop(), left, top))) {
                        pz9Var.j0(w3aVar, left, top);
                        pz9Var.k0();
                        return true;
                    }
                } else if (view instanceof j3a) {
                    j3a j3aVar = (j3a) view;
                    i3a i3aVar = j3aVar.x;
                    f0a f0aVar = j3aVar.s;
                    l3a l3aVar = j3aVar.w;
                    TL_iv.pageTableCell o = j3aVar.o(left, top);
                    if (o != null && (m = l3aVar.m(o)) != null) {
                        px9 px9Var3 = m.a;
                        int scrollX = f0aVar.getScrollX() + (((left - f0aVar.getLeft()) - i3aVar.getLeft()) - l3aVar.getLeft());
                        int top2 = ((top - f0aVar.getTop()) - i3aVar.getTop()) - l3aVar.getTop();
                        int left2 = (scrollX - m.getLeft()) - px9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - px9Var3.getTop();
                        Layout layout = px9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - px9Var3.getPaddingTop();
                            int paddingLeft = left2 - px9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    px9 px9Var4 = j3aVar.r;
                    Layout layout2 = px9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (px9Var4.getPaddingLeft() + px9Var4.getLeft());
                        int paddingTop2 = top - (px9Var4.getPaddingTop() + px9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof ww9) {
                    if (((ww9) view).a(left, top)) {
                        pz9Var.j0(view, left, top);
                        pz9Var.k0();
                        return true;
                    }
                } else if (view instanceof dx9) {
                    dx9 dx9Var = (dx9) view;
                    px9 px9Var5 = dx9Var.d;
                    Layout layout3 = px9Var5.getLayout();
                    if (layout3 != null && px9Var5.length() != 0) {
                        int paddingLeft3 = left - (px9Var5.getPaddingLeft() + px9Var5.getLeft());
                        int paddingTop3 = top - (px9Var5.getPaddingTop() + px9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = cn.M(24.0f);
                            int max = Math.max(0, (px9Var5.getWidth() - px9Var5.getPaddingLeft()) - px9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                pz9Var.j0(dx9Var, left, top);
                                pz9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof u0a) {
                    u0a u0aVar = (u0a) view;
                    if (u0aVar.x != null) {
                        int[] iArr = new int[4];
                        u0aVar.j(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            pz9Var.j0(view, left, top);
                            pz9Var.k0();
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

    public final void f3(nn0 nn0Var, boolean z) {
        View K1 = K1(nn0Var);
        if (!(K1 instanceof b3a)) {
            g3(nn0Var, z);
            return;
        }
        px9 px9Var = ((b3a) K1).r;
        px9Var.P();
        px9Var.setSelection(z ? px9Var.length() : 0);
    }

    public final void f4() {
        int length;
        int x;
        int g;
        int length2;
        int x2;
        int g2;
        int length3;
        int x3;
        int g3;
        int length4;
        int x4;
        int g4;
        px9 Y4;
        int length5;
        int x5;
        int g5;
        boolean P3 = P3();
        pz9 pz9Var = this.y3;
        if (P3) {
            int i = pz9Var.p0;
            int i2 = pz9Var.q0;
            if (i2 != pz9Var.t0 || (Y4 = Y4(i, i2)) == null || (x5 = dg9.x(pz9Var.r0, pz9Var.u0, (length5 = Y4.length()), 0)) >= (g5 = dg9.g(pz9Var.r0, pz9Var.u0, length5, 0))) {
                return;
            }
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            if (y3a.h(Y4.getText(), x5, g5)) {
                y3a.n(Y4.getText(), x5, g5);
                Y4.f();
                o4(i, i2);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                x4();
            }
            Y4.Y1 = x5;
            Y4.Z1 = g5;
            Y4.D();
            return;
        }
        if (C3()) {
            int i3 = pz9Var.p0;
            px9 M2 = M2(i3);
            if (M2 == null || (x4 = dg9.x(pz9Var.r0, pz9Var.u0, (length4 = M2.length()), 0)) >= (g4 = dg9.g(pz9Var.r0, pz9Var.u0, length4, 0))) {
                return;
            }
            py9 py9Var3 = this.U3;
            if (py9Var3 != null) {
                py9Var3.d();
            }
            if (y3a.h(M2.getText(), x4, g4)) {
                y3a.n(M2.getText(), x4, g4);
                M2.f();
                m4(i3);
                py9 py9Var4 = this.U3;
                if (py9Var4 != null) {
                    py9Var4.h();
                }
                x4();
            }
            M2.Y1 = x4;
            M2.Z1 = g4;
            M2.D();
            return;
        }
        if (A3()) {
            int i4 = pz9Var.p0;
            px9 w2 = w2(i4);
            if (w2 == null || (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = w2.length()), 0)) >= (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                return;
            }
            py9 py9Var5 = this.U3;
            if (py9Var5 != null) {
                py9Var5.d();
            }
            if (y3a.h(w2.getText(), x3, g3)) {
                y3a.n(w2.getText(), x3, g3);
                w2.f();
                l4(i4);
                py9 py9Var6 = this.U3;
                if (py9Var6 != null) {
                    py9Var6.h();
                }
                x4();
            }
            w2.Y1 = x3;
            w2.Z1 = g3;
            w2.D();
            return;
        }
        if (K3()) {
            int i5 = pz9Var.p0;
            px9 s4 = s4(i5);
            if (s4 == null || (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = s4.length()), 0)) >= (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                return;
            }
            py9 py9Var7 = this.U3;
            if (py9Var7 != null) {
                py9Var7.d();
            }
            if (y3a.h(s4.getText(), x2, g2)) {
                y3a.n(s4.getText(), x2, g2);
                s4.f();
                n4(i5);
                py9 py9Var8 = this.U3;
                if (py9Var8 != null) {
                    py9Var8.h();
                }
                x4();
            }
            s4.Y1 = x2;
            s4.Z1 = g2;
            s4.D();
            return;
        }
        w3a Q4 = Q4();
        if (Q4 == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = Q4.getEditText().length()), 0)) >= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
            return;
        }
        py9 py9Var9 = this.U3;
        if (py9Var9 != null) {
            py9Var9.d();
        }
        if (y3a.h(Q4.getEditText().getText(), x, g)) {
            y3a.n(Q4.getEditText().getText(), x, g);
            Q4.getEditText().f();
            Q4.w();
            py9 py9Var10 = this.U3;
            if (py9Var10 != null) {
                py9Var10.h();
            }
            x4();
        }
        px9 editText = Q4.getEditText();
        editText.Y1 = x;
        editText.Z1 = g;
        Q4.getEditText().D();
    }

    public final void f5(nn0 nn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(nn0Var2) < 0 || B3(nn0Var2) || nn0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = nn0Var2.b;
        if (pageBlock != pageBlock2 && E3(pageBlock2) && E3(pageBlock)) {
            w3a y2 = y2(arrayList.indexOf(nn0Var2));
            w3a.b(pageBlock, y2 != null ? y2.getEditText().getText() : w3a.z(nn0Var2.b));
            TL_iv.RichText i3 = w3a.i(nn0Var2.b);
            if (i3 != null && w3a.i(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                }
            }
        }
        c5(nn0Var2, pageBlock, i, i2, z, z2);
    }

    public final void g2(TLRPC.Document document, String str) {
        if (document != null) {
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            nn0 nn0Var = new nn0(pageblockdocument, 0, 0);
            ae7 ae7Var = new ae7();
            nn0Var.g = ae7Var;
            ae7Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                ae7Var.h = document;
                ae7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !ds1.t(str)) {
                    return;
                }
                ae7 ae7Var2 = nn0Var.g;
                ae7Var2.h = document;
                ae7Var2.e = str;
                ae7Var2.a = (byte) 1;
                ae7Var2.f = 0.0f;
            }
            y3(nn0Var);
            if (z) {
                ae7 ae7Var3 = nn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                e1a e1aVar = (e1a) identityHashMap.remove(ae7Var3);
                if (e1aVar != null) {
                    e1aVar.b();
                }
                e1a e1aVar2 = new e1a(this.q3, str, document, new mz9(this, ae7Var3, nn0Var, str));
                identityHashMap.put(ae7Var3, e1aVar2);
                e1aVar2.d();
            }
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void g3(nn0 nn0Var, boolean z) {
        View K1 = K1(nn0Var);
        if (!(K1 instanceof j3a)) {
            if (z && (K1 instanceof w3a)) {
                w3a w3aVar = (w3a) K1;
                if (w3aVar.l()) {
                    w3aVar.f();
                    return;
                }
            }
            px9 W3 = W3(K1);
            if (W3 == null) {
                h3(nn0Var);
                return;
            }
            W3.P();
            if (z) {
                W3.setSelection(W3.length());
                return;
            }
            return;
        }
        j3a j3aVar = (j3a) K1;
        px9 px9Var = j3aVar.r;
        l3c l3cVar = j3aVar.J;
        if (l3cVar != null) {
            if (!z) {
                px9Var.P();
                px9Var.setSelection(0);
            } else {
                if (l3cVar.g.isEmpty()) {
                    return;
                }
                m3a m = j3aVar.w.m((TL_iv.pageTableCell) y50.g(1, j3aVar.J.g));
                if (m != null) {
                    px9 px9Var2 = m.a;
                    px9Var2.P();
                    px9Var2.setSelection(px9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g4(int i) {
        py9 py9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int x;
        int g;
        int length2;
        int x2;
        int g2;
        int length3;
        int x3;
        int g3;
        py9 py9Var2;
        int i4;
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w()) {
            return;
        }
        boolean P3 = P3();
        zz9 zz9Var = this.s3;
        int i5 = 0;
        if (P3) {
            int i6 = pz9Var.p0;
            int i7 = pz9Var.q0;
            int i8 = pz9Var.t0;
            int i9 = pz9Var.r0;
            int i10 = pz9Var.u0;
            boolean O3 = O3(i, i6, i7, i9, i8, i10);
            int A2 = !O3 ? A2(i) : 0;
            py9 py9Var3 = this.U3;
            if (py9Var3 != null) {
                py9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                px9 Y4 = Y4(i6, i11);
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
                            if (A2 != 0) {
                                Y4.b(A2, max, max2);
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
            this.T3 = false;
            if (z2 && (py9Var2 = this.U3) != null) {
                py9Var2.h();
            }
            zz9Var.y();
            if (z2) {
                x4();
                return;
            }
            return;
        }
        if (C3()) {
            int i15 = pz9Var.p0;
            px9 M2 = M2(i15);
            if (M2 == null || (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = M2.length()), 0)) >= (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (M2.c(x3, g3) & i) == 0;
            py9 py9Var4 = this.U3;
            if (py9Var4 != null) {
                py9Var4.d();
            }
            this.T3 = true;
            if (z3) {
                int A22 = A2(i);
                if (A22 != 0) {
                    M2.b(A22, x3, g3);
                }
                M2.a(i, x3, g3);
            } else {
                M2.b(i, x3, g3);
            }
            this.T3 = false;
            m4(i15);
            M2.f();
            M2.requestLayout();
            py9 py9Var5 = this.U3;
            if (py9Var5 != null) {
                py9Var5.h();
            }
            zz9Var.y();
            x4();
            return;
        }
        if (A3()) {
            int i16 = pz9Var.p0;
            px9 w2 = w2(i16);
            if (w2 == null || (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = w2.length()), 0)) >= (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (w2.c(x2, g2) & i) == 0;
            int A23 = z4 ? A2(i) : 0;
            py9 py9Var6 = this.U3;
            if (py9Var6 != null) {
                py9Var6.d();
            }
            this.T3 = true;
            if (z4) {
                if (A23 != 0) {
                    w2.b(A23, x2, g2);
                }
                w2.a(i, x2, g2);
            } else {
                w2.b(i, x2, g2);
            }
            w2.f();
            w2.requestLayout();
            l4(i16);
            this.T3 = false;
            py9 py9Var7 = this.U3;
            if (py9Var7 != null) {
                py9Var7.h();
            }
            zz9Var.y();
            x4();
            return;
        }
        boolean K3 = K3();
        int i17 = pz9Var.p0;
        if (K3) {
            px9 s4 = s4(i17);
            if (s4 == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = s4.length()), 0)) >= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (s4.c(x, g) & i) == 0;
            int A24 = z5 ? A2(i) : 0;
            py9 py9Var8 = this.U3;
            if (py9Var8 != null) {
                py9Var8.d();
            }
            this.T3 = true;
            if (z5) {
                if (A24 != 0) {
                    s4.b(A24, x, g);
                }
                s4.a(i, x, g);
            } else {
                s4.b(i, x, g);
            }
            s4.f();
            s4.requestLayout();
            n4(i17);
            this.T3 = false;
            py9 py9Var9 = this.U3;
            if (py9Var9 != null) {
                py9Var9.h();
            }
            zz9Var.y();
            x4();
            return;
        }
        int i18 = pz9Var.s0;
        int i19 = pz9Var.r0;
        int i20 = pz9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean N3 = N3(i21, i17, i19, i18, i20);
        boolean z6 = !N3;
        int A25 = !N3 ? A2(i21) : 0;
        py9 py9Var10 = this.U3;
        if (py9Var10 != null) {
            py9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            nn0 I4 = I4(i22);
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
                        i2 = A25;
                        z7 = z;
                        i22++;
                        i21 = i;
                        A25 = i2;
                        i5 = 0;
                    } else {
                        w3a y2 = y2(i22);
                        if (y2 != null) {
                            gv4 styleDelegate = y2.getStyleDelegate();
                            if (N3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (A25 != 0) {
                                    styleDelegate.b(A25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            y2.getEditText().f();
                            y2.getEditText().requestLayout();
                            y2.w();
                            i2 = A25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(w3a.z(I4.b));
                            if (N3 || A25 == 0) {
                                i2 = A25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = A25;
                                i3 = max3;
                                y3a.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            y3a.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            w3a.b(I4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        A25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = A25;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            A25 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.T3 = i5;
        if (z8 && (py9Var = this.U3) != null) {
            py9Var.h();
        }
        zz9Var.y();
        if (z8) {
            x4();
        }
    }

    public final void g5(nn0 nn0Var, TL_iv.PageBlock pageBlock) {
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 == null) {
            return;
        }
        f5(nn0Var2, pageBlock, nn0Var2.c, nn0Var2.d, nn0Var2.e, nn0Var2.f);
    }

    public px9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof px9) {
            return (px9) findFocus;
        }
        return null;
    }

    public q0a getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public m6c getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(Uri uri) {
        if (uri != null) {
            nn0 nn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new me5(this, uri, startsWith, str2, i, nn0Var));
        }
    }

    public final void h3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            ((w3a) K1).A();
        } else if (K1 instanceof dx9) {
            ((dx9) K1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h4(View view) {
        b0a b0aVar;
        px9 editText;
        px9 px9Var;
        a0a a0aVar = null;
        if (o2()) {
            boolean P3 = P3();
            pz9 pz9Var = this.y3;
            if (P3) {
                int i = pz9Var.p0;
                int i2 = pz9Var.q0;
                if (i2 == pz9Var.t0) {
                    editText = Y4(i, i2);
                    px9Var = editText;
                    if (px9Var != null) {
                        int length = px9Var.length();
                        b0aVar = this;
                        a0aVar = new a0a(b0aVar, px9Var, dg9.x(pz9Var.r0, pz9Var.u0, length, 0), dg9.g(pz9Var.r0, pz9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(pz9Var.p0);
                } else if (A3()) {
                    editText = w2(pz9Var.p0);
                } else if (K3()) {
                    editText = s4(pz9Var.p0);
                } else {
                    w3a Q4 = Q4();
                    if (Q4 != null) {
                        editText = Q4.getEditText();
                    }
                }
                px9Var = editText;
                if (px9Var != null) {
                }
            }
            if (a0aVar == null) {
                b0aVar.s3(false);
                b0aVar.s3.S(a0aVar, view);
                return;
            }
            return;
        }
        b0aVar = this;
        if (a0aVar == null) {
        }
    }

    public final void h5(nn0 nn0Var, int i) {
        if (nn0Var == null) {
            nn0Var = i5();
        }
        nn0 nn0Var2 = nn0Var;
        if (nn0Var2 == null) {
            return;
        }
        if (i == 0) {
            f5(nn0Var2, nn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, nn0Var2.c);
        int max2 = i == 2 ? Math.max(1, nn0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = nn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        f5(nn0Var2, pageBlock, max, max2, z, z && nn0Var2.f);
    }

    public final void i2(a27 a27Var) {
        b0a b0aVar;
        String str = a27Var.h;
        if (str == null) {
            str = a27Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        py9 py9Var = this.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        boolean c = a1a.c(a27Var);
        nn0 nn0Var = new nn0((a27Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        nn0Var.g = Y3(a27Var, str2);
        y3(nn0Var);
        ae7 ae7Var = nn0Var.g;
        if (c) {
            V4(nn0Var, ae7Var, a27Var);
            b0aVar = this;
        } else {
            b0aVar = this;
            b0aVar.W4(nn0Var, ae7Var, str2, a27Var.b, a27Var.F, a27Var.G, a27Var.E);
        }
        py9 py9Var2 = b0aVar.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        b0aVar.s3.onContentChanged();
    }

    public final void i3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            w3a w3aVar = (w3a) K1;
            w3aVar.A();
            px9 editText = w3aVar.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.d.P();
            px9 editText2 = dx9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void i4() {
        int length;
        int x;
        int g;
        int length2;
        int x2;
        int g2;
        int length3;
        int x3;
        int g3;
        int length4;
        int x4;
        int g4;
        px9 Y4;
        int length5;
        int x5;
        int g5;
        boolean P3 = P3();
        zz9 zz9Var = this.s3;
        pz9 pz9Var = this.y3;
        if (P3) {
            int i = pz9Var.p0;
            int i2 = pz9Var.q0;
            if (i2 != pz9Var.t0 || (Y4 = Y4(i, i2)) == null || (x5 = dg9.x(pz9Var.r0, pz9Var.u0, (length5 = Y4.length()), 0)) >= (g5 = dg9.g(pz9Var.r0, pz9Var.u0, length5, 0))) {
                return;
            }
            boolean h = y3a.h(Y4.getText(), x5, g5);
            py9 py9Var = this.U3;
            if (h) {
                if (py9Var != null) {
                    py9Var.d();
                }
                y3a.n(Y4.getText(), x5, g5);
                Y4.f();
                o4(i, i2);
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                zz9Var.y();
                x4();
                return;
            }
            if (py9Var != null) {
                py9Var.d();
            }
            if (y3a.g(Y4.getText(), x5, g5)) {
                y3a.m(Y4.getText(), x5, g5);
                Y4.f();
                o4(i, i2);
                py9 py9Var3 = this.U3;
                if (py9Var3 != null) {
                    py9Var3.h();
                }
                x4();
            }
            Y4.Y1 = x5;
            Y4.Z1 = g5;
            s3(false);
            O4(Y4);
            return;
        }
        if (C3()) {
            int i3 = pz9Var.p0;
            px9 M2 = M2(i3);
            if (M2 == null || (x4 = dg9.x(pz9Var.r0, pz9Var.u0, (length4 = M2.length()), 0)) >= (g4 = dg9.g(pz9Var.r0, pz9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = y3a.h(M2.getText(), x4, g4);
            py9 py9Var4 = this.U3;
            if (h2) {
                if (py9Var4 != null) {
                    py9Var4.d();
                }
                y3a.n(M2.getText(), x4, g4);
                M2.f();
                m4(i3);
                py9 py9Var5 = this.U3;
                if (py9Var5 != null) {
                    py9Var5.h();
                }
                zz9Var.y();
                x4();
                return;
            }
            if (py9Var4 != null) {
                py9Var4.d();
            }
            if (y3a.g(M2.getText(), x4, g4)) {
                y3a.m(M2.getText(), x4, g4);
                M2.f();
                m4(i3);
                py9 py9Var6 = this.U3;
                if (py9Var6 != null) {
                    py9Var6.h();
                }
                x4();
            }
            M2.Y1 = x4;
            M2.Z1 = g4;
            s3(false);
            O4(M2);
            return;
        }
        if (A3()) {
            int i4 = pz9Var.p0;
            px9 w2 = w2(i4);
            if (w2 == null || (x3 = dg9.x(pz9Var.r0, pz9Var.u0, (length3 = w2.length()), 0)) >= (g3 = dg9.g(pz9Var.r0, pz9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = y3a.h(w2.getText(), x3, g3);
            py9 py9Var7 = this.U3;
            if (h3) {
                if (py9Var7 != null) {
                    py9Var7.d();
                }
                y3a.n(w2.getText(), x3, g3);
                w2.f();
                l4(i4);
                py9 py9Var8 = this.U3;
                if (py9Var8 != null) {
                    py9Var8.h();
                }
                zz9Var.y();
                x4();
                return;
            }
            if (py9Var7 != null) {
                py9Var7.d();
            }
            if (y3a.g(w2.getText(), x3, g3)) {
                y3a.m(w2.getText(), x3, g3);
                w2.f();
                l4(i4);
                py9 py9Var9 = this.U3;
                if (py9Var9 != null) {
                    py9Var9.h();
                }
                x4();
            }
            w2.Y1 = x3;
            w2.Z1 = g3;
            s3(false);
            O4(w2);
            return;
        }
        if (K3()) {
            int i5 = pz9Var.p0;
            px9 s4 = s4(i5);
            if (s4 == null || (x2 = dg9.x(pz9Var.r0, pz9Var.u0, (length2 = s4.length()), 0)) >= (g2 = dg9.g(pz9Var.r0, pz9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = y3a.h(s4.getText(), x2, g2);
            py9 py9Var10 = this.U3;
            if (h4) {
                if (py9Var10 != null) {
                    py9Var10.d();
                }
                y3a.n(s4.getText(), x2, g2);
                s4.f();
                n4(i5);
                py9 py9Var11 = this.U3;
                if (py9Var11 != null) {
                    py9Var11.h();
                }
                zz9Var.y();
                x4();
                return;
            }
            if (py9Var10 != null) {
                py9Var10.d();
            }
            if (y3a.g(s4.getText(), x2, g2)) {
                y3a.m(s4.getText(), x2, g2);
                s4.f();
                n4(i5);
                py9 py9Var12 = this.U3;
                if (py9Var12 != null) {
                    py9Var12.h();
                }
                x4();
            }
            s4.Y1 = x2;
            s4.Z1 = g2;
            s3(false);
            O4(s4);
            return;
        }
        w3a Q4 = Q4();
        if (Q4 == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = Q4.getEditText().length()), 0)) >= (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = y3a.h(Q4.getEditText().getText(), x, g);
        py9 py9Var13 = this.U3;
        if (h5) {
            if (py9Var13 != null) {
                py9Var13.d();
            }
            y3a.n(Q4.getEditText().getText(), x, g);
            Q4.getEditText().f();
            Q4.w();
            py9 py9Var14 = this.U3;
            if (py9Var14 != null) {
                py9Var14.h();
            }
            zz9Var.y();
            x4();
            return;
        }
        if (py9Var13 != null) {
            py9Var13.d();
        }
        if (y3a.g(Q4.getEditText().getText(), x, g)) {
            y3a.m(Q4.getEditText().getText(), x, g);
            Q4.getEditText().f();
            Q4.w();
            py9 py9Var15 = this.U3;
            if (py9Var15 != null) {
                py9Var15.h();
            }
            x4();
        }
        px9 editText = Q4.getEditText();
        editText.Y1 = x;
        editText.Z1 = g;
        s3(false);
        O4(Q4.getEditText());
    }

    public final nn0 i5() {
        pz9 pz9Var;
        int i;
        nn0 U2 = U2();
        return (U2 == null && (pz9Var = this.y3) != null && pz9Var.w() && (i = pz9Var.p0) == pz9Var.s0) ? I4(i) : U2;
    }

    public final void j2(j3a j3aVar) {
        j3a j3aVar2 = this.t4;
        if (j3aVar2 != null && j3aVar2 != j3aVar) {
            LinkedHashSet linkedHashSet = j3aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                j3aVar2.w.invalidate();
                j3aVar2.v();
            }
        }
        this.t4 = j3aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        j3aVar.setCellSelectionListener(this.x4);
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w()) {
            pz9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void j3(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof w3a) {
            w3a w3aVar = (w3a) K1;
            w3aVar.A();
            w3aVar.getEditText().setSelection(0);
        } else if (K1 instanceof dx9) {
            dx9 dx9Var = (dx9) K1;
            dx9Var.d.P();
            dx9Var.getEditText().setSelection(0);
        }
    }

    public final void j4() {
        px9 editText;
        Runnable sy9Var;
        int length;
        final int x;
        final int g;
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (P3()) {
            int i = pz9Var.p0;
            int i2 = pz9Var.q0;
            if (i2 != pz9Var.t0) {
                return;
            }
            editText = Y4(i, i2);
            sy9Var = new zy9(this, i, i2, b);
        } else if (C3()) {
            int i3 = pz9Var.p0;
            editText = M2(i3);
            sy9Var = new ry9(this, i3, b2);
        } else if (A3()) {
            int i4 = pz9Var.p0;
            editText = w2(i4);
            sy9Var = new ry9(this, i4, b);
        } else if (K3()) {
            int i5 = pz9Var.p0;
            editText = s4(i5);
            sy9Var = new ry9(this, i5, (byte) 2);
        } else {
            w3a Q4 = Q4();
            if (Q4 == null) {
                return;
            }
            editText = Q4.getEditText();
            sy9Var = new sy9(Q4, b2);
        }
        final px9 px9Var = editText;
        final Runnable runnable = sy9Var;
        if (px9Var == null || (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = px9Var.length()), 0)) > (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
            return;
        }
        Editable text = px9Var.getText();
        int i6 = nz6.h;
        String str = null;
        if (text != null) {
            nz6[] nz6VarArr = (nz6[]) text.getSpans(x, g, nz6.class);
            if (nz6VarArr.length > 0) {
                str = nz6VarArr[0].a;
            }
        }
        if (str == null) {
            str = px9Var.getText().subSequence(x, g).toString();
        }
        final float M = cn.M(yxa.S0 + 4);
        int i7 = l8c.A6;
        h8c h8cVar = this.r3;
        final int u0 = l8c.u0(i7, h8cVar);
        qb2.o0(getContext(), str, new kyc() { // from class: ez9
            @Override // kyc
            public final void a(Object obj) {
                nz6 a;
                String str2 = (String) obj;
                b0a b0aVar = b0a.this;
                b0aVar.getClass();
                if (TextUtils.isEmpty(str2) || (a = nz6.a(str2, u0, M)) == null) {
                    return;
                }
                py9 py9Var = b0aVar.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                pz9 pz9Var2 = b0aVar.y3;
                if (pz9Var2 != null) {
                    pz9Var2.e(false);
                }
                px9 px9Var2 = px9Var;
                px9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = px9Var2.getText();
                int max = Math.max(0, Math.min(x, text2.length()));
                text2.replace(max, Math.max(max, Math.min(g, text2.length())), spannableString);
                runnable.run();
                py9 py9Var2 = b0aVar.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
                }
                b0aVar.s3.onContentChanged();
                int min = Math.min(max + 1, px9Var2.length());
                px9Var2.P();
                b0aVar.post(new dz9(px9Var2, min, (byte) 3));
            }
        }, h8cVar);
    }

    public final void j5(float f, float f2) {
        TL_iv.pageTableCell o;
        j3a j3aVar = this.t4;
        if (!this.M3 || j3aVar == null || this.I3 != j3aVar || (o = j3aVar.o((int) ((f - j3aVar.getLeft()) - getLeft()), (int) ((f2 - j3aVar.getTop()) - getTop()))) == null || o == this.P3) {
            return;
        }
        this.P3 = o;
        j3aVar.y(this.O3, o);
    }

    public final sz9 k2() {
        int i;
        int i2;
        pz9 pz9Var = this.y3;
        if (pz9Var == null || !pz9Var.w() || K3()) {
            return null;
        }
        nn0 I4 = I4(pz9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(pz9Var.s0));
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
            nn0 nn0Var = (nn0) arrayList.get(i3);
            if (nn0Var.i || B3(nn0Var)) {
                return null;
            }
        }
        return new sz9(this, i, i2, pz9Var.r0, pz9Var.u0);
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
        b0a b0aVar;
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
            pz9 pz9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    F4 = F4(i0a.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    b0aVar = this;
                }
                if (!F4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    b0aVar = this;
                    try {
                        if (b0aVar.T4(arrayList.indexOf(I4(pz9Var.p0)), arrayList.indexOf(I4(pz9Var.s0)), pz9Var.r0, pz9Var.u0, F4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            b0aVar.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        tk4.g(e, true);
                        coerceToText = itemAt.coerceToText(b0aVar.getContext());
                        if (coerceToText == null) {
                        }
                        b0aVar.a2(pz9Var.p0, pz9Var.r0, pz9Var.s0, pz9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(b0aVar.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    b0aVar.a2(pz9Var.p0, pz9Var.r0, pz9Var.s0, pz9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            b0aVar = this;
            coerceToText = itemAt.coerceToText(b0aVar.getContext());
            if (coerceToText == null) {
            }
            b0aVar.a2(pz9Var.p0, pz9Var.r0, pz9Var.s0, pz9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        pz9 pz9Var2 = this.y3;
        if (!isEmpty) {
        }
        b0aVar = this;
        coerceToText = itemAt.coerceToText(b0aVar.getContext());
        if (coerceToText == null) {
        }
        b0aVar.a2(pz9Var2.p0, pz9Var2.r0, pz9Var2.s0, pz9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void k5() {
        w3a w3aVar;
        nn0 nn0Var;
        t3a t3aVar;
        ep9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof w3a) && (nn0Var = (w3aVar = (w3a) childAt).y) != null && (t3aVar = w3aVar.H) != null) {
                w3aVar.d(nn0Var, t3aVar, w3aVar.I);
            }
        }
        post(new xy9(this, itemAnimator, b));
    }

    public final int l2(int i) {
        px9 M2 = M2(i);
        if (M2 != null) {
            return M2.length();
        }
        w3a y2 = y2(i);
        if (y2 != null) {
            return y2.getEditText().length();
        }
        nn0 I4 = I4(i);
        if (I4 == null) {
            return 0;
        }
        return w3a.y(I4.b).length();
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
        j3a Y2;
        int i2;
        j3a j3aVar;
        b3a b3aVar;
        nn0 nn0Var;
        int indexOf;
        boolean z2;
        int i3;
        px9 W3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        w3a w3aVar;
        nn0 Z3;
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
        nn0 U2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        py9 py9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        pz9 pz9Var = this.y3;
        boolean w = pz9Var.w();
        if (isCtrlPressed && !isAltPressed && (py9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    py9Var.k();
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
            pz9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = pz9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                n5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = pz9Var.q();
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
        ArrayList arrayList2 = this.w3;
        if (!w && isShiftPressed && z3(keyCode) && (U2 = U2()) != null && (indexOf2 = arrayList2.indexOf(U2)) >= 0) {
            View K1 = K1(U2);
            if (K1 instanceof w3a) {
                w3a w3aVar2 = (w3a) K1;
                px9 editText = w3aVar2.getEditText();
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
                                    nn0 nn0Var2 = (nn0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        pz9Var.W(i22, w3a.y(((nn0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (pz9Var.i0(w3aVar2, 0, max, length2)) {
                                                KeyEvent.Callback K12 = K1(nn0Var2);
                                                if (K12 instanceof l6c) {
                                                    pz9Var.a0(0, 0, (l6c) K12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new wy9(this, nn0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (pz9Var.i0(w3aVar2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback K13 = K1(nn0Var2);
                                            if (K13 instanceof l6c) {
                                                pz9Var.a0(0, K13 instanceof w3a ? ((w3a) K13).getEditText().length() : 0, (l6c) K13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new wy9(this, nn0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && z3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = pz9Var.B0;
                                        int i26 = pz9Var.D0;
                                        int i27 = pz9Var.C0;
                                        int i28 = pz9Var.p0;
                                        int i29 = pz9Var.q0;
                                        int i30 = pz9Var.r0;
                                        int i31 = pz9Var.s0;
                                        int i32 = pz9Var.t0;
                                        int i33 = pz9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View K4 = K4(i28);
                                        if (K4 != null) {
                                            if (K4 instanceof j3a) {
                                                j3a j3aVar2 = (j3a) K4;
                                                l3c model = j3aVar2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        px9 m = j3aVar2.m(i34);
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
                                                                                    px9 m2 = j3aVar2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = j3aVar2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, l3c.o(pagetablecell2)) + b4;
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
                                                                            px9 m3 = j3aVar2.m(i40);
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
                                                if (K4 instanceof w3a) {
                                                    Layout layout7 = ((w3a) K4).getEditText().getLayout();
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
                                                    if ((K4 instanceof hx9) || (K4 instanceof y0a) || (K4 instanceof lw9) || (K4 instanceof s0a) || (K4 instanceof u0a)) {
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
                                                if (K42 instanceof l6c) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = pz9Var.a0(i12, i10, (l6c) K42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new yp2(this, i11, i12, i10, (byte) 2));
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
                                        this.A3 = z6 ? pz9Var.s0 : pz9Var.p0;
                                        this.B3 = z6 ? pz9Var.u0 : pz9Var.r0;
                                        this.C3 = z6 ? pz9Var.t0 : pz9Var.q0;
                                        pz9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!pz9Var.Z() && !d5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof j3a) {
                                                        j3aVar = (j3a) childAt;
                                                        if (!j3aVar.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    j3aVar = null;
                                                }
                                            }
                                            suc sucVar = this.j3;
                                            if (j3aVar == null) {
                                                int indexOf3 = arrayList.indexOf(j3aVar.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!j3aVar.t()) {
                                                            int X2 = X2(indexOf3 + 1, 1);
                                                            if (X2 < 0) {
                                                                nn0 nn0Var3 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(nn0Var3);
                                                                sucVar.O(false);
                                                                post(new wy9(this, nn0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new wy9(this, (nn0) arrayList.get(X2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int X22 = X2(indexOf3 - 1, -1);
                                                        if (X22 >= 0) {
                                                            post(new wy9(this, (nn0) arrayList.get(X22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof b3a) {
                                                            b3aVar = (b3a) childAt2;
                                                            if (!b3aVar.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        b3aVar = null;
                                                    }
                                                }
                                                if (b3aVar != null) {
                                                    px9 px9Var = b3aVar.r;
                                                    int indexOf4 = this.A4.indexOf(b3aVar.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = px9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(px9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            nn0 Z32 = Z3(indexOf4 + i5, i5);
                                                            if (Z32 == null) {
                                                                nn0 nn0Var4 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(nn0Var4);
                                                                sucVar.O(false);
                                                                post(new wy9(this, nn0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new wy9(this, Z32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (Z3 = Z3(indexOf4 - 1, -1)) != null) {
                                                            post(new wy9(this, Z3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof w3a) {
                                                                w3aVar = (w3a) childAt3;
                                                                if (w3aVar.getEditText().isFocused() || (w3aVar.l() && w3aVar.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof ww9) {
                                                                ww9 ww9Var = (ww9) childAt3;
                                                                if (ww9Var.getCaptionEditText().isFocused()) {
                                                                    nn0Var = ww9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof dx9) {
                                                                    dx9 dx9Var = (dx9) childAt3;
                                                                    if (dx9Var.getEditText().isFocused()) {
                                                                        nn0Var = dx9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            nn0Var = null;
                                                        }
                                                    }
                                                    nn0Var = w3aVar.getRow();
                                                    if (nn0Var != null && (indexOf = arrayList.indexOf(nn0Var)) >= 0) {
                                                        View K14 = K1(nn0Var);
                                                        boolean z8 = K14 instanceof w3a;
                                                        if (z8) {
                                                            final w3a w3aVar3 = (w3a) K14;
                                                            px9 px9Var2 = w3aVar3.f;
                                                            px9 px9Var3 = w3aVar3.h;
                                                            if (w3aVar3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!px9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = w3aVar3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = px9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(px9Var2.getSelectionEnd(), px9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (px9Var3.getVisibility() != 0) {
                                                                            px9Var3.setVisibility(i4);
                                                                            w3aVar3.requestLayout();
                                                                        }
                                                                        px9Var3.P();
                                                                        final byte b5 = 1;
                                                                        px9Var3.post(new Runnable() { // from class: n3a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                w3a w3aVar4 = w3aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        px9 px9Var4 = w3aVar4.f;
                                                                                        Layout layout11 = px9Var4.getLayout();
                                                                                        int length5 = px9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        px9Var4.setSelection(Math.max(0, Math.min(length5, px9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        px9 px9Var5 = w3aVar4.h;
                                                                                        Layout layout12 = px9Var5.getLayout();
                                                                                        int length6 = px9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        px9Var5.setSelection(Math.max(0, Math.min(length6, px9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (px9Var3.isFocused() && ((layout2 = w3aVar3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(w3aVar3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = px9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(px9Var3.getSelectionEnd(), px9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        px9Var2.P();
                                                                        px9Var2.post(new Runnable() { // from class: n3a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                w3a w3aVar4 = w3aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        px9 px9Var4 = w3aVar4.f;
                                                                                        Layout layout112 = px9Var4.getLayout();
                                                                                        int length5 = px9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        px9Var4.setSelection(Math.max(0, Math.min(length5, px9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        px9 px9Var5 = w3aVar4.h;
                                                                                        Layout layout12 = px9Var5.getLayout();
                                                                                        int length6 = px9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        px9Var5.setSelection(Math.max(0, Math.min(length6, px9Var5.length())));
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
                                                                    w3a w3aVar4 = (w3a) K14;
                                                                    W3 = (w3aVar4.l() && w3aVar4.h.isFocused()) ? w3aVar4.getAuthorEditText() : w3aVar4.getEditText();
                                                                }
                                                                if (W3 != null && (layout = W3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(W3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            nn0 Z1 = Z1(nn0Var, -1);
                                                                            if (Z1 != null) {
                                                                                post(new wy9(this, Z1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int X23 = X2(i3 - 1, -1);
                                                                                if (X23 >= 0) {
                                                                                    post(new wy9(this, (nn0) arrayList.get(X23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        nn0 Z12 = Z1(nn0Var, 1);
                                                                        if (Z12 != null) {
                                                                            post(new wy9(this, Z12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int X24 = X2(i3 + 1, 1);
                                                                            if (X24 < 0) {
                                                                                nn0 nn0Var5 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(nn0Var5);
                                                                                sucVar.O(false);
                                                                                post(new wy9(this, nn0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new wy9(this, (nn0) arrayList.get(X24), (byte) 11));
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
                                            if (findFocus instanceof px9) {
                                                if ((Y2 = Y2((r3 = (px9) findFocus))) != null) {
                                                    if (findFocus != Y2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = pz9Var.p0;
                                            int i47 = pz9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    nn0 I4 = I4(i46);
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
                                    nn0 nn0Var22 = (nn0) arrayList2.get(i21);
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
                                        suc sucVar2 = this.j3;
                                        if (j3aVar == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof px9) && (Y2 = Y2((r3 = (px9) findFocus))) != null) {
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
        if (K4 instanceof ww9) {
            ((ww9) K4).b();
        }
    }

    public final void l5(nn0 nn0Var, String str) {
        nn0 nn0Var2;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
                }
                pageblockpreformatted.language = str;
                w3a y2 = y2(this.w3.indexOf(nn0Var));
                if (y2 != null && (nn0Var2 = y2.y) != null) {
                    y2.J(nn0Var2.b, true);
                    y2.L = null;
                    y2.B();
                }
                py9 py9Var2 = this.U3;
                if (py9Var2 != null) {
                    py9Var2.h();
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
        nn0 row;
        int i;
        j3a j3aVar;
        int action = motionEvent.getAction();
        byte b = 2;
        pz9 pz9Var = this.y3;
        View view = null;
        if (action == 0) {
            this.G3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.H3 = y;
            this.K3 = false;
            this.L3 = false;
            int i2 = (int) this.G3;
            int top = ((int) y) - getTop();
            j3a j3aVar2 = this.t4;
            if (j3aVar2 == null) {
                j3aVar2 = V2();
            }
            if (j3aVar2 != null && j3aVar2.getParent() == this) {
                int left = i2 - j3aVar2.getLeft();
                int top2 = top - j3aVar2.getTop();
                if (j3aVar2.r(left, top2) >= 0 || j3aVar2.p(left, top2) >= 0) {
                    view = j3aVar2;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = pz9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) cn.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) cn.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && e5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        vub vubVar = pz9Var.m0;
                        if (!pz9Var.w()) {
                            return true;
                        }
                        pz9Var.i = false;
                        pz9Var.R = false;
                        pz9Var.k = false;
                        x6c x6cVar = pz9Var.C;
                        if (x6cVar != null) {
                            x6cVar.invalidate();
                        }
                        cn.r(vubVar);
                        cn.g3(vubVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable = this.J3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        ib2 ib2Var = new ib2(this, b);
                        this.J3 = ib2Var;
                        postDelayed(ib2Var, ViewConfiguration.getLongPressTimeout());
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
            if (pz9Var.w()) {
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
                    j5(motionEvent.getX(), motionEvent.getY());
                    j3a j3aVar3 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = j3aVar3 != null && j3aVar3.getSelectedCells().size() > 1;
                    if (j3aVar3 != null && !j3aVar3.L.isEmpty()) {
                        P4(j3aVar3);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof j3a) {
                        if (n3((j3a) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (j3aVar = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == j3aVar) {
                        j3a j3aVar4 = (j3a) view3;
                        TL_iv.pageTableCell o = j3aVar4.o((int) ((motionEvent.getX() - j3aVar4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - j3aVar4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                Q2();
                            } else {
                                LinkedHashSet linkedHashSet = j3aVar4.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                j3aVar4.w.invalidate();
                                j3aVar4.v();
                            }
                        }
                    } else if (view3 != null) {
                        Q2();
                    }
                }
                boolean z2 = this.K3;
                suc sucVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !pz9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int y3 = yz6.y(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y2 >= paddingTop && y2 <= y3) {
                            nn0 nn0Var = arrayList.isEmpty() ? null : (nn0) y50.g(1, arrayList);
                            if (nn0Var == null || !nn0Var.k.isEmpty() || I3(nn0Var.b) || nn0Var.i || B3(nn0Var) || O2(nn0Var.b)) {
                                py9 py9Var = this.U3;
                                if (py9Var != null) {
                                    py9Var.d();
                                }
                                nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(nn0Var2);
                                sucVar.O(false);
                                py9 py9Var2 = this.U3;
                                if (py9Var2 != null) {
                                    py9Var2.h();
                                }
                                post(new wy9(this, nn0Var2, (byte) 18));
                            } else {
                                i3(nn0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !pz9Var.w() && this.t4 == null) {
                    float x2 = motionEvent.getX();
                    float y4 = motionEvent.getY();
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
                            if (y4 >= cn.M(60.0f) + getTop() && y4 <= i) {
                                nn0 nn0Var3 = arrayList.isEmpty() ? null : (nn0) arrayList.get(0);
                                if (nn0Var3 == null || I3(nn0Var3.b) || nn0Var3.i || B3(nn0Var3) || O2(nn0Var3.b)) {
                                    py9 py9Var3 = this.U3;
                                    if (py9Var3 != null) {
                                        py9Var3.d();
                                    }
                                    nn0 nn0Var4 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, nn0Var4);
                                    sucVar.O(false);
                                    py9 py9Var4 = this.U3;
                                    if (py9Var4 != null) {
                                        py9Var4.h();
                                    }
                                    post(new wy9(this, nn0Var4, (byte) 15));
                                } else {
                                    j3(nn0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof u0a) && !pz9Var.w() && this.t4 == null && (row = ((u0a) this.I3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        qb2.o0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new vh9(this, pageblockmath, (byte) 5), this.r3);
                    }
                }
                this.I3 = null;
                this.L3 = false;
                return false;
            }
            if (action == 2) {
                if (this.M3 && this.I3 == this.t4) {
                    j5(motionEvent.getX(), motionEvent.getY());
                    this.K3 = true;
                    return true;
                }
                float x3 = motionEvent.getX() - this.G3;
                float y5 = motionEvent.getY() - this.H3;
                if ((y5 * y5) + (x3 * x3) > cn.M(8.0f) * cn.M(8.0f)) {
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
                    Q2();
                }
                this.I3 = null;
                this.L3 = false;
                return false;
            }
        }
        return false;
    }

    public final void m4(int i) {
        nn0 I4 = I4(i);
        px9 M2 = M2(i);
        if (!B3(I4) || M2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) I4.b).title = y3a.f(M2.getText());
    }

    public final TL_iv.PageBlock n2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        nn0 nn0Var;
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
            b0a b0aVar = this;
            ArrayList arrayList2 = b0aVar.w3;
            nn0 nn0Var2 = (nn0) arrayList2.get(i9);
            if (nn0Var2.k.size() > i8 || (i5 = nn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((nn0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean I3 = I3(nn0Var2.b);
            if (I3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = nn0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (I3) {
                N2(nn0Var2, arrayList3);
            }
            while (i11 < i7) {
                nn0 nn0Var3 = (nn0) arrayList2.get(i11);
                if (nn0Var3.k.size() > i8) {
                    break;
                }
                nn0Var = nn0Var2;
                int i12 = nn0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (nn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        b0a b0aVar2 = b0aVar;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock n2 = b0aVar2.n2(i6, i12, i7, i8, z2, iArr2);
                        if (n2 != null) {
                            arrayList.add(n2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        b0aVar = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        nn0Var2 = nn0Var;
                        arrayList3 = arrayList;
                    } else if (I3(nn0Var3.b)) {
                        N2(nn0Var3, arrayList3);
                        i11++;
                        nn0Var2 = nn0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            nn0Var = nn0Var2;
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
                    tL_pageListOrderedItemBlocks.num = ds1.o(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = nn0Var.e;
                    tL_pageListOrderedItemBlocks.checked = nn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = nn0Var.e;
                    tL_pageListItemBlocks.checked = nn0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = ds1.o(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = nn0Var.e;
                tL_pageListOrderedItemText.checked = nn0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = nn0Var.e;
                tL_pageListItemText.checked = nn0Var.f;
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
    public final boolean n3(j3a j3aVar, int i, int i2) {
        l3c l3cVar;
        l3c l3cVar2;
        int r = j3aVar.r(i, i2);
        LinkedHashSet linkedHashSet = j3aVar.L;
        l3a l3aVar = j3aVar.w;
        if (r >= 0) {
            int r2 = (l3aVar.v() && r == l3aVar.k()) ? l3aVar.r() : r;
            if (j3aVar == this.t4 && (l3cVar2 = j3aVar.J) != null && r >= 0 && r2 >= r && r2 < l3cVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        l3c l3cVar3 = j3aVar.J;
                        if (i4 < l3cVar3.c) {
                            if (!linkedHashSet.contains(l3cVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                P4(j3aVar);
                return true;
            }
            j2(j3aVar);
            l3c l3cVar4 = j3aVar.J;
            if (l3cVar4 != null && r >= 0 && r2 >= r && r2 < l3cVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        l3c l3cVar5 = j3aVar.J;
                        if (i6 < l3cVar5.c) {
                            TL_iv.pageTableCell pagetablecell = l3cVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                l3aVar.invalidate();
                j3aVar.v();
            }
            this.v4 = r;
            return true;
        }
        int p = j3aVar.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (l3aVar.u() && p == l3aVar.j()) ? l3aVar.q() : p;
        if (j3aVar == this.t4 && (l3cVar = j3aVar.J) != null && p >= 0 && q >= p && q < l3cVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    l3c l3cVar6 = j3aVar.J;
                    if (i8 < l3cVar6.b) {
                        if (!linkedHashSet.contains(l3cVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            P4(j3aVar);
            return true;
        }
        j2(j3aVar);
        l3c l3cVar7 = j3aVar.J;
        if (l3cVar7 != null && p >= 0 && q >= p && q < l3cVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    l3c l3cVar8 = j3aVar.J;
                    if (i10 < l3cVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = l3cVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            l3aVar.invalidate();
            j3aVar.v();
        }
        this.w4 = p;
        return true;
    }

    public final void n4(int i) {
        View K4 = K4(i);
        if (K4 instanceof w3a) {
            ((w3a) K4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        tk4.g(r0, r3);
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
    public final void n5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        pz9 pz9Var = this.y3;
        nn0 I4 = I4(pz9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(I4);
        int indexOf2 = arrayList.indexOf(I4(pz9Var.s0));
        int i4 = pz9Var.r0;
        int i5 = pz9Var.u0;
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
                    gm2 gm2Var = new gm2((byte) 3);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    i0a.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, gm2Var, false, 0, hashMap);
                    gm2Var.c(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        z0a.a(E2(i2, i7), D2(i2, i7));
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
                gm2 gm2Var2 = new gm2((byte) 3);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                i0a.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, gm2Var2, false, 0, hashMap2);
                gm2Var2.c(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            tk4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean o2() {
        px9 editText;
        int length;
        int x;
        int g;
        Editable text;
        pz9 pz9Var = this.y3;
        if (pz9Var != null && pz9Var.w() && pz9Var.p0 == pz9Var.s0) {
            if (P3()) {
                int i = pz9Var.p0;
                int i2 = pz9Var.q0;
                if (i2 == pz9Var.t0) {
                    editText = Y4(i, i2);
                    if (editText != null && (x = dg9.x(pz9Var.r0, pz9Var.u0, (length = editText.length()), 0)) < (g = dg9.g(pz9Var.r0, pz9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && x < g) {
                            for (p0a p0aVar : (p0a[]) text.getSpans(x, g, p0a.class)) {
                                if (text.getSpanStart(p0aVar) >= g || text.getSpanEnd(p0aVar) <= x) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (C3()) {
                    editText = M2(pz9Var.p0);
                } else if (A3()) {
                    editText = w2(pz9Var.p0);
                } else if (K3()) {
                    editText = s4(pz9Var.p0);
                } else {
                    w3a Q4 = Q4();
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
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            nn0 nn0Var = (nn0) arrayList.get(i);
            if (!w3a.y(nn0Var.b).isEmpty()) {
                break;
            }
            if (!H3(nn0Var.b)) {
                TL_iv.PageBlock pageBlock = nn0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (ae7 ae7Var : V3(nn0Var)) {
                if (ae7Var.b() || ae7Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = nn0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = nn0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = s0a.Q;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && Z4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = nn0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void o4(int i, int i2) {
        m3a m;
        View K4 = K4(i);
        if (K4 instanceof j3a) {
            j3a j3aVar = (j3a) K4;
            if (i2 == 0) {
                j3aVar.w();
                return;
            }
            TL_iv.pageTableCell h = j3aVar.h(i2);
            if (h == null || (m = j3aVar.getGrid().m(h)) == null) {
                return;
            }
            l3c.d(h, m.a.getText());
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.V3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (cn.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new ry9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        int[] N4 = N4();
        if (N4 == null) {
            return q2(H2());
        }
        for (int i = N4[0]; i <= N4[1]; i++) {
            if (q2((nn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean q2(nn0 nn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nn0Var == null || (indexOf = (arrayList = this.w3).indexOf(nn0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        nn0 nn0Var2 = (nn0) arrayList.get(indexOf);
        if (nn0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = nn0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !G3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !r2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((nn0) arrayList.get(indexOf - 1)).c < nn0Var2.c) {
            return false;
        }
        return t3(indexOf);
    }

    public final boolean q3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = V3((nn0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((ae7) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void q4(px9 px9Var) {
        if (px9Var == null) {
            return;
        }
        px9Var.g2 = this.u3;
        px9Var.setInlineButtonContext(this.q3);
        px9Var.setInlineButtonClickListener(new bz9(this));
    }

    public final boolean r2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && I3(((nn0) arrayList.get(i)).b) && ((nn0) arrayList.get(i - 1)).c >= 1;
    }

    public final void r3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof w3a) {
                w3a w3aVar = (w3a) childAt;
                w3aVar.f.m();
                w3aVar.h.m();
            } else if (childAt instanceof j3a) {
                j3a j3aVar = (j3a) childAt;
                l3a l3aVar = j3aVar.w;
                j3aVar.r.m();
                for (int i2 = 0; i2 < l3aVar.getChildCount(); i2++) {
                    View childAt2 = l3aVar.getChildAt(i2);
                    if (childAt2 instanceof m3a) {
                        ((m3a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ww9) {
                ((ww9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof dx9) {
                ((dx9) childAt).getEditText().m();
            }
        }
    }

    public final int r4(int i) {
        Layout layout;
        View K4 = K4(i);
        if (!(K4 instanceof w3a) || (layout = ((w3a) K4).getEditText().getLayout()) == null) {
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
            if (t2((nn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void s3(boolean z) {
        pz9 pz9Var = this.y3;
        if (pz9Var != null) {
            if (z) {
                pz9Var.e(false);
            } else {
                cn.r(pz9Var.m0);
                pz9Var.t();
            }
        }
        if (z) {
            Z2();
        } else {
            r3();
        }
    }

    public final px9 s4(int i) {
        View K4 = K4(i);
        if (K4 instanceof w3a) {
            return ((w3a) K4).getAuthorEditText();
        }
        return null;
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.u3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.c4 = z;
    }

    public void setFileRefParentObject(fi7 fi7Var) {
        this.t3 = fi7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        a3(arrayList, g1a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((nn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2(nn0 nn0Var) {
        ArrayList arrayList;
        int indexOf;
        return nn0Var != null && (indexOf = (arrayList = this.w3).indexOf(nn0Var)) >= 0 && nn0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((nn0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean t3(int i) {
        return ((nn0) this.w3.get(i)).c + 1 <= pq7.v1(this.q3).r4.p0.f() + (-6);
    }

    public final boolean u2() {
        py9 py9Var = this.U3;
        if (py9Var != null) {
            return py9Var.e || !py9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean u3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nn0 nn0Var = (nn0) arrayList.get(i);
                if (z) {
                    if (nn0Var.c > 0) {
                        x2(i);
                        return true;
                    }
                } else if (nn0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || r2(i)) && t3(i)) {
                        nn0 nn0Var2 = i > 0 ? (nn0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            nn0Var.c = nn0Var2.c;
                            nn0Var.d = nn0Var2.d > 0 ? 1 : 0;
                            nn0Var.e = false;
                            nn0Var.f = false;
                            return true;
                        }
                        nn0Var.c = 1;
                        if (nn0Var2 != null && nn0Var2.d > 0) {
                            i2 = 1;
                        }
                        nn0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((nn0) arrayList.get(i - 1)).c >= nn0Var.c)) && t3(i)) {
                    nn0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void v2(nn0 nn0Var, ae7 ae7Var) {
        zz9 zz9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (ae7Var != null) {
            e1a e1aVar = (e1a) identityHashMap2.remove(ae7Var);
            if (e1aVar != null) {
                e1aVar.b();
            }
            a1a a1aVar = (a1a) identityHashMap.remove(ae7Var);
            if (a1aVar != null) {
                a1aVar.a();
            }
            py9 py9Var = this.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            z4(nn0Var, ae7Var);
            py9 py9Var2 = this.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            zz9Var.onContentChanged();
            return;
        }
        for (ae7 ae7Var2 : V3(nn0Var)) {
            e1a e1aVar2 = (e1a) identityHashMap2.remove(ae7Var2);
            if (e1aVar2 != null) {
                e1aVar2.b();
            }
            a1a a1aVar2 = (a1a) identityHashMap.remove(ae7Var2);
            if (a1aVar2 != null) {
                a1aVar2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0) {
            py9 py9Var3 = this.U3;
            if (py9Var3 != null) {
                py9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            py9 py9Var4 = this.U3;
            if (py9Var4 != null) {
                py9Var4.h();
            }
        }
        zz9Var.onContentChanged();
    }

    public final void v3(boolean z) {
        nn0 H2;
        int[] N4 = N4();
        if (N4 != null) {
            int i = N4[0];
            int i2 = N4[1];
            if (i != i2) {
                v4(i, i2, z);
                return;
            }
            H2 = (nn0) this.w3.get(i);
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
            ArrayList arrayList = this.w3;
            if (i2 < arrayList.size()) {
                py9 py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.d();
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
                    nn0 nn0Var = (nn0) arrayList.get(i);
                    if (nn0Var.c >= 1 && (i == 0 || ((nn0) arrayList.get(i - 1)).c < nn0Var.c)) {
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
                    if (findFocus() instanceof px9) {
                        b2();
                    } else {
                        this.j3.O(false);
                    }
                    py9 py9Var2 = this.U3;
                    if (py9Var2 != null) {
                        py9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final px9 w2(int i) {
        KeyEvent.Callback K4 = K4(i);
        if (K4 instanceof ww9) {
            return ((ww9) K4).getCaptionEditText();
        }
        return null;
    }

    public final void w3(nn0 nn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = nn0Var.k;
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
                nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                nn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    nn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = a3a.b;
                htc M = htc.M(a3a.class);
                M.H = nn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(nn0Var2);
            }
        }
    }

    public final void w4(nn0 nn0Var) {
        View K1 = K1(nn0Var);
        if (K1 instanceof y0a) {
            y0a y0aVar = (y0a) K1;
            ArrayList arrayList = y0aVar.H;
            if (y0aVar.a != null) {
                y0aVar.p();
                if (y0aVar.d0 >= arrayList.size()) {
                    y0aVar.d0 = Math.max(0, arrayList.size() - 1);
                }
                y0aVar.q(false);
                y0aVar.requestLayout();
                y0aVar.invalidate();
            }
        }
    }

    public final void x2(int i) {
        nn0 nn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        nn0 nn0Var2 = (nn0) arrayList.get(i);
        int i3 = nn0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        nn0Var2.c = i4;
        if (i4 == 0) {
            nn0Var2.d = 0;
            nn0Var2.e = false;
            nn0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (nn0Var = (nn0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                nn0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x3() {
        py9 py9Var;
        py9 py9Var2 = this.U3;
        if (py9Var2 != null) {
            py9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        nn0 nn0Var = new nn0(pageblockdetails, 0, 0);
        nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        nn0 nn0Var3 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        nn0Var3.i = true;
        nn0 U2 = U2();
        ArrayList arrayList = this.w3;
        int indexOf = U2 != null ? arrayList.indexOf(U2) : -1;
        if (U2 != null) {
            TL_iv.PageBlock pageBlock = U2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && U2.g == null && !U2.i && w3a.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, nn0Var3);
                arrayList.add(indexOf, nn0Var2);
                arrayList.add(indexOf, nn0Var);
                this.j3.O(false);
                py9Var = this.U3;
                if (py9Var != null) {
                    py9Var.h();
                }
                post(new wy9(this, nn0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, nn0Var3);
        arrayList.add(indexOf, nn0Var2);
        arrayList.add(indexOf, nn0Var);
        this.j3.O(false);
        py9Var = this.U3;
        if (py9Var != null) {
        }
        post(new wy9(this, nn0Var, (byte) 19));
    }

    public final void x4() {
        post(new ib2(this, (byte) 3));
    }

    public final w3a y2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof w3a) {
            return (w3a) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3(nn0 nn0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = nn0Var.k;
        nn0 U2 = U2();
        if (U2 == null) {
            U2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = U2 != null ? arrayList2.indexOf(U2) : -1;
        if (indexOf3 < 0 || !(U2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = zw9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) U2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.x3.put(Long.valueOf(a), richText);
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
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && U2.g == null && w3a.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, nn0Var);
                this.n4 = nn0Var;
                indexOf = arrayList2.indexOf(nn0Var);
                if (indexOf < arrayList2.size() - 1 || I3(((nn0) arrayList2.get(indexOf + 1)).b)) {
                    nn0 nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        nn0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, nn0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(nn0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || I3(((nn0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new wy9(this, (nn0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, nn0Var);
        } else {
            arrayList2.add(nn0Var);
        }
        this.n4 = nn0Var;
        indexOf = arrayList2.indexOf(nn0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        nn0 nn0Var22 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, nn0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(nn0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void y4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            nn0 nn0Var = (nn0) arrayList.get(max);
            if (nn0Var.c > 0) {
                View K1 = K1(nn0Var);
                if (K1 instanceof w3a) {
                    ((w3a) K1).F();
                }
            }
        }
    }

    public final void z2() {
        K2();
        this.v3 = null;
        this.m4 = null;
        this.n4 = null;
        this.U3 = new py9(this.z4);
        J4();
        this.U3.j();
        zz9 zz9Var = this.s3;
        if (zz9Var != null) {
            zz9Var.Y();
        }
    }

    public final void z4(nn0 nn0Var, ae7 ae7Var) {
        if (nn0Var == null) {
            return;
        }
        if (!F3(nn0Var.b)) {
            A4(nn0Var);
            return;
        }
        ArrayList k3 = k3(nn0Var.b);
        ArrayList arrayList = nn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ae7Var) : -1;
        if (indexOf >= 0) {
            nn0Var.h.remove(indexOf);
            if (k3 != null && indexOf < k3.size()) {
                k3.remove(indexOf);
            }
        }
        if (nn0Var.h.isEmpty()) {
            A4(nn0Var);
            return;
        }
        int size = nn0Var.h.size();
        suc sucVar = this.j3;
        if (size != 1) {
            sucVar.O(true);
            w4(nn0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = nn0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) k3.get(0);
        nn0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        nn0Var.g = (ae7) nn0Var.h.get(0);
        nn0Var.h = null;
        sucVar.O(true);
        w4(nn0Var);
    }
}
