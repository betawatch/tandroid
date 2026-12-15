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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class jr9 extends wjc {
    public static final ArrayList B4 = new ArrayList();
    public int A3;
    public int A4;
    public boolean B3;
    public float C3;
    public float D3;
    public float E3;
    public float F3;
    public View G3;
    public i92 H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public boolean L3;
    public TL_iv.pageTableCell M3;
    public TL_iv.pageTableCell N3;
    public long O3;
    public float P3;
    public float Q3;
    public boolean R3;
    public xp9 S3;
    public int T3;
    public yo9 U3;
    public final k92 V3;
    public ArrayList W3;
    public int X3;
    public int Y3;
    public int Z3;
    public boolean a4;
    public wl0 b4;
    public boolean c4;
    public final br9 d4;
    public final jq9 e4;
    public final cr9 f4;
    public final dr9 g4;
    public final er9 h4;
    public final IdentityHashMap i4;
    public final IdentityHashMap j4;
    public wl0 k4;
    public wl0 l4;
    public final fr9 m4;
    public final pq9 n4;
    public final int o3;
    public final qq9 o4;
    public final yxb p3;
    public final rq9 p4;
    public final hr9 q3;
    public final sq9 q4;
    public ab7 r3;
    public su9 r4;
    public boolean s3;
    public s06 s4;
    public TL_iv.RichMessage t3;
    public int t4;
    public final ArrayList u3;
    public int u4;
    public final HashMap v3;
    public final kq9 v4;
    public final xq9 w3;
    public final tq9 w4;
    public final qwb x3;
    public final zz8 x4;
    public int y3;
    public final ArrayList y4;
    public int z3;
    public zj9 z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jr9(Context context, int i, yxb yxbVar, hr9 hr9Var) {
        super(context, i, 0, false, new fr8(r2, (byte) 14), new tn9(r2, r12), null, yxbVar);
        byte b = 3;
        this.s3 = true;
        this.u3 = new ArrayList();
        this.v3 = new HashMap();
        this.y3 = -1;
        this.z3 = -1;
        this.A3 = 0;
        this.V3 = new k92(this, b);
        this.a4 = true;
        this.d4 = new br9(this);
        this.e4 = new jq9(this);
        this.f4 = new cr9(this);
        this.g4 = new dr9(this);
        this.h4 = new er9(this);
        this.i4 = new IdentityHashMap();
        this.j4 = new IdentityHashMap();
        this.m4 = new fr9(this);
        this.n4 = new pq9(this);
        this.o4 = new qq9(this);
        this.p4 = new rq9(this);
        this.q4 = new sq9(this);
        this.t4 = -1;
        this.u4 = -1;
        this.v4 = new kq9(this);
        this.w4 = new tq9(this);
        zz8 zz8Var = new zz8(this, (byte) 7);
        this.x4 = zz8Var;
        this.y4 = new ArrayList();
        this.A4 = -1;
        jr9[] jr9VarArr = {this};
        this.o3 = i;
        this.p3 = yxbVar;
        this.q3 = hr9Var;
        this.h3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new fr8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        G1(true);
        xq9 xq9Var = new xq9(this, hr9Var);
        this.w3 = xq9Var;
        xq9Var.Q(this);
        xq9Var.z0 = this.g3;
        qwb m = xq9Var.m(context);
        this.x3 = m;
        bm.E2(m);
        xq9Var.D = new zq9(this, hr9Var);
        k(new ok1(this, hr9Var, (byte) 11));
        this.S3 = new xp9(zz8Var);
    }

    public static boolean A3(wl0 wl0Var) {
        return wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !fv9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        return (H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean F3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean G3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || E3(pageBlock);
    }

    public static boolean H3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean I3(wl0 wl0Var) {
        return wl0Var != null && !wl0Var.i && !A3(wl0Var) && (wl0Var.b instanceof TL_iv.pageBlockParagraph) && wl0Var.c == 0 && wl0Var.d == 0 && !wl0Var.e && wl0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M2(wl0 wl0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            u67 u67Var = wl0Var.g;
            if (u67Var == null || !u67Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = wl0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    wl0Var.b.caption.text = new TL_iv.textEmpty();
                    wl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(wl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            u67 u67Var2 = wl0Var.g;
            if (u67Var2 == null || !u67Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = wl0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    wl0Var.b.caption.text = new TL_iv.textEmpty();
                    wl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(wl0Var.b);
                return;
            }
            return;
        }
        boolean E3 = E3(pageBlock);
        TL_iv.PageBlock pageBlock4 = wl0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock4);
            List U3 = U3(wl0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; j3 != null && i < j3.size() && i < U3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i);
                if (((u67) U3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        do9.d(pageBlock5);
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
            if (wl0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = wl0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = wl0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            do9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            u67 u67Var3 = wl0Var.g;
            if (u67Var3 == null || !u67Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = wl0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    wl0Var.b.caption.text = new TL_iv.textEmpty();
                    wl0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(wl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            u67 u67Var4 = wl0Var.g;
            if (u67Var4 != null && (document = u67Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (u67Var4 == null || !u67Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = wl0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                do9.d(pageBlock7);
                arrayList.add(wl0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = as9.N;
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
            arrayList.add(wl0Var.b);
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
                            dtb.c(pagetablecell, "");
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
        if (Y4(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean N2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void O2(TL_iv.PageBlock pageBlock) {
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

    public static void Q2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        V1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    R2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new wl0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        V1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        wl0 wl0Var = new wl0(pageBlock, i, i2);
                        wl0Var.e = z2;
                        wl0Var.f = z3;
                        arrayList.add(wl0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        V1(arrayList, null, i, i2, z2, z3);
    }

    public static TL_iv.PageBlock Q3(wl0 wl0Var, u67 u67Var) {
        boolean E3 = E3(wl0Var.b);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (!E3) {
            return pageBlock;
        }
        ArrayList j3 = j3(pageBlock);
        ArrayList arrayList = wl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(u67Var) : -1;
        if (indexOf < 0 || j3 == null || indexOf >= j3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) j3.get(indexOf);
    }

    public static void R2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    V1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    Q2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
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
                V1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                Q2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
    public static void R3(jr9[] jr9VarArr, ArrayList arrayList, rjc rjcVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        jr9 jr9Var = jr9VarArr[0];
        if (jr9Var != null) {
            ArrayList arrayList3 = jr9Var.u3;
            jr9Var.c2();
            ArrayList arrayList4 = jr9Var.y4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                wl0 wl0Var = (wl0) arrayList3.get(i4);
                boolean z3 = wl0Var.i;
                ArrayList arrayList5 = wl0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new h11((byte) 1));
                    }
                    if (wl0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            wl0 wl0Var2 = null;
            while (i8 < arrayList3.size()) {
                wl0 wl0Var3 = (wl0) arrayList3.get(i8);
                boolean z5 = wl0Var3.i;
                ArrayList arrayList7 = wl0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        io4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                rjcVar.L();
                                i9 = 0;
                            }
                            int i12 = mo9.b;
                            gic M = gic.M(mo9.class);
                            M.H = wl0Var3;
                            arrayList.add(M);
                            arrayList4.add(wl0Var3);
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
                    if (A3(wl0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) wl0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    rjcVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                rjcVar.M();
                                i9 = i;
                            }
                            sq9 sq9Var = jr9Var.q4;
                            int i14 = ko9.b;
                            gic M2 = gic.M(ko9.class);
                            M2.H = wl0Var3;
                            M2.I = sq9Var;
                            arrayList.add(M2);
                            arrayList4.add(wl0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(wl0Var3);
                    } else if (i13 == 0) {
                        if (wl0Var2 != null) {
                            ArrayList arrayList8 = wl0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || jr9Var.v3.containsKey(l)) {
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
                        if (wl0Var2 != null) {
                            jr9Var.v3(wl0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                rjcVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            rjcVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = wl0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            jq9 jq9Var = jr9Var.e4;
                            int i17 = oo9.b;
                            gic M3 = gic.M(oo9.class);
                            M3.H = wl0Var3;
                            M3.I = jq9Var;
                            arrayList.add(M3);
                        } else if (G3(pageBlock)) {
                            cr9 cr9Var = jr9Var.f4;
                            int i18 = fs9.b;
                            gic M4 = gic.M(fs9.class);
                            M4.d = (int) wl0Var3.a;
                            M4.H = wl0Var3;
                            M4.I = cr9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = wl0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                dr9 dr9Var = jr9Var.g4;
                                int i19 = rn9.b;
                                gic M5 = gic.M(rn9.class);
                                M5.H = wl0Var3;
                                M5.I = dr9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                er9 er9Var = jr9Var.h4;
                                int i20 = qo9.b;
                                gic M6 = gic.M(qo9.class);
                                M6.H = wl0Var3;
                                M6.I = er9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                fr9 fr9Var = jr9Var.m4;
                                int i21 = zr9.b;
                                gic M7 = gic.M(zr9.class);
                                M7.H = wl0Var3;
                                M7.I = fr9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                pq9 pq9Var = jr9Var.n4;
                                int i22 = bs9.b;
                                gic M8 = gic.M(bs9.class);
                                M8.H = wl0Var3;
                                M8.I = pq9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                rq9 rq9Var = jr9Var.p4;
                                int i23 = qu9.b;
                                gic M9 = gic.M(qu9.class);
                                M9.H = wl0Var3;
                                M9.I = rq9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                br9 br9Var = jr9Var.d4;
                                int i24 = zn9.b;
                                gic M10 = gic.M(zn9.class);
                                M10.H = wl0Var3;
                                M10.I = br9Var;
                                arrayList.add(M10);
                            } else {
                                wl0Var3.p = i8 == 0;
                                wl0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (wl0Var3.b instanceof TL_iv.pageBlockParagraph) && (((wl0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        tq9 tq9Var = jr9Var.w4;
                                        int i25 = dv9.b;
                                        gic M11 = gic.M(dv9.class);
                                        M11.H = wl0Var3;
                                        M11.I = tq9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(wl0Var3);
                                        wl0Var2 = wl0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                tq9 tq9Var2 = jr9Var.w4;
                                int i252 = dv9.b;
                                gic M112 = gic.M(dv9.class);
                                M112.H = wl0Var3;
                                M112.I = tq9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(wl0Var3);
                                wl0Var2 = wl0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(wl0Var3);
                        wl0Var2 = wl0Var3;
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
                rjcVar.L();
            }
            if (wl0Var2 != null) {
                jr9Var.v3(wl0Var2, B4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                wl0 wl0Var4 = (wl0) arrayList4.get(i27);
                wl0Var4.n = false;
                wl0Var4.o = false;
                wl0Var4.l = 0;
                wl0Var4.m = 0;
                int size2 = wl0Var4.k.size();
                if (size2 != 0) {
                    wl0 wl0Var5 = i27 > 0 ? (wl0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    wl0 wl0Var6 = i28 < arrayList4.size() ? (wl0) arrayList4.get(i28) : null;
                    wl0Var4.l = size2 - t4(wl0Var4, wl0Var5);
                    int t4 = size2 - t4(wl0Var4, wl0Var6);
                    wl0Var4.m = t4;
                    wl0Var4.n = wl0Var4.l > 0 ? i26 : 0;
                    wl0Var4.o = t4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List U3(wl0 wl0Var) {
        if (wl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(wl0Var.b)) {
            ArrayList arrayList = wl0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        u67 u67Var = wl0Var.g;
        return u67Var != null ? Collections.singletonList(u67Var) : Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        wl0 wl0Var = new wl0(pageblockparagraph, i, i2);
        wl0Var.e = z;
        wl0Var.f = z2;
        arrayList.add(wl0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yo9 V3(View view) {
        if (view instanceof fv9) {
            return ((fv9) view).getEditText();
        }
        if (view instanceof eo9) {
            return ((eo9) view).getCaptionEditText();
        }
        if (view instanceof lo9) {
            return ((lo9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock W3(TL_iv.PageBlock pageBlock) {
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

    public static su9 X2(yo9 yo9Var) {
        for (ViewParent parent = yo9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof su9) {
                return (su9) parent;
            }
        }
        return null;
    }

    public static u67 X3(tu6 tu6Var, String str) {
        u67 u67Var = new u67();
        u67Var.b = tu6Var.b;
        u67Var.e = str;
        u67Var.j = tu6Var.F;
        u67Var.k = tu6Var.G;
        String str2 = tu6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        u67Var.l = z ? 0 : tu6Var.J;
        u67Var.m = z ? 0 : tu6Var.K;
        u67Var.a = (byte) 1;
        u67Var.f = 0.0f;
        return u67Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(hv9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!dtb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void Z2(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    R2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new wl0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    Z2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    wl0 wl0Var = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    wl0Var.i = true;
                    arrayList.add(wl0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = ho9.a();
                    Z2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((wl0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new wl0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout Z4(su9 su9Var, boolean z) {
        vu9 m;
        dtb model = su9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : su9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (dtb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = su9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return su9Var;
    }

    public static ArrayList a3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        Z2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList j3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] l5(su9 su9Var) {
        dtb dtbVar = su9Var.G;
        for (int size = dtbVar != null ? dtbVar.g.size() : 0; size >= 0; size--) {
            yo9 n = su9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean o3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || G3(pageBlock);
    }

    public static boolean o4(yo9 yo9Var, float f, float f2) {
        if (yo9Var != null && yo9Var.getVisibility() == 0) {
            yo9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= yo9Var.getWidth() && f4 <= yo9Var.getHeight()) {
                int offsetForPosition = yo9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                yo9Var.Q();
                yo9Var.setSelection(Math.max(0, Math.min(offsetForPosition, yo9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, wl0 wl0Var, boolean z) {
        if (wl0Var == null) {
            return bm.M(2.0f);
        }
        return ps9.x(16.0f, Math.max(0, i - (wl0Var.k.size() - (z ? wl0Var.l : wl0Var.m))), bm.M(2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fv9) {
                ((fv9) childAt).setLocked(z);
            } else if (childAt instanceof su9) {
                ((su9) childAt).setLocked(z);
            } else if (childAt instanceof eo9) {
                ((eo9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof lo9) {
                ((lo9) childAt).setLocked(z);
            } else if (childAt instanceof po9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(wl0 wl0Var, wl0 wl0Var2) {
        ArrayList arrayList = wl0Var.k;
        int i = 0;
        if (wl0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = wl0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public static boolean y3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public static int z2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public final boolean A2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            boolean z = wl0Var.i;
            ArrayList arrayList2 = wl0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new h11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wl0 wl0Var2 = (wl0) arrayList.get(i3);
            ArrayList arrayList3 = wl0Var2.k;
            if (arrayList3.size() == 1 && (wl0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = wl0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.v3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    wl0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void A4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                return;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (wl0Var.c > 0 && wl0Var.d > 0 && !H3(wl0Var.b)) {
                int i2 = wl0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    wl0 wl0Var2 = (wl0) arrayList.get(i4);
                    int i5 = wl0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !H3(wl0Var2.b)) {
                        if (wl0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                wl0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList B2() {
        TLRPC.Document document;
        u67 u67Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            wl0 wl0Var = (wl0) arrayList2.get(i);
            if ((wl0Var.b instanceof TL_iv.pageBlockDocument) && (u67Var = wl0Var.g) != null && u67Var.b() && (document2 = wl0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) wl0Var.b).document_id = document2.id;
            }
            for (u67 u67Var2 : U3(wl0Var)) {
                if (u67Var2.b() && (document = u67Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(u67Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean B3() {
        int i;
        xq9 xq9Var = this.w3;
        return xq9Var != null && xq9Var.w() && (i = xq9Var.p0) == xq9Var.s0 && A3(H4(i));
    }

    public final void B4(String str) {
        xq9 xq9Var = this.w3;
        Z1(xq9Var.p0, xq9Var.r0, xq9Var.s0, xq9Var.u0, str.split("\n", -1));
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (u67 u67Var : U3((wl0) arrayList2.get(i))) {
                if (u67Var.b() && (document = u67Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(u67Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final u67 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                u67 u67Var = new u67();
                u67Var.c = true;
                u67Var.a = (byte) 2;
                u67Var.h = V2;
                u67Var.i = V2;
                return u67Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                u67 u67Var2 = new u67();
                u67Var2.d = true;
                u67Var2.a = (byte) 2;
                u67Var2.h = V22;
                return u67Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    u67 u67Var3 = new u67();
                    u67Var3.b = true;
                    u67Var3.a = (byte) 2;
                    u67Var3.h = V23;
                    u67Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            u67Var3.j = tL_documentAttributeVideo.w;
                            u67Var3.k = tL_documentAttributeVideo.h;
                            return u67Var3;
                        }
                    }
                    return u67Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.u3.size()) {
                            for (u67 u67Var4 : U3((wl0) this.u3.get(i2))) {
                                if (u67Var4 != null && (photo = u67Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            TL_iv.RichMessage richMessage = this.t3;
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
                            HashMap hashMap = hs9.a;
                            synchronized (hs9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) hs9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    u67 u67Var5 = new u67();
                    u67Var5.a = (byte) 2;
                    u67Var5.g = photo;
                    u67Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.a1(false), false, null, false);
                    if (x != null) {
                        u67Var5.j = x.w;
                        u67Var5.k = x.h;
                    }
                    return u67Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList D2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (u67 u67Var : U3((wl0) arrayList2.get(i))) {
                if (u67Var.b() && (photo = u67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(u67Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(wl0 wl0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.t3 == null || wl0Var == null || (pageBlock = wl0Var.b) == null) {
            return;
        }
        boolean E3 = E3(pageBlock);
        TL_iv.PageBlock pageBlock2 = wl0Var.b;
        if (!E3) {
            u67 C4 = C4(pageBlock2);
            if (C4 != null) {
                wl0Var.g = C4;
                return;
            }
            return;
        }
        ArrayList j3 = j3(pageBlock2);
        wl0Var.h = new ArrayList();
        if (j3 != null) {
            for (int i = 0; i < j3.size(); i++) {
                u67 C42 = C4((TL_iv.PageBlock) j3.get(i));
                ArrayList arrayList = wl0Var.h;
                if (C42 == null) {
                    C42 = new u67();
                }
                arrayList.add(C42);
            }
        }
    }

    public final ArrayList E2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.u3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (u67 u67Var : U3((wl0) arrayList2.get(i))) {
                if (u67Var.b() && (photo = u67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(u67Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList E4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wl0 wl0Var = (wl0) obj;
            boolean E3 = E3(wl0Var.b);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (E3) {
                ArrayList j3 = j3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (j3 != null) {
                    int size2 = j3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = j3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        u67 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    wl0Var.h = arrayList4;
                    arrayList2.add(wl0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                u67 C42 = C4(pageBlock);
                if (C42 != null) {
                    wl0Var.g = C42;
                    arrayList2.add(wl0Var);
                }
            } else {
                arrayList2.add(wl0Var);
            }
        }
        return arrayList2;
    }

    public final void F2() {
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.h();
        }
        ArrayList arrayList = this.u3;
        SpannableStringBuilder g = os9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.v3;
        hashMap.clear();
        this.t3 = null;
        Z2(arrayList, os9.b(g), hashMap);
        this.h3.O(false);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.onContentChanged();
            hr9Var.H();
        }
    }

    public final void F4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.g3.m(i);
            if (m instanceof fv9) {
                fv9 fv9Var = (fv9) m;
                yo9 authorEditText = (i2 == 1 && fv9Var.l()) ? fv9Var.getAuthorEditText() : fv9Var.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof su9)) {
                if (m instanceof eo9) {
                    yo9 captionEditText = ((eo9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            su9 su9Var = (su9) m;
            yo9 n = su9Var.n(i2);
            if (n == null) {
                n = su9Var.n(0);
            }
            if (n != null) {
                n.Q();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final wl0 G2() {
        int i;
        wl0 H4;
        wl0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        xq9 xq9Var = this.w3;
        if (xq9Var == null || (i = xq9Var.p0) < 0 || (H4 = H4(i)) == null) {
            return null;
        }
        return H4;
    }

    public final void G4() {
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof un9) {
                un9 un9Var = (un9) childAt;
                un9Var.b.a(un9Var.a, new tn9(un9Var, b));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        xq9 xq9Var = this.w3;
        int i = xq9Var.p0;
        int i2 = xq9Var.r0;
        int i3 = xq9Var.s0;
        if (Z1(i, i2, i3, xq9Var.u0, new String[]{""})) {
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
            arrayList = this.u3;
            if (max > i3) {
                break;
            }
            ArrayList arrayList3 = this.y4;
            if (max >= arrayList3.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList3.get(max);
            if (wl0Var.t == 0 && arrayList.indexOf(wl0Var) >= 0) {
                arrayList2.add(wl0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.v3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((wl0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        A2();
        Z3();
        A4();
        xq9Var.e(false);
        this.h3.O(false);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        post(new fq9(this, (wl0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final wl0 H4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.y4;
        if (i < arrayList.size()) {
            return (wl0) arrayList.get(i);
        }
        return null;
    }

    public final boolean I2() {
        xq9 xq9Var = this.w3;
        if (xq9Var != null && xq9Var.w()) {
            xq9Var.e(false);
            return true;
        }
        if (this.r4 == null) {
            return false;
        }
        P2();
        return true;
    }

    public final void I4() {
        ArrayList arrayList = this.u3;
        arrayList.clear();
        arrayList.add(new wl0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.h3.O(false);
    }

    public final void J2() {
        xq9 xq9Var = this.w3;
        if (xq9Var != null) {
            xq9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.i4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((ms9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.j4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((is9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        wl0 H4;
        xq9 xq9Var = this.w3;
        return xq9Var != null && xq9Var.w() && (i = xq9Var.p0) == xq9Var.s0 && i >= 0 && i < this.y4.size() && xq9Var.q0 == 1 && xq9Var.t0 == 1 && (H4 = H4(i)) != null && fv9.n(H4.b);
    }

    public final View J4(int i) {
        if (i < 0) {
            return null;
        }
        return this.g3.m(i);
    }

    @Override // wjc
    public final boolean K1() {
        return this.c4;
    }

    public final int K2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.u3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (A3((wl0) arrayList.get(i3))) {
                i2++;
            } else if (((wl0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean K3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    wl0 wl0Var = (wl0) arrayList.get(i);
                    if (!wl0Var.i && !A3(wl0Var)) {
                        if (!wl0Var.k.isEmpty() || fv9.n(wl0Var.b)) {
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

    public final int[] K4() {
        ArrayList arrayList = this.u3;
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w()) {
            wl0 T2 = T2();
            int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(H4(xq9Var.p0));
        int indexOf3 = arrayList.indexOf(H4(xq9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final yo9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (J4 instanceof lo9) {
            return ((lo9) J4).getEditText();
        }
        return null;
    }

    public final boolean L3() {
        xq9 xq9Var = this.w3;
        if (xq9Var != null && xq9Var.w()) {
            int i = xq9Var.p0;
            int i2 = xq9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    wl0 H4 = H4(i);
                    if (H4 != null) {
                        if (F3(H4.b)) {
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

    public final boolean L4() {
        xq9 xq9Var = this.w3;
        if (xq9Var != null && xq9Var.w()) {
            if (O3()) {
                int i = xq9Var.p0;
                int i2 = xq9Var.q0;
                int i3 = xq9Var.t0;
                int i4 = xq9Var.r0;
                int i5 = xq9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    yo9 X4 = X4(i, i6);
                    if (X4 != null) {
                        int length = X4.length();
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
            } else if (B3()) {
                yo9 L2 = L2(xq9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(xq9Var.r0, xq9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(xq9Var.r0, xq9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                yo9 v2 = v2(xq9Var.p0);
                if (v2 != null) {
                    int i9 = xq9Var.r0;
                    int i10 = xq9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), v2.length())) < Math.max(0, Math.min(Math.max(i9, i10), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i11 = xq9Var.p0;
                if (J3) {
                    yo9 r4 = r4(i11);
                    if (r4 != null) {
                        int i12 = xq9Var.r0;
                        int i13 = xq9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), r4.length())) < Math.max(0, Math.min(Math.max(i12, i13), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = xq9Var.s0;
                    int i15 = xq9Var.r0;
                    int i16 = xq9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.y4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            wl0 H4 = H4(i17);
                            if (H4 != null) {
                                if (H4.t == 0) {
                                    TL_iv.PageBlock pageBlock = H4.b;
                                    if (!D3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int k2 = k2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, k2)) < Math.max(0, Math.min(i17 == i14 ? i16 : k2, k2))) {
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

    @Override // wjc
    public final void M1() {
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int B;
        int A;
        int max;
        int max2;
        if (B3()) {
            yo9 L2 = L2(i2);
            return (L2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), L2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), L2.length()))) || (L2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!J3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                wl0 H4 = H4(i6);
                if (H4 != null) {
                    TL_iv.PageBlock pageBlock = H4.b;
                    if (D3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int k2 = k2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : k2;
                        int max3 = Math.max(0, Math.min(i7, k2));
                        int max4 = Math.max(0, Math.min(i8, k2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            fv9 x2 = x2(i6);
                            if (x2 != null ? (x2.getStyleDelegate().c(max3, max4) & i) != 0 : hv9.i(max3, max4, i, fv9.z(H4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        yo9 r4 = r4(i2);
        if (r4 == null || (B = d37.B(i3, i5, (length = r4.length()), 0)) >= (A = d37.A(i3, i5, length, 0)) || (r4.c(B, A) & i) == 0) {
        }
    }

    public final int[] M4() {
        xq9 xq9Var = this.w3;
        if (xq9Var == null) {
            return null;
        }
        int i = xq9Var.p0;
        int i2 = xq9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        wl0 H4 = H4(i);
        wl0 H42 = H4(i2);
        if (H4 == null || H42 == null) {
            return null;
        }
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // wjc
    public final void N1() {
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.F();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            yo9 X4 = X4(i2, i7);
            if (X4 != null) {
                int length = X4.length();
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
                    if ((X4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void N4(yo9 yo9Var) {
        yo9Var.d2 = this.s3;
        yo9Var.E(new i92(this, (byte) 4));
    }

    @Override // wjc
    public final void O1(eh9 eh9Var) {
        hr9 hr9Var = this.q3;
        if (hr9Var == null || eh9Var == null) {
            return;
        }
        View view = eh9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.c4 = hr9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean O3() {
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w()) {
            return false;
        }
        int i = xq9Var.p0;
        int i2 = xq9Var.s0;
        wl0 H4 = H4(i);
        return i == i2 && H4 != null && (H4.b instanceof TL_iv.pageBlockTable);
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
    public final void O4(su9 su9Var) {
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
        s06 s06Var;
        int i8;
        int M;
        int i9;
        int[] iArr;
        FrameLayout Z4;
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
        final su9 su9Var2 = su9Var;
        final dtb model = su9Var2.getModel();
        LinkedHashSet linkedHashSet = su9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = su9Var2.getSelectedCells();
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
                    int o = dtb.o(pagetablecell);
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
                        if (dtb.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= lj7.s1(this.o3).n4.m0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                s06Var = this.s4;
                                                i8 = i;
                                                if (s06Var != null) {
                                                    this.s4 = null;
                                                    s06Var.v();
                                                }
                                                M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout Z42 = Z4(su9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                Z42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                                    Z4 = Z42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    Z4 = Z4(su9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final s06 G = this.q3.G(Z4);
                                                G.s = (short) 0;
                                                G.t = false;
                                                G.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(bm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                io4.u(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = cyb.s6;
                                                yxb yxbVar = this.p3;
                                                ezb.X(textView, i33, yxbVar);
                                                linearLayout.addView(textView, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, h3f.r(-2, -2, 17));
                                                pp9 pp9Var = new pp9(R.drawable.iv_align_horiz_left, yxbVar, getContext());
                                                pp9Var.e = (byte) 4;
                                                pp9Var.updateColors();
                                                pp9Var.b();
                                                int i34 = cyb.A8;
                                                pp9Var.c(i34);
                                                linearLayout2.addView(pp9Var, h3f.o(32, 32));
                                                pp9 pp9Var2 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar, getContext());
                                                pp9Var2.e = (byte) 4;
                                                pp9Var2.updateColors();
                                                pp9Var2.b();
                                                pp9Var2.c(i34);
                                                linearLayout2.addView(pp9Var2, h3f.o(32, 32));
                                                pp9 pp9Var3 = new pp9(R.drawable.iv_align_horiz_right, yxbVar, getContext());
                                                pp9Var3.e = (byte) 4;
                                                pp9Var3.updateColors();
                                                pp9Var3.b();
                                                pp9Var3.c(i34);
                                                final pp9[] pp9VarArr = {pp9Var, pp9Var2, pp9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(pp9Var3, h3f.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), h3f.o(8, 0));
                                                pp9 pp9Var4 = new pp9(R.drawable.iv_align_vert_top, yxbVar, getContext());
                                                pp9Var4.e = (byte) 4;
                                                pp9Var4.updateColors();
                                                pp9Var4.b();
                                                pp9Var4.c(i34);
                                                linearLayout2.addView(pp9Var4, h3f.o(32, 32));
                                                pp9 pp9Var5 = new pp9(R.drawable.iv_align_vert_middle, yxbVar, getContext());
                                                pp9Var5.e = (byte) 4;
                                                pp9Var5.updateColors();
                                                pp9Var5.b();
                                                pp9Var5.c(i34);
                                                linearLayout2.addView(pp9Var5, h3f.o(32, 32));
                                                pp9 pp9Var6 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar, getContext());
                                                pp9Var6.e = (byte) 4;
                                                pp9Var6.updateColors();
                                                pp9Var6.b();
                                                pp9Var6.c(i34);
                                                final pp9[] pp9VarArr2 = {pp9Var4, pp9Var5, pp9Var6};
                                                linearLayout2.addView(pp9Var6, h3f.o(32, 32));
                                                G.q(linearLayout);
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
                                                    pp9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    pp9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    pp9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: bq9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            pp9[] pp9VarArr3 = pp9VarArr;
                                                            int i37 = i16;
                                                            su9 su9Var3 = su9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    uu9 uu9Var = su9Var3.w;
                                                                    Iterator it9 = su9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        dtb.k(pagetablecell4, i37);
                                                                        vu9 m = uu9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    uu9Var.invalidate();
                                                                    rq9 rq9Var = su9Var3.F;
                                                                    if (rq9Var != null && su9Var3.a != null) {
                                                                        rq9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        pp9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    uu9 uu9Var2 = su9Var3.w;
                                                                    Iterator it10 = su9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        dtb.m(pagetablecell5, i37);
                                                                        vu9 m2 = uu9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    uu9Var2.invalidate();
                                                                    rq9 rq9Var2 = su9Var3.F;
                                                                    if (rq9Var2 != null && su9Var3.a != null) {
                                                                        rq9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        pp9VarArr3[i39].setSelected(i39 == i37);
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
                                                    pp9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: bq9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            pp9[] pp9VarArr3 = pp9VarArr2;
                                                            int i37 = i17;
                                                            su9 su9Var3 = su9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    uu9 uu9Var = su9Var3.w;
                                                                    Iterator it9 = su9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        dtb.k(pagetablecell4, i37);
                                                                        vu9 m = uu9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    uu9Var.invalidate();
                                                                    rq9 rq9Var = su9Var3.F;
                                                                    if (rq9Var != null && su9Var3.a != null) {
                                                                        rq9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        pp9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    uu9 uu9Var2 = su9Var3.w;
                                                                    Iterator it10 = su9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        dtb.m(pagetablecell5, i37);
                                                                        vu9 m2 = uu9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    uu9Var2.invalidate();
                                                                    rq9 rq9Var2 = su9Var3.F;
                                                                    if (rq9Var2 != null && su9Var3.a != null) {
                                                                        rq9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        pp9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                G.o(true);
                                                G.j0 = rv7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = hi6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = hi6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = hi6.M0(i18, str);
                                                    }
                                                    G.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        G.b(R.drawable.iv_table_merge, hi6.M0(2131753985, null), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = dtbVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        G.b(R.drawable.iv_table_unmerge, hi6.M0(2131753977, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        G.b(R.drawable.iv_table_insert_left, hi6.M0(2131753995, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        G.b(R.drawable.iv_table_insert_right, hi6.M0(2131753994, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        G.b(R.drawable.iv_table_insert_top, hi6.M0(2131753997, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        G.b(R.drawable.iv_table_insert_bottom, hi6.M0(2131753996, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b10, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = hi6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b102, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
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
                                                        final byte b11 = 0;
                                                        G.b(R.drawable.iv_table_remove, hi6.M0(2131754020, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b102, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        G.b(R.drawable.iv_table_remove, hi6.M0(2131754019, str2), new Runnable(this) { // from class: cq9
                                                            public final /* synthetic */ jr9 b;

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
                                                                jr9 jr9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                su9 su9Var3 = su9Var2;
                                                                jr9 jr9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = su9Var3.I;
                                                                        if (su9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            jr9Var = jr9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = su9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            dtb dtbVar = su9Var3.G;
                                                                            dtbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                jr9Var = jr9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[dtbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < dtbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[dtbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < dtbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    dtbVar.a.rows.clear();
                                                                                    dtbVar.i();
                                                                                    jr9Var = jr9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = dtbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = dtbVar.b(pagetablecell4);
                                                                                        int a2 = dtbVar.a(pagetablecell4);
                                                                                        int o2 = dtb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        jr9 jr9Var3 = jr9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < dtbVar.b; i44++) {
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
                                                                                        jr9Var2 = jr9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    jr9Var = jr9Var2;
                                                                                    dtbVar.j(identityHashMap, i38);
                                                                                    dtbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z10) {
                                                                                su9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        jr9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        wl0 row = su9Var3.getRow();
                                                                        jr9Var2.P2();
                                                                        if (row != null) {
                                                                            xp9 xp9Var = jr9Var2.S3;
                                                                            if (xp9Var != null) {
                                                                                xp9Var.d();
                                                                            }
                                                                            jr9Var2.z4(row);
                                                                            xp9 xp9Var2 = jr9Var2.S3;
                                                                            if (xp9Var2 != null) {
                                                                                xp9Var2.h();
                                                                            }
                                                                            hr9 hr9Var = jr9Var2.q3;
                                                                            if (hr9Var != null) {
                                                                                hr9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = su9Var3.I;
                                                                        if (su9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, su9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, su9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                dtb dtbVar2 = su9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = dtbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = dtbVar2.a(pagetablecell6);
                                                                                        int o3 = dtb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < dtbVar2.b && i53 < dtbVar2.c) {
                                                                                                    hashSet9.add(dtbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new s01(dtbVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = dtb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = dtbVar2.d[i47][i48];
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
                                                                                            dtb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = dtbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            dtbVar2.i();
                                                                                            su9Var3.x();
                                                                                            su9Var3.w.invalidate();
                                                                                            su9Var3.s(i45, i46);
                                                                                            su9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = su9Var3.I;
                                                                        if (su9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (dtb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = su9Var3.G.b(pagetablecell9);
                                                                            int a4 = su9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (su9Var3.G.p(pagetablecell9)) {
                                                                                su9Var3.x();
                                                                                su9Var3.w.invalidate();
                                                                                su9Var3.s(b102, a4);
                                                                                su9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        su9Var3.h(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        su9Var3.h(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        su9Var3.k(true);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        su9Var3.k(false);
                                                                        jr9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = su9Var3.I;
                                                                        if (su9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = su9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            dtb dtbVar3 = su9Var3.G;
                                                                            dtbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[dtbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < dtbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[dtbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < dtbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    dtbVar3.a.rows.clear();
                                                                                    dtbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = dtbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = dtbVar3.b(pagetablecell10);
                                                                                        int a6 = dtbVar3.a(pagetablecell10);
                                                                                        int o4 = dtb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < dtbVar3.c; i67++) {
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
                                                                                    dtbVar3.j(identityHashMap2, dtbVar3.b);
                                                                                    dtbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            su9Var3.x();
                                                                            if (z11) {
                                                                                su9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        jr9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        G.o(r9);
                                                        final byte b12 = 0;
                                                        G.h(new Runnable() { // from class: dq9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                c8[] c8VarArr = r4;
                                                                su9 su9Var3 = su9Var2;
                                                                dtb dtbVar = model;
                                                                s06 s06Var2 = G;
                                                                switch (b13) {
                                                                    case 0:
                                                                        s06Var2.G0 = true;
                                                                        boolean z10 = !dtbVar.a.bordered;
                                                                        dtb dtbVar2 = su9Var3.G;
                                                                        if (dtbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                su9Var3.w.invalidate();
                                                                                rq9 rq9Var = su9Var3.F;
                                                                                if (rq9Var != null && su9Var3.a != null) {
                                                                                    rq9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        s06Var2.G0 = true;
                                                                        boolean z11 = !dtbVar.a.compact;
                                                                        dtb dtbVar3 = su9Var3.G;
                                                                        if (dtbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = dtbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                uu9 uu9Var = su9Var3.w;
                                                                                if (uu9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < uu9Var.getChildCount(); i37++) {
                                                                                        View childAt = uu9Var.getChildAt(i37);
                                                                                        if (childAt instanceof vu9) {
                                                                                            ((vu9) childAt).setCompact(uu9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    uu9Var.requestLayout();
                                                                                    uu9Var.invalidate();
                                                                                }
                                                                                su9Var3.x.requestLayout();
                                                                                su9Var3.requestLayout();
                                                                                rq9 rq9Var2 = su9Var3.F;
                                                                                if (rq9Var2 != null && su9Var3.a != null) {
                                                                                    rq9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, hi6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        su9Var2 = su9Var;
                                                        G.h(new Runnable() { // from class: dq9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                c8[] c8VarArr = r4;
                                                                su9 su9Var3 = su9Var2;
                                                                dtb dtbVar = model;
                                                                s06 s06Var2 = G;
                                                                switch (b132) {
                                                                    case 0:
                                                                        s06Var2.G0 = true;
                                                                        boolean z10 = !dtbVar.a.bordered;
                                                                        dtb dtbVar2 = su9Var3.G;
                                                                        if (dtbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = dtbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                su9Var3.w.invalidate();
                                                                                rq9 rq9Var = su9Var3.F;
                                                                                if (rq9Var != null && su9Var3.a != null) {
                                                                                    rq9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        s06Var2.G0 = true;
                                                                        boolean z11 = !dtbVar.a.compact;
                                                                        dtb dtbVar3 = su9Var3.G;
                                                                        if (dtbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = dtbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                uu9 uu9Var = su9Var3.w;
                                                                                if (uu9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < uu9Var.getChildCount(); i37++) {
                                                                                        View childAt = uu9Var.getChildAt(i37);
                                                                                        if (childAt instanceof vu9) {
                                                                                            ((vu9) childAt).setCompact(uu9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    uu9Var.requestLayout();
                                                                                    uu9Var.invalidate();
                                                                                }
                                                                                su9Var3.x.requestLayout();
                                                                                su9Var3.requestLayout();
                                                                                rq9 rq9Var2 = su9Var3.F;
                                                                                if (rq9Var2 != null && su9Var3.a != null) {
                                                                                    rq9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, hi6.M0(2131753975, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {G.B(), G.B()};
                                                    }
                                                    G.p = new eq9((Object) this, (Object) G, (Object) su9Var2, (byte) 0);
                                                    this.s4 = G;
                                                    G.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                G.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                                                G.p = new eq9((Object) this, (Object) G, (Object) su9Var2, (byte) 0);
                                                this.s4 = G;
                                                G.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        s06Var = this.s4;
                                        i8 = i;
                                        if (s06Var != null) {
                                        }
                                        M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout Z422 = Z4(su9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        Z422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                        }
                                        final s06 G2 = this.q3.G(Z4);
                                        G2.s = (short) 0;
                                        G2.t = false;
                                        G2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(bm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        io4.u(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = cyb.s6;
                                        yxb yxbVar2 = this.p3;
                                        ezb.X(textView2, i332, yxbVar2);
                                        linearLayout3.addView(textView2, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, h3f.r(-2, -2, 17));
                                        pp9 pp9Var7 = new pp9(R.drawable.iv_align_horiz_left, yxbVar2, getContext());
                                        pp9Var7.e = (byte) 4;
                                        pp9Var7.updateColors();
                                        pp9Var7.b();
                                        int i342 = cyb.A8;
                                        pp9Var7.c(i342);
                                        linearLayout22.addView(pp9Var7, h3f.o(32, 32));
                                        pp9 pp9Var22 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar2, getContext());
                                        pp9Var22.e = (byte) 4;
                                        pp9Var22.updateColors();
                                        pp9Var22.b();
                                        pp9Var22.c(i342);
                                        linearLayout22.addView(pp9Var22, h3f.o(32, 32));
                                        pp9 pp9Var32 = new pp9(R.drawable.iv_align_horiz_right, yxbVar2, getContext());
                                        pp9Var32.e = (byte) 4;
                                        pp9Var32.updateColors();
                                        pp9Var32.b();
                                        pp9Var32.c(i342);
                                        final pp9[] pp9VarArr3 = {pp9Var7, pp9Var22, pp9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(pp9Var32, h3f.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), h3f.o(8, 0));
                                        pp9 pp9Var42 = new pp9(R.drawable.iv_align_vert_top, yxbVar2, getContext());
                                        pp9Var42.e = (byte) 4;
                                        pp9Var42.updateColors();
                                        pp9Var42.b();
                                        pp9Var42.c(i342);
                                        linearLayout22.addView(pp9Var42, h3f.o(32, 32));
                                        pp9 pp9Var52 = new pp9(R.drawable.iv_align_vert_middle, yxbVar2, getContext());
                                        pp9Var52.e = (byte) 4;
                                        pp9Var52.updateColors();
                                        pp9Var52.b();
                                        pp9Var52.c(i342);
                                        linearLayout22.addView(pp9Var52, h3f.o(32, 32));
                                        pp9 pp9Var62 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar2, getContext());
                                        pp9Var62.e = (byte) 4;
                                        pp9Var62.updateColors();
                                        pp9Var62.b();
                                        pp9Var62.c(i342);
                                        final pp9[] pp9VarArr22 = {pp9Var42, pp9Var52, pp9Var62};
                                        linearLayout22.addView(pp9Var62, h3f.o(32, 32));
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
                                        G2.j0 = rv7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        G2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                                        G2.p = new eq9((Object) this, (Object) G2, (Object) su9Var2, (byte) 0);
                                        this.s4 = G2;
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
                                s06Var = this.s4;
                                i8 = i;
                                if (s06Var != null) {
                                }
                                M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout Z4222 = Z4(su9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                Z4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                                }
                                final s06 G22 = this.q3.G(Z4);
                                G22.s = (short) 0;
                                G22.t = false;
                                G22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(bm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                io4.u(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = cyb.s6;
                                yxb yxbVar22 = this.p3;
                                ezb.X(textView22, i3322, yxbVar22);
                                linearLayout32.addView(textView22, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, h3f.r(-2, -2, 17));
                                pp9 pp9Var72 = new pp9(R.drawable.iv_align_horiz_left, yxbVar22, getContext());
                                pp9Var72.e = (byte) 4;
                                pp9Var72.updateColors();
                                pp9Var72.b();
                                int i3422 = cyb.A8;
                                pp9Var72.c(i3422);
                                linearLayout222.addView(pp9Var72, h3f.o(32, 32));
                                pp9 pp9Var222 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar22, getContext());
                                pp9Var222.e = (byte) 4;
                                pp9Var222.updateColors();
                                pp9Var222.b();
                                pp9Var222.c(i3422);
                                linearLayout222.addView(pp9Var222, h3f.o(32, 32));
                                pp9 pp9Var322 = new pp9(R.drawable.iv_align_horiz_right, yxbVar22, getContext());
                                pp9Var322.e = (byte) 4;
                                pp9Var322.updateColors();
                                pp9Var322.b();
                                pp9Var322.c(i3422);
                                final pp9[] pp9VarArr32 = {pp9Var72, pp9Var222, pp9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(pp9Var322, h3f.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), h3f.o(8, 0));
                                pp9 pp9Var422 = new pp9(R.drawable.iv_align_vert_top, yxbVar22, getContext());
                                pp9Var422.e = (byte) 4;
                                pp9Var422.updateColors();
                                pp9Var422.b();
                                pp9Var422.c(i3422);
                                linearLayout222.addView(pp9Var422, h3f.o(32, 32));
                                pp9 pp9Var522 = new pp9(R.drawable.iv_align_vert_middle, yxbVar22, getContext());
                                pp9Var522.e = (byte) 4;
                                pp9Var522.updateColors();
                                pp9Var522.b();
                                pp9Var522.c(i3422);
                                linearLayout222.addView(pp9Var522, h3f.o(32, 32));
                                pp9 pp9Var622 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar22, getContext());
                                pp9Var622.e = (byte) 4;
                                pp9Var622.updateColors();
                                pp9Var622.b();
                                pp9Var622.c(i3422);
                                final pp9[] pp9VarArr222 = {pp9Var422, pp9Var522, pp9Var622};
                                linearLayout222.addView(pp9Var622, h3f.o(32, 32));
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
                                G22.j0 = rv7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                G22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                                G22.p = new eq9((Object) this, (Object) G22, (Object) su9Var2, (byte) 0);
                                this.s4 = G22;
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
                            s06Var = this.s4;
                            i8 = i;
                            if (s06Var != null) {
                            }
                            M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout Z42222 = Z4(su9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            Z42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                            }
                            final s06 G222 = this.q3.G(Z4);
                            G222.s = (short) 0;
                            G222.t = false;
                            G222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(bm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            io4.u(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = cyb.s6;
                            yxb yxbVar222 = this.p3;
                            ezb.X(textView222, i33222, yxbVar222);
                            linearLayout322.addView(textView222, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, h3f.r(-2, -2, 17));
                            pp9 pp9Var722 = new pp9(R.drawable.iv_align_horiz_left, yxbVar222, getContext());
                            pp9Var722.e = (byte) 4;
                            pp9Var722.updateColors();
                            pp9Var722.b();
                            int i34222 = cyb.A8;
                            pp9Var722.c(i34222);
                            linearLayout2222.addView(pp9Var722, h3f.o(32, 32));
                            pp9 pp9Var2222 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar222, getContext());
                            pp9Var2222.e = (byte) 4;
                            pp9Var2222.updateColors();
                            pp9Var2222.b();
                            pp9Var2222.c(i34222);
                            linearLayout2222.addView(pp9Var2222, h3f.o(32, 32));
                            pp9 pp9Var3222 = new pp9(R.drawable.iv_align_horiz_right, yxbVar222, getContext());
                            pp9Var3222.e = (byte) 4;
                            pp9Var3222.updateColors();
                            pp9Var3222.b();
                            pp9Var3222.c(i34222);
                            final pp9[] pp9VarArr322 = {pp9Var722, pp9Var2222, pp9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(pp9Var3222, h3f.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), h3f.o(8, 0));
                            pp9 pp9Var4222 = new pp9(R.drawable.iv_align_vert_top, yxbVar222, getContext());
                            pp9Var4222.e = (byte) 4;
                            pp9Var4222.updateColors();
                            pp9Var4222.b();
                            pp9Var4222.c(i34222);
                            linearLayout2222.addView(pp9Var4222, h3f.o(32, 32));
                            pp9 pp9Var5222 = new pp9(R.drawable.iv_align_vert_middle, yxbVar222, getContext());
                            pp9Var5222.e = (byte) 4;
                            pp9Var5222.updateColors();
                            pp9Var5222.b();
                            pp9Var5222.c(i34222);
                            linearLayout2222.addView(pp9Var5222, h3f.o(32, 32));
                            pp9 pp9Var6222 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar222, getContext());
                            pp9Var6222.e = (byte) 4;
                            pp9Var6222.updateColors();
                            pp9Var6222.b();
                            pp9Var6222.c(i34222);
                            final pp9[] pp9VarArr2222 = {pp9Var4222, pp9Var5222, pp9Var6222};
                            linearLayout2222.addView(pp9Var6222, h3f.o(32, 32));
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
                            G222.j0 = rv7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            G222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                            G222.p = new eq9((Object) this, (Object) G222, (Object) su9Var2, (byte) 0);
                            this.s4 = G222;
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
                        s06Var = this.s4;
                        i8 = i;
                        if (s06Var != null) {
                        }
                        M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout Z422222 = Z4(su9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        Z422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                        }
                        final s06 G2222 = this.q3.G(Z4);
                        G2222.s = (short) 0;
                        G2222.t = false;
                        G2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(bm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        io4.u(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = cyb.s6;
                        yxb yxbVar2222 = this.p3;
                        ezb.X(textView2222, i332222, yxbVar2222);
                        linearLayout3222.addView(textView2222, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, h3f.r(-2, -2, 17));
                        pp9 pp9Var7222 = new pp9(R.drawable.iv_align_horiz_left, yxbVar2222, getContext());
                        pp9Var7222.e = (byte) 4;
                        pp9Var7222.updateColors();
                        pp9Var7222.b();
                        int i342222 = cyb.A8;
                        pp9Var7222.c(i342222);
                        linearLayout22222.addView(pp9Var7222, h3f.o(32, 32));
                        pp9 pp9Var22222 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar2222, getContext());
                        pp9Var22222.e = (byte) 4;
                        pp9Var22222.updateColors();
                        pp9Var22222.b();
                        pp9Var22222.c(i342222);
                        linearLayout22222.addView(pp9Var22222, h3f.o(32, 32));
                        pp9 pp9Var32222 = new pp9(R.drawable.iv_align_horiz_right, yxbVar2222, getContext());
                        pp9Var32222.e = (byte) 4;
                        pp9Var32222.updateColors();
                        pp9Var32222.b();
                        pp9Var32222.c(i342222);
                        final pp9[] pp9VarArr3222 = {pp9Var7222, pp9Var22222, pp9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(pp9Var32222, h3f.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), h3f.o(8, 0));
                        pp9 pp9Var42222 = new pp9(R.drawable.iv_align_vert_top, yxbVar2222, getContext());
                        pp9Var42222.e = (byte) 4;
                        pp9Var42222.updateColors();
                        pp9Var42222.b();
                        pp9Var42222.c(i342222);
                        linearLayout22222.addView(pp9Var42222, h3f.o(32, 32));
                        pp9 pp9Var52222 = new pp9(R.drawable.iv_align_vert_middle, yxbVar2222, getContext());
                        pp9Var52222.e = (byte) 4;
                        pp9Var52222.updateColors();
                        pp9Var52222.b();
                        pp9Var52222.c(i342222);
                        linearLayout22222.addView(pp9Var52222, h3f.o(32, 32));
                        pp9 pp9Var62222 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar2222, getContext());
                        pp9Var62222.e = (byte) 4;
                        pp9Var62222.updateColors();
                        pp9Var62222.b();
                        pp9Var62222.c(i342222);
                        final pp9[] pp9VarArr22222 = {pp9Var42222, pp9Var52222, pp9Var62222};
                        linearLayout22222.addView(pp9Var62222, h3f.o(32, 32));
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
                        G2222.j0 = rv7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        G2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                        G2222.p = new eq9((Object) this, (Object) G2222, (Object) su9Var2, (byte) 0);
                        this.s4 = G2222;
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
                    s06Var = this.s4;
                    i8 = i;
                    if (s06Var != null) {
                    }
                    M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout Z4222222 = Z4(su9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    Z4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
                    }
                    final s06 G22222 = this.q3.G(Z4);
                    G22222.s = (short) 0;
                    G22222.t = false;
                    G22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(bm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    io4.u(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = cyb.s6;
                    yxb yxbVar22222 = this.p3;
                    ezb.X(textView22222, i3322222, yxbVar22222);
                    linearLayout32222.addView(textView22222, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, h3f.r(-2, -2, 17));
                    pp9 pp9Var72222 = new pp9(R.drawable.iv_align_horiz_left, yxbVar22222, getContext());
                    pp9Var72222.e = (byte) 4;
                    pp9Var72222.updateColors();
                    pp9Var72222.b();
                    int i3422222 = cyb.A8;
                    pp9Var72222.c(i3422222);
                    linearLayout222222.addView(pp9Var72222, h3f.o(32, 32));
                    pp9 pp9Var222222 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar22222, getContext());
                    pp9Var222222.e = (byte) 4;
                    pp9Var222222.updateColors();
                    pp9Var222222.b();
                    pp9Var222222.c(i3422222);
                    linearLayout222222.addView(pp9Var222222, h3f.o(32, 32));
                    pp9 pp9Var322222 = new pp9(R.drawable.iv_align_horiz_right, yxbVar22222, getContext());
                    pp9Var322222.e = (byte) 4;
                    pp9Var322222.updateColors();
                    pp9Var322222.b();
                    pp9Var322222.c(i3422222);
                    final pp9[] pp9VarArr32222 = {pp9Var72222, pp9Var222222, pp9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(pp9Var322222, h3f.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), h3f.o(8, 0));
                    pp9 pp9Var422222 = new pp9(R.drawable.iv_align_vert_top, yxbVar22222, getContext());
                    pp9Var422222.e = (byte) 4;
                    pp9Var422222.updateColors();
                    pp9Var422222.b();
                    pp9Var422222.c(i3422222);
                    linearLayout222222.addView(pp9Var422222, h3f.o(32, 32));
                    pp9 pp9Var522222 = new pp9(R.drawable.iv_align_vert_middle, yxbVar22222, getContext());
                    pp9Var522222.e = (byte) 4;
                    pp9Var522222.updateColors();
                    pp9Var522222.b();
                    pp9Var522222.c(i3422222);
                    linearLayout222222.addView(pp9Var522222, h3f.o(32, 32));
                    pp9 pp9Var622222 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar22222, getContext());
                    pp9Var622222.e = (byte) 4;
                    pp9Var622222.updateColors();
                    pp9Var622222.b();
                    pp9Var622222.c(i3422222);
                    final pp9[] pp9VarArr222222 = {pp9Var422222, pp9Var522222, pp9Var622222};
                    linearLayout222222.addView(pp9Var622222, h3f.o(32, 32));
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
                    G22222.j0 = rv7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    G22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
                    G22222.p = new eq9((Object) this, (Object) G22222, (Object) su9Var2, (byte) 0);
                    this.s4 = G22222;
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
            s06Var = this.s4;
            i8 = i;
            if (s06Var != null) {
            }
            M = bm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout Z42222222 = Z4(su9Var2, false);
            i9 = i5;
            iArr = new int[2];
            Z42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - bm.M(8.0f) >= bm.M(8.0f) + bm.m) {
            }
            final s06 G222222 = this.q3.G(Z4);
            G222222.s = (short) 0;
            G222222.t = false;
            G222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(bm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            io4.u(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = cyb.s6;
            yxb yxbVar222222 = this.p3;
            ezb.X(textView222222, i33222222, yxbVar222222);
            linearLayout322222.addView(textView222222, h3f.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, h3f.r(-2, -2, 17));
            pp9 pp9Var722222 = new pp9(R.drawable.iv_align_horiz_left, yxbVar222222, getContext());
            pp9Var722222.e = (byte) 4;
            pp9Var722222.updateColors();
            pp9Var722222.b();
            int i34222222 = cyb.A8;
            pp9Var722222.c(i34222222);
            linearLayout2222222.addView(pp9Var722222, h3f.o(32, 32));
            pp9 pp9Var2222222 = new pp9(R.drawable.iv_align_horiz_middle, yxbVar222222, getContext());
            pp9Var2222222.e = (byte) 4;
            pp9Var2222222.updateColors();
            pp9Var2222222.b();
            pp9Var2222222.c(i34222222);
            linearLayout2222222.addView(pp9Var2222222, h3f.o(32, 32));
            pp9 pp9Var3222222 = new pp9(R.drawable.iv_align_horiz_right, yxbVar222222, getContext());
            pp9Var3222222.e = (byte) 4;
            pp9Var3222222.updateColors();
            pp9Var3222222.b();
            pp9Var3222222.c(i34222222);
            final pp9[] pp9VarArr322222 = {pp9Var722222, pp9Var2222222, pp9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(pp9Var3222222, h3f.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), h3f.o(8, 0));
            pp9 pp9Var4222222 = new pp9(R.drawable.iv_align_vert_top, yxbVar222222, getContext());
            pp9Var4222222.e = (byte) 4;
            pp9Var4222222.updateColors();
            pp9Var4222222.b();
            pp9Var4222222.c(i34222222);
            linearLayout2222222.addView(pp9Var4222222, h3f.o(32, 32));
            pp9 pp9Var5222222 = new pp9(R.drawable.iv_align_vert_middle, yxbVar222222, getContext());
            pp9Var5222222.e = (byte) 4;
            pp9Var5222222.updateColors();
            pp9Var5222222.b();
            pp9Var5222222.c(i34222222);
            linearLayout2222222.addView(pp9Var5222222, h3f.o(32, 32));
            pp9 pp9Var6222222 = new pp9(R.drawable.iv_align_vert_bottom, yxbVar222222, getContext());
            pp9Var6222222.e = (byte) 4;
            pp9Var6222222.updateColors();
            pp9Var6222222.b();
            pp9Var6222222.c(i34222222);
            final pp9[] pp9VarArr2222222 = {pp9Var4222222, pp9Var5222222, pp9Var6222222};
            linearLayout2222222.addView(pp9Var6222222, h3f.o(32, 32));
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
            G222222.j0 = rv7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            G222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new hy6((Object) this, (Object) su9Var2, z6, (byte) 18), false);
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
            G222222.p = new eq9((Object) this, (Object) G222222, (Object) su9Var2, (byte) 0);
            this.s4 = G222222;
            G222222.c0();
        }
    }

    @Override // wjc
    public final void P1(eh9 eh9Var) {
        wl0 wl0Var = this.b4;
        this.b4 = null;
        this.c4 = false;
        if (wl0Var == null) {
            if (eh9Var != null) {
                View view = eh9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        z4(wl0Var);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.onContentChanged();
        }
    }

    public final void P2() {
        if (this.K3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.K3 = false;
        this.L3 = false;
        this.M3 = null;
        this.N3 = null;
        s06 s06Var = this.s4;
        if (s06Var != null) {
            this.s4 = null;
            s06Var.v();
        }
        su9 su9Var = this.r4;
        if (su9Var != null) {
            LinkedHashSet linkedHashSet = su9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                su9Var.w.invalidate();
                su9Var.v();
            }
            this.r4 = null;
        }
        this.u4 = -1;
        this.t4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        gs gsVar = lj7.s1(this.o3).n4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((wl0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        yp9 yp9Var = new yp9();
        yp9Var.d = i2;
        yp9Var.b = c3.size() + yp9Var.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            yp9.b((TL_iv.PageBlock) c3.get(i3), 1, yp9Var);
        }
        return yp9Var.a <= gsVar.i0.f() && yp9Var.b <= gsVar.j0.f() && yp9Var.c <= gsVar.k0.f() && yp9Var.d <= gsVar.l0.f() && yp9Var.e <= gsVar.m0.f();
    }

    public final fv9 P4() {
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w()) {
            return null;
        }
        int i = xq9Var.p0;
        int i2 = xq9Var.s0;
        wl0 H4 = H4(i);
        if (i == i2 && H4 != null && D3(H4.b)) {
            return x2(i);
        }
        return null;
    }

    @Override // wjc
    public final void Q1(eh9 eh9Var) {
        int b;
        gic G;
        wl0 wl0Var = null;
        if (eh9Var != null && (b = eh9Var.b()) >= 0 && (G = this.h3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof wl0) {
                wl0Var = (wl0) obj;
            }
        }
        this.b4 = wl0Var;
        this.c4 = false;
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.o();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (A3(H4(i))) {
            yo9 L2 = L2(i);
            if (L2 != null) {
                return L2.getText();
            }
            return null;
        }
        if (J3()) {
            yo9 r4 = r4(i);
            if (r4 != null) {
                return r4.getText();
            }
            return null;
        }
        wl0 H4 = H4(i);
        if (H4 == null || !D3(H4.b)) {
            return null;
        }
        int k2 = k2(i);
        if (d37.B(i2, i4, k2, 0) >= d37.A(i2, i4, k2, 0)) {
            return null;
        }
        fv9 x2 = x2(i);
        return x2 != null ? x2.getEditText().getText() : fv9.z(H4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock R4(wl0 wl0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!D3(wl0Var.b)) {
            return null;
        }
        Editable W4 = W4(wl0Var);
        int length = W4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock != null) {
            try {
                O2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        fv9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final yo9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof yo9) {
            return (yo9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fv9) {
                return ((fv9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] S3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.W3.size();
            ArrayList arrayList = this.W3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, fv9.y(((wl0) this.W3.get(size2)).b).length()};
            }
            int length = fv9.y(((wl0) arrayList.get(i2)).b).length();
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
    public final boolean S4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        wl0 wl0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        xp9 xp9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        xp9 xp9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.u3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        wl0 wl0Var2 = (wl0) arrayList3.get(i5);
                        if (!wl0Var2.i && !A3(wl0Var2) && !H3(wl0Var2.b) && !o3(wl0Var2.b) && !(wl0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    wl0Var = (wl0) arrayList3.get(i);
                    wl0 wl0Var3 = (wl0) arrayList3.get(i2);
                    z = fv9.z(wl0Var.b);
                    z2 = i != i2 ? z : fv9.z(wl0Var3.b);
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
                    xp9Var = this.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !I3((wl0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock W3 = W3(wl0Var.b);
                            fv9.b(W3, subSequence);
                            arrayList2.add(0, new wl0(W3, wl0Var.c, wl0Var.d));
                        }
                        wl0Var = (wl0) o40.h(1, arrayList);
                        if (wl0Var != null) {
                            boolean A3 = A3(wl0Var);
                            TL_iv.PageBlock pageBlock = wl0Var.b;
                            if (A3) {
                                i6 = hv9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || F3(pageBlock)) && (z3 = fv9.z(wl0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock W32 = W3(wl0Var3.b);
                                fv9.b(W32, subSequence2);
                                arrayList2.add(new wl0(W32, wl0Var3.c, wl0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (wl0) arrayList2.get(i7));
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
                        CharSequence z4 = fv9.z(((wl0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        fv9.b(wl0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    A4();
                    this.w3.e(false);
                    this.h3.O(false);
                    xp9Var2 = this.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.h();
                    }
                    post(new hq9(this, wl0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                wl0Var = (wl0) arrayList3.get(i);
                wl0 wl0Var32 = (wl0) arrayList3.get(i2);
                z = fv9.z(wl0Var.b);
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
                xp9Var = this.S3;
                if (xp9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                wl0Var = (wl0) o40.h(1, arrayList);
                if (wl0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                A4();
                this.w3.e(false);
                this.h3.O(false);
                xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                }
                post(new hq9(this, wl0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean T1(wl0 wl0Var, wl0 wl0Var2, int i) {
        if (D3(wl0Var.b)) {
            TL_iv.PageBlock pageBlock = wl0Var2.b;
            ArrayList arrayList = wl0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(wl0Var2);
                if (J1 instanceof fv9) {
                    yo9 editText = ((fv9) J1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = qy3.n(fv9.z(wl0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, F3(wl0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        fv9.b(wl0Var.b, editText.getText());
                        wl0Var2.b = wl0Var.b;
                        wl0Var2.c = wl0Var.c;
                        wl0Var2.d = wl0Var.d;
                        wl0Var2.e = wl0Var.e;
                        wl0Var2.f = wl0Var.f;
                        arrayList.clear();
                        arrayList.addAll(wl0Var.k);
                        this.u3.remove(i - 1);
                        A2();
                        A4();
                        j5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final wl0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fv9) {
                fv9 fv9Var = (fv9) childAt;
                if (fv9Var.getEditText().isFocused() || (fv9Var.l() && fv9Var.h.isFocused())) {
                    return fv9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int T3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            wl0 wl0Var = (wl0) arrayList.get(i3);
            if (A3(wl0Var)) {
                i2++;
            } else if (wl0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void T4(View view) {
        eh9 V;
        int b;
        if (view == null || this.i3 == null || !this.l3 || (V = V(view)) == null || (b = V.b()) < 0 || this.h3.H(b) < 0) {
            return;
        }
        this.J3 = true;
        xq9 xq9Var = this.w3;
        if (xq9Var.w()) {
            xq9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.i3.s(V);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(TL_iv.PageBlock pageBlock) {
        xp9 xp9Var;
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.d();
        }
        wl0 T2 = T2();
        if (T2 == null) {
            T2 = this.l4;
        }
        ArrayList arrayList = this.u3;
        int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
        if (indexOf >= 0 && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = ho9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) T2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.v3.put(Long.valueOf(a), richText);
            }
            T2.k.add(Long.valueOf(a));
            T2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !T2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = T2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && T2.g == null && fv9.y(pageBlock2).isEmpty()) {
                T2.b = pageBlock;
                this.l4 = T2;
                if (o3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(T2) + 1;
                    if (indexOf2 >= arrayList.size() || H3(((wl0) arrayList.get(indexOf2)).b)) {
                        wl0 wl0Var = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            wl0Var.k.addAll(T2.k);
                        }
                        arrayList.add(indexOf2, wl0Var);
                        T2 = wl0Var;
                    } else {
                        T2 = (wl0) arrayList.get(indexOf2);
                    }
                }
                this.h3.O(false);
                xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.h();
                }
                post(new fq9(this, T2, b));
            }
        }
        wl0 wl0Var2 = new wl0(pageBlock, 0, 0);
        if (z) {
            wl0Var2.k.addAll(T2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, wl0Var2);
        } else {
            arrayList.add(wl0Var2);
        }
        T2 = wl0Var2;
        this.l4 = T2;
        if (o3(pageBlock)) {
        }
        this.h3.O(false);
        xp9Var = this.S3;
        if (xp9Var != null) {
        }
        post(new fq9(this, T2, b));
    }

    public final su9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof yo9) {
            return X2((yo9) findFocus);
        }
        return null;
    }

    public final void U4(wl0 wl0Var, u67 u67Var, tu6 tu6Var) {
        ms9 ms9Var = (ms9) this.i4.remove(u67Var);
        if (ms9Var != null) {
            ms9Var.b();
        }
        IdentityHashMap identityHashMap = this.j4;
        is9 is9Var = (is9) identityHashMap.remove(u67Var);
        if (is9Var != null) {
            is9Var.a();
        }
        u67Var.a = (byte) 1;
        u67Var.f = 0.0f;
        is9 is9Var2 = new is9(this.o3, tu6Var, new bn9((Object) this, (Object) u67Var, (Object) wl0Var, (byte) 1));
        identityHashMap.put(u67Var, is9Var2);
        if (is9Var2.f || is9Var2.h || is9Var2.n) {
            return;
        }
        is9Var2.f = true;
        int i = tu6Var.F;
        int i2 = tu6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(tu6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        xoc xocVar = null;
        r8 = null;
        ArrayList arrayList = null;
        xocVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = tu6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            xoc xocVar2 = new xoc();
            xocVar2.a = 0L;
            xocVar2.d = 0.0f;
            long j = 3000;
            xocVar2.b = Math.min(3000L, tu6Var.t);
            while (true) {
                long j2 = xocVar2.b;
                if (j2 <= 0) {
                    xocVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    xocVar2.b = j2 << 1;
                }
            }
            xocVar2.e = j;
            xocVar2.f = 1;
            xocVar2.g = 0;
            xocVar2.o = tu6Var.I;
            xocVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            xocVar2.r = j;
            xocVar2.n = 30;
            xocVar2.v = j;
            xocVar2.A = tu6Var.o;
            String str = tu6Var.k;
            if (str != null) {
                xocVar2.B = str;
                ArrayList arrayList2 = tu6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = tu6Var.q;
                }
                xocVar2.G = arrayList;
            } else {
                xocVar2.B = tu6Var.j;
                xocVar2.G = tu6Var.p;
            }
            xocVar2.I = true;
            ku6 ku6Var = tu6Var.A;
            if (ku6Var != null) {
                int i5 = ku6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * ku6Var.e);
                i2 = (int) (i2 * ku6Var.f);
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
            xocVar2.k = i7;
            xocVar2.h = i7;
            xocVar2.l = i8;
            xocVar2.i = i8;
            xocVar2.m = -1;
            xocVar2.t = true;
            xocVar2.c = 0L;
            xocVar = xocVar2;
        }
        is9Var2.d = xocVar;
        if (xocVar == null || !xocVar.b()) {
            is9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(wf4.A(4), "rich_anim_" + goa.p() + ".mp4").getAbsolutePath();
        is9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        ab7 ab7Var = new ab7(is9Var2.a, tL_message, null, false, false);
        is9Var2.c = ab7Var;
        ab7Var.r0 = is9Var2.d;
        rv7 f3 = rv7.f(is9Var2.a);
        f3.a(is9Var2, rv7.c2);
        f3.a(is9Var2, rv7.d2);
        f3.a(is9Var2, rv7.e2);
        MediaController.y().e0(is9Var2.c, false, false, false);
    }

    public final TLRPC.Document V2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.u3.size(); i2++) {
            for (u67 u67Var : U3((wl0) this.u3.get(i2))) {
                if (u67Var != null && (document2 = u67Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.t3;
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
        HashMap hashMap = hs9.a;
        synchronized (hs9.class) {
            document = j != 0 ? (TLRPC.Document) hs9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void V4(wl0 wl0Var, u67 u67Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.i4;
        ms9 ms9Var = (ms9) identityHashMap.remove(u67Var);
        if (ms9Var != null) {
            ms9Var.b();
        }
        ms9 ms9Var2 = new ms9(this.o3, str, z, i, i2, i3, new wq9(this, u67Var, wl0Var));
        identityHashMap.put(u67Var, ms9Var2);
        ms9Var2.d();
    }

    public final void W1(wl0 wl0Var, tu6 tu6Var) {
        jr9 jr9Var;
        if (wl0Var == null || !G3(wl0Var.b)) {
            return;
        }
        String str = tu6Var.h;
        if (str == null) {
            str = tu6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        u67 X3 = X3(tu6Var, str2);
        boolean c = is9.c(tu6Var);
        TL_iv.PageBlock pageblockvideo = (tu6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (E3(wl0Var.b)) {
            j3(wl0Var.b).add(pageblockvideo);
            ArrayList arrayList = wl0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                wl0Var.h = arrayList;
            }
            arrayList.add(X3);
        } else {
            u67 u67Var = wl0Var.g;
            if (u67Var == null || u67Var.a == 0) {
                wl0Var.b = pageblockvideo;
                wl0Var.g = X3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = wl0Var.b.caption;
                do9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(wl0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                wl0Var.h = arrayList3;
                arrayList3.add(wl0Var.g);
                wl0Var.h.add(X3);
                wl0Var.g = null;
                wl0Var.b = pageblockcollage;
            }
        }
        this.h3.O(false);
        v4(wl0Var);
        if (c) {
            U4(wl0Var, X3, tu6Var);
            jr9Var = this;
        } else {
            jr9Var = this;
            jr9Var.V4(wl0Var, X3, str2, tu6Var.b, tu6Var.F, tu6Var.G, tu6Var.E);
        }
        xp9 xp9Var2 = jr9Var.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        jr9Var.q3.onContentChanged();
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (!wl0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    wl0 wl0Var2 = (wl0) arrayList.get(i5);
                    if (A3(wl0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) wl0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (wl0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (!H3(pageBlock) || o3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable W4(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        return J1 instanceof fv9 ? ((fv9) J1).getEditText().getText() : fv9.z(wl0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        TL_iv.RichMessage richMessage2 = this.t3;
        if (richMessage2 == null) {
            this.t3 = richMessage;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null) {
                richMessage2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null) {
                this.t3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Z2(arrayList4, richMessage.blocks, this.v3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            D4((wl0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.u3;
        int size = arrayList5.size();
        wl0 T2 = T2();
        if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
            TL_iv.PageBlock pageBlock = T2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && fv9.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        Z3();
        A4();
        this.h3.O(false);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.onContentChanged();
        }
    }

    public final yo9 X4(int i, int i2) {
        View J4 = J4(i);
        if (J4 instanceof su9) {
            return ((su9) J4).n(i2);
        }
        return null;
    }

    public final wl0 Y1(wl0 wl0Var, int i) {
        int i2;
        ArrayList arrayList = this.y4;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        wl0 wl0Var2 = (wl0) arrayList.get(i2);
        if (wl0Var2.t != 0) {
            return wl0Var2;
        }
        return null;
    }

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof fv9) {
                fv9 fv9Var = (fv9) childAt;
                fv9Var.f.L();
                fv9Var.h.L();
            } else if (childAt instanceof eo9) {
                ((eo9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof lo9) {
                ((lo9) childAt).getEditText().L();
            }
        }
    }

    public final wl0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.y4;
            if (i >= arrayList.size()) {
                return null;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (!wl0Var.i) {
                if (wl0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return wl0Var;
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
    public final boolean Z1(int i, int i2, int i3, int i4, String[] strArr) {
        rjc rjcVar;
        String str;
        su9 su9Var;
        dtb model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        xp9 xp9Var;
        int i6 = i2;
        int i7 = i4;
        wl0 H4 = H4(i);
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        wl0 wl0Var = (wl0) arrayList.get(indexOf);
        wl0 wl0Var2 = (wl0) arrayList.get(indexOf2);
        xq9 xq9Var = this.w3;
        int i8 = 1;
        if (indexOf == indexOf2 && A3(wl0Var)) {
            View J1 = J1(wl0Var);
            if (!(J1 instanceof lo9) || !(wl0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            yo9 editText = ((lo9) J1).getEditText();
            xp9 xp9Var2 = this.S3;
            if (xp9Var2 != null) {
                xp9Var2.d();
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
            int B = d37.B(i6, i7, length4, 0);
            spannableStringBuilder.replace(B, d37.A(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) wl0Var.b).title = hv9.f(spannableStringBuilder);
            int length5 = sb2.length() + B;
            xq9Var.e(false);
            xp9 xp9Var3 = this.S3;
            if (xp9Var3 != null) {
                xp9Var3.h();
            }
            post(new mq9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            rjcVar = this.h3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                xp9 xp9Var4 = this.S3;
                if (xp9Var4 != null) {
                    xp9Var4.d();
                }
                TL_iv.PageBlock pageBlock = wl0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = wl0Var2.b instanceof TL_iv.pageBlockTable;
                hr9 hr9Var = this.q3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = xq9Var.q0;
                        int i13 = xq9Var.t0;
                        View J12 = J1(wl0Var);
                        if ((J12 instanceof su9) && (model = (su9Var = (su9) J12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = wl0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    xp9 xp9Var5 = this.S3;
                                    if (xp9Var5 != null) {
                                        xp9Var5.d();
                                    }
                                    String l = hv9.l(pageblocktable.title);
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
                                    yo9 titleEditText = su9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    xq9Var.e(false);
                                    xp9 xp9Var6 = this.S3;
                                    if (xp9Var6 != null) {
                                        xp9Var6.h();
                                    }
                                    hr9Var.onContentChanged();
                                    post(new mq9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    xp9 xp9Var7 = this.S3;
                                    if (xp9Var7 != null) {
                                        xp9Var7.d();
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
                                        String g = dtb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        dtb.c(pagetablecell, str3);
                                        vu9 m = su9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = dtb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        dtb.c(pagetablecell, concat);
                                        vu9 m2 = su9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            dtb.c(pagetablecell3, "");
                                            vu9 m3 = su9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = dtb.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        dtb.c(pagetablecell2, substring);
                                        vu9 m4 = su9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    xq9Var.e(false);
                                    xp9 xp9Var8 = this.S3;
                                    if (xp9Var8 != null) {
                                        xp9Var8.h();
                                    }
                                    post(new iy8((Object) su9Var, (Object) pagetablecell, i19, (byte) 7));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z3) {
                    boolean o3 = o3(pageBlock);
                    boolean o32 = o3(wl0Var2.b);
                    if (o3) {
                        if (o32 && indexOf == indexOf2) {
                            View J13 = J1(wl0Var);
                            if (J13 instanceof eo9) {
                                eo9 eo9Var = (eo9) J13;
                                yo9 captionEditText = eo9Var.getCaptionEditText();
                                xp9 xp9Var9 = this.S3;
                                if (xp9Var9 != null) {
                                    xp9Var9.d();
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
                                int B2 = d37.B(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(B2, d37.A(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                eo9Var.b();
                                int length8 = sb8.length() + B2;
                                xq9Var.e(false);
                                xp9 xp9Var10 = this.S3;
                                if (xp9Var10 != null) {
                                    xp9Var10.h();
                                }
                                post(new mq9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!o32) {
                        if (indexOf == indexOf2 && fv9.n(wl0Var.b) && xq9Var.q0 == i11 && xq9Var.t0 == i11) {
                            View J14 = J1(wl0Var);
                            if (J14 instanceof fv9) {
                                fv9 fv9Var = (fv9) J14;
                                yo9 authorEditText = fv9Var.getAuthorEditText();
                                xp9 xp9Var11 = this.S3;
                                if (xp9Var11 != null) {
                                    xp9Var11.d();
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
                                int B3 = d37.B(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(B3, d37.A(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                fv9Var.v();
                                int length10 = sb10.length() + B3;
                                xq9Var.e(false);
                                xp9 xp9Var12 = this.S3;
                                if (xp9Var12 != null) {
                                    xp9Var12.h();
                                }
                                hr9Var.onContentChanged();
                                post(new mq9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = fv9.z(wl0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : fv9.z(wl0Var2.b);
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
                            fv9.b(wl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            fv9.b(wl0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = wl0Var.c;
                                int i25 = wl0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new wl0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            fv9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = wl0Var.c;
                            int i27 = wl0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new wl0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        A4();
                        wl0 wl0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (wl0) arrayList.get(indexOf);
                        byte b2 = 0;
                        xq9Var.e(false);
                        rjcVar.O(false);
                        xp9 xp9Var13 = this.S3;
                        if (xp9Var13 != null) {
                            xp9Var13.h();
                        }
                        post(new hq9(this, wl0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((wl0) arrayList.get(i10)).i || A3((wl0) arrayList.get(i10))) {
                break;
            }
            i10++;
            i8 = z ? 1 : 0;
        }
        int i28 = indexOf;
        while (i28 > 0 && K2(i28) > 0) {
            i28--;
        }
        int i29 = indexOf2;
        while (true) {
            i5 = i29 + 1;
            if (i5 >= arrayList.size() || K2(i5) <= 0) {
                break;
            }
            i29 = i5;
        }
        wl0 wl0Var4 = (wl0) arrayList.get(indexOf);
        wl0 wl0Var5 = (wl0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || A3(wl0Var4) || wl0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || A3(wl0Var5) || wl0Var5.i) ? z ? 1 : 0 : false;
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
        xp9 xp9Var14 = this.S3;
        if (xp9Var14 != null) {
            xp9Var14.d();
        }
        if (!z8) {
            String y = fv9.y(wl0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = fv9.y(wl0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            fv9.c(wl0Var4.b, substring2 + sb12 + str);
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
                wl0Var4 = new wl0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), wl0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    wl0Var4 = new wl0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(wl0Var4);
                    length3 = r6;
                }
                A4();
                xq9Var.e(r6);
                rjcVar.O(r6);
                xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.h();
                }
                post(new hq9(this, wl0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = fv9.y(wl0Var5.b);
            fv9.c(wl0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            wl0Var4 = wl0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        A4();
        xq9Var.e(r6);
        rjcVar.O(r6);
        xp9Var = this.S3;
        if (xp9Var != null) {
        }
        post(new hq9(this, wl0Var4, length3, (byte) 3));
        return z;
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                return;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (!wl0Var.k.isEmpty() && fv9.n(wl0Var.b)) {
                long a = ho9.a();
                TL_iv.RichText h = fv9.h(wl0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.v3.put(Long.valueOf(a), h);
                }
                wl0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = wl0Var.b.text;
                wl0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void a2() {
        fv9 fv9Var;
        wl0 wl0Var;
        cv9 cv9Var;
        this.h3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof fv9) && (wl0Var = (fv9Var = (fv9) childAt).y) != null && (cv9Var = fv9Var.E) != null) {
                fv9Var.d(wl0Var, cv9Var, fv9Var.F);
            }
        }
    }

    public final void a4(wl0 wl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        wl0Var2.k.addAll(wl0Var.k);
        arrayList.add(indexOf + 1, wl0Var2);
        A4();
        this.h3.O(false);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        post(new fq9(this, wl0Var2, (byte) 24));
    }

    public final void a5() {
        int[] K4 = K4();
        if (K4 != null) {
            int i = K4[0];
            byte b = 1;
            int i2 = K4[1];
            if (i >= 0) {
                ArrayList arrayList = this.u3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                xp9 xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                if (K3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        wl0 wl0Var = (wl0) arrayList.get(i3);
                        boolean z = wl0Var.i;
                        ArrayList arrayList2 = wl0Var.k;
                        if (!z && !A3(wl0Var)) {
                            if (fv9.n(wl0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = wl0Var.b.text;
                                wl0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                io4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = ho9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        wl0 wl0Var2 = (wl0) arrayList.get(i4);
                        boolean z2 = wl0Var2.i;
                        ArrayList arrayList3 = wl0Var2.k;
                        if (!z2 && !A3(wl0Var2)) {
                            if (fv9.n(wl0Var2.b)) {
                                long a2 = ho9.a();
                                TL_iv.RichText h = fv9.h(wl0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.v3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = wl0Var2.b.text;
                                wl0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                A2();
                Z3();
                A4();
                xq9 xq9Var = this.w3;
                boolean z3 = xq9Var != null && xq9Var.w();
                wl0 wl0Var3 = (wl0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                wl0 wl0Var4 = (wl0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.h3.O(false);
                xp9 xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
                if (z3) {
                    post(new eq9(this, wl0Var3, wl0Var4, b));
                } else {
                    post(new fq9(this, wl0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        xq9 xq9Var;
        ArrayList arrayList = this.W3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            wl0 wl0Var = (wl0) this.W3.get(S3[0]);
            if (S3[0] == S32[0] || max == max2) {
                View J1 = J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    yo9 editText = fv9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(S3[1], length), Math.min(S32[1], length));
                }
            } else {
                View J12 = J1(wl0Var);
                View J13 = J1(this.W3.get(S32[0]));
                if ((J12 instanceof fv9) && (J13 instanceof fv9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.u3;
                        int size = arrayList2.size();
                        xq9Var = this.w3;
                        if (i3 >= size) {
                            break;
                        }
                        xq9Var.W(i3, fv9.y(((wl0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    fv9 fv9Var2 = (fv9) J12;
                    int length2 = fv9Var2.getEditText().length();
                    if (S3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!xq9Var.i0(fv9Var2, 0, S3[1], length2)) {
                        fv9Var2.A();
                        return true;
                    }
                    xq9Var.a0(0, S32[1], (fv9) J13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList b3(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        jr9 jr9Var;
        int i4;
        int i5;
        jr9 jr9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.u3;
            wl0 wl0Var = (wl0) arrayList2.get(i6);
            boolean z3 = wl0Var.i;
            ArrayList arrayList3 = wl0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    wl0 wl0Var2 = (wl0) arrayList2.get(i7);
                    if (wl0Var2.k.size() <= i3 || ((Long) wl0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> b3 = this.b3(i6, i7, i3 + 1, true);
                if (b3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.v3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (b3.size() == 1 && (b3.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = b3.get(0).text != null ? b3.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = b3;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (A3(wl0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) wl0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = wl0Var.c;
                if (i8 <= 0) {
                    M2(wl0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    jr9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (wl0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        jr9Var = this;
                    } else {
                        z2 = false;
                        jr9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = jr9Var.m2(i6, i8, i4, i5, z2, iArr);
                    jr9Var2 = jr9Var;
                    if (m2 != null) {
                        arrayList.add(m2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = jr9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) o40.h(1, arrayList))) {
                io4.v(1, arrayList);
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
    public final boolean b4(wl0 wl0Var, boolean z) {
        int i;
        boolean z2;
        yo9 editText;
        Editable text;
        int i2;
        xp9 xp9Var;
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            ArrayList arrayList2 = wl0Var.k;
            byte b = 1;
            if (F3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                e5(wl0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = wl0Var.c;
            byte b2 = 2;
            int i4 = -1;
            rjc rjcVar = this.h3;
            if (i3 > 0) {
                xp9 xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                    xp9Var2.d();
                }
                View J1 = J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    if (fv9Var.getEditText().isFocused()) {
                        i4 = fv9Var.getEditText().getSelectionEnd();
                    }
                }
                w2(indexOf);
                A4();
                if (!(findFocus() instanceof yo9)) {
                    rjcVar.O(false);
                    xp9 xp9Var3 = this.S3;
                    if (xp9Var3 != null) {
                        xp9Var3.h();
                    }
                    post(new oq9(this, wl0Var, b));
                    return true;
                }
                a2();
                xp9 xp9Var4 = this.S3;
                if (xp9Var4 != null) {
                    xp9Var4.h();
                }
                if (i4 >= 0) {
                    post(new hq9(this, wl0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((wl0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            wl0 wl0Var2 = (wl0) arrayList.get(indexOf - 1);
                            if (wl0Var2.k.size() > size) {
                            }
                        }
                        xp9Var = this.S3;
                        if (xp9Var != null) {
                            xp9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        A2();
                        A4();
                        if (findFocus() instanceof yo9) {
                            rjcVar.O(false);
                            xp9 xp9Var5 = this.S3;
                            if (xp9Var5 != null) {
                                xp9Var5.h();
                            }
                            post(new oq9(this, wl0Var, b2));
                            return true;
                        }
                        j5();
                        xp9 xp9Var6 = this.S3;
                        if (xp9Var6 != null) {
                            xp9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((wl0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            wl0 wl0Var3 = (wl0) arrayList.get(i5);
                            if (wl0Var3.k.size() > size2) {
                            }
                        }
                    }
                    xp9Var = this.S3;
                    if (xp9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    A2();
                    A4();
                    if (findFocus() instanceof yo9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    wl0 wl0Var4 = (wl0) arrayList.get(i6);
                    if (wl0Var4.i && D3(wl0Var.b)) {
                        View J12 = J1(wl0Var);
                        if ((J12 instanceof fv9) && ((fv9) J12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                wl0 wl0Var5 = (wl0) arrayList.get(i8);
                                if (!wl0Var5.i) {
                                    if (A3(wl0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                xp9 xp9Var7 = this.S3;
                                if (xp9Var7 != null) {
                                    xp9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((wl0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, wl0Var);
                                wl0 wl0Var6 = (wl0) arrayList.get(indexOf - 2);
                                if (A3(wl0Var6) || wl0Var6.i || !T1(wl0Var6, wl0Var, i6)) {
                                    A4();
                                    j5();
                                }
                                xp9 xp9Var8 = this.S3;
                                if (xp9Var8 != null) {
                                    xp9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (A3(wl0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((wl0) arrayList.get(i2)).i && D3(wl0Var.b)) {
                        View J13 = J1(wl0Var);
                        if ((J13 instanceof fv9) && ((fv9) J13).getEditText().isFocused()) {
                            xp9 xp9Var9 = this.S3;
                            if (xp9Var9 != null) {
                                xp9Var9.d();
                            }
                            yo9 editText2 = ((fv9) J1(wl0Var)).getEditText();
                            CharSequence m = qy3.m(hv9.r(((TL_iv.pageBlockDetails) wl0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            fv9.b(wl0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            A4();
                            j5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            xp9 xp9Var10 = this.S3;
                            if (xp9Var10 != null) {
                                xp9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (A3(wl0Var4) || wl0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (A3(wl0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((wl0) arrayList.get(i)).i)) {
                            return true;
                        }
                        xp9 xp9Var11 = this.S3;
                        if (xp9Var11 != null) {
                            xp9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        A4();
                        rjcVar.O(false);
                        xp9 xp9Var12 = this.S3;
                        if (xp9Var12 != null) {
                            xp9Var12.h();
                        }
                        post(new oq9(this, wl0Var4, (byte) 3));
                        return true;
                    }
                    boolean H3 = H3(wl0Var4.b);
                    xp9 xp9Var13 = this.S3;
                    byte b3 = 4;
                    if (H3) {
                        if (xp9Var13 != null) {
                            xp9Var13.d();
                        }
                        arrayList.remove(i6);
                        A4();
                        if (!(findFocus() instanceof yo9)) {
                            rjcVar.O(false);
                            xp9 xp9Var14 = this.S3;
                            if (xp9Var14 != null) {
                                xp9Var14.h();
                            }
                            post(new oq9(this, wl0Var, b3));
                            return true;
                        }
                        j5();
                        xp9 xp9Var15 = this.S3;
                        if (xp9Var15 != null) {
                            xp9Var15.h();
                            return true;
                        }
                    } else {
                        if (xp9Var13 != null) {
                            xp9Var13.d();
                        }
                        if (!T1(wl0Var4, wl0Var, indexOf)) {
                            View J14 = J1(wl0Var4);
                            ArrayList arrayList5 = this.y4;
                            int indexOf2 = arrayList5.indexOf(wl0Var);
                            if (!(J14 instanceof fv9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = fv9.z(wl0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) fv9.z(wl0Var.b));
                                fv9.b(wl0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                A2();
                                A4();
                                rjcVar.O(false);
                                xp9 xp9Var16 = this.S3;
                                if (xp9Var16 != null) {
                                    xp9Var16.h();
                                }
                                post(new hq9(this, wl0Var4, length2, (byte) 5));
                                return true;
                            }
                            fv9 fv9Var2 = (fv9) J14;
                            yo9 editText3 = fv9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = fv9.z(wl0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            fv9.b(wl0Var4.b, editText3.getText());
                            View J15 = J1(wl0Var);
                            if (!(J15 instanceof fv9) || (text = (editText = ((fv9) J15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            fv9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean A2 = A2();
                            A4();
                            if (A2) {
                                rjcVar.O(false);
                                xp9 xp9Var17 = this.S3;
                                if (xp9Var17 != null) {
                                    xp9Var17.h();
                                }
                                post(new hq9(this, wl0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            rjcVar.T();
                            x4(indexOf);
                            ng9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            rjcVar.s(indexOf2);
                            if ((wl0Var4.d > 0 || wl0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                rjcVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new gq9(this, itemAnimator, (byte) 2));
                            xp9 xp9Var18 = this.S3;
                            if (xp9Var18 == null) {
                                return z2;
                            }
                            xp9Var18.h();
                            return z2;
                        }
                        xp9 xp9Var19 = this.S3;
                        if (xp9Var19 != null) {
                            xp9Var19.h();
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
    public final void b5(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        wl0 wl0Var2;
        xp9 xp9Var;
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0) {
            xp9 xp9Var2 = this.S3;
            if (xp9Var2 != null) {
                xp9Var2.d();
            }
            wl0Var.b = pageBlock;
            wl0Var.c = i;
            wl0Var.d = i2;
            wl0Var.e = z;
            wl0Var.f = z2;
            A4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || H3(((wl0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new wl0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (H3(pageBlock)) {
                if (G3(pageBlock) && wl0Var.g == null) {
                    wl0Var.g = new u67();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || H3(((wl0) arrayList.get(i4)).b)) {
                    wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, wl0Var2);
                } else {
                    wl0Var2 = (wl0) arrayList.get(i4);
                }
                if (wl0Var2 == wl0Var || z3 || H3(pageBlock) || !(findFocus() instanceof yo9)) {
                    this.h3.O(false);
                    xp9Var = this.S3;
                    if (xp9Var != null) {
                        xp9Var.h();
                    }
                    post(new fq9(this, wl0Var2, (byte) 17));
                }
                a2();
                xp9 xp9Var3 = this.S3;
                if (xp9Var3 != null) {
                    xp9Var3.h();
                }
                View J1 = J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(fv9Var.getEditText().length());
                    return;
                }
                return;
            }
            wl0Var2 = wl0Var;
            if (wl0Var2 == wl0Var) {
            }
            this.h3.O(false);
            xp9Var = this.S3;
            if (xp9Var != null) {
            }
            post(new fq9(this, wl0Var2, (byte) 17));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2() {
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
            ArrayList arrayList6 = this.u3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            wl0 wl0Var = (wl0) arrayList6.get(i6);
            ArrayList arrayList7 = wl0Var.j;
            ArrayList arrayList8 = wl0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (wl0Var.i) {
                if (!arrayList.isEmpty()) {
                    io4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new ho9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((ho9) arrayList.get(i9));
                }
                int max = Math.max(i5, wl0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = wl0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(ho9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !H3(wl0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(wl0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new ho9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new ho9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (A3(wl0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) wl0Var.b).open;
                    ho9.a();
                    arrayList.add(new ho9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (fv9.n(wl0Var.b)) {
                    ho9.a();
                    arrayList7.add(new ho9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList c3() {
        return b3(0, this.u3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c4(wl0 wl0Var, boolean z) {
        int i;
        xp9 xp9Var;
        int indexOf = this.u3.indexOf(wl0Var);
        if (indexOf >= 0) {
            View J1 = J1(wl0Var);
            if (J1 instanceof fv9) {
                fv9 fv9Var = (fv9) J1;
                if (fv9Var.getEditText().isFocused()) {
                    i = fv9Var.getEditText().getSelectionEnd();
                    xp9Var = this.S3;
                    if (xp9Var != null) {
                        xp9Var.d();
                    }
                    if (t3(indexOf, z, false)) {
                        A4();
                        if (findFocus() instanceof yo9) {
                            a2();
                        } else {
                            this.h3.O(false);
                        }
                        xp9 xp9Var2 = this.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new hq9(this, wl0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            xp9Var = this.S3;
            if (xp9Var != null) {
            }
            if (t3(indexOf, z, false)) {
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
    public final boolean c5() {
        su9 su9Var;
        int[] l5;
        int[] l52;
        ArrayList arrayList;
        boolean z;
        int length;
        eo9 eo9Var;
        fv9 fv9Var;
        int l;
        if (this.u3.isEmpty()) {
            return false;
        }
        xq9 xq9Var = this.w3;
        boolean w = xq9Var.w();
        SparseIntArray sparseIntArray = xq9Var.y0;
        cub cubVar = xq9Var.m0;
        ewb ewbVar = null;
        if (w) {
            int i = xq9Var.p0;
            if (i == xq9Var.s0) {
                View J4 = J4(i);
                if ((J4 instanceof su9) && (((l5 = l5((su9Var = (su9) J4))) == null || xq9Var.q0 != 0 || xq9Var.r0 != 0 || xq9Var.t0 != l5[0] || xq9Var.u0 != l5[1]) && (l52 = l5(su9Var)) != null)) {
                    int i2 = l52[0];
                    int i3 = l52[1];
                    ArrayList arrayList2 = xq9Var.A0;
                    int c0 = xq9Var.c0(su9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        xq9Var.W = su9Var;
                        xq9Var.s0 = c0;
                        xq9Var.p0 = c0;
                        xq9Var.q0 = 0;
                        xq9Var.t0 = i2;
                        xq9Var.r0 = 0;
                        xq9Var.u0 = i3;
                        xq9Var.u = 0;
                        xq9Var.v = i3;
                        xq9Var.B0 = c0;
                        xq9Var.D0 = 0;
                        xq9Var.C0 = 0;
                        xq9Var.g0(su9Var, c0);
                        arrayList2.clear();
                        su9Var.j(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            xq9Var.a = ((pwb) arrayList2.get(0)).getX();
                            xq9Var.b = ((pwb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            xq9Var.a = ((pwb) arrayList2.get(0)).getX();
                            xq9Var.b = ((pwb) arrayList2.get(0)).getY();
                        }
                        qwb qwbVar = xq9Var.C;
                        if (qwbVar != null) {
                            qwbVar.setVisibility(0);
                        }
                        xq9Var.S();
                        xq9Var.v();
                        xq9Var.t();
                        bm.r(cubVar);
                        bm.f3(cubVar);
                        lbf lbfVar = xq9Var.D;
                        if (lbfVar != null) {
                            lbfVar.a(true);
                        }
                        su9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            yo9 S2 = S2();
            if (S2 != 0 && S2.getText() != null && (length = S2.getText().length()) > 0) {
                su9 X2 = X2(S2);
                if (X2 != null) {
                    if (S2 == X2.getTitleEditText()) {
                        l = 0;
                    } else {
                        vu9 q = X2.q(S2);
                        l = q != null ? X2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        S2.setSelection(S2.getSelectionEnd());
                        z = xq9Var.i0(X2, l, 0, length);
                    }
                } else {
                    if (!(S2 instanceof eo9)) {
                        ViewParent parent = S2.getParent();
                        while (true) {
                            if (parent == null) {
                                eo9Var = null;
                                break;
                            }
                            if (parent instanceof eo9) {
                                eo9Var = (eo9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        eo9Var = (eo9) S2;
                    }
                    if (eo9Var instanceof ewb) {
                        S2.setSelection(S2.getSelectionEnd());
                        z = xq9Var.i0((ewb) eo9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = S2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                fv9Var = null;
                                break;
                            }
                            if (parent2 instanceof fv9) {
                                fv9Var = (fv9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (fv9Var != null) {
                            int i4 = S2 == fv9Var.getAuthorEditText() ? 1 : 0;
                            S2.setSelection(S2.getSelectionEnd());
                            z = xq9Var.i0(fv9Var, i4, 0, length);
                        }
                    }
                }
            }
            z = false;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.y4;
            if (i5 >= arrayList.size()) {
                break;
            }
            wl0 wl0Var = (wl0) arrayList.get(i5);
            long j = wl0Var.t;
            if (j != 0) {
                xq9Var.W(i5, hv9.l((TL_iv.RichText) this.v3.get(Long.valueOf(j))));
            } else {
                xq9Var.W(i5, fv9.y(wl0Var.b));
                if (fv9.n(wl0Var.b)) {
                    String l2 = hv9.l(fv9.h(wl0Var.b));
                    if (!l2.isEmpty()) {
                        xq9Var.w0.put(65536 + i5, fwb.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        wl0 wl0Var2 = (wl0) arrayList.get(size);
        String l3 = (wl0Var2.t == 0 && fv9.n(wl0Var2.b)) ? hv9.l(fv9.h(wl0Var2.b)) : "";
        if (l3.isEmpty()) {
            xq9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (xq9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= xq9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = xq9Var.F.getChildAt(i6);
                    if (childAt instanceof ewb) {
                        ewb ewbVar2 = (ewb) childAt;
                        if (xq9Var.c0(ewbVar2) == size) {
                            ewbVar = ewbVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            xq9Var.W = ewbVar;
            xq9Var.u = 0;
            xq9Var.v = length2;
            xq9Var.p0 = 0;
            xq9Var.s0 = size;
            xq9Var.q0 = 0;
            xq9Var.t0 = 1;
            xq9Var.r0 = 0;
            xq9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            xq9Var.B0 = 0;
            xq9Var.D0 = 0;
            xq9Var.C0 = 0;
            qwb qwbVar2 = xq9Var.C;
            if (qwbVar2 != null) {
                qwbVar2.setVisibility(0);
            }
            xq9Var.S();
            xq9Var.v();
            xq9Var.t();
            bm.r(cubVar);
            bm.f3(cubVar);
            lbf lbfVar2 = xq9Var.D;
            if (lbfVar2 != null) {
                lbfVar2.a(true);
            }
        }
        return true;
    }

    public final void d2(ab7 ab7Var) {
        TLRPC.Document F0;
        if (ab7Var == null || (F0 = ab7Var.F0()) == null) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        wl0 wl0Var = new wl0(pageblockaudio, 0, 0);
        u67 u67Var = new u67();
        wl0Var.g = u67Var;
        u67Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = ab7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            u67 u67Var2 = wl0Var.g;
            u67Var2.i = F0;
            u67Var2.e = str;
            u67Var2.a = (byte) 1;
            u67Var2.f = 0.0f;
        } else {
            u67Var.h = F0;
            u67Var.i = F0;
            u67Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        x3(wl0Var);
        if (z) {
            u67 u67Var3 = wl0Var.g;
            String str2 = u67Var3.e;
            IdentityHashMap identityHashMap = this.i4;
            ms9 ms9Var = (ms9) identityHashMap.remove(u67Var3);
            if (ms9Var != null) {
                ms9Var.b();
            }
            ms9 ms9Var2 = new ms9(this.o3, str2, F0, new vq9(this, u67Var3, wl0Var));
            identityHashMap.put(u67Var3, ms9Var2);
            ms9Var2.d();
        }
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        this.q3.onContentChanged();
    }

    public final boolean d3() {
        ArrayList arrayList = this.u3;
        wl0 wl0Var = arrayList.isEmpty() ? null : (wl0) o40.h(1, arrayList);
        if (wl0Var != null && !H3(wl0Var.b) && !wl0Var.i && !A3(wl0Var) && !N2(wl0Var.b)) {
            if (!(J1(wl0Var) instanceof fv9)) {
                return false;
            }
            h3(wl0Var);
            return true;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(wl0Var2);
        this.h3.O(false);
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        post(new fq9(this, wl0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.R3) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.h();
        }
        this.q3.n();
        w4();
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
    public final boolean d5(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        vu9 m;
        int lineForVertical3;
        if (view != 0) {
            xq9 xq9Var = this.w3;
            if (!xq9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof fv9) {
                    fv9 fv9Var = (fv9) view;
                    yo9 yo9Var = fv9Var.h;
                    yo9 yo9Var2 = fv9Var.f;
                    LinearLayout linearLayout = fv9Var.b;
                    if (fv9.x(yo9Var2, yo9Var2.getLeft() + linearLayout.getLeft(), yo9Var2.getTop() + linearLayout.getTop(), left, top) || (yo9Var.getVisibility() == 0 && fv9.x(yo9Var, yo9Var.getLeft(), yo9Var.getTop(), left, top))) {
                        xq9Var.j0(fv9Var, left, top);
                        xq9Var.k0();
                        return true;
                    }
                } else if (view instanceof su9) {
                    su9 su9Var = (su9) view;
                    ru9 ru9Var = su9Var.x;
                    nr9 nr9Var = su9Var.s;
                    uu9 uu9Var = su9Var.w;
                    TL_iv.pageTableCell o = su9Var.o(left, top);
                    if (o != null && (m = uu9Var.m(o)) != null) {
                        yo9 yo9Var3 = m.a;
                        int scrollX = nr9Var.getScrollX() + (((left - nr9Var.getLeft()) - ru9Var.getLeft()) - uu9Var.getLeft());
                        int top2 = ((top - nr9Var.getTop()) - ru9Var.getTop()) - uu9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - yo9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - yo9Var3.getTop();
                        Layout layout = yo9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - yo9Var3.getPaddingTop();
                            int paddingLeft = left2 - yo9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    yo9 yo9Var4 = su9Var.r;
                    Layout layout2 = yo9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (yo9Var4.getPaddingLeft() + yo9Var4.getLeft());
                        int paddingTop2 = top - (yo9Var4.getPaddingTop() + yo9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof eo9) {
                    if (((eo9) view).a(left, top)) {
                        xq9Var.j0(view, left, top);
                        xq9Var.k0();
                        return true;
                    }
                } else if (view instanceof lo9) {
                    lo9 lo9Var = (lo9) view;
                    yo9 yo9Var5 = lo9Var.d;
                    Layout layout3 = yo9Var5.getLayout();
                    if (layout3 != null && yo9Var5.length() != 0) {
                        int paddingLeft3 = left - (yo9Var5.getPaddingLeft() + yo9Var5.getLeft());
                        int paddingTop3 = top - (yo9Var5.getPaddingTop() + yo9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = bm.M(24.0f);
                            int max = Math.max(0, (yo9Var5.getWidth() - yo9Var5.getPaddingLeft()) - yo9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                xq9Var.j0(lo9Var, left, top);
                                xq9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof cs9) {
                    cs9 cs9Var = (cs9) view;
                    if (cs9Var.x != null) {
                        int[] iArr = new int[4];
                        cs9Var.h(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            xq9Var.j0(view, left, top);
                            xq9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // wjc, dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        wl0 wl0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        wl0 wl0Var2;
        wl0 wl0Var3;
        float f;
        wl0 wl0Var4;
        boolean z;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.y4;
                if (i4 >= childCount) {
                    break;
                }
                int T = RecyclerView.T(getChildAt(i4));
                wl0 wl0Var5 = (T < 0 || T >= arrayList.size()) ? null : (wl0) arrayList.get(T);
                if (wl0Var5 != null) {
                    ArrayList arrayList3 = wl0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.z4 == null) {
                    zj9 zj9Var = new zj9(this);
                    this.z4 = zj9Var;
                    zj9Var.a(null, null, null, this.p3, 1);
                    c9f.a(this.z4, this.p3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    wl0 wl0Var6 = null;
                    wl0 wl0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int T2 = RecyclerView.T(childAt);
                            wl0Var = (T2 < 0 || T2 >= arrayList.size()) ? null : (wl0) arrayList.get(T2);
                            if (wl0Var != null) {
                                ArrayList arrayList4 = wl0Var.k;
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
                            wl0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            wl0Var2 = wl0Var6;
                            wl0Var3 = wl0Var7;
                            f = f3;
                        } else {
                            int s4 = s4(i6, wl0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, wl0Var7, false);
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
                                int x = d37.x(16.0f, getWidth(), M);
                                if (x - M2 > bm.M(8.0f)) {
                                    float floor = (float) Math.floor(goa.U0 / 3.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(M2, s4 + f2, x, f4 - s42);
                                    wl0Var2 = wl0Var6;
                                    wl0Var3 = wl0Var7;
                                    this.z4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.z4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            wl0Var2 = wl0Var6;
                            wl0Var3 = wl0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            wl0Var7 = wl0Var3;
                            f3 = f;
                            wl0Var4 = wl0Var2;
                        } else {
                            if (z2) {
                                wl0Var4 = wl0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                wl0Var4 = wl0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (wl0Var == null || wl0Var != this.b4) {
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
                            wl0Var7 = wl0Var;
                        }
                        i7++;
                        wl0Var6 = wl0Var4;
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

    public final void e2(String str) {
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
            f2(tL_document, str);
        }
    }

    public final void e3(wl0 wl0Var, boolean z) {
        View J1 = J1(wl0Var);
        if (!(J1 instanceof ku9)) {
            f3(wl0Var, z);
            return;
        }
        yo9 yo9Var = ((ku9) J1).r;
        yo9Var.P();
        yo9Var.setSelection(z ? yo9Var.length() : 0);
    }

    public final void e4() {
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
        int B5;
        int A4;
        yo9 X4;
        int length5;
        int B6;
        int A5;
        boolean O3 = O3();
        xq9 xq9Var = this.w3;
        if (O3) {
            int i = xq9Var.p0;
            int i2 = xq9Var.q0;
            if (i2 != xq9Var.t0 || (X4 = X4(i, i2)) == null || (B6 = d37.B(xq9Var.r0, xq9Var.u0, (length5 = X4.length()), 0)) >= (A5 = d37.A(xq9Var.r0, xq9Var.u0, length5, 0))) {
                return;
            }
            xp9 xp9Var = this.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            if (hv9.h(X4.getText(), B6, A5)) {
                hv9.n(X4.getText(), B6, A5);
                X4.f();
                n4(i, i2);
                xp9 xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
                w4();
            }
            X4.V1 = B6;
            X4.W1 = A5;
            X4.D();
            return;
        }
        if (B3()) {
            int i3 = xq9Var.p0;
            yo9 L2 = L2(i3);
            if (L2 == null || (B5 = d37.B(xq9Var.r0, xq9Var.u0, (length4 = L2.length()), 0)) >= (A4 = d37.A(xq9Var.r0, xq9Var.u0, length4, 0))) {
                return;
            }
            xp9 xp9Var3 = this.S3;
            if (xp9Var3 != null) {
                xp9Var3.d();
            }
            if (hv9.h(L2.getText(), B5, A4)) {
                hv9.n(L2.getText(), B5, A4);
                L2.f();
                l4(i3);
                xp9 xp9Var4 = this.S3;
                if (xp9Var4 != null) {
                    xp9Var4.h();
                }
                w4();
            }
            L2.V1 = B5;
            L2.W1 = A4;
            L2.D();
            return;
        }
        if (z3()) {
            int i4 = xq9Var.p0;
            yo9 v2 = v2(i4);
            if (v2 == null || (B3 = d37.B(xq9Var.r0, xq9Var.u0, (length3 = v2.length()), 0)) >= (A3 = d37.A(xq9Var.r0, xq9Var.u0, length3, 0))) {
                return;
            }
            xp9 xp9Var5 = this.S3;
            if (xp9Var5 != null) {
                xp9Var5.d();
            }
            if (hv9.h(v2.getText(), B3, A3)) {
                hv9.n(v2.getText(), B3, A3);
                v2.f();
                k4(i4);
                xp9 xp9Var6 = this.S3;
                if (xp9Var6 != null) {
                    xp9Var6.h();
                }
                w4();
            }
            v2.V1 = B3;
            v2.W1 = A3;
            v2.D();
            return;
        }
        if (J3()) {
            int i5 = xq9Var.p0;
            yo9 r4 = r4(i5);
            if (r4 == null || (B2 = d37.B(xq9Var.r0, xq9Var.u0, (length2 = r4.length()), 0)) >= (A2 = d37.A(xq9Var.r0, xq9Var.u0, length2, 0))) {
                return;
            }
            xp9 xp9Var7 = this.S3;
            if (xp9Var7 != null) {
                xp9Var7.d();
            }
            if (hv9.h(r4.getText(), B2, A2)) {
                hv9.n(r4.getText(), B2, A2);
                r4.f();
                m4(i5);
                xp9 xp9Var8 = this.S3;
                if (xp9Var8 != null) {
                    xp9Var8.h();
                }
                w4();
            }
            r4.V1 = B2;
            r4.W1 = A2;
            r4.D();
            return;
        }
        fv9 P4 = P4();
        if (P4 == null || (B = d37.B(xq9Var.r0, xq9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = d37.A(xq9Var.r0, xq9Var.u0, length, 0))) {
            return;
        }
        xp9 xp9Var9 = this.S3;
        if (xp9Var9 != null) {
            xp9Var9.d();
        }
        if (hv9.h(P4.getEditText().getText(), B, A)) {
            hv9.n(P4.getEditText().getText(), B, A);
            P4.getEditText().f();
            P4.w();
            xp9 xp9Var10 = this.S3;
            if (xp9Var10 != null) {
                xp9Var10.h();
            }
            w4();
        }
        yo9 editText = P4.getEditText();
        editText.V1 = B;
        editText.W1 = A;
        P4.getEditText().D();
    }

    public final void e5(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.u3;
        if (arrayList.indexOf(wl0Var2) < 0 || A3(wl0Var2) || wl0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = wl0Var2.b;
        if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
            fv9 x2 = x2(arrayList.indexOf(wl0Var2));
            fv9.b(pageBlock, x2 != null ? x2.getEditText().getText() : fv9.z(wl0Var2.b));
            TL_iv.RichText h = fv9.h(wl0Var2.b);
            if (h != null && fv9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        b5(wl0Var2, pageBlock, i, i2, z, z2);
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            xp9 xp9Var = this.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            wl0 wl0Var = new wl0(pageblockdocument, 0, 0);
            u67 u67Var = new u67();
            wl0Var.g = u67Var;
            u67Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                u67Var.h = document;
                u67Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !ds1.u(str)) {
                    return;
                }
                u67 u67Var2 = wl0Var.g;
                u67Var2.h = document;
                u67Var2.e = str;
                u67Var2.a = (byte) 1;
                u67Var2.f = 0.0f;
            }
            x3(wl0Var);
            if (z) {
                u67 u67Var3 = wl0Var.g;
                IdentityHashMap identityHashMap = this.i4;
                ms9 ms9Var = (ms9) identityHashMap.remove(u67Var3);
                if (ms9Var != null) {
                    ms9Var.b();
                }
                ms9 ms9Var2 = new ms9(this.o3, str, document, new uq9(this, u67Var3, wl0Var, str));
                identityHashMap.put(u67Var3, ms9Var2);
                ms9Var2.d();
            }
            xp9 xp9Var2 = this.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            this.q3.onContentChanged();
        }
    }

    public final void f3(wl0 wl0Var, boolean z) {
        View J1 = J1(wl0Var);
        if (!(J1 instanceof su9)) {
            if (z && (J1 instanceof fv9)) {
                fv9 fv9Var = (fv9) J1;
                if (fv9Var.l()) {
                    fv9Var.f();
                    return;
                }
            }
            yo9 V3 = V3(J1);
            if (V3 == null) {
                g3(wl0Var);
                return;
            }
            V3.P();
            if (z) {
                V3.setSelection(V3.length());
                return;
            }
            return;
        }
        su9 su9Var = (su9) J1;
        yo9 yo9Var = su9Var.r;
        dtb dtbVar = su9Var.G;
        if (dtbVar != null) {
            if (!z) {
                yo9Var.P();
                yo9Var.setSelection(0);
            } else {
                if (dtbVar.g.isEmpty()) {
                    return;
                }
                vu9 m = su9Var.w.m((TL_iv.pageTableCell) o40.h(1, su9Var.G.g));
                if (m != null) {
                    yo9 yo9Var2 = m.a;
                    yo9Var2.P();
                    yo9Var2.setSelection(yo9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f4(int i) {
        xp9 xp9Var;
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
        xp9 xp9Var2;
        int i4;
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w()) {
            return;
        }
        boolean O3 = O3();
        hr9 hr9Var = this.q3;
        int i5 = 0;
        if (O3) {
            int i6 = xq9Var.p0;
            int i7 = xq9Var.q0;
            int i8 = xq9Var.t0;
            int i9 = xq9Var.r0;
            int i10 = xq9Var.u0;
            boolean N3 = N3(i, i6, i7, i9, i8, i10);
            int z2 = !N3 ? z2(i) : 0;
            xp9 xp9Var3 = this.S3;
            if (xp9Var3 != null) {
                xp9Var3.d();
            }
            this.R3 = true;
            int i11 = i7;
            boolean z3 = false;
            while (i11 <= i8) {
                yo9 X4 = X4(i6, i11);
                if (X4 == null) {
                    i4 = i7;
                } else {
                    int length4 = X4.length();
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
                        if (N3) {
                            X4.b(i, max, max2);
                        } else {
                            if (z2 != 0) {
                                X4.b(z2, max, max2);
                            }
                            X4.a(i, max, max2);
                        }
                        X4.f();
                        X4.requestLayout();
                        n4(i6, i11);
                        z3 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.R3 = false;
            if (z3 && (xp9Var2 = this.S3) != null) {
                xp9Var2.h();
            }
            hr9Var.n();
            if (z3) {
                w4();
                return;
            }
            return;
        }
        if (B3()) {
            int i15 = xq9Var.p0;
            yo9 L2 = L2(i15);
            if (L2 == null || (B3 = d37.B(xq9Var.r0, xq9Var.u0, (length3 = L2.length()), 0)) >= (A3 = d37.A(xq9Var.r0, xq9Var.u0, length3, 0))) {
                return;
            }
            boolean z4 = (L2.c(B3, A3) & i) == 0;
            xp9 xp9Var4 = this.S3;
            if (xp9Var4 != null) {
                xp9Var4.d();
            }
            this.R3 = true;
            if (z4) {
                int z22 = z2(i);
                if (z22 != 0) {
                    L2.b(z22, B3, A3);
                }
                L2.a(i, B3, A3);
            } else {
                L2.b(i, B3, A3);
            }
            this.R3 = false;
            l4(i15);
            L2.f();
            L2.requestLayout();
            xp9 xp9Var5 = this.S3;
            if (xp9Var5 != null) {
                xp9Var5.h();
            }
            hr9Var.n();
            w4();
            return;
        }
        if (z3()) {
            int i16 = xq9Var.p0;
            yo9 v2 = v2(i16);
            if (v2 == null || (B2 = d37.B(xq9Var.r0, xq9Var.u0, (length2 = v2.length()), 0)) >= (A2 = d37.A(xq9Var.r0, xq9Var.u0, length2, 0))) {
                return;
            }
            boolean z5 = (v2.c(B2, A2) & i) == 0;
            int z23 = z5 ? z2(i) : 0;
            xp9 xp9Var6 = this.S3;
            if (xp9Var6 != null) {
                xp9Var6.d();
            }
            this.R3 = true;
            if (z5) {
                if (z23 != 0) {
                    v2.b(z23, B2, A2);
                }
                v2.a(i, B2, A2);
            } else {
                v2.b(i, B2, A2);
            }
            v2.f();
            v2.requestLayout();
            k4(i16);
            this.R3 = false;
            xp9 xp9Var7 = this.S3;
            if (xp9Var7 != null) {
                xp9Var7.h();
            }
            hr9Var.n();
            w4();
            return;
        }
        boolean J3 = J3();
        int i17 = xq9Var.p0;
        if (J3) {
            yo9 r4 = r4(i17);
            if (r4 == null || (B = d37.B(xq9Var.r0, xq9Var.u0, (length = r4.length()), 0)) >= (A = d37.A(xq9Var.r0, xq9Var.u0, length, 0))) {
                return;
            }
            boolean z6 = (r4.c(B, A) & i) == 0;
            int z24 = z6 ? z2(i) : 0;
            xp9 xp9Var8 = this.S3;
            if (xp9Var8 != null) {
                xp9Var8.d();
            }
            this.R3 = true;
            if (z6) {
                if (z24 != 0) {
                    r4.b(z24, B, A);
                }
                r4.a(i, B, A);
            } else {
                r4.b(i, B, A);
            }
            r4.f();
            r4.requestLayout();
            m4(i17);
            this.R3 = false;
            xp9 xp9Var9 = this.S3;
            if (xp9Var9 != null) {
                xp9Var9.h();
            }
            hr9Var.n();
            w4();
            return;
        }
        int i18 = xq9Var.s0;
        int i19 = xq9Var.r0;
        int i20 = xq9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.y4.size()) {
            return;
        }
        int i21 = i;
        boolean M3 = M3(i21, i17, i19, i18, i20);
        boolean z7 = !M3;
        int z25 = !M3 ? z2(i21) : 0;
        xp9 xp9Var10 = this.S3;
        if (xp9Var10 != null) {
            xp9Var10.d();
        }
        this.R3 = true;
        boolean z8 = false;
        int i22 = i17;
        while (i22 <= i18) {
            wl0 H4 = H4(i22);
            if (H4 != null) {
                TL_iv.PageBlock pageBlock = H4.b;
                if (D3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    int k2 = k2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z8;
                    int i24 = i22 == i18 ? i20 : k2;
                    int max3 = Math.max(i5, Math.min(i23, k2));
                    int max4 = Math.max(i5, Math.min(i24, k2));
                    if (max3 >= max4) {
                        i2 = z25;
                        z8 = z;
                        i22++;
                        i21 = i;
                        z25 = i2;
                        i5 = 0;
                    } else {
                        fv9 x2 = x2(i22);
                        if (x2 != null) {
                            hq4 styleDelegate = x2.getStyleDelegate();
                            if (M3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (z25 != 0) {
                                    styleDelegate.b(z25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            x2.getEditText().f();
                            x2.getEditText().requestLayout();
                            x2.w();
                            i2 = z25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fv9.z(H4.b));
                            if (M3 || z25 == 0) {
                                i2 = z25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = z25;
                                i3 = max3;
                                hv9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            hv9.o(spannableStringBuilder, i3, max4, i21, z7, null);
                            fv9.b(H4.b, spannableStringBuilder);
                        }
                        z8 = true;
                        i22++;
                        i21 = i;
                        z25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = z25;
            z = z8;
            z8 = z;
            i22++;
            i21 = i;
            z25 = i2;
            i5 = 0;
        }
        boolean z9 = z8;
        this.R3 = i5;
        if (z9 && (xp9Var = this.S3) != null) {
            xp9Var.h();
        }
        hr9Var.n();
        if (z9) {
            w4();
        }
    }

    public final void f5(wl0 wl0Var, TL_iv.PageBlock pageBlock) {
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null) {
            return;
        }
        e5(wl0Var2, pageBlock, wl0Var2.c, wl0Var2.d, wl0Var2.e, wl0Var2.f);
    }

    public final void g2(Uri uri) {
        if (uri != null) {
            wl0 wl0Var = this.k4;
            String str = null;
            this.k4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                bg4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.A4;
            this.A4 = i - 1;
            Utilities.e.b(new m85(this, uri, startsWith, str2, i, wl0Var));
        }
    }

    public final void g3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof fv9) {
            ((fv9) J1).A();
        } else if (J1 instanceof lo9) {
            ((lo9) J1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g4(View view) {
        jr9 jr9Var;
        yo9 editText;
        yo9 yo9Var;
        ir9 ir9Var = null;
        if (n2()) {
            boolean O3 = O3();
            xq9 xq9Var = this.w3;
            if (O3) {
                int i = xq9Var.p0;
                int i2 = xq9Var.q0;
                if (i2 == xq9Var.t0) {
                    editText = X4(i, i2);
                    yo9Var = editText;
                    if (yo9Var != null) {
                        int length = yo9Var.length();
                        jr9Var = this;
                        ir9Var = new ir9(jr9Var, yo9Var, d37.B(xq9Var.r0, xq9Var.u0, length, 0), d37.A(xq9Var.r0, xq9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xq9Var.p0);
                } else if (z3()) {
                    editText = v2(xq9Var.p0);
                } else if (J3()) {
                    editText = r4(xq9Var.p0);
                } else {
                    fv9 P4 = P4();
                    if (P4 != null) {
                        editText = P4.getEditText();
                    }
                }
                yo9Var = editText;
                if (yo9Var != null) {
                }
            }
            if (ir9Var == null) {
                jr9Var.r3(false);
                jr9Var.q3.E(ir9Var, view);
                return;
            }
            return;
        }
        jr9Var = this;
        if (ir9Var == null) {
        }
    }

    public final void g5(wl0 wl0Var, int i) {
        if (wl0Var == null) {
            wl0Var = h5();
        }
        wl0 wl0Var2 = wl0Var;
        if (wl0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(wl0Var2, wl0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, wl0Var2.c);
        int max2 = i == 2 ? Math.max(1, wl0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = wl0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        e5(wl0Var2, pageBlock, max, max2, z, z && wl0Var2.f);
    }

    public yo9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof yo9) {
            return (yo9) findFocus;
        }
        return null;
    }

    public yr9 getMapDelegate() {
        return this.m4;
    }

    public View getOverlayView() {
        return this.x3;
    }

    public fwb getTextSelectionHelper() {
        return this.w3;
    }

    public final void h2(tu6 tu6Var) {
        jr9 jr9Var;
        String str = tu6Var.h;
        if (str == null) {
            str = tu6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            xp9Var.d();
        }
        boolean c = is9.c(tu6Var);
        wl0 wl0Var = new wl0((tu6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        wl0Var.g = X3(tu6Var, str2);
        x3(wl0Var);
        u67 u67Var = wl0Var.g;
        if (c) {
            U4(wl0Var, u67Var, tu6Var);
            jr9Var = this;
        } else {
            jr9Var = this;
            jr9Var.V4(wl0Var, u67Var, str2, tu6Var.b, tu6Var.F, tu6Var.G, tu6Var.E);
        }
        xp9 xp9Var2 = jr9Var.S3;
        if (xp9Var2 != null) {
            xp9Var2.h();
        }
        jr9Var.q3.onContentChanged();
    }

    public final void h3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof fv9) {
            fv9 fv9Var = (fv9) J1;
            fv9Var.A();
            yo9 editText = fv9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (J1 instanceof lo9) {
            lo9 lo9Var = (lo9) J1;
            lo9Var.d.P();
            yo9 editText2 = lo9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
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
        int B5;
        int A4;
        yo9 X4;
        int length5;
        int B6;
        int A5;
        boolean O3 = O3();
        hr9 hr9Var = this.q3;
        xq9 xq9Var = this.w3;
        if (O3) {
            int i = xq9Var.p0;
            int i2 = xq9Var.q0;
            if (i2 != xq9Var.t0 || (X4 = X4(i, i2)) == null || (B6 = d37.B(xq9Var.r0, xq9Var.u0, (length5 = X4.length()), 0)) >= (A5 = d37.A(xq9Var.r0, xq9Var.u0, length5, 0))) {
                return;
            }
            boolean h = hv9.h(X4.getText(), B6, A5);
            xp9 xp9Var = this.S3;
            if (h) {
                if (xp9Var != null) {
                    xp9Var.d();
                }
                hv9.n(X4.getText(), B6, A5);
                X4.f();
                n4(i, i2);
                xp9 xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
                hr9Var.n();
                w4();
                return;
            }
            if (xp9Var != null) {
                xp9Var.d();
            }
            if (hv9.g(X4.getText(), B6, A5)) {
                hv9.m(X4.getText(), B6, A5);
                X4.f();
                n4(i, i2);
                xp9 xp9Var3 = this.S3;
                if (xp9Var3 != null) {
                    xp9Var3.h();
                }
                w4();
            }
            X4.V1 = B6;
            X4.W1 = A5;
            r3(false);
            N4(X4);
            return;
        }
        if (B3()) {
            int i3 = xq9Var.p0;
            yo9 L2 = L2(i3);
            if (L2 == null || (B5 = d37.B(xq9Var.r0, xq9Var.u0, (length4 = L2.length()), 0)) >= (A4 = d37.A(xq9Var.r0, xq9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = hv9.h(L2.getText(), B5, A4);
            xp9 xp9Var4 = this.S3;
            if (h2) {
                if (xp9Var4 != null) {
                    xp9Var4.d();
                }
                hv9.n(L2.getText(), B5, A4);
                L2.f();
                l4(i3);
                xp9 xp9Var5 = this.S3;
                if (xp9Var5 != null) {
                    xp9Var5.h();
                }
                hr9Var.n();
                w4();
                return;
            }
            if (xp9Var4 != null) {
                xp9Var4.d();
            }
            if (hv9.g(L2.getText(), B5, A4)) {
                hv9.m(L2.getText(), B5, A4);
                L2.f();
                l4(i3);
                xp9 xp9Var6 = this.S3;
                if (xp9Var6 != null) {
                    xp9Var6.h();
                }
                w4();
            }
            L2.V1 = B5;
            L2.W1 = A4;
            r3(false);
            N4(L2);
            return;
        }
        if (z3()) {
            int i4 = xq9Var.p0;
            yo9 v2 = v2(i4);
            if (v2 == null || (B3 = d37.B(xq9Var.r0, xq9Var.u0, (length3 = v2.length()), 0)) >= (A3 = d37.A(xq9Var.r0, xq9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = hv9.h(v2.getText(), B3, A3);
            xp9 xp9Var7 = this.S3;
            if (h3) {
                if (xp9Var7 != null) {
                    xp9Var7.d();
                }
                hv9.n(v2.getText(), B3, A3);
                v2.f();
                k4(i4);
                xp9 xp9Var8 = this.S3;
                if (xp9Var8 != null) {
                    xp9Var8.h();
                }
                hr9Var.n();
                w4();
                return;
            }
            if (xp9Var7 != null) {
                xp9Var7.d();
            }
            if (hv9.g(v2.getText(), B3, A3)) {
                hv9.m(v2.getText(), B3, A3);
                v2.f();
                k4(i4);
                xp9 xp9Var9 = this.S3;
                if (xp9Var9 != null) {
                    xp9Var9.h();
                }
                w4();
            }
            v2.V1 = B3;
            v2.W1 = A3;
            r3(false);
            N4(v2);
            return;
        }
        if (J3()) {
            int i5 = xq9Var.p0;
            yo9 r4 = r4(i5);
            if (r4 == null || (B2 = d37.B(xq9Var.r0, xq9Var.u0, (length2 = r4.length()), 0)) >= (A2 = d37.A(xq9Var.r0, xq9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = hv9.h(r4.getText(), B2, A2);
            xp9 xp9Var10 = this.S3;
            if (h4) {
                if (xp9Var10 != null) {
                    xp9Var10.d();
                }
                hv9.n(r4.getText(), B2, A2);
                r4.f();
                m4(i5);
                xp9 xp9Var11 = this.S3;
                if (xp9Var11 != null) {
                    xp9Var11.h();
                }
                hr9Var.n();
                w4();
                return;
            }
            if (xp9Var10 != null) {
                xp9Var10.d();
            }
            if (hv9.g(r4.getText(), B2, A2)) {
                hv9.m(r4.getText(), B2, A2);
                r4.f();
                m4(i5);
                xp9 xp9Var12 = this.S3;
                if (xp9Var12 != null) {
                    xp9Var12.h();
                }
                w4();
            }
            r4.V1 = B2;
            r4.W1 = A2;
            r3(false);
            N4(r4);
            return;
        }
        fv9 P4 = P4();
        if (P4 == null || (B = d37.B(xq9Var.r0, xq9Var.u0, (length = P4.getEditText().length()), 0)) >= (A = d37.A(xq9Var.r0, xq9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = hv9.h(P4.getEditText().getText(), B, A);
        xp9 xp9Var13 = this.S3;
        if (h5) {
            if (xp9Var13 != null) {
                xp9Var13.d();
            }
            hv9.n(P4.getEditText().getText(), B, A);
            P4.getEditText().f();
            P4.w();
            xp9 xp9Var14 = this.S3;
            if (xp9Var14 != null) {
                xp9Var14.h();
            }
            hr9Var.n();
            w4();
            return;
        }
        if (xp9Var13 != null) {
            xp9Var13.d();
        }
        if (hv9.g(P4.getEditText().getText(), B, A)) {
            hv9.m(P4.getEditText().getText(), B, A);
            P4.getEditText().f();
            P4.w();
            xp9 xp9Var15 = this.S3;
            if (xp9Var15 != null) {
                xp9Var15.h();
            }
            w4();
        }
        yo9 editText = P4.getEditText();
        editText.V1 = B;
        editText.W1 = A;
        r3(false);
        N4(P4.getEditText());
    }

    public final wl0 h5() {
        xq9 xq9Var;
        int i;
        wl0 T2 = T2();
        return (T2 == null && (xq9Var = this.w3) != null && xq9Var.w() && (i = xq9Var.p0) == xq9Var.s0) ? H4(i) : T2;
    }

    public final void i2(su9 su9Var) {
        su9 su9Var2 = this.r4;
        if (su9Var2 != null && su9Var2 != su9Var) {
            LinkedHashSet linkedHashSet = su9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                su9Var2.w.invalidate();
                su9Var2.v();
            }
        }
        this.r4 = su9Var;
        this.L3 = false;
        this.u4 = -1;
        this.t4 = -1;
        su9Var.setCellSelectionListener(this.v4);
        xq9 xq9Var = this.w3;
        if (xq9Var != null && xq9Var.w()) {
            xq9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof fv9) {
            fv9 fv9Var = (fv9) J1;
            fv9Var.A();
            fv9Var.getEditText().setSelection(0);
        } else if (J1 instanceof lo9) {
            lo9 lo9Var = (lo9) J1;
            lo9Var.d.P();
            lo9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        yo9 editText;
        Runnable aq9Var;
        int length;
        final int B;
        final int A;
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (O3()) {
            int i = xq9Var.p0;
            int i2 = xq9Var.q0;
            if (i2 != xq9Var.t0) {
                return;
            }
            editText = X4(i, i2);
            aq9Var = new iq9(this, i, i2, (byte) 1);
        } else if (B3()) {
            int i3 = xq9Var.p0;
            editText = L2(i3);
            aq9Var = new zp9(this, i3, b2);
        } else if (z3()) {
            int i4 = xq9Var.p0;
            editText = v2(i4);
            aq9Var = new zp9(this, i4, b);
        } else if (J3()) {
            int i5 = xq9Var.p0;
            editText = r4(i5);
            aq9Var = new zp9(this, i5, (byte) 2);
        } else {
            fv9 P4 = P4();
            if (P4 == null) {
                return;
            }
            editText = P4.getEditText();
            aq9Var = new aq9(P4, b2);
        }
        final yo9 yo9Var = editText;
        final Runnable runnable = aq9Var;
        if (yo9Var == null || (B = d37.B(xq9Var.r0, xq9Var.u0, (length = yo9Var.length()), 0)) > (A = d37.A(xq9Var.r0, xq9Var.u0, length, 0))) {
            return;
        }
        Editable text = yo9Var.getText();
        int i6 = fs6.h;
        String str = null;
        if (text != null) {
            fs6[] fs6VarArr = (fs6[]) text.getSpans(B, A, fs6.class);
            if (fs6VarArr.length > 0) {
                str = fs6VarArr[0].a;
            }
        }
        if (str == null) {
            str = yo9Var.getText().subSequence(B, A).toString();
        }
        final float M = bm.M(goa.S0 + 4);
        int i7 = cyb.A6;
        yxb yxbVar = this.p3;
        final int u0 = cyb.u0(i7, yxbVar);
        q92.p0(getContext(), str, new xmc() { // from class: nq9
            @Override // xmc
            public final void a(Object obj) {
                fs6 a;
                String str2 = (String) obj;
                jr9 jr9Var = jr9.this;
                jr9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = fs6.a(str2, u0, M)) == null) {
                    return;
                }
                xp9 xp9Var = jr9Var.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                xq9 xq9Var2 = jr9Var.w3;
                if (xq9Var2 != null) {
                    xq9Var2.e(false);
                }
                yo9 yo9Var2 = yo9Var;
                yo9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = yo9Var2.getText();
                int max = Math.max(0, Math.min(B, text2.length()));
                text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                runnable.run();
                xp9 xp9Var2 = jr9Var.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
                jr9Var.q3.onContentChanged();
                int min = Math.min(max + 1, yo9Var2.length());
                yo9Var2.P();
                jr9Var.post(new mq9(yo9Var2, min, (byte) 3));
            }
        }, yxbVar);
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        su9 su9Var = this.r4;
        if (!this.K3 || su9Var == null || this.G3 != su9Var || (o = su9Var.o((int) ((f - su9Var.getLeft()) - getLeft()), (int) ((f2 - su9Var.getTop()) - getTop()))) == null || o == this.N3) {
            return;
        }
        this.N3 = o;
        su9Var.y(this.M3, o);
    }

    public final ar9 j2() {
        int i;
        int i2;
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w() || J3()) {
            return null;
        }
        wl0 H4 = H4(xq9Var.p0);
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(xq9Var.s0));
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
            wl0 wl0Var = (wl0) arrayList.get(i3);
            if (wl0Var.i || A3(wl0Var)) {
                return null;
            }
        }
        return new ar9(this, i, i2, xq9Var.r0, xq9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        jr9 jr9Var;
        HashMap hashMap;
        ArrayList E4;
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
            xq9 xq9Var = this.w3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    E4 = E4(qr9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    jr9Var = this;
                }
                if (!E4.isEmpty()) {
                    ArrayList arrayList = this.u3;
                    jr9Var = this;
                    try {
                        if (jr9Var.S4(arrayList.indexOf(H4(xq9Var.p0)), arrayList.indexOf(H4(xq9Var.s0)), xq9Var.r0, xq9Var.u0, E4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            jr9Var.v3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bg4.g(e, true);
                        coerceToText = itemAt.coerceToText(jr9Var.getContext());
                        if (coerceToText == null) {
                        }
                        jr9Var.Z1(xq9Var.p0, xq9Var.r0, xq9Var.s0, xq9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(jr9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    jr9Var.Z1(xq9Var.p0, xq9Var.r0, xq9Var.s0, xq9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            jr9Var = this;
            coerceToText = itemAt.coerceToText(jr9Var.getContext());
            if (coerceToText == null) {
            }
            jr9Var.Z1(xq9Var.p0, xq9Var.r0, xq9Var.s0, xq9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        xq9 xq9Var2 = this.w3;
        if (!isEmpty) {
        }
        jr9Var = this;
        coerceToText = itemAt.coerceToText(jr9Var.getContext());
        if (coerceToText == null) {
        }
        jr9Var.Z1(xq9Var2.p0, xq9Var2.r0, xq9Var2.s0, xq9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void j5() {
        fv9 fv9Var;
        wl0 wl0Var;
        cv9 cv9Var;
        ng9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.h3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof fv9) && (wl0Var = (fv9Var = (fv9) childAt).y) != null && (cv9Var = fv9Var.E) != null) {
                fv9Var.d(wl0Var, cv9Var, fv9Var.F);
            }
        }
        post(new gq9(this, itemAnimator, b));
    }

    public final int k2(int i) {
        yo9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        fv9 x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        wl0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return fv9.y(H4.b).length();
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
    public final boolean k3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        su9 X2;
        int i2;
        su9 su9Var;
        ku9 ku9Var;
        wl0 wl0Var;
        int indexOf;
        boolean z2;
        int i3;
        yo9 V3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        fv9 fv9Var;
        wl0 Y3;
        int i5;
        boolean z3;
        int i6;
        int q4;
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
        wl0 T2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        xp9 xp9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        xq9 xq9Var = this.w3;
        boolean w = xq9Var.w();
        if (isCtrlPressed && !isAltPressed && (xp9Var = this.S3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    xp9Var.k();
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
                    h4();
                    return true;
                }
                if (i23 != 0) {
                    f4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            xq9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = xq9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                m5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = xq9Var.q();
                if (q2 != null && q2.length() > 0) {
                    m5(q2);
                }
                H2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                j4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                H2();
                return true;
            }
            if (keyCode == 66) {
                B4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                B4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.u3;
        if (!w && isShiftPressed && y3(keyCode) && (T2 = T2()) != null && (indexOf2 = arrayList2.indexOf(T2)) >= 0) {
            View J1 = J1(T2);
            if (J1 instanceof fv9) {
                fv9 fv9Var2 = (fv9) J1;
                yo9 editText = fv9Var2.getEditText();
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
                                    wl0 wl0Var2 = (wl0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        xq9Var.W(i22, fv9.y(((wl0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (xq9Var.i0(fv9Var2, 0, max, length2)) {
                                                KeyEvent.Callback J12 = J1(wl0Var2);
                                                if (J12 instanceof ewb) {
                                                    xq9Var.a0(0, 0, (ewb) J12);
                                                    break;
                                                } else {
                                                    A0(i21);
                                                    post(new fq9(this, wl0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (xq9Var.i0(fv9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback J13 = J1(wl0Var2);
                                            if (J13 instanceof ewb) {
                                                xq9Var.a0(0, J13 instanceof fv9 ? ((fv9) J13).getEditText().length() : 0, (ewb) J13);
                                                break;
                                            } else {
                                                A0(i21);
                                                post(new fq9(this, wl0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && y3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = xq9Var.B0;
                                        int i26 = xq9Var.D0;
                                        int i27 = xq9Var.C0;
                                        int i28 = xq9Var.p0;
                                        int i29 = xq9Var.q0;
                                        int i30 = xq9Var.r0;
                                        int i31 = xq9Var.s0;
                                        int i32 = xq9Var.t0;
                                        int i33 = xq9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View J4 = J4(i28);
                                        if (J4 != null) {
                                            if (J4 instanceof su9) {
                                                su9 su9Var2 = (su9) J4;
                                                dtb model = su9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        yo9 n = su9Var2.n(i34);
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
                                                                            i16 = q4(i17);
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
                                                                                    yo9 n2 = su9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = su9Var2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, dtb.o(pagetablecell2)) + b4;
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
                                                                                i16 = q4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            yo9 n3 = su9Var2.n(i40);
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
                                                if (J4 instanceof fv9) {
                                                    Layout layout7 = ((fv9) J4).getEditText().getLayout();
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
                                                                        q4 = q4(i6);
                                                                        int i43 = q4;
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
                                                                    i8 = q4(i9);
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
                                                    if ((J4 instanceof po9) || (J4 instanceof gs9) || (J4 instanceof sn9) || (J4 instanceof as9) || (J4 instanceof cs9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    q4 = q4(i6);
                                                                    int i432 = q4;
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
                                                    A0(i11);
                                                }
                                                KeyEvent.Callback J42 = J4(i11);
                                                if (J42 instanceof ewb) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = xq9Var.a0(i12, i10, (ewb) J42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new tn2(this, i11, i12, i10, (byte) 2));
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
                                    if (!w && !isShiftPressed && !z && !isAltPressed && y3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.y3 = z6 ? xq9Var.s0 : xq9Var.p0;
                                        this.z3 = z6 ? xq9Var.u0 : xq9Var.r0;
                                        this.A3 = z6 ? xq9Var.t0 : xq9Var.q0;
                                        xq9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!xq9Var.Z() && !c5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof su9) {
                                                        su9Var = (su9) childAt;
                                                        if (!su9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    su9Var = null;
                                                }
                                            }
                                            rjc rjcVar = this.h3;
                                            if (su9Var == null) {
                                                int indexOf3 = arrayList.indexOf(su9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!su9Var.t()) {
                                                            int W2 = W2(indexOf3 + 1, 1);
                                                            if (W2 < 0) {
                                                                wl0 wl0Var3 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(wl0Var3);
                                                                rjcVar.O(false);
                                                                post(new fq9(this, wl0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new fq9(this, (wl0) arrayList.get(W2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int W22 = W2(indexOf3 - 1, -1);
                                                        if (W22 >= 0) {
                                                            post(new fq9(this, (wl0) arrayList.get(W22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof ku9) {
                                                            ku9Var = (ku9) childAt2;
                                                            if (!ku9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        ku9Var = null;
                                                    }
                                                }
                                                if (ku9Var != null) {
                                                    yo9 yo9Var = ku9Var.r;
                                                    int indexOf4 = this.y4.indexOf(ku9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = yo9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(yo9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            wl0 Y32 = Y3(indexOf4 + i5, i5);
                                                            if (Y32 == null) {
                                                                wl0 wl0Var4 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(wl0Var4);
                                                                rjcVar.O(false);
                                                                post(new fq9(this, wl0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new fq9(this, Y32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (Y3 = Y3(indexOf4 - 1, -1)) != null) {
                                                            post(new fq9(this, Y3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof fv9) {
                                                                fv9Var = (fv9) childAt3;
                                                                if (fv9Var.getEditText().isFocused() || (fv9Var.l() && fv9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof eo9) {
                                                                eo9 eo9Var = (eo9) childAt3;
                                                                if (eo9Var.getCaptionEditText().isFocused()) {
                                                                    wl0Var = eo9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof lo9) {
                                                                    lo9 lo9Var = (lo9) childAt3;
                                                                    if (lo9Var.getEditText().isFocused()) {
                                                                        wl0Var = lo9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            wl0Var = null;
                                                        }
                                                    }
                                                    wl0Var = fv9Var.getRow();
                                                    if (wl0Var != null && (indexOf = arrayList.indexOf(wl0Var)) >= 0) {
                                                        View J14 = J1(wl0Var);
                                                        boolean z8 = J14 instanceof fv9;
                                                        if (z8) {
                                                            final fv9 fv9Var3 = (fv9) J14;
                                                            yo9 yo9Var2 = fv9Var3.f;
                                                            yo9 yo9Var3 = fv9Var3.h;
                                                            if (fv9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!yo9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = fv9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = yo9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(yo9Var2.getSelectionEnd(), yo9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (yo9Var3.getVisibility() != 0) {
                                                                            yo9Var3.setVisibility(i4);
                                                                            fv9Var3.requestLayout();
                                                                        }
                                                                        yo9Var3.P();
                                                                        final byte b5 = 1;
                                                                        yo9Var3.post(new Runnable() { // from class: wu9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                fv9 fv9Var4 = fv9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        yo9 yo9Var4 = fv9Var4.f;
                                                                                        Layout layout11 = yo9Var4.getLayout();
                                                                                        int length5 = yo9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        yo9Var4.setSelection(Math.max(0, Math.min(length5, yo9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        yo9 yo9Var5 = fv9Var4.h;
                                                                                        Layout layout12 = yo9Var5.getLayout();
                                                                                        int length6 = yo9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        yo9Var5.setSelection(Math.max(0, Math.min(length6, yo9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (yo9Var3.isFocused() && ((layout2 = fv9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(fv9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = yo9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(yo9Var3.getSelectionEnd(), yo9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        yo9Var2.P();
                                                                        yo9Var2.post(new Runnable() { // from class: wu9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                fv9 fv9Var4 = fv9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        yo9 yo9Var4 = fv9Var4.f;
                                                                                        Layout layout112 = yo9Var4.getLayout();
                                                                                        int length5 = yo9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        yo9Var4.setSelection(Math.max(0, Math.min(length5, yo9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        yo9 yo9Var5 = fv9Var4.h;
                                                                                        Layout layout12 = yo9Var5.getLayout();
                                                                                        int length6 = yo9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        yo9Var5.setSelection(Math.max(0, Math.min(length6, yo9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    V3 = V3(J14);
                                                                } else {
                                                                    fv9 fv9Var4 = (fv9) J14;
                                                                    V3 = (fv9Var4.l() && fv9Var4.h.isFocused()) ? fv9Var4.getAuthorEditText() : fv9Var4.getEditText();
                                                                }
                                                                if (V3 != null && (layout = V3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(V3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            wl0 Y1 = Y1(wl0Var, -1);
                                                                            if (Y1 != null) {
                                                                                post(new fq9(this, Y1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int W23 = W2(i3 - 1, -1);
                                                                                if (W23 >= 0) {
                                                                                    post(new fq9(this, (wl0) arrayList.get(W23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        wl0 Y12 = Y1(wl0Var, 1);
                                                                        if (Y12 != null) {
                                                                            post(new fq9(this, Y12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int W24 = W2(i3 + 1, 1);
                                                                            if (W24 < 0) {
                                                                                wl0 wl0Var5 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(wl0Var5);
                                                                                rjcVar.O(false);
                                                                                post(new fq9(this, wl0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new fq9(this, (wl0) arrayList.get(W24), (byte) 11));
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
                                                        if (V3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(V3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof yo9) {
                                                if ((X2 = X2((r3 = (yo9) findFocus))) != null) {
                                                    if (findFocus != X2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = xq9Var.p0;
                                            int i47 = xq9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    wl0 H4 = H4(i46);
                                                    if (H4 != null) {
                                                        c4(H4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(H4(i46));
                                                    int indexOf6 = arrayList.indexOf(H4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        u4(indexOf5, indexOf6, isShiftPressed);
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
                                    wl0 wl0Var22 = (wl0) arrayList2.get(i21);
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
                                        rjc rjcVar2 = this.h3;
                                        if (su9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof yo9) && (X2 = X2((r3 = (yo9) findFocus))) != null) {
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

    public final void k4(int i) {
        KeyEvent.Callback J4 = J4(i);
        if (J4 instanceof eo9) {
            ((eo9) J4).b();
        }
    }

    public final void k5(wl0 wl0Var, String str) {
        wl0 wl0Var2;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                xp9 xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                pageblockpreformatted.language = str;
                fv9 x2 = x2(this.u3.indexOf(wl0Var));
                if (x2 != null && (wl0Var2 = x2.y) != null) {
                    x2.J(wl0Var2.b, true);
                    x2.I = null;
                    x2.B();
                }
                xp9 xp9Var2 = this.S3;
                if (xp9Var2 != null) {
                    xp9Var2.h();
                }
            }
        }
    }

    public final TL_iv.RichMessage l2() {
        if (!n3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> c3 = c3();
        if (c3.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = c3;
        richMessage.photos = E2();
        richMessage.documents = B2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l3(MotionEvent motionEvent) {
        boolean z;
        wl0 row;
        int i;
        su9 su9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        xq9 xq9Var = this.w3;
        View view = null;
        if (action == 0) {
            this.E3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.F3 = y;
            this.I3 = false;
            this.J3 = false;
            int i2 = (int) this.E3;
            int top = ((int) y) - getTop();
            su9 su9Var2 = this.r4;
            if (su9Var2 == null) {
                su9Var2 = U2();
            }
            if (su9Var2 != null && su9Var2.getParent() == this) {
                int left = i2 - su9Var2.getLeft();
                int top2 = top - su9Var2.getTop();
                if (su9Var2.r(left, top2) >= 0 || su9Var2.p(left, top2) >= 0) {
                    view = su9Var2;
                    this.G3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = xq9Var.w() && eventTime - this.O3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.E3 - this.P3) <= ((float) bm.M(24.0f)) && Math.abs(this.F3 - this.Q3) <= ((float) bm.M(24.0f));
                    this.O3 = eventTime;
                    float f = this.E3;
                    this.P3 = f;
                    float f2 = this.F3;
                    this.Q3 = f2;
                    if (!z && d5(this.G3, f, f2)) {
                        this.J3 = true;
                        this.O3 = 0L;
                        cub cubVar = xq9Var.m0;
                        if (!xq9Var.w()) {
                            return true;
                        }
                        xq9Var.i = false;
                        xq9Var.R = false;
                        xq9Var.k = false;
                        qwb qwbVar = xq9Var.C;
                        if (qwbVar != null) {
                            qwbVar.invalidate();
                        }
                        bm.r(cubVar);
                        bm.f3(cubVar);
                        return true;
                    }
                    if (this.G3 != null) {
                        Runnable runnable = this.H3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        i92 i92Var = new i92(this, b);
                        this.H3 = i92Var;
                        postDelayed(i92Var, ViewConfiguration.getLongPressTimeout());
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
            this.G3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (xq9Var.w()) {
            }
            this.O3 = eventTime2;
            float f3 = this.E3;
            this.P3 = f3;
            float f22 = this.F3;
            this.Q3 = f22;
            if (!z) {
            }
            if (this.G3 != null) {
            }
        } else {
            if (action == 1) {
                Runnable runnable2 = this.H3;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.H3 = null;
                }
                if (this.K3) {
                    i5(motionEvent.getX(), motionEvent.getY());
                    su9 su9Var3 = this.r4;
                    if (this.K3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.K3 = false;
                    this.M3 = null;
                    this.N3 = null;
                    this.L3 = su9Var3 != null && su9Var3.getSelectedCells().size() > 1;
                    if (su9Var3 != null && !su9Var3.I.isEmpty()) {
                        O4(su9Var3);
                    }
                    this.G3 = null;
                    this.J3 = false;
                    return true;
                }
                if (!this.I3 && !this.J3) {
                    View view2 = this.G3;
                    if (view2 instanceof su9) {
                        if (m3((su9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.G3 = null;
                            this.J3 = false;
                            return false;
                        }
                    }
                }
                if (!this.I3 && !this.J3 && (su9Var = this.r4) != null) {
                    View view3 = this.G3;
                    if (view3 == su9Var) {
                        su9 su9Var4 = (su9) view3;
                        TL_iv.pageTableCell o = su9Var4.o((int) ((motionEvent.getX() - su9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - su9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.t4 >= 0 || this.u4 >= 0) {
                                P2();
                            } else {
                                LinkedHashSet linkedHashSet = su9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                su9Var4.w.invalidate();
                                su9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        P2();
                    }
                }
                boolean z2 = this.I3;
                rjc rjcVar = this.h3;
                ArrayList arrayList = this.u3;
                if (!z2 && !this.J3 && this.G3 == null && !xq9Var.w() && this.r4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int x2 = d37.x(60.0f, view4.getHeight(), Math.max(Math.max(this.Z3, this.X3), this.Y3));
                        if (y2 >= paddingTop && y2 <= x2) {
                            wl0 wl0Var = arrayList.isEmpty() ? null : (wl0) o40.h(1, arrayList);
                            if (wl0Var == null || !wl0Var.k.isEmpty() || H3(wl0Var.b) || wl0Var.i || A3(wl0Var) || N2(wl0Var.b)) {
                                xp9 xp9Var = this.S3;
                                if (xp9Var != null) {
                                    xp9Var.d();
                                }
                                wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(wl0Var2);
                                rjcVar.O(false);
                                xp9 xp9Var2 = this.S3;
                                if (xp9Var2 != null) {
                                    xp9Var2.h();
                                }
                                post(new fq9(this, wl0Var2, (byte) 18));
                            } else {
                                h3(wl0Var);
                            }
                        }
                    }
                }
                if (!this.I3 && !this.J3 && this.G3 == null && !xq9Var.w() && this.r4 == null) {
                    float x3 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (this.a4 && x3 >= getLeft() && x3 <= getRight()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= getChildCount()) {
                                i = Integer.MAX_VALUE;
                                break;
                            }
                            View childAt2 = getChildAt(i5);
                            if (RecyclerView.T(childAt2) == 0) {
                                i = childAt2.getTop() + getTop();
                                break;
                            }
                            i5++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y3 >= bm.M(60.0f) + getTop() && y3 <= i) {
                                wl0 wl0Var3 = arrayList.isEmpty() ? null : (wl0) arrayList.get(0);
                                if (wl0Var3 == null || H3(wl0Var3.b) || wl0Var3.i || A3(wl0Var3) || N2(wl0Var3.b)) {
                                    xp9 xp9Var3 = this.S3;
                                    if (xp9Var3 != null) {
                                        xp9Var3.d();
                                    }
                                    wl0 wl0Var4 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, wl0Var4);
                                    rjcVar.O(false);
                                    xp9 xp9Var4 = this.S3;
                                    if (xp9Var4 != null) {
                                        xp9Var4.h();
                                    }
                                    post(new fq9(this, wl0Var4, (byte) 15));
                                } else {
                                    i3(wl0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.I3 && !this.J3 && (this.G3 instanceof cs9) && !xq9Var.w() && this.r4 == null && (row = ((cs9) this.G3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        q92.p0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new to9(this, pageblockmath, b), this.p3);
                    }
                }
                this.G3 = null;
                this.J3 = false;
                return false;
            }
            if (action == 2) {
                if (this.K3 && this.G3 == this.r4) {
                    i5(motionEvent.getX(), motionEvent.getY());
                    this.I3 = true;
                    return true;
                }
                float x4 = motionEvent.getX() - this.E3;
                float y4 = motionEvent.getY() - this.F3;
                if ((y4 * y4) + (x4 * x4) > bm.M(8.0f) * bm.M(8.0f)) {
                    this.I3 = true;
                    Runnable runnable3 = this.H3;
                    if (runnable3 != null) {
                        removeCallbacks(runnable3);
                        this.H3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable4 = this.H3;
                if (runnable4 != null) {
                    removeCallbacks(runnable4);
                    this.H3 = null;
                }
                if (this.K3) {
                    P2();
                }
                this.G3 = null;
                this.J3 = false;
                return false;
            }
        }
        return false;
    }

    public final void l4(int i) {
        wl0 H4 = H4(i);
        yo9 L2 = L2(i);
        if (!A3(H4) || L2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) H4.b).title = hv9.f(L2.getText());
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        wl0 wl0Var;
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
            jr9 jr9Var = this;
            ArrayList arrayList2 = jr9Var.u3;
            wl0 wl0Var2 = (wl0) arrayList2.get(i9);
            if (wl0Var2.k.size() > i8 || (i5 = wl0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((wl0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean H3 = H3(wl0Var2.b);
            if (H3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (H3) {
                M2(wl0Var2, arrayList3);
            }
            while (i11 < i7) {
                wl0 wl0Var3 = (wl0) arrayList2.get(i11);
                if (wl0Var3.k.size() > i8) {
                    break;
                }
                wl0Var = wl0Var2;
                int i12 = wl0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (wl0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        jr9 jr9Var2 = jr9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = jr9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        jr9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        wl0Var2 = wl0Var;
                        arrayList3 = arrayList;
                    } else if (H3(wl0Var3.b)) {
                        M2(wl0Var3, arrayList3);
                        i11++;
                        wl0Var2 = wl0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            wl0Var = wl0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (H3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!H3) {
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
                    tL_pageListOrderedItemBlocks.num = ds1.q(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = wl0Var.e;
                    tL_pageListOrderedItemBlocks.checked = wl0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = wl0Var.e;
                    tL_pageListItemBlocks.checked = wl0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = ds1.q(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = wl0Var.e;
                tL_pageListOrderedItemText.checked = wl0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = wl0Var.e;
                tL_pageListItemText.checked = wl0Var.f;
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
    public final boolean m3(su9 su9Var, int i, int i2) {
        dtb dtbVar;
        dtb dtbVar2;
        int r = su9Var.r(i, i2);
        LinkedHashSet linkedHashSet = su9Var.I;
        uu9 uu9Var = su9Var.w;
        if (r >= 0) {
            int r2 = (uu9Var.v() && r == uu9Var.k()) ? uu9Var.r() : r;
            if (su9Var == this.r4 && (dtbVar2 = su9Var.G) != null && r >= 0 && r2 >= r && r2 < dtbVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        dtb dtbVar3 = su9Var.G;
                        if (i4 < dtbVar3.c) {
                            if (!linkedHashSet.contains(dtbVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                O4(su9Var);
                return true;
            }
            i2(su9Var);
            dtb dtbVar4 = su9Var.G;
            if (dtbVar4 != null && r >= 0 && r2 >= r && r2 < dtbVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        dtb dtbVar5 = su9Var.G;
                        if (i6 < dtbVar5.c) {
                            TL_iv.pageTableCell pagetablecell = dtbVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                uu9Var.invalidate();
                su9Var.v();
            }
            this.t4 = r;
            return true;
        }
        int p = su9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (uu9Var.u() && p == uu9Var.j()) ? uu9Var.q() : p;
        if (su9Var == this.r4 && (dtbVar = su9Var.G) != null && p >= 0 && q >= p && q < dtbVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    dtb dtbVar6 = su9Var.G;
                    if (i8 < dtbVar6.b) {
                        if (!linkedHashSet.contains(dtbVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            O4(su9Var);
            return true;
        }
        i2(su9Var);
        dtb dtbVar7 = su9Var.G;
        if (dtbVar7 != null && p >= 0 && q >= p && q < dtbVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    dtb dtbVar8 = su9Var.G;
                    if (i10 < dtbVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = dtbVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            uu9Var.invalidate();
            su9Var.v();
        }
        this.u4 = p;
        return true;
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof fv9) {
            ((fv9) J4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        bg4.g(r0, r3);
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
    public final void m5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        xq9 xq9Var = this.w3;
        wl0 H4 = H4(xq9Var.p0);
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(xq9Var.s0));
        int i4 = xq9Var.r0;
        int i5 = xq9Var.u0;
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
                    HashMap hashMap = this.v3;
                    StringBuilder sb = new StringBuilder();
                    ak2 ak2Var = new ak2((byte) 3);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    qr9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, ak2Var, false, 0, hashMap);
                    ak2Var.d(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        hs9.a(D2(i2, i7), C2(i2, i7));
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
                HashMap hashMap2 = this.v3;
                StringBuilder sb2 = new StringBuilder();
                ak2 ak2Var2 = new ak2((byte) 3);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                qr9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, ak2Var2, false, 0, hashMap2);
                ak2Var2.d(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            bg4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean n2() {
        yo9 editText;
        int length;
        int B;
        int A;
        Editable text;
        xq9 xq9Var = this.w3;
        if (xq9Var != null && xq9Var.w() && xq9Var.p0 == xq9Var.s0) {
            if (O3()) {
                int i = xq9Var.p0;
                int i2 = xq9Var.q0;
                if (i2 == xq9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (B = d37.B(xq9Var.r0, xq9Var.u0, (length = editText.length()), 0)) < (A = d37.A(xq9Var.r0, xq9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && B < A) {
                            for (xr9 xr9Var : (xr9[]) text.getSpans(B, A, xr9.class)) {
                                if (text.getSpanStart(xr9Var) >= A || text.getSpanEnd(xr9Var) <= B) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xq9Var.p0);
                } else if (z3()) {
                    editText = v2(xq9Var.p0);
                } else if (J3()) {
                    editText = r4(xq9Var.p0);
                } else {
                    fv9 P4 = P4();
                    if (P4 != null) {
                        editText = P4.getEditText();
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
    public final boolean n3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                return false;
            }
            wl0 wl0Var = (wl0) arrayList.get(i);
            if (!fv9.y(wl0Var.b).isEmpty()) {
                break;
            }
            if (!G3(wl0Var.b)) {
                TL_iv.PageBlock pageBlock = wl0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (u67 u67Var : U3(wl0Var)) {
                if (u67Var.b() || u67Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = wl0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = wl0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = as9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && Y4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = wl0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void n4(int i, int i2) {
        vu9 m;
        View J4 = J4(i);
        if (J4 instanceof su9) {
            su9 su9Var = (su9) J4;
            if (i2 == 0) {
                su9Var.w();
                return;
            }
            TL_iv.pageTableCell g = su9Var.g(i2);
            if (g == null || (m = su9Var.getGrid().m(g)) == null) {
                return;
            }
            dtb.d(g, m.a.getText());
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((wl0) this.u3.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.V3);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.V3);
        this.j3 = false;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.T3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View H = findFocus == null ? null : H(findFocus);
            if (H != null) {
                int M = (bm.M(8.0f) + H.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new zp9(this, M, (byte) 3));
                }
            }
        }
        this.T3 = i5;
    }

    public final boolean p2(wl0 wl0Var) {
        ArrayList arrayList;
        int indexOf;
        if (wl0Var == null || (indexOf = (arrayList = this.u3).indexOf(wl0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        wl0 wl0Var2 = (wl0) arrayList.get(indexOf);
        if (wl0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = wl0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((wl0) arrayList.get(indexOf - 1)).c < wl0Var2.c) {
            return false;
        }
        return s3(indexOf);
    }

    public final boolean p3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.u3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = U3((wl0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((u67) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(yo9 yo9Var) {
        if (yo9Var == null) {
            return;
        }
        yo9Var.d2 = this.s3;
        yo9Var.setInlineButtonContext(this.o3);
        yo9Var.setInlineButtonClickListener(new kq9(this));
    }

    public final boolean q2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.u3;
        return i < arrayList.size() && H3(((wl0) arrayList.get(i)).b) && ((wl0) arrayList.get(i - 1)).c >= 1;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof fv9) {
                fv9 fv9Var = (fv9) childAt;
                fv9Var.f.m();
                fv9Var.h.m();
            } else if (childAt instanceof su9) {
                su9 su9Var = (su9) childAt;
                uu9 uu9Var = su9Var.w;
                su9Var.r.m();
                for (int i2 = 0; i2 < uu9Var.getChildCount(); i2++) {
                    View childAt2 = uu9Var.getChildAt(i2);
                    if (childAt2 instanceof vu9) {
                        ((vu9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof eo9) {
                ((eo9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof lo9) {
                ((lo9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof fv9) || (layout = ((fv9) J4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean r2() {
        int[] M4 = M4();
        if (M4 == null) {
            return s2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (s2((wl0) this.u3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        xq9 xq9Var = this.w3;
        if (xq9Var != null) {
            if (z) {
                xq9Var.e(false);
            } else {
                bm.r(xq9Var.m0);
                xq9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final yo9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof fv9) {
            return ((fv9) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(wl0 wl0Var) {
        ArrayList arrayList;
        int indexOf;
        return wl0Var != null && (indexOf = (arrayList = this.u3).indexOf(wl0Var)) >= 0 && wl0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((wl0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean s3(int i) {
        return ((wl0) this.u3.get(i)).c + 1 <= lj7.s1(this.o3).n4.k0.f() + (-6);
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.s3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.a4 = z;
    }

    public void setFileRefParentObject(ab7 ab7Var) {
        this.r3 = ab7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.W3 = new ArrayList();
        ArrayList arrayList = this.u3;
        Z2(arrayList, os9.b(charSequence), this.v3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.W3.add((wl0) arrayList.get(size));
        }
        this.h3.O(false);
    }

    public final boolean t2() {
        xp9 xp9Var = this.S3;
        if (xp9Var != null) {
            return xp9Var.e || !xp9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.u3;
            if (i < arrayList.size()) {
                wl0 wl0Var = (wl0) arrayList.get(i);
                if (z) {
                    if (wl0Var.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (wl0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || F3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || q2(i)) && s3(i)) {
                        wl0 wl0Var2 = i > 0 ? (wl0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            wl0Var.c = wl0Var2.c;
                            wl0Var.d = wl0Var2.d > 0 ? 1 : 0;
                            wl0Var.e = false;
                            wl0Var.f = false;
                            return true;
                        }
                        wl0Var.c = 1;
                        if (wl0Var2 != null && wl0Var2.d > 0) {
                            i2 = 1;
                        }
                        wl0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((wl0) arrayList.get(i - 1)).c >= wl0Var.c)) && s3(i)) {
                    wl0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(wl0 wl0Var, u67 u67Var) {
        hr9 hr9Var = this.q3;
        IdentityHashMap identityHashMap = this.j4;
        IdentityHashMap identityHashMap2 = this.i4;
        if (u67Var != null) {
            ms9 ms9Var = (ms9) identityHashMap2.remove(u67Var);
            if (ms9Var != null) {
                ms9Var.b();
            }
            is9 is9Var = (is9) identityHashMap.remove(u67Var);
            if (is9Var != null) {
                is9Var.a();
            }
            xp9 xp9Var = this.S3;
            if (xp9Var != null) {
                xp9Var.d();
            }
            y4(wl0Var, u67Var);
            xp9 xp9Var2 = this.S3;
            if (xp9Var2 != null) {
                xp9Var2.h();
            }
            hr9Var.onContentChanged();
            return;
        }
        for (u67 u67Var2 : U3(wl0Var)) {
            ms9 ms9Var2 = (ms9) identityHashMap2.remove(u67Var2);
            if (ms9Var2 != null) {
                ms9Var2.b();
            }
            is9 is9Var2 = (is9) identityHashMap.remove(u67Var2);
            if (is9Var2 != null) {
                is9Var2.a();
            }
        }
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0) {
            xp9 xp9Var3 = this.S3;
            if (xp9Var3 != null) {
                xp9Var3.d();
            }
            arrayList.remove(indexOf);
            this.h3.O(true);
            xp9 xp9Var4 = this.S3;
            if (xp9Var4 != null) {
                xp9Var4.h();
            }
        }
        hr9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        wl0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i != i2) {
                u4(i, i2, z);
                return;
            }
            G2 = (wl0) this.u3.get(i);
        } else {
            G2 = G2();
        }
        if (G2 != null) {
            c4(G2, z);
        }
    }

    public final boolean u4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.u3;
            if (i2 < arrayList.size()) {
                xp9 xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (t3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    wl0 wl0Var = (wl0) arrayList.get(i);
                    if (wl0Var.c >= 1 && (i == 0 || ((wl0) arrayList.get(i - 1)).c < wl0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (t3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    A4();
                    if (findFocus() instanceof yo9) {
                        a2();
                    } else {
                        this.h3.O(false);
                    }
                    xp9 xp9Var2 = this.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final yo9 v2(int i) {
        KeyEvent.Callback J4 = J4(i);
        if (J4 instanceof eo9) {
            return ((eo9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(wl0 wl0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = wl0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.v3.containsKey(l))) {
                wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                wl0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    wl0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = ju9.b;
                gic M = gic.M(ju9.class);
                M.H = wl0Var2;
                M.I = this.o4;
                arrayList2.add(M);
                this.y4.add(wl0Var2);
            }
        }
    }

    public final void v4(wl0 wl0Var) {
        View J1 = J1(wl0Var);
        if (J1 instanceof gs9) {
            gs9 gs9Var = (gs9) J1;
            ArrayList arrayList = gs9Var.E;
            if (gs9Var.a != null) {
                gs9Var.p();
                if (gs9Var.a0 >= arrayList.size()) {
                    gs9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                gs9Var.q(false);
                gs9Var.requestLayout();
                gs9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        wl0 wl0Var;
        int i2;
        ArrayList arrayList = this.u3;
        wl0 wl0Var2 = (wl0) arrayList.get(i);
        int i3 = wl0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        wl0Var2.c = i4;
        if (i4 == 0) {
            wl0Var2.d = 0;
            wl0Var2.e = false;
            wl0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (wl0Var = (wl0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                wl0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3() {
        xp9 xp9Var;
        xp9 xp9Var2 = this.S3;
        if (xp9Var2 != null) {
            xp9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        wl0 wl0Var = new wl0(pageblockdetails, 0, 0);
        wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        wl0 wl0Var3 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        wl0Var3.i = true;
        wl0 T2 = T2();
        ArrayList arrayList = this.u3;
        int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
        if (T2 != null) {
            TL_iv.PageBlock pageBlock = T2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && T2.g == null && !T2.i && fv9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, wl0Var3);
                arrayList.add(indexOf, wl0Var2);
                arrayList.add(indexOf, wl0Var);
                this.h3.O(false);
                xp9Var = this.S3;
                if (xp9Var != null) {
                    xp9Var.h();
                }
                post(new fq9(this, wl0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, wl0Var3);
        arrayList.add(indexOf, wl0Var2);
        arrayList.add(indexOf, wl0Var);
        this.h3.O(false);
        xp9Var = this.S3;
        if (xp9Var != null) {
        }
        post(new fq9(this, wl0Var, (byte) 19));
    }

    public final void w4() {
        post(new i92(this, (byte) 3));
    }

    public final fv9 x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.g3.m(i);
        if (m instanceof fv9) {
            return (fv9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x3(wl0 wl0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = wl0Var.k;
        wl0 T2 = T2();
        if (T2 == null) {
            T2 = this.l4;
        }
        ArrayList arrayList2 = this.u3;
        int indexOf3 = T2 != null ? arrayList2.indexOf(T2) : -1;
        if (indexOf3 < 0 || !(T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = ho9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) T2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.v3.put(Long.valueOf(a), richText);
            }
            T2.k.add(Long.valueOf(a));
            T2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !T2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(T2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = T2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && T2.g == null && fv9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, wl0Var);
                this.l4 = wl0Var;
                indexOf = arrayList2.indexOf(wl0Var);
                if (indexOf < arrayList2.size() - 1 || H3(((wl0) arrayList2.get(indexOf + 1)).b)) {
                    wl0 wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        wl0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, wl0Var2);
                }
                this.h3.O(!z);
                indexOf2 = arrayList2.indexOf(wl0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || H3(((wl0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new fq9(this, (wl0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, wl0Var);
        } else {
            arrayList2.add(wl0Var);
        }
        this.l4 = wl0Var;
        indexOf = arrayList2.indexOf(wl0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        wl0 wl0Var22 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, wl0Var22);
        this.h3.O(!z);
        indexOf2 = arrayList2.indexOf(wl0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void x4(int i) {
        ArrayList arrayList = this.u3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            wl0 wl0Var = (wl0) arrayList.get(max);
            if (wl0Var.c > 0) {
                View J1 = J1(wl0Var);
                if (J1 instanceof fv9) {
                    ((fv9) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.t3 = null;
        this.k4 = null;
        this.l4 = null;
        this.S3 = new xp9(this.x4);
        I4();
        this.S3.j();
        hr9 hr9Var = this.q3;
        if (hr9Var != null) {
            hr9Var.H();
        }
    }

    public final void y4(wl0 wl0Var, u67 u67Var) {
        if (wl0Var == null) {
            return;
        }
        if (!E3(wl0Var.b)) {
            z4(wl0Var);
            return;
        }
        ArrayList j3 = j3(wl0Var.b);
        ArrayList arrayList = wl0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(u67Var) : -1;
        if (indexOf >= 0) {
            wl0Var.h.remove(indexOf);
            if (j3 != null && indexOf < j3.size()) {
                j3.remove(indexOf);
            }
        }
        if (wl0Var.h.isEmpty()) {
            z4(wl0Var);
            return;
        }
        int size = wl0Var.h.size();
        rjc rjcVar = this.h3;
        if (size != 1) {
            rjcVar.O(true);
            v4(wl0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = wl0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
        wl0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        wl0Var.g = (u67) wl0Var.h.get(0);
        wl0Var.h = null;
        rjcVar.O(true);
        v4(wl0Var);
    }

    public final boolean z3() {
        int i;
        xq9 xq9Var = this.w3;
        if (xq9Var == null || !xq9Var.w() || (i = xq9Var.p0) != xq9Var.s0 || i < 0 || i >= this.y4.size()) {
            return false;
        }
        return J4(i) instanceof eo9;
    }

    public final void z4(wl0 wl0Var) {
        ArrayList arrayList = this.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.h3.O(true);
        }
    }
}
