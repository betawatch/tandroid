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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dp9 extends fhc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public b92 G3;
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
    public rn9 R3;
    public int S3;
    public tm9 T3;
    public final d92 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public kl0 a4;
    public boolean b4;
    public final vo9 c4;
    public final co9 d4;
    public final wo9 e4;
    public final xo9 f4;
    public final yo9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public kl0 j4;
    public kl0 k4;
    public final zo9 l4;
    public final jo9 m4;
    public final int n3;
    public final ko9 n4;
    public final hvb o3;
    public final lo9 o4;
    public final bp9 p3;
    public final mo9 p4;
    public e97 q3;
    public ls9 q4;
    public boolean r3;
    public ny5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final do9 u4;
    public final ro9 v3;
    public final no9 v4;
    public final xtb w3;
    public final ct8 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public ph9 y4;
    public int z3;
    public int z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dp9(Context context, int i, hvb hvbVar, bp9 bp9Var) {
        super(context, i, 0, false, new zo8(r2, (byte) 14), new pl9(r2, r12), null, hvbVar);
        byte b = 3;
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new d92(this, b);
        this.Z3 = true;
        this.c4 = new vo9(this);
        this.d4 = new co9(this);
        this.e4 = new wo9(this);
        this.f4 = new xo9(this);
        this.g4 = new yo9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new zo9(this);
        this.m4 = new jo9(this);
        this.n4 = new ko9(this);
        this.o4 = new lo9(this);
        this.p4 = new mo9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new do9(this);
        this.v4 = new no9(this);
        ct8 ct8Var = new ct8(this, (byte) 8);
        this.w4 = ct8Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        dp9[] dp9VarArr = {this};
        this.n3 = i;
        this.o3 = hvbVar;
        this.p3 = bp9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        K1(new zo8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        F1(true);
        ro9 ro9Var = new ro9(this, bp9Var);
        this.v3 = ro9Var;
        ro9Var.Q(this);
        ro9Var.z0 = this.f3;
        xtb m = ro9Var.m(context);
        this.w3 = m;
        pl.D2(m);
        ro9Var.D = new to9(this, bp9Var);
        j(new ck1(this, bp9Var, (byte) 11));
        this.R3 = new rn9(ct8Var);
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || G3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !zs9.y(pageBlock).isEmpty()) ? false : true;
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

    public static boolean H3(kl0 kl0Var) {
        return kl0Var != null && !kl0Var.i && !z3(kl0Var) && (kl0Var.b instanceof TL_iv.pageBlockParagraph) && kl0Var.c == 0 && kl0Var.d == 0 && !kl0Var.e && kl0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void L2(kl0 kl0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            y47 y47Var = kl0Var.g;
            if (y47Var == null || !y47Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = kl0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    kl0Var.b.caption.text = new TL_iv.textEmpty();
                    kl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(kl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            y47 y47Var2 = kl0Var.g;
            if (y47Var2 == null || !y47Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = kl0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    kl0Var.b.caption.text = new TL_iv.textEmpty();
                    kl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(kl0Var.b);
                return;
            }
            return;
        }
        boolean D3 = D3(pageBlock);
        TL_iv.PageBlock pageBlock4 = kl0Var.b;
        if (D3) {
            ArrayList i3 = i3(pageBlock4);
            List T3 = T3(kl0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; i3 != null && i < i3.size() && i < T3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) i3.get(i);
                if (((y47) T3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        zl9.d(pageBlock5);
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
            if (kl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = kl0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = kl0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            zl9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            y47 y47Var3 = kl0Var.g;
            if (y47Var3 == null || !y47Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = kl0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    kl0Var.b.caption.text = new TL_iv.textEmpty();
                    kl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(kl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            y47 y47Var4 = kl0Var.g;
            if (y47Var4 != null && (document = y47Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (y47Var4 == null || !y47Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = kl0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                zl9.d(pageBlock7);
                arrayList.add(kl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = up9.N;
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
            arrayList.add(kl0Var.b);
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
                            kqb.c(pagetablecell, "");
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
                    arrayList.add(new kl0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        U1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        kl0 kl0Var = new kl0(pageBlock, i, i2);
                        kl0Var.e = z2;
                        kl0Var.f = z3;
                        arrayList.add(kl0Var);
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

    public static TL_iv.PageBlock P3(kl0 kl0Var, y47 y47Var) {
        boolean D3 = D3(kl0Var.b);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (!D3) {
            return pageBlock;
        }
        ArrayList i3 = i3(pageBlock);
        ArrayList arrayList = kl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(y47Var) : -1;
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
    public static void Q3(dp9[] dp9VarArr, ArrayList arrayList, ahc ahcVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        dp9 dp9Var = dp9VarArr[0];
        if (dp9Var != null) {
            ArrayList arrayList3 = dp9Var.t3;
            dp9Var.b2();
            ArrayList arrayList4 = dp9Var.x4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                kl0 kl0Var = (kl0) arrayList3.get(i4);
                boolean z3 = kl0Var.i;
                ArrayList arrayList5 = kl0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new x01((byte) 1));
                    }
                    if (kl0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            kl0 kl0Var2 = null;
            while (i8 < arrayList3.size()) {
                kl0 kl0Var3 = (kl0) arrayList3.get(i8);
                boolean z5 = kl0Var3.i;
                ArrayList arrayList7 = kl0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        tg4.w(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                ahcVar.L();
                                i9 = 0;
                            }
                            int i12 = im9.b;
                            rfc L = rfc.L(im9.class);
                            L.H = kl0Var3;
                            arrayList.add(L);
                            arrayList4.add(kl0Var3);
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
                    if (z3(kl0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) kl0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    ahcVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                ahcVar.M();
                                i9 = i;
                            }
                            mo9 mo9Var = dp9Var.p4;
                            int i14 = gm9.b;
                            rfc L2 = rfc.L(gm9.class);
                            L2.H = kl0Var3;
                            L2.I = mo9Var;
                            arrayList.add(L2);
                            arrayList4.add(kl0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(kl0Var3);
                    } else if (i13 == 0) {
                        if (kl0Var2 != null) {
                            ArrayList arrayList8 = kl0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || dp9Var.u3.containsKey(l)) {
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
                        if (kl0Var2 != null) {
                            dp9Var.u3(kl0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                ahcVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            ahcVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = kl0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            co9 co9Var = dp9Var.d4;
                            int i17 = km9.b;
                            rfc L3 = rfc.L(km9.class);
                            L3.H = kl0Var3;
                            L3.I = co9Var;
                            arrayList.add(L3);
                        } else if (F3(pageBlock)) {
                            wo9 wo9Var = dp9Var.e4;
                            int i18 = zp9.b;
                            rfc L4 = rfc.L(zp9.class);
                            L4.d = (int) kl0Var3.a;
                            L4.H = kl0Var3;
                            L4.I = wo9Var;
                            arrayList.add(L4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = kl0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                xo9 xo9Var = dp9Var.f4;
                                int i19 = nl9.b;
                                rfc L5 = rfc.L(nl9.class);
                                L5.H = kl0Var3;
                                L5.I = xo9Var;
                                arrayList.add(L5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                yo9 yo9Var = dp9Var.g4;
                                int i20 = mm9.b;
                                rfc L6 = rfc.L(mm9.class);
                                L6.H = kl0Var3;
                                L6.I = yo9Var;
                                arrayList.add(L6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                zo9 zo9Var = dp9Var.l4;
                                int i21 = tp9.b;
                                rfc L7 = rfc.L(tp9.class);
                                L7.H = kl0Var3;
                                L7.I = zo9Var;
                                arrayList.add(L7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                jo9 jo9Var = dp9Var.m4;
                                int i22 = vp9.b;
                                rfc L8 = rfc.L(vp9.class);
                                L8.H = kl0Var3;
                                L8.I = jo9Var;
                                arrayList.add(L8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                lo9 lo9Var = dp9Var.o4;
                                int i23 = js9.b;
                                rfc L9 = rfc.L(js9.class);
                                L9.H = kl0Var3;
                                L9.I = lo9Var;
                                arrayList.add(L9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                vo9 vo9Var = dp9Var.c4;
                                int i24 = vl9.b;
                                rfc L10 = rfc.L(vl9.class);
                                L10.H = kl0Var3;
                                L10.I = vo9Var;
                                arrayList.add(L10);
                            } else {
                                kl0Var3.p = i8 == 0;
                                kl0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (kl0Var3.b instanceof TL_iv.pageBlockParagraph) && (((kl0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        no9 no9Var = dp9Var.v4;
                                        int i25 = xs9.b;
                                        rfc L11 = rfc.L(xs9.class);
                                        L11.H = kl0Var3;
                                        L11.I = no9Var;
                                        L11.s = z2;
                                        arrayList.add(L11);
                                        arrayList4.add(kl0Var3);
                                        kl0Var2 = kl0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                no9 no9Var2 = dp9Var.v4;
                                int i252 = xs9.b;
                                rfc L112 = rfc.L(xs9.class);
                                L112.H = kl0Var3;
                                L112.I = no9Var2;
                                L112.s = z2;
                                arrayList.add(L112);
                                arrayList4.add(kl0Var3);
                                kl0Var2 = kl0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(kl0Var3);
                        kl0Var2 = kl0Var3;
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
                ahcVar.L();
            }
            if (kl0Var2 != null) {
                dp9Var.u3(kl0Var2, A4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                kl0 kl0Var4 = (kl0) arrayList4.get(i27);
                kl0Var4.n = false;
                kl0Var4.o = false;
                kl0Var4.l = 0;
                kl0Var4.m = 0;
                int size2 = kl0Var4.k.size();
                if (size2 != 0) {
                    kl0 kl0Var5 = i27 > 0 ? (kl0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    kl0 kl0Var6 = i28 < arrayList4.size() ? (kl0) arrayList4.get(i28) : null;
                    kl0Var4.l = size2 - s4(kl0Var4, kl0Var5);
                    int s4 = size2 - s4(kl0Var4, kl0Var6);
                    kl0Var4.m = s4;
                    kl0Var4.n = kl0Var4.l > 0 ? i26 : 0;
                    kl0Var4.o = s4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List T3(kl0 kl0Var) {
        if (kl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (D3(kl0Var.b)) {
            ArrayList arrayList = kl0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        y47 y47Var = kl0Var.g;
        return y47Var != null ? Collections.singletonList(y47Var) : Collections.EMPTY_LIST;
    }

    public static void U1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        kl0 kl0Var = new kl0(pageblockparagraph, i, i2);
        kl0Var.e = z;
        kl0Var.f = z2;
        arrayList.add(kl0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static tm9 U3(View view) {
        if (view instanceof zs9) {
            return ((zs9) view).getEditText();
        }
        if (view instanceof am9) {
            return ((am9) view).getCaptionEditText();
        }
        if (view instanceof hm9) {
            return ((hm9) view).getEditText();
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

    public static ls9 W2(tm9 tm9Var) {
        for (ViewParent parent = tm9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ls9) {
                return (ls9) parent;
            }
        }
        return null;
    }

    public static y47 W3(ws6 ws6Var, String str) {
        y47 y47Var = new y47();
        y47Var.b = ws6Var.b;
        y47Var.e = str;
        y47Var.j = ws6Var.F;
        y47Var.k = ws6Var.G;
        String str2 = ws6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        y47Var.l = z ? 0 : ws6Var.J;
        y47Var.m = z ? 0 : ws6Var.K;
        y47Var.a = (byte) 1;
        y47Var.f = 0.0f;
        return y47Var;
    }

    public static boolean X4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(bt9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!kqb.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                    arrayList.add(new kl0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    Y2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new kl0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    kl0 kl0Var = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    kl0Var.i = true;
                    arrayList.add(kl0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = dm9.a();
                    Y2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((kl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new kl0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout Y4(ls9 ls9Var, boolean z) {
        os9 m;
        kqb model = ls9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : ls9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (kqb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = ls9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return ls9Var;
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

    public static int[] k5(ls9 ls9Var) {
        kqb kqbVar = ls9Var.G;
        for (int size = kqbVar != null ? kqbVar.g.size() : 0; size >= 0; size--) {
            tm9 n = ls9Var.n(size);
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

    public static boolean n4(tm9 tm9Var, float f, float f2) {
        if (tm9Var != null && tm9Var.getVisibility() == 0) {
            tm9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= tm9Var.getWidth() && f4 <= tm9Var.getHeight()) {
                int offsetForPosition = tm9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                tm9Var.Q();
                tm9Var.setSelection(Math.max(0, Math.min(offsetForPosition, tm9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int r4(int i, kl0 kl0Var, boolean z) {
        if (kl0Var == null) {
            return pl.M(2.0f);
        }
        return io9.y(16.0f, Math.max(0, i - (kl0Var.k.size() - (z ? kl0Var.l : kl0Var.m))), pl.M(2.0f));
    }

    public static int s4(kl0 kl0Var, kl0 kl0Var2) {
        ArrayList arrayList = kl0Var.k;
        int i = 0;
        if (kl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = kl0Var2.k;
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
            if (childAt instanceof zs9) {
                ((zs9) childAt).setLocked(z);
            } else if (childAt instanceof ls9) {
                ((ls9) childAt).setLocked(z);
            } else if (childAt instanceof am9) {
                ((am9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof hm9) {
                ((hm9) childAt).setLocked(z);
            } else if (childAt instanceof lm9) {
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

    public static boolean z3(kl0 kl0Var) {
        return kl0Var != null && (kl0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public final ArrayList A2() {
        TLRPC.Document document;
        y47 y47Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            kl0 kl0Var = (kl0) arrayList2.get(i);
            if ((kl0Var.b instanceof TL_iv.pageBlockDocument) && (y47Var = kl0Var.g) != null && y47Var.b() && (document2 = kl0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) kl0Var.b).document_id = document2.id;
            }
            for (y47 y47Var2 : T3(kl0Var)) {
                if (y47Var2.b() && (document = y47Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(y47Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean A3() {
        int i;
        ro9 ro9Var = this.v3;
        return ro9Var != null && ro9Var.w() && (i = ro9Var.p0) == ro9Var.s0 && z3(G4(i));
    }

    public final void A4(String str) {
        ro9 ro9Var = this.v3;
        Y1(ro9Var.p0, ro9Var.r0, ro9Var.s0, ro9Var.u0, str.split("\n", -1));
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
            for (y47 y47Var : T3((kl0) arrayList2.get(i))) {
                if (y47Var.b() && (document = y47Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(y47Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final y47 B4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document U2 = U2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (U2 != null) {
                y47 y47Var = new y47();
                y47Var.c = true;
                y47Var.a = (byte) 2;
                y47Var.h = U2;
                y47Var.i = U2;
                return y47Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document U22 = U2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (U22 != null) {
                y47 y47Var2 = new y47();
                y47Var2.d = true;
                y47Var2.a = (byte) 2;
                y47Var2.h = U22;
                return y47Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document U23 = U2(pageblockvideo.video_id);
                if (U23 != null) {
                    y47 y47Var3 = new y47();
                    y47Var3.b = true;
                    y47Var3.a = (byte) 2;
                    y47Var3.h = U23;
                    y47Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < U23.attributes.size(); i++) {
                        if (U23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) U23.attributes.get(i);
                            y47Var3.j = tL_documentAttributeVideo.w;
                            y47Var3.k = tL_documentAttributeVideo.h;
                            return y47Var3;
                        }
                    }
                    return y47Var3;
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
                            for (y47 y47Var4 : T3((kl0) this.t3.get(i2))) {
                                if (y47Var4 != null && (photo = y47Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = bq9.a;
                            synchronized (bq9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) bq9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    y47 y47Var5 = new y47();
                    y47Var5.a = (byte) 2;
                    y47Var5.g = photo;
                    y47Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), false, null, false);
                    if (x != null) {
                        y47Var5.j = x.w;
                        y47Var5.k = x.h;
                    }
                    return y47Var5;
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
            for (y47 y47Var : T3((kl0) arrayList2.get(i))) {
                if (y47Var.b() && (photo = y47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(y47Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void C4(kl0 kl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 == null || kl0Var == null || (pageBlock = kl0Var.b) == null) {
            return;
        }
        boolean D3 = D3(pageBlock);
        TL_iv.PageBlock pageBlock2 = kl0Var.b;
        if (!D3) {
            y47 B4 = B4(pageBlock2);
            if (B4 != null) {
                kl0Var.g = B4;
                return;
            }
            return;
        }
        ArrayList i3 = i3(pageBlock2);
        kl0Var.h = new ArrayList();
        if (i3 != null) {
            for (int i = 0; i < i3.size(); i++) {
                y47 B42 = B4((TL_iv.PageBlock) i3.get(i));
                ArrayList arrayList = kl0Var.h;
                if (B42 == null) {
                    B42 = new y47();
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
            for (y47 y47Var : T3((kl0) arrayList2.get(i))) {
                if (y47Var.b() && (photo = y47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(y47Var.g);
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
            kl0 kl0Var = (kl0) obj;
            boolean D3 = D3(kl0Var.b);
            TL_iv.PageBlock pageBlock = kl0Var.b;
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
                        y47 B4 = B4(pageBlock2);
                        if (B4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(B4);
                        }
                    }
                    i3.clear();
                    i3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    kl0Var.h = arrayList4;
                    arrayList2.add(kl0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                y47 B42 = B4(pageBlock);
                if (B42 != null) {
                    kl0Var.g = B42;
                    arrayList2.add(kl0Var);
                }
            } else {
                arrayList2.add(kl0Var);
            }
        }
        return arrayList2;
    }

    public final void E2() {
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = iq9.g(arrayList);
        I2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        Y2(arrayList, iq9.b(g), hashMap);
        this.g3.O(false);
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.onContentChanged();
            bp9Var.E();
        }
    }

    public final void E4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.f3.m(i);
            if (m instanceof zs9) {
                zs9 zs9Var = (zs9) m;
                tm9 authorEditText = (i2 == 1 && zs9Var.l()) ? zs9Var.getAuthorEditText() : zs9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof ls9)) {
                if (m instanceof am9) {
                    tm9 captionEditText = ((am9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            ls9 ls9Var = (ls9) m;
            tm9 n = ls9Var.n(i2);
            if (n == null) {
                n = ls9Var.n(0);
            }
            if (n != null) {
                n.Q();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final kl0 F2() {
        int i;
        kl0 G4;
        kl0 S2 = S2();
        if (S2 != null) {
            return S2;
        }
        ro9 ro9Var = this.v3;
        if (ro9Var == null || (i = ro9Var.p0) < 0 || (G4 = G4(i)) == null) {
            return null;
        }
        return G4;
    }

    public final void F4() {
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ql9) {
                ql9 ql9Var = (ql9) childAt;
                ql9Var.b.a(ql9Var.a, new pl9(ql9Var, b));
            }
        }
        invalidate();
    }

    public final void G2() {
        ArrayList arrayList;
        ro9 ro9Var = this.v3;
        int i = ro9Var.p0;
        int i2 = ro9Var.r0;
        int i3 = ro9Var.s0;
        if (Y1(i, i2, i3, ro9Var.u0, new String[]{""})) {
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
            kl0 kl0Var = (kl0) arrayList3.get(max);
            if (kl0Var.t == 0 && arrayList.indexOf(kl0Var) >= 0) {
                arrayList2.add(kl0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new kl0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.u3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((kl0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        z2();
        Y3();
        z4();
        ro9Var.e(false);
        this.g3.O(false);
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        post(new yn9(this, (kl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final kl0 G4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.x4;
        if (i < arrayList.size()) {
            return (kl0) arrayList.get(i);
        }
        return null;
    }

    public final boolean H2() {
        ro9 ro9Var = this.v3;
        if (ro9Var != null && ro9Var.w()) {
            ro9Var.e(false);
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
        arrayList.add(new kl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new kl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void I2() {
        ro9 ro9Var = this.v3;
        if (ro9Var != null) {
            ro9Var.e(true);
        }
        O2();
        p3();
        IdentityHashMap identityHashMap = this.h4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((gq9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((cq9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean I3() {
        int i;
        kl0 G4;
        ro9 ro9Var = this.v3;
        return ro9Var != null && ro9Var.w() && (i = ro9Var.p0) == ro9Var.s0 && i >= 0 && i < this.x4.size() && ro9Var.q0 == 1 && ro9Var.t0 == 1 && (G4 = G4(i)) != null && zs9.n(G4.b);
    }

    public final View I4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override // fhc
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
            if (z3((kl0) arrayList.get(i3))) {
                i2++;
            } else if (((kl0) arrayList.get(i3)).i) {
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
                    kl0 kl0Var = (kl0) arrayList.get(i);
                    if (!kl0Var.i && !z3(kl0Var)) {
                        if (!kl0Var.k.isEmpty() || zs9.n(kl0Var.b)) {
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
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w()) {
            kl0 S2 = S2();
            int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(G4(ro9Var.p0));
        int indexOf3 = arrayList.indexOf(G4(ro9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final tm9 K2(int i) {
        if (!z3(G4(i))) {
            return null;
        }
        View I4 = I4(i);
        if (I4 instanceof hm9) {
            return ((hm9) I4).getEditText();
        }
        return null;
    }

    public final boolean K3() {
        ro9 ro9Var = this.v3;
        if (ro9Var != null && ro9Var.w()) {
            int i = ro9Var.p0;
            int i2 = ro9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    kl0 G4 = G4(i);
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
        ro9 ro9Var = this.v3;
        if (ro9Var != null && ro9Var.w()) {
            if (N3()) {
                int i = ro9Var.p0;
                int i2 = ro9Var.q0;
                int i3 = ro9Var.t0;
                int i4 = ro9Var.r0;
                int i5 = ro9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    tm9 W4 = W4(i, i6);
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
                tm9 K2 = K2(ro9Var.p0);
                if (K2 != null && Math.max(0, Math.min(Math.min(ro9Var.r0, ro9Var.u0), K2.length())) < Math.max(0, Math.min(Math.max(ro9Var.r0, ro9Var.u0), K2.length()))) {
                    return true;
                }
            } else if (y3()) {
                tm9 u2 = u2(ro9Var.p0);
                if (u2 != null) {
                    int i9 = ro9Var.r0;
                    int i10 = ro9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), u2.length())) < Math.max(0, Math.min(Math.max(i9, i10), u2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean I3 = I3();
                int i11 = ro9Var.p0;
                if (I3) {
                    tm9 q4 = q4(i11);
                    if (q4 != null) {
                        int i12 = ro9Var.r0;
                        int i13 = ro9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), q4.length())) < Math.max(0, Math.min(Math.max(i12, i13), q4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = ro9Var.s0;
                    int i15 = ro9Var.r0;
                    int i16 = ro9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.x4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            kl0 G4 = G4(i17);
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

    @Override // fhc
    public final void L1() {
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.l();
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
            tm9 K2 = K2(i2);
            return (K2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), K2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), K2.length()))) || (K2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!I3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                kl0 G4 = G4(i6);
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
                            zs9 w2 = w2(i6);
                            if (w2 != null ? (w2.getStyleDelegate().c(max3, max4) & i) != 0 : bt9.i(max3, max4, i, zs9.z(G4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        tm9 q4 = q4(i2);
        if (q4 == null || (w = io9.w(i3, i5, (length = q4.length()), 0)) >= (g = io9.g(i3, i5, length, 0)) || (q4.c(w, g) & i) == 0) {
        }
    }

    public final int[] L4() {
        ro9 ro9Var = this.v3;
        if (ro9Var == null) {
            return null;
        }
        int i = ro9Var.p0;
        int i2 = ro9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        kl0 G4 = G4(i);
        kl0 G42 = G4(i2);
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

    @Override // fhc
    public final void M1() {
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.z();
        }
        F4();
    }

    public final boolean M3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            tm9 W4 = W4(i2, i7);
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

    public final void M4(tm9 tm9Var) {
        tm9Var.d2 = this.r3;
        tm9Var.E(new b92(this, (byte) 4));
    }

    @Override // fhc
    public final void N1(ue9 ue9Var) {
        bp9 bp9Var = this.p3;
        if (bp9Var == null || ue9Var == null) {
            return;
        }
        View view = ue9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.b4 = bp9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean N3() {
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w()) {
            return false;
        }
        int i = ro9Var.p0;
        int i2 = ro9Var.s0;
        kl0 G4 = G4(i);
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
    public final void N4(ls9 ls9Var) {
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
        ny5 ny5Var;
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
        final ls9 ls9Var2 = ls9Var;
        final kqb model = ls9Var2.getModel();
        LinkedHashSet linkedHashSet = ls9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = ls9Var2.getSelectedCells();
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
                    int o = kqb.o(pagetablecell);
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
                        if (kqb.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= kh7.s1(this.n3).n4.m0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                ny5Var = this.r4;
                                                i8 = i;
                                                if (ny5Var != null) {
                                                    this.r4 = null;
                                                    ny5Var.v();
                                                }
                                                M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout Y42 = Y4(ls9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                Y42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                                                    Y4 = Y42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    Y4 = Y4(ls9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final ny5 C = this.p3.C(Y4);
                                                C.s = (short) 0;
                                                C.t = false;
                                                C.q0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(pl.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                tg4.v(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = lvb.y6;
                                                hvb hvbVar = this.o3;
                                                jwb.X(textView, i33, hvbVar);
                                                linearLayout.addView(textView, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, j0f.r(-2, -2, 17));
                                                jn9 jn9Var = new jn9(R.drawable.iv_align_horiz_left, hvbVar, getContext());
                                                jn9Var.e = (byte) 4;
                                                jn9Var.updateColors();
                                                jn9Var.b();
                                                int i34 = lvb.G8;
                                                jn9Var.c(i34);
                                                linearLayout2.addView(jn9Var, j0f.o(32, 32));
                                                jn9 jn9Var2 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar, getContext());
                                                jn9Var2.e = (byte) 4;
                                                jn9Var2.updateColors();
                                                jn9Var2.b();
                                                jn9Var2.c(i34);
                                                linearLayout2.addView(jn9Var2, j0f.o(32, 32));
                                                jn9 jn9Var3 = new jn9(R.drawable.iv_align_horiz_right, hvbVar, getContext());
                                                jn9Var3.e = (byte) 4;
                                                jn9Var3.updateColors();
                                                jn9Var3.b();
                                                jn9Var3.c(i34);
                                                final jn9[] jn9VarArr = {jn9Var, jn9Var2, jn9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(jn9Var3, j0f.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), j0f.o(8, 0));
                                                jn9 jn9Var4 = new jn9(R.drawable.iv_align_vert_top, hvbVar, getContext());
                                                jn9Var4.e = (byte) 4;
                                                jn9Var4.updateColors();
                                                jn9Var4.b();
                                                jn9Var4.c(i34);
                                                linearLayout2.addView(jn9Var4, j0f.o(32, 32));
                                                jn9 jn9Var5 = new jn9(R.drawable.iv_align_vert_middle, hvbVar, getContext());
                                                jn9Var5.e = (byte) 4;
                                                jn9Var5.updateColors();
                                                jn9Var5.b();
                                                jn9Var5.c(i34);
                                                linearLayout2.addView(jn9Var5, j0f.o(32, 32));
                                                jn9 jn9Var6 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar, getContext());
                                                jn9Var6.e = (byte) 4;
                                                jn9Var6.updateColors();
                                                jn9Var6.b();
                                                jn9Var6.c(i34);
                                                final jn9[] jn9VarArr2 = {jn9Var4, jn9Var5, jn9Var6};
                                                linearLayout2.addView(jn9Var6, j0f.o(32, 32));
                                                C.q(linearLayout);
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
                                                    jn9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    jn9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    jn9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: vn9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            jn9[] jn9VarArr3 = jn9VarArr;
                                                            int i37 = i16;
                                                            ls9 ls9Var3 = ls9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    ns9 ns9Var = ls9Var3.w;
                                                                    Iterator it9 = ls9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        kqb.k(pagetablecell4, i37);
                                                                        os9 m = ns9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ns9Var.invalidate();
                                                                    lo9 lo9Var = ls9Var3.F;
                                                                    if (lo9Var != null && ls9Var3.a != null) {
                                                                        lo9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        jn9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ns9 ns9Var2 = ls9Var3.w;
                                                                    Iterator it10 = ls9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        kqb.m(pagetablecell5, i37);
                                                                        os9 m2 = ns9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ns9Var2.invalidate();
                                                                    lo9 lo9Var2 = ls9Var3.F;
                                                                    if (lo9Var2 != null && ls9Var3.a != null) {
                                                                        lo9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        jn9VarArr3[i39].setSelected(i39 == i37);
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
                                                    jn9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: vn9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            jn9[] jn9VarArr3 = jn9VarArr2;
                                                            int i37 = i17;
                                                            ls9 ls9Var3 = ls9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    ns9 ns9Var = ls9Var3.w;
                                                                    Iterator it9 = ls9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        kqb.k(pagetablecell4, i37);
                                                                        os9 m = ns9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ns9Var.invalidate();
                                                                    lo9 lo9Var = ls9Var3.F;
                                                                    if (lo9Var != null && ls9Var3.a != null) {
                                                                        lo9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        jn9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ns9 ns9Var2 = ls9Var3.w;
                                                                    Iterator it10 = ls9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        kqb.m(pagetablecell5, i37);
                                                                        os9 m2 = ns9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ns9Var2.invalidate();
                                                                    lo9 lo9Var2 = ls9Var3.F;
                                                                    if (lo9Var2 != null && ls9Var3.a != null) {
                                                                        lo9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        jn9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                C.o(true);
                                                C.i0 = rt7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = ag6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = ag6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = ag6.M0(i18, str);
                                                    }
                                                    C.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        C.b(R.drawable.iv_table_merge, ag6.M0(2131753985, null), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = kqbVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        C.b(R.drawable.iv_table_unmerge, ag6.M0(2131753977, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        C.b(R.drawable.iv_table_insert_left, ag6.M0(2131753995, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        C.b(R.drawable.iv_table_insert_right, ag6.M0(2131753994, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        C.b(R.drawable.iv_table_insert_top, ag6.M0(2131753997, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        C.b(R.drawable.iv_table_insert_bottom, ag6.M0(2131753996, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b10, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = ag6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b102, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        C.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        C.b(R.drawable.iv_table_remove, ag6.M0(2131754020, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b102, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        C.b(R.drawable.iv_table_remove, ag6.M0(2131754019, str2), new Runnable(this) { // from class: wn9
                                                            public final /* synthetic */ dp9 b;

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
                                                                dp9 dp9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                dp9 dp9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = ls9Var3.I;
                                                                        if (ls9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            dp9Var = dp9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = ls9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            kqb kqbVar = ls9Var3.G;
                                                                            kqbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                dp9Var = dp9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[kqbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < kqbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[kqbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < kqbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    kqbVar.a.rows.clear();
                                                                                    kqbVar.i();
                                                                                    dp9Var = dp9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = kqbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = kqbVar.b(pagetablecell4);
                                                                                        int a2 = kqbVar.a(pagetablecell4);
                                                                                        int o2 = kqb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        dp9 dp9Var3 = dp9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < kqbVar.b; i44++) {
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
                                                                                        dp9Var2 = dp9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    dp9Var = dp9Var2;
                                                                                    kqbVar.j(identityHashMap, i38);
                                                                                    kqbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z10) {
                                                                                ls9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        dp9Var.O2();
                                                                        break;
                                                                    case 1:
                                                                        kl0 row = ls9Var3.getRow();
                                                                        dp9Var2.O2();
                                                                        if (row != null) {
                                                                            rn9 rn9Var = dp9Var2.R3;
                                                                            if (rn9Var != null) {
                                                                                rn9Var.d();
                                                                            }
                                                                            dp9Var2.y4(row);
                                                                            rn9 rn9Var2 = dp9Var2.R3;
                                                                            if (rn9Var2 != null) {
                                                                                rn9Var2.h();
                                                                            }
                                                                            bp9 bp9Var = dp9Var2.p3;
                                                                            if (bp9Var != null) {
                                                                                bp9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = ls9Var3.I;
                                                                        if (ls9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, ls9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, ls9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                kqb kqbVar2 = ls9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = kqbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = kqbVar2.a(pagetablecell6);
                                                                                        int o3 = kqb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < kqbVar2.b && i53 < kqbVar2.c) {
                                                                                                    hashSet9.add(kqbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i01(kqbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = kqb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = kqbVar2.d[i47][i48];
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
                                                                                            kqb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = kqbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            kqbVar2.i();
                                                                                            ls9Var3.x();
                                                                                            ls9Var3.w.invalidate();
                                                                                            ls9Var3.s(i45, i46);
                                                                                            ls9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (kqb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = ls9Var3.G.b(pagetablecell9);
                                                                            int a4 = ls9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (ls9Var3.G.p(pagetablecell9)) {
                                                                                ls9Var3.x();
                                                                                ls9Var3.w.invalidate();
                                                                                ls9Var3.s(b102, a4);
                                                                                ls9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 4:
                                                                        ls9Var3.h(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 5:
                                                                        ls9Var3.h(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 6:
                                                                        ls9Var3.j(true);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    case 7:
                                                                        ls9Var3.j(false);
                                                                        dp9Var2.O2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = ls9Var3.I;
                                                                        if (ls9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = ls9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            kqb kqbVar3 = ls9Var3.G;
                                                                            kqbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[kqbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < kqbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[kqbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < kqbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    kqbVar3.a.rows.clear();
                                                                                    kqbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = kqbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = kqbVar3.b(pagetablecell10);
                                                                                        int a6 = kqbVar3.a(pagetablecell10);
                                                                                        int o4 = kqb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < kqbVar3.c; i67++) {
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
                                                                                    kqbVar3.j(identityHashMap2, kqbVar3.b);
                                                                                    kqbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            ls9Var3.x();
                                                                            if (z11) {
                                                                                ls9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        dp9Var2.O2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        C.o(r9);
                                                        final byte b12 = 0;
                                                        C.h(new Runnable() { // from class: xn9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                b8[] b8VarArr = r4;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                kqb kqbVar = model;
                                                                ny5 ny5Var2 = C;
                                                                switch (b13) {
                                                                    case 0:
                                                                        ny5Var2.F0 = true;
                                                                        boolean z10 = !kqbVar.a.bordered;
                                                                        kqb kqbVar2 = ls9Var3.G;
                                                                        if (kqbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                ls9Var3.w.invalidate();
                                                                                lo9 lo9Var = ls9Var3.F;
                                                                                if (lo9Var != null && ls9Var3.a != null) {
                                                                                    lo9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        b8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        ny5Var2.F0 = true;
                                                                        boolean z11 = !kqbVar.a.compact;
                                                                        kqb kqbVar3 = ls9Var3.G;
                                                                        if (kqbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = kqbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ns9 ns9Var = ls9Var3.w;
                                                                                if (ns9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ns9Var.getChildCount(); i37++) {
                                                                                        View childAt = ns9Var.getChildAt(i37);
                                                                                        if (childAt instanceof os9) {
                                                                                            ((os9) childAt).setCompact(ns9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ns9Var.requestLayout();
                                                                                    ns9Var.invalidate();
                                                                                }
                                                                                ls9Var3.x.requestLayout();
                                                                                ls9Var3.requestLayout();
                                                                                lo9 lo9Var2 = ls9Var3.F;
                                                                                if (lo9Var2 != null && ls9Var3.a != null) {
                                                                                    lo9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        b8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, ag6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        ls9Var2 = ls9Var;
                                                        C.h(new Runnable() { // from class: xn9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                b8[] b8VarArr = r4;
                                                                ls9 ls9Var3 = ls9Var2;
                                                                kqb kqbVar = model;
                                                                ny5 ny5Var2 = C;
                                                                switch (b132) {
                                                                    case 0:
                                                                        ny5Var2.F0 = true;
                                                                        boolean z10 = !kqbVar.a.bordered;
                                                                        kqb kqbVar2 = ls9Var3.G;
                                                                        if (kqbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = kqbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                ls9Var3.w.invalidate();
                                                                                lo9 lo9Var = ls9Var3.F;
                                                                                if (lo9Var != null && ls9Var3.a != null) {
                                                                                    lo9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        b8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        ny5Var2.F0 = true;
                                                                        boolean z11 = !kqbVar.a.compact;
                                                                        kqb kqbVar3 = ls9Var3.G;
                                                                        if (kqbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = kqbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ns9 ns9Var = ls9Var3.w;
                                                                                if (ns9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ns9Var.getChildCount(); i37++) {
                                                                                        View childAt = ns9Var.getChildAt(i37);
                                                                                        if (childAt instanceof os9) {
                                                                                            ((os9) childAt).setCompact(ns9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ns9Var.requestLayout();
                                                                                    ns9Var.invalidate();
                                                                                }
                                                                                ls9Var3.x.requestLayout();
                                                                                ls9Var3.requestLayout();
                                                                                lo9 lo9Var2 = ls9Var3.F;
                                                                                if (lo9Var2 != null && ls9Var3.a != null) {
                                                                                    lo9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        b8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, ag6.M0(2131753975, str2), pageblocktable.compact);
                                                        final b8[] b8VarArr = {C.B(), C.B()};
                                                    }
                                                    C.p = new bc8((Object) this, (Object) C, (Object) ls9Var2, (byte) 27);
                                                    this.r4 = C;
                                                    C.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                C.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                                                C.p = new bc8((Object) this, (Object) C, (Object) ls9Var2, (byte) 27);
                                                this.r4 = C;
                                                C.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        ny5Var = this.r4;
                                        i8 = i;
                                        if (ny5Var != null) {
                                        }
                                        M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout Y422 = Y4(ls9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        Y422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                                        }
                                        final ny5 C2 = this.p3.C(Y4);
                                        C2.s = (short) 0;
                                        C2.t = false;
                                        C2.q0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(pl.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        tg4.v(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = lvb.y6;
                                        hvb hvbVar2 = this.o3;
                                        jwb.X(textView2, i332, hvbVar2);
                                        linearLayout3.addView(textView2, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, j0f.r(-2, -2, 17));
                                        jn9 jn9Var7 = new jn9(R.drawable.iv_align_horiz_left, hvbVar2, getContext());
                                        jn9Var7.e = (byte) 4;
                                        jn9Var7.updateColors();
                                        jn9Var7.b();
                                        int i342 = lvb.G8;
                                        jn9Var7.c(i342);
                                        linearLayout22.addView(jn9Var7, j0f.o(32, 32));
                                        jn9 jn9Var22 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar2, getContext());
                                        jn9Var22.e = (byte) 4;
                                        jn9Var22.updateColors();
                                        jn9Var22.b();
                                        jn9Var22.c(i342);
                                        linearLayout22.addView(jn9Var22, j0f.o(32, 32));
                                        jn9 jn9Var32 = new jn9(R.drawable.iv_align_horiz_right, hvbVar2, getContext());
                                        jn9Var32.e = (byte) 4;
                                        jn9Var32.updateColors();
                                        jn9Var32.b();
                                        jn9Var32.c(i342);
                                        final jn9[] jn9VarArr3 = {jn9Var7, jn9Var22, jn9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(jn9Var32, j0f.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), j0f.o(8, 0));
                                        jn9 jn9Var42 = new jn9(R.drawable.iv_align_vert_top, hvbVar2, getContext());
                                        jn9Var42.e = (byte) 4;
                                        jn9Var42.updateColors();
                                        jn9Var42.b();
                                        jn9Var42.c(i342);
                                        linearLayout22.addView(jn9Var42, j0f.o(32, 32));
                                        jn9 jn9Var52 = new jn9(R.drawable.iv_align_vert_middle, hvbVar2, getContext());
                                        jn9Var52.e = (byte) 4;
                                        jn9Var52.updateColors();
                                        jn9Var52.b();
                                        jn9Var52.c(i342);
                                        linearLayout22.addView(jn9Var52, j0f.o(32, 32));
                                        jn9 jn9Var62 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar2, getContext());
                                        jn9Var62.e = (byte) 4;
                                        jn9Var62.updateColors();
                                        jn9Var62.b();
                                        jn9Var62.c(i342);
                                        final jn9[] jn9VarArr22 = {jn9Var42, jn9Var52, jn9Var62};
                                        linearLayout22.addView(jn9Var62, j0f.o(32, 32));
                                        C2.q(linearLayout3);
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
                                        C2.o(true);
                                        C2.i0 = rt7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        C2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                                        C2.p = new bc8((Object) this, (Object) C2, (Object) ls9Var2, (byte) 27);
                                        this.r4 = C2;
                                        C2.c0();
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
                                ny5Var = this.r4;
                                i8 = i;
                                if (ny5Var != null) {
                                }
                                M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout Y4222 = Y4(ls9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                Y4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                                }
                                final ny5 C22 = this.p3.C(Y4);
                                C22.s = (short) 0;
                                C22.t = false;
                                C22.q0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(pl.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                tg4.v(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = lvb.y6;
                                hvb hvbVar22 = this.o3;
                                jwb.X(textView22, i3322, hvbVar22);
                                linearLayout32.addView(textView22, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, j0f.r(-2, -2, 17));
                                jn9 jn9Var72 = new jn9(R.drawable.iv_align_horiz_left, hvbVar22, getContext());
                                jn9Var72.e = (byte) 4;
                                jn9Var72.updateColors();
                                jn9Var72.b();
                                int i3422 = lvb.G8;
                                jn9Var72.c(i3422);
                                linearLayout222.addView(jn9Var72, j0f.o(32, 32));
                                jn9 jn9Var222 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar22, getContext());
                                jn9Var222.e = (byte) 4;
                                jn9Var222.updateColors();
                                jn9Var222.b();
                                jn9Var222.c(i3422);
                                linearLayout222.addView(jn9Var222, j0f.o(32, 32));
                                jn9 jn9Var322 = new jn9(R.drawable.iv_align_horiz_right, hvbVar22, getContext());
                                jn9Var322.e = (byte) 4;
                                jn9Var322.updateColors();
                                jn9Var322.b();
                                jn9Var322.c(i3422);
                                final jn9[] jn9VarArr32 = {jn9Var72, jn9Var222, jn9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(jn9Var322, j0f.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), j0f.o(8, 0));
                                jn9 jn9Var422 = new jn9(R.drawable.iv_align_vert_top, hvbVar22, getContext());
                                jn9Var422.e = (byte) 4;
                                jn9Var422.updateColors();
                                jn9Var422.b();
                                jn9Var422.c(i3422);
                                linearLayout222.addView(jn9Var422, j0f.o(32, 32));
                                jn9 jn9Var522 = new jn9(R.drawable.iv_align_vert_middle, hvbVar22, getContext());
                                jn9Var522.e = (byte) 4;
                                jn9Var522.updateColors();
                                jn9Var522.b();
                                jn9Var522.c(i3422);
                                linearLayout222.addView(jn9Var522, j0f.o(32, 32));
                                jn9 jn9Var622 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar22, getContext());
                                jn9Var622.e = (byte) 4;
                                jn9Var622.updateColors();
                                jn9Var622.b();
                                jn9Var622.c(i3422);
                                final jn9[] jn9VarArr222 = {jn9Var422, jn9Var522, jn9Var622};
                                linearLayout222.addView(jn9Var622, j0f.o(32, 32));
                                C22.q(linearLayout32);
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
                                C22.o(true);
                                C22.i0 = rt7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                C22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                                C22.p = new bc8((Object) this, (Object) C22, (Object) ls9Var2, (byte) 27);
                                this.r4 = C22;
                                C22.c0();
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
                            ny5Var = this.r4;
                            i8 = i;
                            if (ny5Var != null) {
                            }
                            M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout Y42222 = Y4(ls9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            Y42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                            }
                            final ny5 C222 = this.p3.C(Y4);
                            C222.s = (short) 0;
                            C222.t = false;
                            C222.q0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(pl.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            tg4.v(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = lvb.y6;
                            hvb hvbVar222 = this.o3;
                            jwb.X(textView222, i33222, hvbVar222);
                            linearLayout322.addView(textView222, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, j0f.r(-2, -2, 17));
                            jn9 jn9Var722 = new jn9(R.drawable.iv_align_horiz_left, hvbVar222, getContext());
                            jn9Var722.e = (byte) 4;
                            jn9Var722.updateColors();
                            jn9Var722.b();
                            int i34222 = lvb.G8;
                            jn9Var722.c(i34222);
                            linearLayout2222.addView(jn9Var722, j0f.o(32, 32));
                            jn9 jn9Var2222 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar222, getContext());
                            jn9Var2222.e = (byte) 4;
                            jn9Var2222.updateColors();
                            jn9Var2222.b();
                            jn9Var2222.c(i34222);
                            linearLayout2222.addView(jn9Var2222, j0f.o(32, 32));
                            jn9 jn9Var3222 = new jn9(R.drawable.iv_align_horiz_right, hvbVar222, getContext());
                            jn9Var3222.e = (byte) 4;
                            jn9Var3222.updateColors();
                            jn9Var3222.b();
                            jn9Var3222.c(i34222);
                            final jn9[] jn9VarArr322 = {jn9Var722, jn9Var2222, jn9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(jn9Var3222, j0f.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), j0f.o(8, 0));
                            jn9 jn9Var4222 = new jn9(R.drawable.iv_align_vert_top, hvbVar222, getContext());
                            jn9Var4222.e = (byte) 4;
                            jn9Var4222.updateColors();
                            jn9Var4222.b();
                            jn9Var4222.c(i34222);
                            linearLayout2222.addView(jn9Var4222, j0f.o(32, 32));
                            jn9 jn9Var5222 = new jn9(R.drawable.iv_align_vert_middle, hvbVar222, getContext());
                            jn9Var5222.e = (byte) 4;
                            jn9Var5222.updateColors();
                            jn9Var5222.b();
                            jn9Var5222.c(i34222);
                            linearLayout2222.addView(jn9Var5222, j0f.o(32, 32));
                            jn9 jn9Var6222 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar222, getContext());
                            jn9Var6222.e = (byte) 4;
                            jn9Var6222.updateColors();
                            jn9Var6222.b();
                            jn9Var6222.c(i34222);
                            final jn9[] jn9VarArr2222 = {jn9Var4222, jn9Var5222, jn9Var6222};
                            linearLayout2222.addView(jn9Var6222, j0f.o(32, 32));
                            C222.q(linearLayout322);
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
                            C222.o(true);
                            C222.i0 = rt7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            C222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                            C222.p = new bc8((Object) this, (Object) C222, (Object) ls9Var2, (byte) 27);
                            this.r4 = C222;
                            C222.c0();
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
                        ny5Var = this.r4;
                        i8 = i;
                        if (ny5Var != null) {
                        }
                        M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout Y422222 = Y4(ls9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        Y422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                        }
                        final ny5 C2222 = this.p3.C(Y4);
                        C2222.s = (short) 0;
                        C2222.t = false;
                        C2222.q0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(pl.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        tg4.v(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = lvb.y6;
                        hvb hvbVar2222 = this.o3;
                        jwb.X(textView2222, i332222, hvbVar2222);
                        linearLayout3222.addView(textView2222, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, j0f.r(-2, -2, 17));
                        jn9 jn9Var7222 = new jn9(R.drawable.iv_align_horiz_left, hvbVar2222, getContext());
                        jn9Var7222.e = (byte) 4;
                        jn9Var7222.updateColors();
                        jn9Var7222.b();
                        int i342222 = lvb.G8;
                        jn9Var7222.c(i342222);
                        linearLayout22222.addView(jn9Var7222, j0f.o(32, 32));
                        jn9 jn9Var22222 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar2222, getContext());
                        jn9Var22222.e = (byte) 4;
                        jn9Var22222.updateColors();
                        jn9Var22222.b();
                        jn9Var22222.c(i342222);
                        linearLayout22222.addView(jn9Var22222, j0f.o(32, 32));
                        jn9 jn9Var32222 = new jn9(R.drawable.iv_align_horiz_right, hvbVar2222, getContext());
                        jn9Var32222.e = (byte) 4;
                        jn9Var32222.updateColors();
                        jn9Var32222.b();
                        jn9Var32222.c(i342222);
                        final jn9[] jn9VarArr3222 = {jn9Var7222, jn9Var22222, jn9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(jn9Var32222, j0f.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), j0f.o(8, 0));
                        jn9 jn9Var42222 = new jn9(R.drawable.iv_align_vert_top, hvbVar2222, getContext());
                        jn9Var42222.e = (byte) 4;
                        jn9Var42222.updateColors();
                        jn9Var42222.b();
                        jn9Var42222.c(i342222);
                        linearLayout22222.addView(jn9Var42222, j0f.o(32, 32));
                        jn9 jn9Var52222 = new jn9(R.drawable.iv_align_vert_middle, hvbVar2222, getContext());
                        jn9Var52222.e = (byte) 4;
                        jn9Var52222.updateColors();
                        jn9Var52222.b();
                        jn9Var52222.c(i342222);
                        linearLayout22222.addView(jn9Var52222, j0f.o(32, 32));
                        jn9 jn9Var62222 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar2222, getContext());
                        jn9Var62222.e = (byte) 4;
                        jn9Var62222.updateColors();
                        jn9Var62222.b();
                        jn9Var62222.c(i342222);
                        final jn9[] jn9VarArr22222 = {jn9Var42222, jn9Var52222, jn9Var62222};
                        linearLayout22222.addView(jn9Var62222, j0f.o(32, 32));
                        C2222.q(linearLayout3222);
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
                        C2222.o(true);
                        C2222.i0 = rt7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        C2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                        C2222.p = new bc8((Object) this, (Object) C2222, (Object) ls9Var2, (byte) 27);
                        this.r4 = C2222;
                        C2222.c0();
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
                    ny5Var = this.r4;
                    i8 = i;
                    if (ny5Var != null) {
                    }
                    M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout Y4222222 = Y4(ls9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    Y4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
                    }
                    final ny5 C22222 = this.p3.C(Y4);
                    C22222.s = (short) 0;
                    C22222.t = false;
                    C22222.q0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(pl.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    tg4.v(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = lvb.y6;
                    hvb hvbVar22222 = this.o3;
                    jwb.X(textView22222, i3322222, hvbVar22222);
                    linearLayout32222.addView(textView22222, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, j0f.r(-2, -2, 17));
                    jn9 jn9Var72222 = new jn9(R.drawable.iv_align_horiz_left, hvbVar22222, getContext());
                    jn9Var72222.e = (byte) 4;
                    jn9Var72222.updateColors();
                    jn9Var72222.b();
                    int i3422222 = lvb.G8;
                    jn9Var72222.c(i3422222);
                    linearLayout222222.addView(jn9Var72222, j0f.o(32, 32));
                    jn9 jn9Var222222 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar22222, getContext());
                    jn9Var222222.e = (byte) 4;
                    jn9Var222222.updateColors();
                    jn9Var222222.b();
                    jn9Var222222.c(i3422222);
                    linearLayout222222.addView(jn9Var222222, j0f.o(32, 32));
                    jn9 jn9Var322222 = new jn9(R.drawable.iv_align_horiz_right, hvbVar22222, getContext());
                    jn9Var322222.e = (byte) 4;
                    jn9Var322222.updateColors();
                    jn9Var322222.b();
                    jn9Var322222.c(i3422222);
                    final jn9[] jn9VarArr32222 = {jn9Var72222, jn9Var222222, jn9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(jn9Var322222, j0f.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), j0f.o(8, 0));
                    jn9 jn9Var422222 = new jn9(R.drawable.iv_align_vert_top, hvbVar22222, getContext());
                    jn9Var422222.e = (byte) 4;
                    jn9Var422222.updateColors();
                    jn9Var422222.b();
                    jn9Var422222.c(i3422222);
                    linearLayout222222.addView(jn9Var422222, j0f.o(32, 32));
                    jn9 jn9Var522222 = new jn9(R.drawable.iv_align_vert_middle, hvbVar22222, getContext());
                    jn9Var522222.e = (byte) 4;
                    jn9Var522222.updateColors();
                    jn9Var522222.b();
                    jn9Var522222.c(i3422222);
                    linearLayout222222.addView(jn9Var522222, j0f.o(32, 32));
                    jn9 jn9Var622222 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar22222, getContext());
                    jn9Var622222.e = (byte) 4;
                    jn9Var622222.updateColors();
                    jn9Var622222.b();
                    jn9Var622222.c(i3422222);
                    final jn9[] jn9VarArr222222 = {jn9Var422222, jn9Var522222, jn9Var622222};
                    linearLayout222222.addView(jn9Var622222, j0f.o(32, 32));
                    C22222.q(linearLayout32222);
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
                    C22222.o(true);
                    C22222.i0 = rt7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    C22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
                    C22222.p = new bc8((Object) this, (Object) C22222, (Object) ls9Var2, (byte) 27);
                    this.r4 = C22222;
                    C22222.c0();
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
            ny5Var = this.r4;
            i8 = i;
            if (ny5Var != null) {
            }
            M = pl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout Y42222222 = Y4(ls9Var2, false);
            i9 = i5;
            iArr = new int[2];
            Y42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - pl.M(8.0f) >= pl.M(8.0f) + pl.m) {
            }
            final ny5 C222222 = this.p3.C(Y4);
            C222222.s = (short) 0;
            C222222.t = false;
            C222222.q0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(pl.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            tg4.v(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = lvb.y6;
            hvb hvbVar222222 = this.o3;
            jwb.X(textView222222, i33222222, hvbVar222222);
            linearLayout322222.addView(textView222222, j0f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, j0f.r(-2, -2, 17));
            jn9 jn9Var722222 = new jn9(R.drawable.iv_align_horiz_left, hvbVar222222, getContext());
            jn9Var722222.e = (byte) 4;
            jn9Var722222.updateColors();
            jn9Var722222.b();
            int i34222222 = lvb.G8;
            jn9Var722222.c(i34222222);
            linearLayout2222222.addView(jn9Var722222, j0f.o(32, 32));
            jn9 jn9Var2222222 = new jn9(R.drawable.iv_align_horiz_middle, hvbVar222222, getContext());
            jn9Var2222222.e = (byte) 4;
            jn9Var2222222.updateColors();
            jn9Var2222222.b();
            jn9Var2222222.c(i34222222);
            linearLayout2222222.addView(jn9Var2222222, j0f.o(32, 32));
            jn9 jn9Var3222222 = new jn9(R.drawable.iv_align_horiz_right, hvbVar222222, getContext());
            jn9Var3222222.e = (byte) 4;
            jn9Var3222222.updateColors();
            jn9Var3222222.b();
            jn9Var3222222.c(i34222222);
            final jn9[] jn9VarArr322222 = {jn9Var722222, jn9Var2222222, jn9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(jn9Var3222222, j0f.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), j0f.o(8, 0));
            jn9 jn9Var4222222 = new jn9(R.drawable.iv_align_vert_top, hvbVar222222, getContext());
            jn9Var4222222.e = (byte) 4;
            jn9Var4222222.updateColors();
            jn9Var4222222.b();
            jn9Var4222222.c(i34222222);
            linearLayout2222222.addView(jn9Var4222222, j0f.o(32, 32));
            jn9 jn9Var5222222 = new jn9(R.drawable.iv_align_vert_middle, hvbVar222222, getContext());
            jn9Var5222222.e = (byte) 4;
            jn9Var5222222.updateColors();
            jn9Var5222222.b();
            jn9Var5222222.c(i34222222);
            linearLayout2222222.addView(jn9Var5222222, j0f.o(32, 32));
            jn9 jn9Var6222222 = new jn9(R.drawable.iv_align_vert_bottom, hvbVar222222, getContext());
            jn9Var6222222.e = (byte) 4;
            jn9Var6222222.updateColors();
            jn9Var6222222.b();
            jn9Var6222222.c(i34222222);
            final jn9[] jn9VarArr2222222 = {jn9Var4222222, jn9Var5222222, jn9Var6222222};
            linearLayout2222222.addView(jn9Var6222222, j0f.o(32, 32));
            C222222.q(linearLayout322222);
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
            C222222.o(true);
            C222222.i0 = rt7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            C222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new dw6((Object) this, (Object) ls9Var2, z6, (byte) 17), false);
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
            C222222.p = new bc8((Object) this, (Object) C222222, (Object) ls9Var2, (byte) 27);
            this.r4 = C222222;
            C222222.c0();
        }
    }

    @Override // fhc
    public final void O1(ue9 ue9Var) {
        kl0 kl0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (kl0Var == null) {
            if (ue9Var != null) {
                View view = ue9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        y4(kl0Var);
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.onContentChanged();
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
        ny5 ny5Var = this.r4;
        if (ny5Var != null) {
            this.r4 = null;
            ny5Var.v();
        }
        ls9 ls9Var = this.q4;
        if (ls9Var != null) {
            LinkedHashSet linkedHashSet = ls9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ls9Var.w.invalidate();
                ls9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean O3() {
        tr trVar = kh7.s1(this.n3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += T3((kl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList b3 = b3();
        sn9 sn9Var = new sn9();
        sn9Var.d = i2;
        sn9Var.b = b3.size() + sn9Var.b;
        for (int i3 = 0; i3 < b3.size(); i3++) {
            sn9.b((TL_iv.PageBlock) b3.get(i3), 1, sn9Var);
        }
        return sn9Var.a <= trVar.i0.f() && sn9Var.b <= trVar.j0.f() && sn9Var.c <= trVar.k0.f() && sn9Var.d <= trVar.l0.f() && sn9Var.e <= trVar.m0.f();
    }

    public final zs9 O4() {
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w()) {
            return null;
        }
        int i = ro9Var.p0;
        int i2 = ro9Var.s0;
        kl0 G4 = G4(i);
        if (i == i2 && G4 != null && C3(G4.b)) {
            return w2(i);
        }
        return null;
    }

    @Override // fhc
    public final void P1(ue9 ue9Var) {
        int b;
        rfc G;
        kl0 kl0Var = null;
        if (ue9Var != null && (b = ue9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof kl0) {
                kl0Var = (kl0) obj;
            }
        }
        this.a4 = kl0Var;
        this.b4 = false;
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.f();
        }
    }

    public final Editable P4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (z3(G4(i))) {
            tm9 K2 = K2(i);
            if (K2 != null) {
                return K2.getText();
            }
            return null;
        }
        if (I3()) {
            tm9 q4 = q4(i);
            if (q4 != null) {
                return q4.getText();
            }
            return null;
        }
        kl0 G4 = G4(i);
        if (G4 == null || !C3(G4.b)) {
            return null;
        }
        int j2 = j2(i);
        if (io9.w(i2, i4, j2, 0) >= io9.g(i2, i4, j2, 0)) {
            return null;
        }
        zs9 w2 = w2(i);
        return w2 != null ? w2.getEditText().getText() : zs9.z(G4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock Q4(kl0 kl0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!C3(kl0Var.b)) {
            return null;
        }
        Editable V4 = V4(kl0Var);
        int length = V4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = kl0Var.b;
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
                ef4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        zs9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final tm9 R2() {
        View findFocus = findFocus();
        if (findFocus instanceof tm9) {
            return (tm9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof zs9) {
                return ((zs9) childAt).getEditText();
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
                return new int[]{size2, zs9.y(((kl0) this.V3.get(size2)).b).length()};
            }
            int length = zs9.y(((kl0) arrayList.get(i2)).b).length();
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
        kl0 kl0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        rn9 rn9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        rn9 rn9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.t3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        kl0 kl0Var2 = (kl0) arrayList3.get(i5);
                        if (!kl0Var2.i && !z3(kl0Var2) && !G3(kl0Var2.b) && !n3(kl0Var2.b) && !(kl0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    kl0Var = (kl0) arrayList3.get(i);
                    kl0 kl0Var3 = (kl0) arrayList3.get(i2);
                    z = zs9.z(kl0Var.b);
                    z2 = i != i2 ? z : zs9.z(kl0Var3.b);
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
                    rn9Var = this.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !H3((kl0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock V3 = V3(kl0Var.b);
                            zs9.b(V3, subSequence);
                            arrayList2.add(0, new kl0(V3, kl0Var.c, kl0Var.d));
                        }
                        kl0Var = (kl0) a10.g(1, arrayList);
                        if (kl0Var != null) {
                            boolean z32 = z3(kl0Var);
                            TL_iv.PageBlock pageBlock = kl0Var.b;
                            if (z32) {
                                i6 = bt9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || E3(pageBlock)) && (z3 = zs9.z(kl0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock V32 = V3(kl0Var3.b);
                                zs9.b(V32, subSequence2);
                                arrayList2.add(new kl0(V32, kl0Var3.c, kl0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (kl0) arrayList2.get(i7));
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
                        CharSequence z4 = zs9.z(((kl0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        zs9.b(kl0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    z4();
                    this.v3.e(false);
                    this.g3.O(false);
                    rn9Var2 = this.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.h();
                    }
                    post(new ao9(this, kl0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                kl0Var = (kl0) arrayList3.get(i);
                kl0 kl0Var32 = (kl0) arrayList3.get(i2);
                z = zs9.z(kl0Var.b);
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
                rn9Var = this.R3;
                if (rn9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                kl0Var = (kl0) a10.g(1, arrayList);
                if (kl0Var != null) {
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
                rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                }
                post(new ao9(this, kl0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean S1(kl0 kl0Var, kl0 kl0Var2, int i) {
        if (C3(kl0Var.b)) {
            TL_iv.PageBlock pageBlock = kl0Var2.b;
            ArrayList arrayList = kl0Var2.k;
            if (C3(pageBlock)) {
                View I1 = I1(kl0Var2);
                if (I1 instanceof zs9) {
                    tm9 editText = ((zs9) I1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = ux3.n(zs9.z(kl0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, E3(kl0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        zs9.b(kl0Var.b, editText.getText());
                        kl0Var2.b = kl0Var.b;
                        kl0Var2.c = kl0Var.c;
                        kl0Var2.d = kl0Var.d;
                        kl0Var2.e = kl0Var.e;
                        kl0Var2.f = kl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(kl0Var.k);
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

    public final kl0 S2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof zs9) {
                zs9 zs9Var = (zs9) childAt;
                if (zs9Var.getEditText().isFocused() || (zs9Var.l() && zs9Var.h.isFocused())) {
                    return zs9Var.getRow();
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
            kl0 kl0Var = (kl0) arrayList.get(i3);
            if (z3(kl0Var)) {
                i2++;
            } else if (kl0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void S4(View view) {
        ue9 U;
        int b;
        if (view == null || this.h3 == null || !this.k3 || (U = U(view)) == null || (b = U.b()) < 0 || this.g3.H(b) < 0) {
            return;
        }
        this.I3 = true;
        ro9 ro9Var = this.v3;
        if (ro9Var.w()) {
            ro9Var.e(false);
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
        rn9 rn9Var;
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.d();
        }
        kl0 S2 = S2();
        if (S2 == null) {
            S2 = this.k4;
        }
        ArrayList arrayList = this.t3;
        int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
        if (indexOf >= 0 && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = dm9.a();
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
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && S2.g == null && zs9.y(pageBlock2).isEmpty()) {
                S2.b = pageBlock;
                this.k4 = S2;
                if (n3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(S2) + 1;
                    if (indexOf2 >= arrayList.size() || G3(((kl0) arrayList.get(indexOf2)).b)) {
                        kl0 kl0Var = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            kl0Var.k.addAll(S2.k);
                        }
                        arrayList.add(indexOf2, kl0Var);
                        S2 = kl0Var;
                    } else {
                        S2 = (kl0) arrayList.get(indexOf2);
                    }
                }
                this.g3.O(false);
                rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.h();
                }
                post(new yn9(this, S2, b));
            }
        }
        kl0 kl0Var2 = new kl0(pageBlock, 0, 0);
        if (z) {
            kl0Var2.k.addAll(S2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, kl0Var2);
        } else {
            arrayList.add(kl0Var2);
        }
        S2 = kl0Var2;
        this.k4 = S2;
        if (n3(pageBlock)) {
        }
        this.g3.O(false);
        rn9Var = this.R3;
        if (rn9Var != null) {
        }
        post(new yn9(this, S2, b));
    }

    public final ls9 T2() {
        View findFocus = findFocus();
        if (findFocus instanceof tm9) {
            return W2((tm9) findFocus);
        }
        return null;
    }

    public final void T4(kl0 kl0Var, y47 y47Var, ws6 ws6Var) {
        gq9 gq9Var = (gq9) this.h4.remove(y47Var);
        if (gq9Var != null) {
            gq9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        cq9 cq9Var = (cq9) identityHashMap.remove(y47Var);
        if (cq9Var != null) {
            cq9Var.a();
        }
        y47Var.a = (byte) 1;
        y47Var.f = 0.0f;
        cq9 cq9Var2 = new cq9(this.n3, ws6Var, new oo3((ViewGroup) this, (Object) y47Var, (Object) kl0Var, (byte) 29));
        identityHashMap.put(y47Var, cq9Var2);
        if (cq9Var2.f || cq9Var2.h || cq9Var2.n) {
            return;
        }
        cq9Var2.f = true;
        int i = ws6Var.F;
        int i2 = ws6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(ws6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        emc emcVar = null;
        r8 = null;
        ArrayList arrayList = null;
        emcVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = ws6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            emc emcVar2 = new emc();
            emcVar2.a = 0L;
            emcVar2.d = 0.0f;
            long j = 3000;
            emcVar2.b = Math.min(3000L, ws6Var.t);
            while (true) {
                long j2 = emcVar2.b;
                if (j2 <= 0) {
                    emcVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    emcVar2.b = j2 << 1;
                }
            }
            emcVar2.e = j;
            emcVar2.f = 1;
            emcVar2.g = 0;
            emcVar2.o = ws6Var.I;
            emcVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            emcVar2.r = j;
            emcVar2.n = 30;
            emcVar2.v = j;
            emcVar2.A = ws6Var.o;
            String str = ws6Var.k;
            if (str != null) {
                emcVar2.B = str;
                ArrayList arrayList2 = ws6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = ws6Var.q;
                }
                emcVar2.G = arrayList;
            } else {
                emcVar2.B = ws6Var.j;
                emcVar2.G = ws6Var.p;
            }
            emcVar2.I = true;
            os6 os6Var = ws6Var.A;
            if (os6Var != null) {
                int i5 = os6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * os6Var.e);
                i2 = (int) (i2 * os6Var.f);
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
            emcVar2.k = i7;
            emcVar2.h = i7;
            emcVar2.l = i8;
            emcVar2.i = i8;
            emcVar2.m = -1;
            emcVar2.t = true;
            emcVar2.c = 0L;
            emcVar = emcVar2;
        }
        cq9Var2.d = emcVar;
        if (emcVar == null || !emcVar.b()) {
            cq9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(ze4.A(4), "rich_anim_" + tla.p() + ".mp4").getAbsolutePath();
        cq9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        e97 e97Var = new e97(cq9Var2.a, tL_message, null, false, false);
        cq9Var2.c = e97Var;
        e97Var.r0 = cq9Var2.d;
        rt7 f3 = rt7.f(cq9Var2.a);
        f3.a(cq9Var2, rt7.c2);
        f3.a(cq9Var2, rt7.d2);
        f3.a(cq9Var2, rt7.e2);
        MediaController.z().j0(cq9Var2.c, false, false, false);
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
            for (y47 y47Var : T3((kl0) this.t3.get(i2))) {
                if (y47Var != null && (document2 = y47Var.h) != null && document2.id == j) {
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
        HashMap hashMap = bq9.a;
        synchronized (bq9.class) {
            document = j != 0 ? (TLRPC.Document) bq9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void U4(kl0 kl0Var, y47 y47Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        gq9 gq9Var = (gq9) identityHashMap.remove(y47Var);
        if (gq9Var != null) {
            gq9Var.b();
        }
        gq9 gq9Var2 = new gq9(this.n3, str, z, i, i2, i3, new qo9(this, y47Var, kl0Var));
        identityHashMap.put(y47Var, gq9Var2);
        gq9Var2.d();
    }

    public final void V1(kl0 kl0Var, ws6 ws6Var) {
        dp9 dp9Var;
        if (kl0Var == null || !F3(kl0Var.b)) {
            return;
        }
        String str = ws6Var.h;
        if (str == null) {
            str = ws6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        y47 W3 = W3(ws6Var, str2);
        boolean c = cq9.c(ws6Var);
        TL_iv.PageBlock pageblockvideo = (ws6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (D3(kl0Var.b)) {
            i3(kl0Var.b).add(pageblockvideo);
            ArrayList arrayList = kl0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                kl0Var.h = arrayList;
            }
            arrayList.add(W3);
        } else {
            y47 y47Var = kl0Var.g;
            if (y47Var == null || y47Var.a == 0) {
                kl0Var.b = pageblockvideo;
                kl0Var.g = W3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = kl0Var.b.caption;
                zl9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(kl0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                kl0Var.h = arrayList3;
                arrayList3.add(kl0Var.g);
                kl0Var.h.add(W3);
                kl0Var.g = null;
                kl0Var.b = pageblockcollage;
            }
        }
        this.g3.O(false);
        u4(kl0Var);
        if (c) {
            T4(kl0Var, W3, ws6Var);
            dp9Var = this;
        } else {
            dp9Var = this;
            dp9Var.U4(kl0Var, W3, str2, ws6Var.b, ws6Var.F, ws6Var.G, ws6Var.E);
        }
        rn9 rn9Var2 = dp9Var.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        dp9Var.p3.onContentChanged();
    }

    public final int V2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            kl0 kl0Var = (kl0) arrayList.get(i);
            if (!kl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    kl0 kl0Var2 = (kl0) arrayList.get(i5);
                    if (z3(kl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) kl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (kl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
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

    public final Editable V4(kl0 kl0Var) {
        View I1 = I1(kl0Var);
        return I1 instanceof zs9 ? ((zs9) I1).getEditText().getText() : zs9.z(kl0Var.b);
    }

    public final void W1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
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
            C4((kl0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.t3;
        int size = arrayList5.size();
        kl0 S2 = S2();
        if (S2 != null && (indexOf = arrayList5.indexOf(S2)) >= 0) {
            TL_iv.PageBlock pageBlock = S2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && zs9.y(pageBlock).isEmpty()) {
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
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.onContentChanged();
        }
    }

    public final tm9 W4(int i, int i2) {
        View I4 = I4(i);
        if (I4 instanceof ls9) {
            return ((ls9) I4).n(i2);
        }
        return null;
    }

    public final kl0 X1(kl0 kl0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        kl0 kl0Var2 = (kl0) arrayList.get(i2);
        if (kl0Var2.t != 0) {
            return kl0Var2;
        }
        return null;
    }

    public final void X2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof zs9) {
                zs9 zs9Var = (zs9) childAt;
                zs9Var.f.L();
                zs9Var.h.L();
            } else if (childAt instanceof am9) {
                ((am9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof hm9) {
                ((hm9) childAt).getEditText().L();
            }
        }
    }

    public final kl0 X3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i >= arrayList.size()) {
                return null;
            }
            kl0 kl0Var = (kl0) arrayList.get(i);
            if (!kl0Var.i) {
                if (kl0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    if (G3(pageBlock) && !n3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return kl0Var;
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
        ahc ahcVar;
        String str;
        ls9 ls9Var;
        kqb model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        rn9 rn9Var;
        int i6 = i2;
        int i7 = i4;
        kl0 G4 = G4(i);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        kl0 kl0Var = (kl0) arrayList.get(indexOf);
        kl0 kl0Var2 = (kl0) arrayList.get(indexOf2);
        ro9 ro9Var = this.v3;
        int i8 = 1;
        if (indexOf == indexOf2 && z3(kl0Var)) {
            View I1 = I1(kl0Var);
            if (!(I1 instanceof hm9) || !(kl0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            tm9 editText = ((hm9) I1).getEditText();
            rn9 rn9Var2 = this.R3;
            if (rn9Var2 != null) {
                rn9Var2.d();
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
            int w = io9.w(i6, i7, length4, 0);
            spannableStringBuilder.replace(w, io9.g(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) kl0Var.b).title = bt9.f(spannableStringBuilder);
            int length5 = sb2.length() + w;
            ro9Var.e(false);
            rn9 rn9Var3 = this.R3;
            if (rn9Var3 != null) {
                rn9Var3.h();
            }
            post(new fo9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            ahcVar = this.g3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                rn9 rn9Var4 = this.R3;
                if (rn9Var4 != null) {
                    rn9Var4.d();
                }
                TL_iv.PageBlock pageBlock = kl0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = kl0Var2.b instanceof TL_iv.pageBlockTable;
                bp9 bp9Var = this.p3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = ro9Var.q0;
                        int i13 = ro9Var.t0;
                        View I12 = I1(kl0Var);
                        if ((I12 instanceof ls9) && (model = (ls9Var = (ls9) I12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            byte b2 = 4;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = kl0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    rn9 rn9Var5 = this.R3;
                                    if (rn9Var5 != null) {
                                        rn9Var5.d();
                                    }
                                    String l = bt9.l(pageblocktable.title);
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
                                    tm9 titleEditText = ls9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    ro9Var.e(false);
                                    rn9 rn9Var6 = this.R3;
                                    if (rn9Var6 != null) {
                                        rn9Var6.h();
                                    }
                                    bp9Var.onContentChanged();
                                    post(new fo9(titleEditText, length6, b2));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    rn9 rn9Var7 = this.R3;
                                    if (rn9Var7 != null) {
                                        rn9Var7.d();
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
                                        String g = kqb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        kqb.c(pagetablecell, str3);
                                        os9 m = ls9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = kqb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        kqb.c(pagetablecell, concat);
                                        os9 m2 = ls9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            kqb.c(pagetablecell3, "");
                                            os9 m3 = ls9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = kqb.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        kqb.c(pagetablecell2, substring);
                                        os9 m4 = ls9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    ro9Var.e(false);
                                    rn9 rn9Var8 = this.R3;
                                    if (rn9Var8 != null) {
                                        rn9Var8.h();
                                    }
                                    post(new a69(ls9Var, pagetablecell, i19, b2));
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
                    boolean n32 = n3(kl0Var2.b);
                    if (n3) {
                        if (n32 && indexOf == indexOf2) {
                            View I13 = I1(kl0Var);
                            if (I13 instanceof am9) {
                                am9 am9Var = (am9) I13;
                                tm9 captionEditText = am9Var.getCaptionEditText();
                                rn9 rn9Var9 = this.R3;
                                if (rn9Var9 != null) {
                                    rn9Var9.d();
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
                                int w2 = io9.w(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(w2, io9.g(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                am9Var.b();
                                int length8 = sb8.length() + w2;
                                ro9Var.e(false);
                                rn9 rn9Var10 = this.R3;
                                if (rn9Var10 != null) {
                                    rn9Var10.h();
                                }
                                post(new fo9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!n32) {
                        if (indexOf == indexOf2 && zs9.n(kl0Var.b) && ro9Var.q0 == i11 && ro9Var.t0 == i11) {
                            View I14 = I1(kl0Var);
                            if (I14 instanceof zs9) {
                                zs9 zs9Var = (zs9) I14;
                                tm9 authorEditText = zs9Var.getAuthorEditText();
                                rn9 rn9Var11 = this.R3;
                                if (rn9Var11 != null) {
                                    rn9Var11.d();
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
                                int w3 = io9.w(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(w3, io9.g(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                zs9Var.v();
                                int length10 = sb10.length() + w3;
                                ro9Var.e(false);
                                rn9 rn9Var12 = this.R3;
                                if (rn9Var12 != null) {
                                    rn9Var12.h();
                                }
                                bp9Var.onContentChanged();
                                post(new fo9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = zs9.z(kl0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : zs9.z(kl0Var2.b);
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
                            zs9.b(kl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            zs9.b(kl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = kl0Var.c;
                                int i25 = kl0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new kl0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            zs9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = kl0Var.c;
                            int i27 = kl0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new kl0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        z4();
                        kl0 kl0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (kl0) arrayList.get(indexOf);
                        byte b3 = 0;
                        ro9Var.e(false);
                        ahcVar.O(false);
                        rn9 rn9Var13 = this.R3;
                        if (rn9Var13 != null) {
                            rn9Var13.h();
                        }
                        post(new ao9(this, kl0Var3, length2, b3));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((kl0) arrayList.get(i10)).i || z3((kl0) arrayList.get(i10))) {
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
        kl0 kl0Var4 = (kl0) arrayList.get(indexOf);
        kl0 kl0Var5 = (kl0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || z3(kl0Var4) || kl0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || z3(kl0Var5) || kl0Var5.i) ? z ? 1 : 0 : false;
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
        rn9 rn9Var14 = this.R3;
        if (rn9Var14 != null) {
            rn9Var14.d();
        }
        if (!z8) {
            String y = zs9.y(kl0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = zs9.y(kl0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            zs9.c(kl0Var4.b, substring2 + sb12 + str);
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
                kl0Var4 = new kl0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), kl0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    kl0Var4 = new kl0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(kl0Var4);
                    length3 = r6;
                }
                z4();
                ro9Var.e(r6);
                ahcVar.O(r6);
                rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.h();
                }
                post(new ao9(this, kl0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = zs9.y(kl0Var5.b);
            zs9.c(kl0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            kl0Var4 = kl0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        z4();
        ro9Var.e(r6);
        ahcVar.O(r6);
        rn9Var = this.R3;
        if (rn9Var != null) {
        }
        post(new ao9(this, kl0Var4, length3, (byte) 3));
        return z;
    }

    public final void Y3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            kl0 kl0Var = (kl0) arrayList.get(i);
            if (!kl0Var.k.isEmpty() && zs9.n(kl0Var.b)) {
                long a = dm9.a();
                TL_iv.RichText h = zs9.h(kl0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.u3.put(Long.valueOf(a), h);
                }
                kl0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = kl0Var.b.text;
                kl0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void Z1() {
        zs9 zs9Var;
        kl0 kl0Var;
        ws9 ws9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof zs9) && (kl0Var = (zs9Var = (zs9) childAt).y) != null && (ws9Var = zs9Var.E) != null) {
                zs9Var.d(kl0Var, ws9Var, zs9Var.F);
            }
        }
    }

    public final void Z3(kl0 kl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf < 0) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
        kl0Var2.k.addAll(kl0Var.k);
        arrayList.add(indexOf + 1, kl0Var2);
        z4();
        this.g3.O(false);
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        post(new yn9(this, kl0Var2, (byte) 24));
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
                rn9 rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.d();
                }
                if (J3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        kl0 kl0Var = (kl0) arrayList.get(i3);
                        boolean z = kl0Var.i;
                        ArrayList arrayList2 = kl0Var.k;
                        if (!z && !z3(kl0Var)) {
                            if (zs9.n(kl0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = kl0Var.b.text;
                                kl0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                tg4.w(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = dm9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        kl0 kl0Var2 = (kl0) arrayList.get(i4);
                        boolean z2 = kl0Var2.i;
                        ArrayList arrayList3 = kl0Var2.k;
                        if (!z2 && !z3(kl0Var2)) {
                            if (zs9.n(kl0Var2.b)) {
                                long a2 = dm9.a();
                                TL_iv.RichText h = zs9.h(kl0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.u3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = kl0Var2.b.text;
                                kl0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                z2();
                Y3();
                z4();
                ro9 ro9Var = this.v3;
                boolean z3 = ro9Var != null && ro9Var.w();
                kl0 kl0Var3 = (kl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                kl0 kl0Var4 = (kl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.g3.O(false);
                rn9 rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
                }
                if (z3) {
                    post(new bc8((Object) this, (Object) kl0Var3, (Object) kl0Var4, (byte) 28));
                } else {
                    post(new yn9(this, kl0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean a2(int i, int i2) {
        ro9 ro9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] R3 = R3(max);
            int[] R32 = R3(max2);
            kl0 kl0Var = (kl0) this.V3.get(R3[0]);
            if (R3[0] == R32[0] || max == max2) {
                View I1 = I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    tm9 editText = zs9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(R3[1], length), Math.min(R32[1], length));
                }
            } else {
                View I12 = I1(kl0Var);
                View I13 = I1(this.V3.get(R32[0]));
                if ((I12 instanceof zs9) && (I13 instanceof zs9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        ro9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        ro9Var.W(i3, zs9.y(((kl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    zs9 zs9Var2 = (zs9) I12;
                    int length2 = zs9Var2.getEditText().length();
                    if (R3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!ro9Var.i0(zs9Var2, 0, R3[1], length2)) {
                        zs9Var2.A();
                        return true;
                    }
                    ro9Var.a0(0, R32[1], (zs9) I13);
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
        dp9 dp9Var;
        int i4;
        int i5;
        dp9 dp9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            kl0 kl0Var = (kl0) arrayList2.get(i6);
            boolean z3 = kl0Var.i;
            ArrayList arrayList3 = kl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    kl0 kl0Var2 = (kl0) arrayList2.get(i7);
                    if (kl0Var2.k.size() <= i3 || ((Long) kl0Var2.k.get(i3)).longValue() != longValue) {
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
            } else if (z3(kl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) kl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int S3 = this.S3(i6);
                pageblockdetails.blocks = this.a3(i6 + 1, Math.min(S3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = S3 + 1;
            } else {
                int i8 = kl0Var.c;
                if (i8 <= 0) {
                    L2(kl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    dp9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (kl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        dp9Var = this;
                    } else {
                        z2 = false;
                        dp9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock l2 = dp9Var.l2(i6, i8, i4, i5, z2, iArr);
                    dp9Var2 = dp9Var;
                    if (l2 != null) {
                        arrayList.add(l2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = dp9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && B3((TL_iv.PageBlock) a10.g(1, arrayList))) {
                tg4.w(1, arrayList);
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
    public final boolean a4(kl0 kl0Var, boolean z) {
        int i;
        boolean z2;
        tm9 editText;
        Editable text;
        int i2;
        rn9 rn9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            ArrayList arrayList2 = kl0Var.k;
            byte b = 1;
            if (E3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                d5(kl0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = kl0Var.c;
            byte b2 = 2;
            int i4 = -1;
            ahc ahcVar = this.g3;
            if (i3 > 0) {
                rn9 rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                    rn9Var2.d();
                }
                View I1 = I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    if (zs9Var.getEditText().isFocused()) {
                        i4 = zs9Var.getEditText().getSelectionEnd();
                    }
                }
                v2(indexOf);
                z4();
                if (!(findFocus() instanceof tm9)) {
                    ahcVar.O(false);
                    rn9 rn9Var3 = this.R3;
                    if (rn9Var3 != null) {
                        rn9Var3.h();
                    }
                    post(new ho9(this, kl0Var, b));
                    return true;
                }
                Z1();
                rn9 rn9Var4 = this.R3;
                if (rn9Var4 != null) {
                    rn9Var4.h();
                }
                if (i4 >= 0) {
                    post(new ao9(this, kl0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((kl0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            kl0 kl0Var2 = (kl0) arrayList.get(indexOf - 1);
                            if (kl0Var2.k.size() > size) {
                            }
                        }
                        rn9Var = this.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        z2();
                        z4();
                        if (findFocus() instanceof tm9) {
                            ahcVar.O(false);
                            rn9 rn9Var5 = this.R3;
                            if (rn9Var5 != null) {
                                rn9Var5.h();
                            }
                            post(new ho9(this, kl0Var, b2));
                            return true;
                        }
                        i5();
                        rn9 rn9Var6 = this.R3;
                        if (rn9Var6 != null) {
                            rn9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((kl0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            kl0 kl0Var3 = (kl0) arrayList.get(i5);
                            if (kl0Var3.k.size() > size2) {
                            }
                        }
                    }
                    rn9Var = this.R3;
                    if (rn9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    z2();
                    z4();
                    if (findFocus() instanceof tm9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    kl0 kl0Var4 = (kl0) arrayList.get(i6);
                    if (kl0Var4.i && C3(kl0Var.b)) {
                        View I12 = I1(kl0Var);
                        if ((I12 instanceof zs9) && ((zs9) I12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                kl0 kl0Var5 = (kl0) arrayList.get(i8);
                                if (!kl0Var5.i) {
                                    if (z3(kl0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                rn9 rn9Var7 = this.R3;
                                if (rn9Var7 != null) {
                                    rn9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((kl0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, kl0Var);
                                kl0 kl0Var6 = (kl0) arrayList.get(indexOf - 2);
                                if (z3(kl0Var6) || kl0Var6.i || !S1(kl0Var6, kl0Var, i6)) {
                                    z4();
                                    i5();
                                }
                                rn9 rn9Var8 = this.R3;
                                if (rn9Var8 != null) {
                                    rn9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (z3(kl0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((kl0) arrayList.get(i2)).i && C3(kl0Var.b)) {
                        View I13 = I1(kl0Var);
                        if ((I13 instanceof zs9) && ((zs9) I13).getEditText().isFocused()) {
                            rn9 rn9Var9 = this.R3;
                            if (rn9Var9 != null) {
                                rn9Var9.d();
                            }
                            tm9 editText2 = ((zs9) I1(kl0Var)).getEditText();
                            CharSequence m = ux3.m(bt9.r(((TL_iv.pageBlockDetails) kl0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            zs9.b(kl0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            z4();
                            i5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            rn9 rn9Var10 = this.R3;
                            if (rn9Var10 != null) {
                                rn9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (z3(kl0Var4) || kl0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (z3(kl0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((kl0) arrayList.get(i)).i)) {
                            return true;
                        }
                        rn9 rn9Var11 = this.R3;
                        if (rn9Var11 != null) {
                            rn9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        z4();
                        ahcVar.O(false);
                        rn9 rn9Var12 = this.R3;
                        if (rn9Var12 != null) {
                            rn9Var12.h();
                        }
                        post(new ho9(this, kl0Var4, (byte) 3));
                        return true;
                    }
                    boolean G3 = G3(kl0Var4.b);
                    rn9 rn9Var13 = this.R3;
                    byte b3 = 4;
                    if (G3) {
                        if (rn9Var13 != null) {
                            rn9Var13.d();
                        }
                        arrayList.remove(i6);
                        z4();
                        if (!(findFocus() instanceof tm9)) {
                            ahcVar.O(false);
                            rn9 rn9Var14 = this.R3;
                            if (rn9Var14 != null) {
                                rn9Var14.h();
                            }
                            post(new ho9(this, kl0Var, b3));
                            return true;
                        }
                        i5();
                        rn9 rn9Var15 = this.R3;
                        if (rn9Var15 != null) {
                            rn9Var15.h();
                            return true;
                        }
                    } else {
                        if (rn9Var13 != null) {
                            rn9Var13.d();
                        }
                        if (!S1(kl0Var4, kl0Var, indexOf)) {
                            View I14 = I1(kl0Var4);
                            ArrayList arrayList5 = this.x4;
                            int indexOf2 = arrayList5.indexOf(kl0Var);
                            if (!(I14 instanceof zs9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = zs9.z(kl0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) zs9.z(kl0Var.b));
                                zs9.b(kl0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                z2();
                                z4();
                                ahcVar.O(false);
                                rn9 rn9Var16 = this.R3;
                                if (rn9Var16 != null) {
                                    rn9Var16.h();
                                }
                                post(new ao9(this, kl0Var4, length2, (byte) 5));
                                return true;
                            }
                            zs9 zs9Var2 = (zs9) I14;
                            tm9 editText3 = zs9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = zs9.z(kl0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            zs9.b(kl0Var4.b, editText3.getText());
                            View I15 = I1(kl0Var);
                            if (!(I15 instanceof zs9) || (text = (editText = ((zs9) I15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            zs9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean z22 = z2();
                            z4();
                            if (z22) {
                                ahcVar.O(false);
                                rn9 rn9Var17 = this.R3;
                                if (rn9Var17 != null) {
                                    rn9Var17.h();
                                }
                                post(new ao9(this, kl0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            ahcVar.T();
                            w4(indexOf);
                            de9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            ahcVar.s(indexOf2);
                            if ((kl0Var4.d > 0 || kl0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                ahcVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new zn9(this, itemAnimator, (byte) 2));
                            rn9 rn9Var18 = this.R3;
                            if (rn9Var18 == null) {
                                return z2;
                            }
                            rn9Var18.h();
                            return z2;
                        }
                        rn9 rn9Var19 = this.R3;
                        if (rn9Var19 != null) {
                            rn9Var19.h();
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
    public final void a5(kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        kl0 kl0Var2;
        rn9 rn9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0) {
            rn9 rn9Var2 = this.R3;
            if (rn9Var2 != null) {
                rn9Var2.d();
            }
            kl0Var.b = pageBlock;
            kl0Var.c = i;
            kl0Var.d = i2;
            kl0Var.e = z;
            kl0Var.f = z2;
            z4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || G3(((kl0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new kl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (G3(pageBlock)) {
                if (F3(pageBlock) && kl0Var.g == null) {
                    kl0Var.g = new y47();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || G3(((kl0) arrayList.get(i4)).b)) {
                    kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, kl0Var2);
                } else {
                    kl0Var2 = (kl0) arrayList.get(i4);
                }
                if (kl0Var2 == kl0Var || z3 || G3(pageBlock) || !(findFocus() instanceof tm9)) {
                    this.g3.O(false);
                    rn9Var = this.R3;
                    if (rn9Var != null) {
                        rn9Var.h();
                    }
                    post(new yn9(this, kl0Var2, (byte) 17));
                }
                Z1();
                rn9 rn9Var3 = this.R3;
                if (rn9Var3 != null) {
                    rn9Var3.h();
                }
                View I1 = I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(zs9Var.getEditText().length());
                    return;
                }
                return;
            }
            kl0Var2 = kl0Var;
            if (kl0Var2 == kl0Var) {
            }
            this.g3.O(false);
            rn9Var = this.R3;
            if (rn9Var != null) {
            }
            post(new yn9(this, kl0Var2, (byte) 17));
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
            kl0 kl0Var = (kl0) arrayList6.get(i6);
            ArrayList arrayList7 = kl0Var.j;
            ArrayList arrayList8 = kl0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (kl0Var.i) {
                if (!arrayList.isEmpty()) {
                    tg4.w(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new dm9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((dm9) arrayList.get(i9));
                }
                int max = Math.max(i5, kl0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = kl0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(dm9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !G3(kl0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(kl0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new dm9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new dm9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (z3(kl0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) kl0Var.b).open;
                    dm9.a();
                    arrayList.add(new dm9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (zs9.n(kl0Var.b)) {
                    dm9.a();
                    arrayList7.add(new dm9());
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
    public final boolean b4(kl0 kl0Var, boolean z) {
        int i;
        rn9 rn9Var;
        int indexOf = this.t3.indexOf(kl0Var);
        if (indexOf >= 0) {
            View I1 = I1(kl0Var);
            if (I1 instanceof zs9) {
                zs9 zs9Var = (zs9) I1;
                if (zs9Var.getEditText().isFocused()) {
                    i = zs9Var.getEditText().getSelectionEnd();
                    rn9Var = this.R3;
                    if (rn9Var != null) {
                        rn9Var.d();
                    }
                    if (s3(indexOf, z, false)) {
                        z4();
                        if (findFocus() instanceof tm9) {
                            Z1();
                        } else {
                            this.g3.O(false);
                        }
                        rn9 rn9Var2 = this.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new ao9(this, kl0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            rn9Var = this.R3;
            if (rn9Var != null) {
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
        ls9 ls9Var;
        int[] k5;
        int[] k52;
        ArrayList arrayList;
        boolean z;
        int length;
        am9 am9Var;
        zs9 zs9Var;
        int l;
        if (this.t3.isEmpty()) {
            return false;
        }
        ro9 ro9Var = this.v3;
        boolean w = ro9Var.w();
        SparseIntArray sparseIntArray = ro9Var.y0;
        icb icbVar = ro9Var.m0;
        ltb ltbVar = null;
        if (w) {
            int i = ro9Var.p0;
            if (i == ro9Var.s0) {
                View I4 = I4(i);
                if ((I4 instanceof ls9) && (((k5 = k5((ls9Var = (ls9) I4))) == null || ro9Var.q0 != 0 || ro9Var.r0 != 0 || ro9Var.t0 != k5[0] || ro9Var.u0 != k5[1]) && (k52 = k5(ls9Var)) != null)) {
                    int i2 = k52[0];
                    int i3 = k52[1];
                    ArrayList arrayList2 = ro9Var.A0;
                    int c0 = ro9Var.c0(ls9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        ro9Var.W = ls9Var;
                        ro9Var.s0 = c0;
                        ro9Var.p0 = c0;
                        ro9Var.q0 = 0;
                        ro9Var.t0 = i2;
                        ro9Var.r0 = 0;
                        ro9Var.u0 = i3;
                        ro9Var.u = 0;
                        ro9Var.v = i3;
                        ro9Var.B0 = c0;
                        ro9Var.D0 = 0;
                        ro9Var.C0 = 0;
                        ro9Var.g0(ls9Var, c0);
                        arrayList2.clear();
                        ls9Var.k(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            ro9Var.a = ((wtb) arrayList2.get(0)).getX();
                            ro9Var.b = ((wtb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            ro9Var.a = ((wtb) arrayList2.get(0)).getX();
                            ro9Var.b = ((wtb) arrayList2.get(0)).getY();
                        }
                        xtb xtbVar = ro9Var.C;
                        if (xtbVar != null) {
                            xtbVar.setVisibility(0);
                        }
                        ro9Var.S();
                        ro9Var.v();
                        ro9Var.t();
                        pl.r(icbVar);
                        pl.e3(icbVar);
                        o8f o8fVar = ro9Var.D;
                        if (o8fVar != null) {
                            o8fVar.a(true);
                        }
                        ls9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            tm9 R2 = R2();
            if (R2 != 0 && R2.getText() != null && (length = R2.getText().length()) > 0) {
                ls9 W2 = W2(R2);
                if (W2 != null) {
                    if (R2 == W2.getTitleEditText()) {
                        l = 0;
                    } else {
                        os9 q = W2.q(R2);
                        l = q != null ? W2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        R2.setSelection(R2.getSelectionEnd());
                        z = ro9Var.i0(W2, l, 0, length);
                    }
                } else {
                    if (!(R2 instanceof am9)) {
                        ViewParent parent = R2.getParent();
                        while (true) {
                            if (parent == null) {
                                am9Var = null;
                                break;
                            }
                            if (parent instanceof am9) {
                                am9Var = (am9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        am9Var = (am9) R2;
                    }
                    if (am9Var instanceof ltb) {
                        R2.setSelection(R2.getSelectionEnd());
                        z = ro9Var.i0((ltb) am9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = R2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                zs9Var = null;
                                break;
                            }
                            if (parent2 instanceof zs9) {
                                zs9Var = (zs9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (zs9Var != null) {
                            int i4 = R2 == zs9Var.getAuthorEditText() ? 1 : 0;
                            R2.setSelection(R2.getSelectionEnd());
                            z = ro9Var.i0(zs9Var, i4, 0, length);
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
            kl0 kl0Var = (kl0) arrayList.get(i5);
            long j = kl0Var.t;
            if (j != 0) {
                ro9Var.W(i5, bt9.l((TL_iv.RichText) this.u3.get(Long.valueOf(j))));
            } else {
                ro9Var.W(i5, zs9.y(kl0Var.b));
                if (zs9.n(kl0Var.b)) {
                    String l2 = bt9.l(zs9.h(kl0Var.b));
                    if (!l2.isEmpty()) {
                        ro9Var.w0.put(65536 + i5, mtb.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        kl0 kl0Var2 = (kl0) arrayList.get(size);
        String l3 = (kl0Var2.t == 0 && zs9.n(kl0Var2.b)) ? bt9.l(zs9.h(kl0Var2.b)) : "";
        if (l3.isEmpty()) {
            ro9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (ro9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= ro9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = ro9Var.F.getChildAt(i6);
                    if (childAt instanceof ltb) {
                        ltb ltbVar2 = (ltb) childAt;
                        if (ro9Var.c0(ltbVar2) == size) {
                            ltbVar = ltbVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            ro9Var.W = ltbVar;
            ro9Var.u = 0;
            ro9Var.v = length2;
            ro9Var.p0 = 0;
            ro9Var.s0 = size;
            ro9Var.q0 = 0;
            ro9Var.t0 = 1;
            ro9Var.r0 = 0;
            ro9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            ro9Var.B0 = 0;
            ro9Var.D0 = 0;
            ro9Var.C0 = 0;
            xtb xtbVar2 = ro9Var.C;
            if (xtbVar2 != null) {
                xtbVar2.setVisibility(0);
            }
            ro9Var.S();
            ro9Var.v();
            ro9Var.t();
            pl.r(icbVar);
            pl.e3(icbVar);
            o8f o8fVar2 = ro9Var.D;
            if (o8fVar2 != null) {
                o8fVar2.a(true);
            }
        }
        return true;
    }

    public final void c2(e97 e97Var) {
        TLRPC.Document F0;
        if (e97Var == null || (F0 = e97Var.F0()) == null) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        kl0 kl0Var = new kl0(pageblockaudio, 0, 0);
        y47 y47Var = new y47();
        kl0Var.g = y47Var;
        y47Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = e97Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            y47 y47Var2 = kl0Var.g;
            y47Var2.i = F0;
            y47Var2.e = str;
            y47Var2.a = (byte) 1;
            y47Var2.f = 0.0f;
        } else {
            y47Var.h = F0;
            y47Var.i = F0;
            y47Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        w3(kl0Var);
        if (z) {
            y47 y47Var3 = kl0Var.g;
            String str2 = y47Var3.e;
            IdentityHashMap identityHashMap = this.h4;
            gq9 gq9Var = (gq9) identityHashMap.remove(y47Var3);
            if (gq9Var != null) {
                gq9Var.b();
            }
            gq9 gq9Var2 = new gq9(this.n3, str2, F0, new po9(this, y47Var3, kl0Var));
            identityHashMap.put(y47Var3, gq9Var2);
            gq9Var2.d();
        }
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        this.p3.onContentChanged();
    }

    public final boolean c3() {
        ArrayList arrayList = this.t3;
        kl0 kl0Var = arrayList.isEmpty() ? null : (kl0) a10.g(1, arrayList);
        if (kl0Var != null && !G3(kl0Var.b) && !kl0Var.i && !z3(kl0Var) && !M2(kl0Var.b)) {
            if (!(I1(kl0Var) instanceof zs9)) {
                return false;
            }
            g3(kl0Var);
            return true;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(kl0Var2);
        this.g3.O(false);
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        post(new yn9(this, kl0Var2, (byte) 20));
        return true;
    }

    public final void c4() {
        if (this.Q3) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.h();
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
        os9 m;
        int lineForVertical3;
        if (view != 0) {
            ro9 ro9Var = this.v3;
            if (!ro9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof zs9) {
                    zs9 zs9Var = (zs9) view;
                    tm9 tm9Var = zs9Var.h;
                    tm9 tm9Var2 = zs9Var.f;
                    LinearLayout linearLayout = zs9Var.b;
                    if (zs9.x(tm9Var2, tm9Var2.getLeft() + linearLayout.getLeft(), tm9Var2.getTop() + linearLayout.getTop(), left, top) || (tm9Var.getVisibility() == 0 && zs9.x(tm9Var, tm9Var.getLeft(), tm9Var.getTop(), left, top))) {
                        ro9Var.j0(zs9Var, left, top);
                        ro9Var.k0();
                        return true;
                    }
                } else if (view instanceof ls9) {
                    ls9 ls9Var = (ls9) view;
                    ks9 ks9Var = ls9Var.x;
                    hp9 hp9Var = ls9Var.s;
                    ns9 ns9Var = ls9Var.w;
                    TL_iv.pageTableCell o = ls9Var.o(left, top);
                    if (o != null && (m = ns9Var.m(o)) != null) {
                        tm9 tm9Var3 = m.a;
                        int scrollX = hp9Var.getScrollX() + (((left - hp9Var.getLeft()) - ks9Var.getLeft()) - ns9Var.getLeft());
                        int top2 = ((top - hp9Var.getTop()) - ks9Var.getTop()) - ns9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - tm9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - tm9Var3.getTop();
                        Layout layout = tm9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - tm9Var3.getPaddingTop();
                            int paddingLeft = left2 - tm9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    tm9 tm9Var4 = ls9Var.r;
                    Layout layout2 = tm9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (tm9Var4.getPaddingLeft() + tm9Var4.getLeft());
                        int paddingTop2 = top - (tm9Var4.getPaddingTop() + tm9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof am9) {
                    if (((am9) view).a(left, top)) {
                        ro9Var.j0(view, left, top);
                        ro9Var.k0();
                        return true;
                    }
                } else if (view instanceof hm9) {
                    hm9 hm9Var = (hm9) view;
                    tm9 tm9Var5 = hm9Var.d;
                    Layout layout3 = tm9Var5.getLayout();
                    if (layout3 != null && tm9Var5.length() != 0) {
                        int paddingLeft3 = left - (tm9Var5.getPaddingLeft() + tm9Var5.getLeft());
                        int paddingTop3 = top - (tm9Var5.getPaddingTop() + tm9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = pl.M(24.0f);
                            int max = Math.max(0, (tm9Var5.getWidth() - tm9Var5.getPaddingLeft()) - tm9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                ro9Var.j0(hm9Var, left, top);
                                ro9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof wp9) {
                    wp9 wp9Var = (wp9) view;
                    if (wp9Var.x != null) {
                        int[] iArr = new int[4];
                        wp9Var.h(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            ro9Var.j0(view, left, top);
                            ro9Var.k0();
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

    public final void d3(kl0 kl0Var, boolean z) {
        View I1 = I1(kl0Var);
        if (!(I1 instanceof ds9)) {
            e3(kl0Var, z);
            return;
        }
        tm9 tm9Var = ((ds9) I1).r;
        tm9Var.P();
        tm9Var.setSelection(z ? tm9Var.length() : 0);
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
        tm9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        ro9 ro9Var = this.v3;
        if (N3) {
            int i = ro9Var.p0;
            int i2 = ro9Var.q0;
            if (i2 != ro9Var.t0 || (W4 = W4(i, i2)) == null || (w5 = io9.w(ro9Var.r0, ro9Var.u0, (length5 = W4.length()), 0)) >= (g5 = io9.g(ro9Var.r0, ro9Var.u0, length5, 0))) {
                return;
            }
            rn9 rn9Var = this.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            if (bt9.h(W4.getText(), w5, g5)) {
                bt9.n(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                rn9 rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
                }
                v4();
            }
            W4.V1 = w5;
            W4.W1 = g5;
            W4.D();
            return;
        }
        if (A3()) {
            int i3 = ro9Var.p0;
            tm9 K2 = K2(i3);
            if (K2 == null || (w4 = io9.w(ro9Var.r0, ro9Var.u0, (length4 = K2.length()), 0)) >= (g4 = io9.g(ro9Var.r0, ro9Var.u0, length4, 0))) {
                return;
            }
            rn9 rn9Var3 = this.R3;
            if (rn9Var3 != null) {
                rn9Var3.d();
            }
            if (bt9.h(K2.getText(), w4, g4)) {
                bt9.n(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                rn9 rn9Var4 = this.R3;
                if (rn9Var4 != null) {
                    rn9Var4.h();
                }
                v4();
            }
            K2.V1 = w4;
            K2.W1 = g4;
            K2.D();
            return;
        }
        if (y3()) {
            int i4 = ro9Var.p0;
            tm9 u2 = u2(i4);
            if (u2 == null || (w3 = io9.w(ro9Var.r0, ro9Var.u0, (length3 = u2.length()), 0)) >= (g3 = io9.g(ro9Var.r0, ro9Var.u0, length3, 0))) {
                return;
            }
            rn9 rn9Var5 = this.R3;
            if (rn9Var5 != null) {
                rn9Var5.d();
            }
            if (bt9.h(u2.getText(), w3, g3)) {
                bt9.n(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                rn9 rn9Var6 = this.R3;
                if (rn9Var6 != null) {
                    rn9Var6.h();
                }
                v4();
            }
            u2.V1 = w3;
            u2.W1 = g3;
            u2.D();
            return;
        }
        if (I3()) {
            int i5 = ro9Var.p0;
            tm9 q4 = q4(i5);
            if (q4 == null || (w2 = io9.w(ro9Var.r0, ro9Var.u0, (length2 = q4.length()), 0)) >= (g2 = io9.g(ro9Var.r0, ro9Var.u0, length2, 0))) {
                return;
            }
            rn9 rn9Var7 = this.R3;
            if (rn9Var7 != null) {
                rn9Var7.d();
            }
            if (bt9.h(q4.getText(), w2, g2)) {
                bt9.n(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                rn9 rn9Var8 = this.R3;
                if (rn9Var8 != null) {
                    rn9Var8.h();
                }
                v4();
            }
            q4.V1 = w2;
            q4.W1 = g2;
            q4.D();
            return;
        }
        zs9 O4 = O4();
        if (O4 == null || (w = io9.w(ro9Var.r0, ro9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = io9.g(ro9Var.r0, ro9Var.u0, length, 0))) {
            return;
        }
        rn9 rn9Var9 = this.R3;
        if (rn9Var9 != null) {
            rn9Var9.d();
        }
        if (bt9.h(O4.getEditText().getText(), w, g)) {
            bt9.n(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            rn9 rn9Var10 = this.R3;
            if (rn9Var10 != null) {
                rn9Var10.h();
            }
            v4();
        }
        tm9 editText = O4.getEditText();
        editText.V1 = w;
        editText.W1 = g;
        O4.getEditText().D();
    }

    public final void d5(kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (kl0Var == null) {
            kl0Var = g5();
        }
        kl0 kl0Var2 = kl0Var;
        if (kl0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.t3;
        if (arrayList.indexOf(kl0Var2) < 0 || z3(kl0Var2) || kl0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = kl0Var2.b;
        if (pageBlock != pageBlock2 && C3(pageBlock2) && C3(pageBlock)) {
            zs9 w2 = w2(arrayList.indexOf(kl0Var2));
            zs9.b(pageBlock, w2 != null ? w2.getEditText().getText() : zs9.z(kl0Var2.b));
            TL_iv.RichText h = zs9.h(kl0Var2.b);
            if (h != null && zs9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        a5(kl0Var2, pageBlock, i, i2, z, z2);
    }

    @Override // fhc, td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        kl0 kl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        kl0 kl0Var2;
        kl0 kl0Var3;
        float f;
        kl0 kl0Var4;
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
                kl0 kl0Var5 = (S < 0 || S >= arrayList.size()) ? null : (kl0) arrayList.get(S);
                if (kl0Var5 != null) {
                    ArrayList arrayList3 = kl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    ph9 ph9Var = new ph9(this);
                    this.y4 = ph9Var;
                    ph9Var.a(null, null, null, this.o3, 1);
                    h6f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    kl0 kl0Var6 = null;
                    kl0 kl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            kl0Var = (S2 < 0 || S2 >= arrayList.size()) ? null : (kl0) arrayList.get(S2);
                            if (kl0Var != null) {
                                ArrayList arrayList4 = kl0Var.k;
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
                            kl0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            kl0Var2 = kl0Var6;
                            kl0Var3 = kl0Var7;
                            f = f3;
                        } else {
                            int r4 = r4(i6, kl0Var6, true);
                            l2 = l;
                            int r42 = r4(i6, kl0Var7, false);
                            if (f4 - f2 <= pl.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = pl.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = pl.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = wx6.y(16.0f, getWidth(), M);
                                if (y - M2 > pl.M(8.0f)) {
                                    float floor = (float) Math.floor(tla.T0 / 3.0f);
                                    RectF rectF = pl.P;
                                    rectF.set(M2, r4 + f2, y, f4 - r42);
                                    kl0Var2 = kl0Var6;
                                    kl0Var3 = kl0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            kl0Var2 = kl0Var6;
                            kl0Var3 = kl0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            kl0Var7 = kl0Var3;
                            f3 = f;
                            kl0Var4 = kl0Var2;
                        } else {
                            if (z2) {
                                kl0Var4 = kl0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                kl0Var4 = kl0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (kl0Var == null || kl0Var != this.a4) {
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
                            kl0Var7 = kl0Var;
                        }
                        i7++;
                        kl0Var6 = kl0Var4;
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
            rn9 rn9Var = this.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            kl0 kl0Var = new kl0(pageblockdocument, 0, 0);
            y47 y47Var = new y47();
            kl0Var.g = y47Var;
            y47Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                y47Var.h = document;
                y47Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !cq1.u(str)) {
                    return;
                }
                y47 y47Var2 = kl0Var.g;
                y47Var2.h = document;
                y47Var2.e = str;
                y47Var2.a = (byte) 1;
                y47Var2.f = 0.0f;
            }
            w3(kl0Var);
            if (z) {
                y47 y47Var3 = kl0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                gq9 gq9Var = (gq9) identityHashMap.remove(y47Var3);
                if (gq9Var != null) {
                    gq9Var.b();
                }
                gq9 gq9Var2 = new gq9(this.n3, str, document, new oo9(this, y47Var3, kl0Var, str));
                identityHashMap.put(y47Var3, gq9Var2);
                gq9Var2.d();
            }
            rn9 rn9Var2 = this.R3;
            if (rn9Var2 != null) {
                rn9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void e3(kl0 kl0Var, boolean z) {
        View I1 = I1(kl0Var);
        if (!(I1 instanceof ls9)) {
            if (z && (I1 instanceof zs9)) {
                zs9 zs9Var = (zs9) I1;
                if (zs9Var.l()) {
                    zs9Var.f();
                    return;
                }
            }
            tm9 U3 = U3(I1);
            if (U3 == null) {
                f3(kl0Var);
                return;
            }
            U3.P();
            if (z) {
                U3.setSelection(U3.length());
                return;
            }
            return;
        }
        ls9 ls9Var = (ls9) I1;
        tm9 tm9Var = ls9Var.r;
        kqb kqbVar = ls9Var.G;
        if (kqbVar != null) {
            if (!z) {
                tm9Var.P();
                tm9Var.setSelection(0);
            } else {
                if (kqbVar.g.isEmpty()) {
                    return;
                }
                os9 m = ls9Var.w.m((TL_iv.pageTableCell) a10.g(1, ls9Var.G.g));
                if (m != null) {
                    tm9 tm9Var2 = m.a;
                    tm9Var2.P();
                    tm9Var2.setSelection(tm9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e4(int i) {
        rn9 rn9Var;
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
        rn9 rn9Var2;
        int i4;
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w()) {
            return;
        }
        boolean N3 = N3();
        bp9 bp9Var = this.p3;
        int i5 = 0;
        if (N3) {
            int i6 = ro9Var.p0;
            int i7 = ro9Var.q0;
            int i8 = ro9Var.t0;
            int i9 = ro9Var.r0;
            int i10 = ro9Var.u0;
            boolean M3 = M3(i, i6, i7, i9, i8, i10);
            int y2 = !M3 ? y2(i) : 0;
            rn9 rn9Var3 = this.R3;
            if (rn9Var3 != null) {
                rn9Var3.d();
            }
            this.Q3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                tm9 W4 = W4(i6, i11);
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
            if (z2 && (rn9Var2 = this.R3) != null) {
                rn9Var2.h();
            }
            bp9Var.d();
            if (z2) {
                v4();
                return;
            }
            return;
        }
        if (A3()) {
            int i15 = ro9Var.p0;
            tm9 K2 = K2(i15);
            if (K2 == null || (w3 = io9.w(ro9Var.r0, ro9Var.u0, (length3 = K2.length()), 0)) >= (g3 = io9.g(ro9Var.r0, ro9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (K2.c(w3, g3) & i) == 0;
            rn9 rn9Var4 = this.R3;
            if (rn9Var4 != null) {
                rn9Var4.d();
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
            rn9 rn9Var5 = this.R3;
            if (rn9Var5 != null) {
                rn9Var5.h();
            }
            bp9Var.d();
            v4();
            return;
        }
        if (y3()) {
            int i16 = ro9Var.p0;
            tm9 u2 = u2(i16);
            if (u2 == null || (w2 = io9.w(ro9Var.r0, ro9Var.u0, (length2 = u2.length()), 0)) >= (g2 = io9.g(ro9Var.r0, ro9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (u2.c(w2, g2) & i) == 0;
            int y23 = z4 ? y2(i) : 0;
            rn9 rn9Var6 = this.R3;
            if (rn9Var6 != null) {
                rn9Var6.d();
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
            rn9 rn9Var7 = this.R3;
            if (rn9Var7 != null) {
                rn9Var7.h();
            }
            bp9Var.d();
            v4();
            return;
        }
        boolean I3 = I3();
        int i17 = ro9Var.p0;
        if (I3) {
            tm9 q4 = q4(i17);
            if (q4 == null || (w = io9.w(ro9Var.r0, ro9Var.u0, (length = q4.length()), 0)) >= (g = io9.g(ro9Var.r0, ro9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (q4.c(w, g) & i) == 0;
            int y24 = z5 ? y2(i) : 0;
            rn9 rn9Var8 = this.R3;
            if (rn9Var8 != null) {
                rn9Var8.d();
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
            rn9 rn9Var9 = this.R3;
            if (rn9Var9 != null) {
                rn9Var9.h();
            }
            bp9Var.d();
            v4();
            return;
        }
        int i18 = ro9Var.s0;
        int i19 = ro9Var.r0;
        int i20 = ro9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.x4.size()) {
            return;
        }
        int i21 = i;
        boolean L3 = L3(i21, i17, i19, i18, i20);
        boolean z6 = !L3;
        int y25 = !L3 ? y2(i21) : 0;
        rn9 rn9Var10 = this.R3;
        if (rn9Var10 != null) {
            rn9Var10.d();
        }
        this.Q3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            kl0 G4 = G4(i22);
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
                        zs9 w22 = w2(i22);
                        if (w22 != null) {
                            mp4 styleDelegate = w22.getStyleDelegate();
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
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(zs9.z(G4.b));
                            if (L3 || y25 == 0) {
                                i2 = y25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = y25;
                                i3 = max3;
                                bt9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            bt9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            zs9.b(G4.b, spannableStringBuilder);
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
        if (z8 && (rn9Var = this.R3) != null) {
            rn9Var.h();
        }
        bp9Var.d();
        if (z8) {
            v4();
        }
    }

    public final void e5(kl0 kl0Var, TL_iv.PageBlock pageBlock) {
        if (kl0Var == null) {
            kl0Var = g5();
        }
        kl0 kl0Var2 = kl0Var;
        if (kl0Var2 == null) {
            return;
        }
        d5(kl0Var2, pageBlock, kl0Var2.c, kl0Var2.d, kl0Var2.e, kl0Var2.f);
    }

    public final void f2(Uri uri) {
        if (uri != null) {
            kl0 kl0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                ef4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.b(new j65(this, uri, startsWith, str2, i, kl0Var));
        }
    }

    public final void f3(kl0 kl0Var) {
        View I1 = I1(kl0Var);
        if (I1 instanceof zs9) {
            ((zs9) I1).A();
        } else if (I1 instanceof hm9) {
            ((hm9) I1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4(View view) {
        dp9 dp9Var;
        tm9 editText;
        tm9 tm9Var;
        cp9 cp9Var = null;
        if (m2()) {
            boolean N3 = N3();
            ro9 ro9Var = this.v3;
            if (N3) {
                int i = ro9Var.p0;
                int i2 = ro9Var.q0;
                if (i2 == ro9Var.t0) {
                    editText = W4(i, i2);
                    tm9Var = editText;
                    if (tm9Var != null) {
                        int length = tm9Var.length();
                        dp9Var = this;
                        cp9Var = new cp9(dp9Var, tm9Var, io9.w(ro9Var.r0, ro9Var.u0, length, 0), io9.g(ro9Var.r0, ro9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (A3()) {
                    editText = K2(ro9Var.p0);
                } else if (y3()) {
                    editText = u2(ro9Var.p0);
                } else if (I3()) {
                    editText = q4(ro9Var.p0);
                } else {
                    zs9 O4 = O4();
                    if (O4 != null) {
                        editText = O4.getEditText();
                    }
                }
                tm9Var = editText;
                if (tm9Var != null) {
                }
            }
            if (cp9Var == null) {
                dp9Var.q3(false);
                dp9Var.p3.u(cp9Var, view);
                return;
            }
            return;
        }
        dp9Var = this;
        if (cp9Var == null) {
        }
    }

    public final void f5(kl0 kl0Var, int i) {
        if (kl0Var == null) {
            kl0Var = g5();
        }
        kl0 kl0Var2 = kl0Var;
        if (kl0Var2 == null) {
            return;
        }
        if (i == 0) {
            d5(kl0Var2, kl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, kl0Var2.c);
        int max2 = i == 2 ? Math.max(1, kl0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = kl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        d5(kl0Var2, pageBlock, max, max2, z, z && kl0Var2.f);
    }

    public final void g2(ws6 ws6Var) {
        dp9 dp9Var;
        String str = ws6Var.h;
        if (str == null) {
            str = ws6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        boolean c = cq9.c(ws6Var);
        kl0 kl0Var = new kl0((ws6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        kl0Var.g = W3(ws6Var, str2);
        w3(kl0Var);
        y47 y47Var = kl0Var.g;
        if (c) {
            T4(kl0Var, y47Var, ws6Var);
            dp9Var = this;
        } else {
            dp9Var = this;
            dp9Var.U4(kl0Var, y47Var, str2, ws6Var.b, ws6Var.F, ws6Var.G, ws6Var.E);
        }
        rn9 rn9Var2 = dp9Var.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        dp9Var.p3.onContentChanged();
    }

    public final void g3(kl0 kl0Var) {
        View I1 = I1(kl0Var);
        if (I1 instanceof zs9) {
            zs9 zs9Var = (zs9) I1;
            zs9Var.A();
            tm9 editText = zs9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (I1 instanceof hm9) {
            hm9 hm9Var = (hm9) I1;
            hm9Var.d.P();
            tm9 editText2 = hm9Var.getEditText();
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
        tm9 W4;
        int length5;
        int w5;
        int g5;
        boolean N3 = N3();
        bp9 bp9Var = this.p3;
        ro9 ro9Var = this.v3;
        if (N3) {
            int i = ro9Var.p0;
            int i2 = ro9Var.q0;
            if (i2 != ro9Var.t0 || (W4 = W4(i, i2)) == null || (w5 = io9.w(ro9Var.r0, ro9Var.u0, (length5 = W4.length()), 0)) >= (g5 = io9.g(ro9Var.r0, ro9Var.u0, length5, 0))) {
                return;
            }
            boolean h = bt9.h(W4.getText(), w5, g5);
            rn9 rn9Var = this.R3;
            if (h) {
                if (rn9Var != null) {
                    rn9Var.d();
                }
                bt9.n(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                rn9 rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
                }
                bp9Var.d();
                v4();
                return;
            }
            if (rn9Var != null) {
                rn9Var.d();
            }
            if (bt9.g(W4.getText(), w5, g5)) {
                bt9.m(W4.getText(), w5, g5);
                W4.f();
                m4(i, i2);
                rn9 rn9Var3 = this.R3;
                if (rn9Var3 != null) {
                    rn9Var3.h();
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
            int i3 = ro9Var.p0;
            tm9 K2 = K2(i3);
            if (K2 == null || (w4 = io9.w(ro9Var.r0, ro9Var.u0, (length4 = K2.length()), 0)) >= (g4 = io9.g(ro9Var.r0, ro9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = bt9.h(K2.getText(), w4, g4);
            rn9 rn9Var4 = this.R3;
            if (h2) {
                if (rn9Var4 != null) {
                    rn9Var4.d();
                }
                bt9.n(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                rn9 rn9Var5 = this.R3;
                if (rn9Var5 != null) {
                    rn9Var5.h();
                }
                bp9Var.d();
                v4();
                return;
            }
            if (rn9Var4 != null) {
                rn9Var4.d();
            }
            if (bt9.g(K2.getText(), w4, g4)) {
                bt9.m(K2.getText(), w4, g4);
                K2.f();
                k4(i3);
                rn9 rn9Var6 = this.R3;
                if (rn9Var6 != null) {
                    rn9Var6.h();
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
            int i4 = ro9Var.p0;
            tm9 u2 = u2(i4);
            if (u2 == null || (w3 = io9.w(ro9Var.r0, ro9Var.u0, (length3 = u2.length()), 0)) >= (g3 = io9.g(ro9Var.r0, ro9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = bt9.h(u2.getText(), w3, g3);
            rn9 rn9Var7 = this.R3;
            if (h3) {
                if (rn9Var7 != null) {
                    rn9Var7.d();
                }
                bt9.n(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                rn9 rn9Var8 = this.R3;
                if (rn9Var8 != null) {
                    rn9Var8.h();
                }
                bp9Var.d();
                v4();
                return;
            }
            if (rn9Var7 != null) {
                rn9Var7.d();
            }
            if (bt9.g(u2.getText(), w3, g3)) {
                bt9.m(u2.getText(), w3, g3);
                u2.f();
                j4(i4);
                rn9 rn9Var9 = this.R3;
                if (rn9Var9 != null) {
                    rn9Var9.h();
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
            int i5 = ro9Var.p0;
            tm9 q4 = q4(i5);
            if (q4 == null || (w2 = io9.w(ro9Var.r0, ro9Var.u0, (length2 = q4.length()), 0)) >= (g2 = io9.g(ro9Var.r0, ro9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = bt9.h(q4.getText(), w2, g2);
            rn9 rn9Var10 = this.R3;
            if (h4) {
                if (rn9Var10 != null) {
                    rn9Var10.d();
                }
                bt9.n(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                rn9 rn9Var11 = this.R3;
                if (rn9Var11 != null) {
                    rn9Var11.h();
                }
                bp9Var.d();
                v4();
                return;
            }
            if (rn9Var10 != null) {
                rn9Var10.d();
            }
            if (bt9.g(q4.getText(), w2, g2)) {
                bt9.m(q4.getText(), w2, g2);
                q4.f();
                l4(i5);
                rn9 rn9Var12 = this.R3;
                if (rn9Var12 != null) {
                    rn9Var12.h();
                }
                v4();
            }
            q4.V1 = w2;
            q4.W1 = g2;
            q3(false);
            M4(q4);
            return;
        }
        zs9 O4 = O4();
        if (O4 == null || (w = io9.w(ro9Var.r0, ro9Var.u0, (length = O4.getEditText().length()), 0)) >= (g = io9.g(ro9Var.r0, ro9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = bt9.h(O4.getEditText().getText(), w, g);
        rn9 rn9Var13 = this.R3;
        if (h5) {
            if (rn9Var13 != null) {
                rn9Var13.d();
            }
            bt9.n(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            rn9 rn9Var14 = this.R3;
            if (rn9Var14 != null) {
                rn9Var14.h();
            }
            bp9Var.d();
            v4();
            return;
        }
        if (rn9Var13 != null) {
            rn9Var13.d();
        }
        if (bt9.g(O4.getEditText().getText(), w, g)) {
            bt9.m(O4.getEditText().getText(), w, g);
            O4.getEditText().f();
            O4.w();
            rn9 rn9Var15 = this.R3;
            if (rn9Var15 != null) {
                rn9Var15.h();
            }
            v4();
        }
        tm9 editText = O4.getEditText();
        editText.V1 = w;
        editText.W1 = g;
        q3(false);
        M4(O4.getEditText());
    }

    public final kl0 g5() {
        ro9 ro9Var;
        int i;
        kl0 S2 = S2();
        return (S2 == null && (ro9Var = this.v3) != null && ro9Var.w() && (i = ro9Var.p0) == ro9Var.s0) ? G4(i) : S2;
    }

    public tm9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof tm9) {
            return (tm9) findFocus;
        }
        return null;
    }

    public sp9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public mtb getTextSelectionHelper() {
        return this.v3;
    }

    public final void h2(ls9 ls9Var) {
        ls9 ls9Var2 = this.q4;
        if (ls9Var2 != null && ls9Var2 != ls9Var) {
            LinkedHashSet linkedHashSet = ls9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ls9Var2.w.invalidate();
                ls9Var2.v();
            }
        }
        this.q4 = ls9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        ls9Var.setCellSelectionListener(this.u4);
        ro9 ro9Var = this.v3;
        if (ro9Var != null && ro9Var.w()) {
            ro9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void h3(kl0 kl0Var) {
        View I1 = I1(kl0Var);
        if (I1 instanceof zs9) {
            zs9 zs9Var = (zs9) I1;
            zs9Var.A();
            zs9Var.getEditText().setSelection(0);
        } else if (I1 instanceof hm9) {
            hm9 hm9Var = (hm9) I1;
            hm9Var.d.P();
            hm9Var.getEditText().setSelection(0);
        }
    }

    public final void h4() {
        tm9 editText;
        Runnable un9Var;
        int length;
        final int w;
        final int g;
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (N3()) {
            int i = ro9Var.p0;
            int i2 = ro9Var.q0;
            if (i2 != ro9Var.t0) {
                return;
            }
            editText = W4(i, i2);
            un9Var = new bo9(this, i, i2, (byte) 1);
        } else if (A3()) {
            int i3 = ro9Var.p0;
            editText = K2(i3);
            un9Var = new tn9(this, i3, b2);
        } else if (y3()) {
            int i4 = ro9Var.p0;
            editText = u2(i4);
            un9Var = new tn9(this, i4, b);
        } else if (I3()) {
            int i5 = ro9Var.p0;
            editText = q4(i5);
            un9Var = new tn9(this, i5, (byte) 2);
        } else {
            zs9 O4 = O4();
            if (O4 == null) {
                return;
            }
            editText = O4.getEditText();
            un9Var = new un9(O4, b2);
        }
        final tm9 tm9Var = editText;
        final Runnable runnable = un9Var;
        if (tm9Var == null || (w = io9.w(ro9Var.r0, ro9Var.u0, (length = tm9Var.length()), 0)) > (g = io9.g(ro9Var.r0, ro9Var.u0, length, 0))) {
            return;
        }
        Editable text = tm9Var.getText();
        int i6 = xp6.h;
        String str = null;
        if (text != null) {
            xp6[] xp6VarArr = (xp6[]) text.getSpans(w, g, xp6.class);
            if (xp6VarArr.length > 0) {
                str = xp6VarArr[0].a;
            }
        }
        if (str == null) {
            str = tm9Var.getText().subSequence(w, g).toString();
        }
        final float M = pl.M(tla.R0 + 4);
        int i7 = lvb.G6;
        hvb hvbVar = this.o3;
        final int v0 = lvb.v0(i7, hvbVar);
        j92.o0(getContext(), str, new fkc() { // from class: go9
            @Override // fkc
            public final void a(Object obj) {
                xp6 a;
                String str2 = (String) obj;
                dp9 dp9Var = dp9.this;
                dp9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = xp6.a(str2, v0, M)) == null) {
                    return;
                }
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.d();
                }
                ro9 ro9Var2 = dp9Var.v3;
                if (ro9Var2 != null) {
                    ro9Var2.e(false);
                }
                tm9 tm9Var2 = tm9Var;
                tm9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = tm9Var2.getText();
                int max = Math.max(0, Math.min(w, text2.length()));
                text2.replace(max, Math.max(max, Math.min(g, text2.length())), spannableString);
                runnable.run();
                rn9 rn9Var2 = dp9Var.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
                }
                dp9Var.p3.onContentChanged();
                int min = Math.min(max + 1, tm9Var2.length());
                tm9Var2.P();
                dp9Var.post(new fo9(tm9Var2, min, (byte) 3));
            }
        }, hvbVar);
    }

    public final void h5(float f, float f2) {
        TL_iv.pageTableCell o;
        ls9 ls9Var = this.q4;
        if (!this.J3 || ls9Var == null || this.F3 != ls9Var || (o = ls9Var.o((int) ((f - ls9Var.getLeft()) - getLeft()), (int) ((f2 - ls9Var.getTop()) - getTop()))) == null || o == this.M3) {
            return;
        }
        this.M3 = o;
        ls9Var.y(this.L3, o);
    }

    public final uo9 i2() {
        int i;
        int i2;
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w() || I3()) {
            return null;
        }
        kl0 G4 = G4(ro9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(ro9Var.s0));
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
            kl0 kl0Var = (kl0) arrayList.get(i3);
            if (kl0Var.i || z3(kl0Var)) {
                return null;
            }
        }
        return new uo9(this, i, i2, ro9Var.r0, ro9Var.u0);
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
        dp9 dp9Var;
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
            ro9 ro9Var = this.v3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    D4 = D4(kp9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    dp9Var = this;
                }
                if (!D4.isEmpty()) {
                    ArrayList arrayList = this.t3;
                    dp9Var = this;
                    try {
                        if (dp9Var.R4(arrayList.indexOf(G4(ro9Var.p0)), arrayList.indexOf(G4(ro9Var.s0)), ro9Var.r0, ro9Var.u0, D4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            dp9Var.u3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        ef4.g(e, true);
                        coerceToText = itemAt.coerceToText(dp9Var.getContext());
                        if (coerceToText == null) {
                        }
                        dp9Var.Y1(ro9Var.p0, ro9Var.r0, ro9Var.s0, ro9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(dp9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    dp9Var.Y1(ro9Var.p0, ro9Var.r0, ro9Var.s0, ro9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            dp9Var = this;
            coerceToText = itemAt.coerceToText(dp9Var.getContext());
            if (coerceToText == null) {
            }
            dp9Var.Y1(ro9Var.p0, ro9Var.r0, ro9Var.s0, ro9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        ro9 ro9Var2 = this.v3;
        if (!isEmpty) {
        }
        dp9Var = this;
        coerceToText = itemAt.coerceToText(dp9Var.getContext());
        if (coerceToText == null) {
        }
        dp9Var.Y1(ro9Var2.p0, ro9Var2.r0, ro9Var2.s0, ro9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void i5() {
        zs9 zs9Var;
        kl0 kl0Var;
        ws9 ws9Var;
        de9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof zs9) && (kl0Var = (zs9Var = (zs9) childAt).y) != null && (ws9Var = zs9Var.E) != null) {
                zs9Var.d(kl0Var, ws9Var, zs9Var.F);
            }
        }
        post(new zn9(this, itemAnimator, b));
    }

    public final int j2(int i) {
        tm9 K2 = K2(i);
        if (K2 != null) {
            return K2.length();
        }
        zs9 w2 = w2(i);
        if (w2 != null) {
            return w2.getEditText().length();
        }
        kl0 G4 = G4(i);
        if (G4 == null) {
            return 0;
        }
        return zs9.y(G4.b).length();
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
        ls9 W2;
        int i2;
        ls9 ls9Var;
        ds9 ds9Var;
        kl0 kl0Var;
        int indexOf;
        boolean z2;
        int i3;
        tm9 U3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        zs9 zs9Var;
        kl0 X3;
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
        kl0 S2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        rn9 rn9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        ro9 ro9Var = this.v3;
        boolean w = ro9Var.w();
        if (isCtrlPressed && !isAltPressed && (rn9Var = this.R3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    rn9Var.k();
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
            ro9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = ro9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                l5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = ro9Var.q();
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
            if (I1 instanceof zs9) {
                zs9 zs9Var2 = (zs9) I1;
                tm9 editText = zs9Var2.getEditText();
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
                                    kl0 kl0Var2 = (kl0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        ro9Var.W(i22, zs9.y(((kl0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (ro9Var.i0(zs9Var2, 0, max, length2)) {
                                                KeyEvent.Callback I12 = I1(kl0Var2);
                                                if (I12 instanceof ltb) {
                                                    ro9Var.a0(0, 0, (ltb) I12);
                                                    break;
                                                } else {
                                                    z0(i21);
                                                    post(new yn9(this, kl0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (ro9Var.i0(zs9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback I13 = I1(kl0Var2);
                                            if (I13 instanceof ltb) {
                                                ro9Var.a0(0, I13 instanceof zs9 ? ((zs9) I13).getEditText().length() : 0, (ltb) I13);
                                                break;
                                            } else {
                                                z0(i21);
                                                post(new yn9(this, kl0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && x3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = ro9Var.B0;
                                        int i26 = ro9Var.D0;
                                        int i27 = ro9Var.C0;
                                        int i28 = ro9Var.p0;
                                        int i29 = ro9Var.q0;
                                        int i30 = ro9Var.r0;
                                        int i31 = ro9Var.s0;
                                        int i32 = ro9Var.t0;
                                        int i33 = ro9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View I4 = I4(i28);
                                        if (I4 != null) {
                                            if (I4 instanceof ls9) {
                                                ls9 ls9Var2 = (ls9) I4;
                                                kqb model = ls9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        tm9 n = ls9Var2.n(i34);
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
                                                                                    tm9 n2 = ls9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = ls9Var2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, kqb.o(pagetablecell2)) + b4;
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
                                                                            tm9 n3 = ls9Var2.n(i40);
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
                                                if (I4 instanceof zs9) {
                                                    Layout layout7 = ((zs9) I4).getEditText().getLayout();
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
                                                    if ((I4 instanceof lm9) || (I4 instanceof aq9) || (I4 instanceof ol9) || (I4 instanceof up9) || (I4 instanceof wp9)) {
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
                                                if (I42 instanceof ltb) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = ro9Var.a0(i12, i10, (ltb) I42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new ym2(this, i11, i12, i10, (byte) 2));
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
                                        this.x3 = z6 ? ro9Var.s0 : ro9Var.p0;
                                        this.y3 = z6 ? ro9Var.u0 : ro9Var.r0;
                                        this.z3 = z6 ? ro9Var.t0 : ro9Var.q0;
                                        ro9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!ro9Var.Z() && !b5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof ls9) {
                                                        ls9Var = (ls9) childAt;
                                                        if (!ls9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    ls9Var = null;
                                                }
                                            }
                                            ahc ahcVar = this.g3;
                                            if (ls9Var == null) {
                                                int indexOf3 = arrayList.indexOf(ls9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!ls9Var.t()) {
                                                            int V2 = V2(indexOf3 + 1, 1);
                                                            if (V2 < 0) {
                                                                kl0 kl0Var3 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(kl0Var3);
                                                                ahcVar.O(false);
                                                                post(new yn9(this, kl0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new yn9(this, (kl0) arrayList.get(V2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int V22 = V2(indexOf3 - 1, -1);
                                                        if (V22 >= 0) {
                                                            post(new yn9(this, (kl0) arrayList.get(V22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof ds9) {
                                                            ds9Var = (ds9) childAt2;
                                                            if (!ds9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        ds9Var = null;
                                                    }
                                                }
                                                if (ds9Var != null) {
                                                    tm9 tm9Var = ds9Var.r;
                                                    int indexOf4 = this.x4.indexOf(ds9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = tm9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(tm9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            kl0 X32 = X3(indexOf4 + i5, i5);
                                                            if (X32 == null) {
                                                                kl0 kl0Var4 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(kl0Var4);
                                                                ahcVar.O(false);
                                                                post(new yn9(this, kl0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new yn9(this, X32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (X3 = X3(indexOf4 - 1, -1)) != null) {
                                                            post(new yn9(this, X3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof zs9) {
                                                                zs9Var = (zs9) childAt3;
                                                                if (zs9Var.getEditText().isFocused() || (zs9Var.l() && zs9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof am9) {
                                                                am9 am9Var = (am9) childAt3;
                                                                if (am9Var.getCaptionEditText().isFocused()) {
                                                                    kl0Var = am9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof hm9) {
                                                                    hm9 hm9Var = (hm9) childAt3;
                                                                    if (hm9Var.getEditText().isFocused()) {
                                                                        kl0Var = hm9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            kl0Var = null;
                                                        }
                                                    }
                                                    kl0Var = zs9Var.getRow();
                                                    if (kl0Var != null && (indexOf = arrayList.indexOf(kl0Var)) >= 0) {
                                                        View I14 = I1(kl0Var);
                                                        boolean z8 = I14 instanceof zs9;
                                                        if (z8) {
                                                            final zs9 zs9Var3 = (zs9) I14;
                                                            tm9 tm9Var2 = zs9Var3.f;
                                                            tm9 tm9Var3 = zs9Var3.h;
                                                            if (zs9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!tm9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = zs9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = tm9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(tm9Var2.getSelectionEnd(), tm9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (tm9Var3.getVisibility() != 0) {
                                                                            tm9Var3.setVisibility(i4);
                                                                            zs9Var3.requestLayout();
                                                                        }
                                                                        tm9Var3.P();
                                                                        final byte b5 = 1;
                                                                        tm9Var3.post(new Runnable() { // from class: ps9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                zs9 zs9Var4 = zs9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        tm9 tm9Var4 = zs9Var4.f;
                                                                                        Layout layout11 = tm9Var4.getLayout();
                                                                                        int length5 = tm9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        tm9Var4.setSelection(Math.max(0, Math.min(length5, tm9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        tm9 tm9Var5 = zs9Var4.h;
                                                                                        Layout layout12 = tm9Var5.getLayout();
                                                                                        int length6 = tm9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        tm9Var5.setSelection(Math.max(0, Math.min(length6, tm9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (tm9Var3.isFocused() && ((layout2 = zs9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(zs9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = tm9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(tm9Var3.getSelectionEnd(), tm9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        tm9Var2.P();
                                                                        tm9Var2.post(new Runnable() { // from class: ps9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                zs9 zs9Var4 = zs9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        tm9 tm9Var4 = zs9Var4.f;
                                                                                        Layout layout112 = tm9Var4.getLayout();
                                                                                        int length5 = tm9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        tm9Var4.setSelection(Math.max(0, Math.min(length5, tm9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        tm9 tm9Var5 = zs9Var4.h;
                                                                                        Layout layout12 = tm9Var5.getLayout();
                                                                                        int length6 = tm9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        tm9Var5.setSelection(Math.max(0, Math.min(length6, tm9Var5.length())));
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
                                                                    zs9 zs9Var4 = (zs9) I14;
                                                                    U3 = (zs9Var4.l() && zs9Var4.h.isFocused()) ? zs9Var4.getAuthorEditText() : zs9Var4.getEditText();
                                                                }
                                                                if (U3 != null && (layout = U3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(U3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            kl0 X1 = X1(kl0Var, -1);
                                                                            if (X1 != null) {
                                                                                post(new yn9(this, X1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int V23 = V2(i3 - 1, -1);
                                                                                if (V23 >= 0) {
                                                                                    post(new yn9(this, (kl0) arrayList.get(V23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        kl0 X12 = X1(kl0Var, 1);
                                                                        if (X12 != null) {
                                                                            post(new yn9(this, X12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int V24 = V2(i3 + 1, 1);
                                                                            if (V24 < 0) {
                                                                                kl0 kl0Var5 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(kl0Var5);
                                                                                ahcVar.O(false);
                                                                                post(new yn9(this, kl0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new yn9(this, (kl0) arrayList.get(V24), (byte) 11));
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
                                            if (findFocus instanceof tm9) {
                                                if ((W2 = W2((r3 = (tm9) findFocus))) != null) {
                                                    if (findFocus != W2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = ro9Var.p0;
                                            int i47 = ro9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    kl0 G4 = G4(i46);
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
                                    kl0 kl0Var22 = (kl0) arrayList2.get(i21);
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
                                        ahc ahcVar2 = this.g3;
                                        if (ls9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof tm9) && (W2 = W2((r3 = (tm9) findFocus))) != null) {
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
        if (I4 instanceof am9) {
            ((am9) I4).b();
        }
    }

    public final void j5(kl0 kl0Var, String str) {
        kl0 kl0Var2;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                rn9 rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.d();
                }
                pageblockpreformatted.language = str;
                zs9 w2 = w2(this.t3.indexOf(kl0Var));
                if (w2 != null && (kl0Var2 = w2.y) != null) {
                    w2.J(kl0Var2.b, true);
                    w2.I = null;
                    w2.B();
                }
                rn9 rn9Var2 = this.R3;
                if (rn9Var2 != null) {
                    rn9Var2.h();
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
        kl0 row;
        int i;
        ls9 ls9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        ro9 ro9Var = this.v3;
        View view = null;
        if (action == 0) {
            this.D3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.E3 = y;
            this.H3 = false;
            this.I3 = false;
            int i2 = (int) this.D3;
            int top = ((int) y) - getTop();
            ls9 ls9Var2 = this.q4;
            if (ls9Var2 == null) {
                ls9Var2 = T2();
            }
            if (ls9Var2 != null && ls9Var2.getParent() == this) {
                int left = i2 - ls9Var2.getLeft();
                int top2 = top - ls9Var2.getTop();
                if (ls9Var2.r(left, top2) >= 0 || ls9Var2.p(left, top2) >= 0) {
                    view = ls9Var2;
                    this.F3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = ro9Var.w() && eventTime - this.N3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.D3 - this.O3) <= ((float) pl.M(24.0f)) && Math.abs(this.E3 - this.P3) <= ((float) pl.M(24.0f));
                    this.N3 = eventTime;
                    float f = this.D3;
                    this.O3 = f;
                    float f2 = this.E3;
                    this.P3 = f2;
                    if (!z && c5(this.F3, f, f2)) {
                        this.I3 = true;
                        this.N3 = 0L;
                        icb icbVar = ro9Var.m0;
                        if (!ro9Var.w()) {
                            return true;
                        }
                        ro9Var.i = false;
                        ro9Var.R = false;
                        ro9Var.k = false;
                        xtb xtbVar = ro9Var.C;
                        if (xtbVar != null) {
                            xtbVar.invalidate();
                        }
                        pl.r(icbVar);
                        pl.e3(icbVar);
                        return true;
                    }
                    if (this.F3 != null) {
                        Runnable runnable = this.G3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        b92 b92Var = new b92(this, b);
                        this.G3 = b92Var;
                        postDelayed(b92Var, ViewConfiguration.getLongPressTimeout());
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
            if (ro9Var.w()) {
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
                    ls9 ls9Var3 = this.q4;
                    if (this.J3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.J3 = false;
                    this.L3 = null;
                    this.M3 = null;
                    this.K3 = ls9Var3 != null && ls9Var3.getSelectedCells().size() > 1;
                    if (ls9Var3 != null && !ls9Var3.I.isEmpty()) {
                        N4(ls9Var3);
                    }
                    this.F3 = null;
                    this.I3 = false;
                    return true;
                }
                if (!this.H3 && !this.I3) {
                    View view2 = this.F3;
                    if (view2 instanceof ls9) {
                        if (l3((ls9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.F3 = null;
                            this.I3 = false;
                            return false;
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (ls9Var = this.q4) != null) {
                    View view3 = this.F3;
                    if (view3 == ls9Var) {
                        ls9 ls9Var4 = (ls9) view3;
                        TL_iv.pageTableCell o = ls9Var4.o((int) ((motionEvent.getX() - ls9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - ls9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.s4 >= 0 || this.t4 >= 0) {
                                O2();
                            } else {
                                LinkedHashSet linkedHashSet = ls9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                ls9Var4.w.invalidate();
                                ls9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        O2();
                    }
                }
                boolean z2 = this.H3;
                ahc ahcVar = this.g3;
                ArrayList arrayList = this.t3;
                if (!z2 && !this.I3 && this.F3 == null && !ro9Var.w() && this.q4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int y3 = wx6.y(60.0f, view4.getHeight(), Math.max(Math.max(this.Y3, this.W3), this.X3));
                        if (y2 >= paddingTop && y2 <= y3) {
                            kl0 kl0Var = arrayList.isEmpty() ? null : (kl0) a10.g(1, arrayList);
                            if (kl0Var == null || !kl0Var.k.isEmpty() || G3(kl0Var.b) || kl0Var.i || z3(kl0Var) || M2(kl0Var.b)) {
                                rn9 rn9Var = this.R3;
                                if (rn9Var != null) {
                                    rn9Var.d();
                                }
                                kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(kl0Var2);
                                ahcVar.O(false);
                                rn9 rn9Var2 = this.R3;
                                if (rn9Var2 != null) {
                                    rn9Var2.h();
                                }
                                post(new yn9(this, kl0Var2, (byte) 18));
                            } else {
                                g3(kl0Var);
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && this.F3 == null && !ro9Var.w() && this.q4 == null) {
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
                            if (y4 >= pl.M(60.0f) + getTop() && y4 <= i) {
                                kl0 kl0Var3 = arrayList.isEmpty() ? null : (kl0) arrayList.get(0);
                                if (kl0Var3 == null || G3(kl0Var3.b) || kl0Var3.i || z3(kl0Var3) || M2(kl0Var3.b)) {
                                    rn9 rn9Var3 = this.R3;
                                    if (rn9Var3 != null) {
                                        rn9Var3.d();
                                    }
                                    kl0 kl0Var4 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, kl0Var4);
                                    ahcVar.O(false);
                                    rn9 rn9Var4 = this.R3;
                                    if (rn9Var4 != null) {
                                        rn9Var4.h();
                                    }
                                    post(new yn9(this, kl0Var4, (byte) 15));
                                } else {
                                    h3(kl0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (this.F3 instanceof wp9) && !ro9Var.w() && this.q4 == null && (row = ((wp9) this.F3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        j92.o0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new d75(this, pageblockmath, (byte) 29), this.o3);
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
                if ((y5 * y5) + (x3 * x3) > pl.M(8.0f) * pl.M(8.0f)) {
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
        kl0 G4 = G4(i);
        tm9 K2 = K2(i);
        if (!z3(G4) || K2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) G4.b).title = bt9.f(K2.getText());
    }

    public final TL_iv.PageBlock l2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        kl0 kl0Var;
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
            dp9 dp9Var = this;
            ArrayList arrayList2 = dp9Var.t3;
            kl0 kl0Var2 = (kl0) arrayList2.get(i9);
            if (kl0Var2.k.size() > i8 || (i5 = kl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((kl0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean G3 = G3(kl0Var2.b);
            if (G3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = kl0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (G3) {
                L2(kl0Var2, arrayList3);
            }
            while (i11 < i7) {
                kl0 kl0Var3 = (kl0) arrayList2.get(i11);
                if (kl0Var3.k.size() > i8) {
                    break;
                }
                kl0Var = kl0Var2;
                int i12 = kl0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (kl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        dp9 dp9Var2 = dp9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock l2 = dp9Var2.l2(i6, i12, i7, i8, z2, iArr2);
                        if (l2 != null) {
                            arrayList.add(l2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        dp9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        kl0Var2 = kl0Var;
                        arrayList3 = arrayList;
                    } else if (G3(kl0Var3.b)) {
                        L2(kl0Var3, arrayList3);
                        i11++;
                        kl0Var2 = kl0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            kl0Var = kl0Var2;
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
                    tL_pageListOrderedItemBlocks.num = cq1.o(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = kl0Var.e;
                    tL_pageListOrderedItemBlocks.checked = kl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = kl0Var.e;
                    tL_pageListItemBlocks.checked = kl0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = cq1.o(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = kl0Var.e;
                tL_pageListOrderedItemText.checked = kl0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = kl0Var.e;
                tL_pageListItemText.checked = kl0Var.f;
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
    public final boolean l3(ls9 ls9Var, int i, int i2) {
        kqb kqbVar;
        kqb kqbVar2;
        int r = ls9Var.r(i, i2);
        LinkedHashSet linkedHashSet = ls9Var.I;
        ns9 ns9Var = ls9Var.w;
        if (r >= 0) {
            int r2 = (ns9Var.v() && r == ns9Var.k()) ? ns9Var.r() : r;
            if (ls9Var == this.q4 && (kqbVar2 = ls9Var.G) != null && r >= 0 && r2 >= r && r2 < kqbVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        kqb kqbVar3 = ls9Var.G;
                        if (i4 < kqbVar3.c) {
                            if (!linkedHashSet.contains(kqbVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                N4(ls9Var);
                return true;
            }
            h2(ls9Var);
            kqb kqbVar4 = ls9Var.G;
            if (kqbVar4 != null && r >= 0 && r2 >= r && r2 < kqbVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        kqb kqbVar5 = ls9Var.G;
                        if (i6 < kqbVar5.c) {
                            TL_iv.pageTableCell pagetablecell = kqbVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                ns9Var.invalidate();
                ls9Var.v();
            }
            this.s4 = r;
            return true;
        }
        int p = ls9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (ns9Var.u() && p == ns9Var.j()) ? ns9Var.q() : p;
        if (ls9Var == this.q4 && (kqbVar = ls9Var.G) != null && p >= 0 && q >= p && q < kqbVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    kqb kqbVar6 = ls9Var.G;
                    if (i8 < kqbVar6.b) {
                        if (!linkedHashSet.contains(kqbVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            N4(ls9Var);
            return true;
        }
        h2(ls9Var);
        kqb kqbVar7 = ls9Var.G;
        if (kqbVar7 != null && p >= 0 && q >= p && q < kqbVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    kqb kqbVar8 = ls9Var.G;
                    if (i10 < kqbVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = kqbVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            ns9Var.invalidate();
            ls9Var.v();
        }
        this.t4 = p;
        return true;
    }

    public final void l4(int i) {
        View I4 = I4(i);
        if (I4 instanceof zs9) {
            ((zs9) I4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        ef4.g(r0, r3);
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
    public final void l5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        ro9 ro9Var = this.v3;
        kl0 G4 = G4(ro9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(G4);
        int indexOf2 = arrayList.indexOf(G4(ro9Var.s0));
        int i4 = ro9Var.r0;
        int i5 = ro9Var.u0;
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
                    ln4 ln4Var = new ln4((byte) 1);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    kp9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, ln4Var, false, 0, hashMap);
                    ln4Var.b(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        bq9.a(C2(i2, i7), B2(i2, i7));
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
                ln4 ln4Var2 = new ln4((byte) 1);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                kp9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, ln4Var2, false, 0, hashMap2);
                ln4Var2.b(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            ef4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean m2() {
        tm9 editText;
        int length;
        int w;
        int g;
        Editable text;
        ro9 ro9Var = this.v3;
        if (ro9Var != null && ro9Var.w() && ro9Var.p0 == ro9Var.s0) {
            if (N3()) {
                int i = ro9Var.p0;
                int i2 = ro9Var.q0;
                if (i2 == ro9Var.t0) {
                    editText = W4(i, i2);
                    if (editText != null && (w = io9.w(ro9Var.r0, ro9Var.u0, (length = editText.length()), 0)) < (g = io9.g(ro9Var.r0, ro9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && w < g) {
                            for (rp9 rp9Var : (rp9[]) text.getSpans(w, g, rp9.class)) {
                                if (text.getSpanStart(rp9Var) >= g || text.getSpanEnd(rp9Var) <= w) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (A3()) {
                    editText = K2(ro9Var.p0);
                } else if (y3()) {
                    editText = u2(ro9Var.p0);
                } else if (I3()) {
                    editText = q4(ro9Var.p0);
                } else {
                    zs9 O4 = O4();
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
            kl0 kl0Var = (kl0) arrayList.get(i);
            if (!zs9.y(kl0Var.b).isEmpty()) {
                break;
            }
            if (!F3(kl0Var.b)) {
                TL_iv.PageBlock pageBlock = kl0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (y47 y47Var : T3(kl0Var)) {
                if (y47Var.b() || y47Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = kl0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = kl0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = up9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && X4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = kl0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void m4(int i, int i2) {
        os9 m;
        View I4 = I4(i);
        if (I4 instanceof ls9) {
            ls9 ls9Var = (ls9) I4;
            if (i2 == 0) {
                ls9Var.w();
                return;
            }
            TL_iv.pageTableCell g = ls9Var.g(i2);
            if (g == null || (m = ls9Var.getGrid().m(g)) == null) {
                return;
            }
            kqb.d(g, m.a.getText());
        }
    }

    public final boolean n2() {
        int[] L4 = L4();
        if (L4 == null) {
            return o2(F2());
        }
        for (int i = L4[0]; i <= L4[1]; i++) {
            if (o2((kl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean o2(kl0 kl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (kl0Var == null || (indexOf = (arrayList = this.t3).indexOf(kl0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        kl0 kl0Var2 = (kl0) arrayList.get(indexOf);
        if (kl0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = kl0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !E3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !p2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((kl0) arrayList.get(indexOf - 1)).c < kl0Var2.c) {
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
            Iterator it = T3((kl0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((y47) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void o4(tm9 tm9Var) {
        if (tm9Var == null) {
            return;
        }
        tm9Var.d2 = this.r3;
        tm9Var.setInlineButtonContext(this.n3);
        tm9Var.setInlineButtonClickListener(new do9(this));
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.S3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View G = findFocus == null ? null : G(findFocus);
            if (G != null) {
                int M = (pl.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new tn9(this, M, (byte) 3));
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
        return i < arrayList.size() && G3(((kl0) arrayList.get(i)).b) && ((kl0) arrayList.get(i - 1)).c >= 1;
    }

    public final void p3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof zs9) {
                zs9 zs9Var = (zs9) childAt;
                zs9Var.f.m();
                zs9Var.h.m();
            } else if (childAt instanceof ls9) {
                ls9 ls9Var = (ls9) childAt;
                ns9 ns9Var = ls9Var.w;
                ls9Var.r.m();
                for (int i2 = 0; i2 < ns9Var.getChildCount(); i2++) {
                    View childAt2 = ns9Var.getChildAt(i2);
                    if (childAt2 instanceof os9) {
                        ((os9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof am9) {
                ((am9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof hm9) {
                ((hm9) childAt).getEditText().m();
            }
        }
    }

    public final int p4(int i) {
        Layout layout;
        View I4 = I4(i);
        if (!(I4 instanceof zs9) || (layout = ((zs9) I4).getEditText().getLayout()) == null) {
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
            if (r2((kl0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void q3(boolean z) {
        ro9 ro9Var = this.v3;
        if (ro9Var != null) {
            if (z) {
                ro9Var.e(false);
            } else {
                pl.r(ro9Var.m0);
                ro9Var.t();
            }
        }
        if (z) {
            X2();
        } else {
            p3();
        }
    }

    public final tm9 q4(int i) {
        View I4 = I4(i);
        if (I4 instanceof zs9) {
            return ((zs9) I4).getAuthorEditText();
        }
        return null;
    }

    public final boolean r2(kl0 kl0Var) {
        ArrayList arrayList;
        int indexOf;
        return kl0Var != null && (indexOf = (arrayList = this.t3).indexOf(kl0Var)) >= 0 && kl0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((kl0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean r3(int i) {
        return ((kl0) this.t3.get(i)).c + 1 <= kh7.s1(this.n3).n4.k0.f() + (-6);
    }

    public final boolean s2() {
        rn9 rn9Var = this.R3;
        if (rn9Var != null) {
            return rn9Var.e || !rn9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean s3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                kl0 kl0Var = (kl0) arrayList.get(i);
                if (z) {
                    if (kl0Var.c > 0) {
                        v2(i);
                        return true;
                    }
                } else if (kl0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = kl0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || E3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || p2(i)) && r3(i)) {
                        kl0 kl0Var2 = i > 0 ? (kl0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            kl0Var.c = kl0Var2.c;
                            kl0Var.d = kl0Var2.d > 0 ? 1 : 0;
                            kl0Var.e = false;
                            kl0Var.f = false;
                            return true;
                        }
                        kl0Var.c = 1;
                        if (kl0Var2 != null && kl0Var2.d > 0) {
                            i2 = 1;
                        }
                        kl0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((kl0) arrayList.get(i - 1)).c >= kl0Var.c)) && r3(i)) {
                    kl0Var.c++;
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

    public void setFileRefParentObject(e97 e97Var) {
        this.q3 = e97Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        Y2(arrayList, iq9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((kl0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final void t2(kl0 kl0Var, y47 y47Var) {
        bp9 bp9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (y47Var != null) {
            gq9 gq9Var = (gq9) identityHashMap2.remove(y47Var);
            if (gq9Var != null) {
                gq9Var.b();
            }
            cq9 cq9Var = (cq9) identityHashMap.remove(y47Var);
            if (cq9Var != null) {
                cq9Var.a();
            }
            rn9 rn9Var = this.R3;
            if (rn9Var != null) {
                rn9Var.d();
            }
            x4(kl0Var, y47Var);
            rn9 rn9Var2 = this.R3;
            if (rn9Var2 != null) {
                rn9Var2.h();
            }
            bp9Var.onContentChanged();
            return;
        }
        for (y47 y47Var2 : T3(kl0Var)) {
            gq9 gq9Var2 = (gq9) identityHashMap2.remove(y47Var2);
            if (gq9Var2 != null) {
                gq9Var2.b();
            }
            cq9 cq9Var2 = (cq9) identityHashMap.remove(y47Var2);
            if (cq9Var2 != null) {
                cq9Var2.a();
            }
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(kl0Var);
        if (indexOf >= 0) {
            rn9 rn9Var3 = this.R3;
            if (rn9Var3 != null) {
                rn9Var3.d();
            }
            arrayList.remove(indexOf);
            this.g3.O(true);
            rn9 rn9Var4 = this.R3;
            if (rn9Var4 != null) {
                rn9Var4.h();
            }
        }
        bp9Var.onContentChanged();
    }

    public final void t3(boolean z) {
        kl0 F2;
        int[] L4 = L4();
        if (L4 != null) {
            int i = L4[0];
            int i2 = L4[1];
            if (i != i2) {
                t4(i, i2, z);
                return;
            }
            F2 = (kl0) this.t3.get(i);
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
                rn9 rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.d();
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
                    kl0 kl0Var = (kl0) arrayList.get(i);
                    if (kl0Var.c >= 1 && (i == 0 || ((kl0) arrayList.get(i - 1)).c < kl0Var.c)) {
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
                    if (findFocus() instanceof tm9) {
                        Z1();
                    } else {
                        this.g3.O(false);
                    }
                    rn9 rn9Var2 = this.R3;
                    if (rn9Var2 != null) {
                        rn9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final tm9 u2(int i) {
        KeyEvent.Callback I4 = I4(i);
        if (I4 instanceof am9) {
            return ((am9) I4).getCaptionEditText();
        }
        return null;
    }

    public final void u3(kl0 kl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = kl0Var.k;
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
                kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                kl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    kl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = cs9.b;
                rfc L = rfc.L(cs9.class);
                L.H = kl0Var2;
                L.I = this.n4;
                arrayList2.add(L);
                this.x4.add(kl0Var2);
            }
        }
    }

    public final void u4(kl0 kl0Var) {
        View I1 = I1(kl0Var);
        if (I1 instanceof aq9) {
            aq9 aq9Var = (aq9) I1;
            ArrayList arrayList = aq9Var.E;
            if (aq9Var.a != null) {
                aq9Var.p();
                if (aq9Var.a0 >= arrayList.size()) {
                    aq9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                aq9Var.q(false);
                aq9Var.requestLayout();
                aq9Var.invalidate();
            }
        }
    }

    public final void v2(int i) {
        kl0 kl0Var;
        int i2;
        ArrayList arrayList = this.t3;
        kl0 kl0Var2 = (kl0) arrayList.get(i);
        int i3 = kl0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        kl0Var2.c = i4;
        if (i4 == 0) {
            kl0Var2.d = 0;
            kl0Var2.e = false;
            kl0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (kl0Var = (kl0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                kl0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v3() {
        rn9 rn9Var;
        rn9 rn9Var2 = this.R3;
        if (rn9Var2 != null) {
            rn9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        kl0 kl0Var = new kl0(pageblockdetails, 0, 0);
        kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
        kl0 kl0Var3 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
        kl0Var3.i = true;
        kl0 S2 = S2();
        ArrayList arrayList = this.t3;
        int indexOf = S2 != null ? arrayList.indexOf(S2) : -1;
        if (S2 != null) {
            TL_iv.PageBlock pageBlock = S2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && S2.g == null && !S2.i && zs9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, kl0Var3);
                arrayList.add(indexOf, kl0Var2);
                arrayList.add(indexOf, kl0Var);
                this.g3.O(false);
                rn9Var = this.R3;
                if (rn9Var != null) {
                    rn9Var.h();
                }
                post(new yn9(this, kl0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, kl0Var3);
        arrayList.add(indexOf, kl0Var2);
        arrayList.add(indexOf, kl0Var);
        this.g3.O(false);
        rn9Var = this.R3;
        if (rn9Var != null) {
        }
        post(new yn9(this, kl0Var, (byte) 19));
    }

    public final void v4() {
        post(new b92(this, (byte) 3));
    }

    public final zs9 w2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (m instanceof zs9) {
            return (zs9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3(kl0 kl0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = kl0Var.k;
        kl0 S2 = S2();
        if (S2 == null) {
            S2 = this.k4;
        }
        ArrayList arrayList2 = this.t3;
        int indexOf3 = S2 != null ? arrayList2.indexOf(S2) : -1;
        if (indexOf3 < 0 || !(S2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = dm9.a();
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
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && S2.g == null && zs9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, kl0Var);
                this.k4 = kl0Var;
                indexOf = arrayList2.indexOf(kl0Var);
                if (indexOf < arrayList2.size() - 1 || G3(((kl0) arrayList2.get(indexOf + 1)).b)) {
                    kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        kl0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, kl0Var2);
                }
                this.g3.O(!z);
                indexOf2 = arrayList2.indexOf(kl0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || G3(((kl0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new yn9(this, (kl0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, kl0Var);
        } else {
            arrayList2.add(kl0Var);
        }
        this.k4 = kl0Var;
        indexOf = arrayList2.indexOf(kl0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        kl0 kl0Var22 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, kl0Var22);
        this.g3.O(!z);
        indexOf2 = arrayList2.indexOf(kl0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void w4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            kl0 kl0Var = (kl0) arrayList.get(max);
            if (kl0Var.c > 0) {
                View I1 = I1(kl0Var);
                if (I1 instanceof zs9) {
                    ((zs9) I1).F();
                }
            }
        }
    }

    public final void x2() {
        I2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new rn9(this.w4);
        H4();
        this.R3.j();
        bp9 bp9Var = this.p3;
        if (bp9Var != null) {
            bp9Var.E();
        }
    }

    public final void x4(kl0 kl0Var, y47 y47Var) {
        if (kl0Var == null) {
            return;
        }
        if (!D3(kl0Var.b)) {
            y4(kl0Var);
            return;
        }
        ArrayList i3 = i3(kl0Var.b);
        ArrayList arrayList = kl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(y47Var) : -1;
        if (indexOf >= 0) {
            kl0Var.h.remove(indexOf);
            if (i3 != null && indexOf < i3.size()) {
                i3.remove(indexOf);
            }
        }
        if (kl0Var.h.isEmpty()) {
            y4(kl0Var);
            return;
        }
        int size = kl0Var.h.size();
        ahc ahcVar = this.g3;
        if (size != 1) {
            ahcVar.O(true);
            u4(kl0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = kl0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) i3.get(0);
        kl0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        kl0Var.g = (y47) kl0Var.h.get(0);
        kl0Var.h = null;
        ahcVar.O(true);
        u4(kl0Var);
    }

    public final boolean y3() {
        int i;
        ro9 ro9Var = this.v3;
        if (ro9Var == null || !ro9Var.w() || (i = ro9Var.p0) != ro9Var.s0 || i < 0 || i >= this.x4.size()) {
            return false;
        }
        return I4(i) instanceof am9;
    }

    public final void y4(kl0 kl0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(kl0Var);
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
            kl0 kl0Var = (kl0) arrayList.get(i);
            boolean z = kl0Var.i;
            ArrayList arrayList2 = kl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new x01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            kl0 kl0Var2 = (kl0) arrayList.get(i3);
            ArrayList arrayList3 = kl0Var2.k;
            if (arrayList3.size() == 1 && (kl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = kl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    kl0Var2.b = pageblockblockquote;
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
            kl0 kl0Var = (kl0) arrayList.get(i);
            if (kl0Var.c > 0 && kl0Var.d > 0 && !G3(kl0Var.b)) {
                int i2 = kl0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    kl0 kl0Var2 = (kl0) arrayList.get(i4);
                    int i5 = kl0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !G3(kl0Var2.b)) {
                        if (kl0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                kl0Var.d = i3;
            }
            i++;
        }
    }
}
