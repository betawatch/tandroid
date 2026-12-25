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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class az9 extends ptc {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public sr9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public gb2 J3;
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
    public ox9 U3;
    public int V3;
    public pw9 W3;
    public final ib2 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public mn0 d4;
    public boolean e4;
    public final sy9 f4;
    public final zx9 g4;
    public final ty9 h4;
    public final uy9 i4;
    public final vy9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public mn0 m4;
    public mn0 n4;
    public final wy9 o4;
    public final fy9 p4;
    public final int q3;
    public final gy9 q4;
    public final z6c r3;
    public final hy9 r4;
    public final yy9 s3;
    public final iy9 s4;
    public qh7 t3;
    public i2a t4;
    public boolean u3;
    public d76 u4;
    public TL_iv.RichMessage v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final ay9 x4;
    public final ny9 y3;
    public final jy9 y4;
    public final q5c z3;
    public final r29 z4;

    public az9(Context context, int i, z6c z6cVar, yy9 yy9Var) {
        super(context, i, 0, false, new my8(r1, (byte) 14), new zj9((Object) r1, (byte) 7), null, z6cVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new ib2(this, (byte) 3);
        this.c4 = true;
        this.f4 = new sy9(this);
        this.g4 = new zx9(this);
        this.h4 = new ty9(this);
        this.i4 = new uy9(this);
        this.j4 = new vy9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new wy9(this);
        this.p4 = new fy9(this);
        this.q4 = new gy9(this);
        this.r4 = new hy9(this);
        this.s4 = new iy9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new ay9(this);
        this.y4 = new jy9(this);
        r29 r29Var = new r29((Object) this, (byte) 8);
        this.z4 = r29Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        az9[] az9VarArr = {this};
        this.q3 = i;
        this.r3 = z6cVar;
        this.s3 = yy9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new my8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        ny9 ny9Var = new ny9(this, yy9Var);
        this.y3 = ny9Var;
        ny9Var.Q(this);
        ny9Var.z0 = this.i3;
        q5c m = ny9Var.m(context);
        this.z3 = m;
        cn.F2(m);
        ny9Var.D = new py9(this, yy9Var);
        l(new gm1(this, yy9Var, (byte) 11));
        this.U3 = new ox9(r29Var);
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

    public static boolean C3(mn0 mn0Var) {
        return mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !v2a.y(pageBlock).isEmpty()) ? false : true;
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

    public static boolean K3(mn0 mn0Var) {
        return mn0Var != null && !mn0Var.i && !C3(mn0Var) && (mn0Var.b instanceof TL_iv.pageBlockParagraph) && mn0Var.c == 0 && mn0Var.d == 0 && !mn0Var.e && mn0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void O2(mn0 mn0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            ld7 ld7Var = mn0Var.g;
            if (ld7Var == null || !ld7Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = mn0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    mn0Var.b.caption.text = new TL_iv.textEmpty();
                    mn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            ld7 ld7Var2 = mn0Var.g;
            if (ld7Var2 == null || !ld7Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = mn0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    mn0Var.b.caption.text = new TL_iv.textEmpty();
                    mn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mn0Var.b);
                return;
            }
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock4 = mn0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock4);
            List W3 = W3(mn0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; l3 != null && i < l3.size() && i < W3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i);
                if (((ld7) W3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        vv9.d(pageBlock5);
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
            if (mn0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = mn0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = mn0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            vv9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            ld7 ld7Var3 = mn0Var.g;
            if (ld7Var3 == null || !ld7Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = mn0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    mn0Var.b.caption.text = new TL_iv.textEmpty();
                    mn0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            ld7 ld7Var4 = mn0Var.g;
            if (ld7Var4 != null && (document = ld7Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (ld7Var4 == null || !ld7Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = mn0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                vv9.d(pageBlock7);
                arrayList.add(mn0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = rz9.Q;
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
            arrayList.add(mn0Var.b);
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
                            f2c.c(pagetablecell, "");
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
                    arrayList.add(new mn0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        X1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        mn0 mn0Var = new mn0(pageBlock, i, i2);
                        mn0Var.e = z2;
                        mn0Var.f = z3;
                        arrayList.add(mn0Var);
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

    public static TL_iv.PageBlock S3(mn0 mn0Var, ld7 ld7Var) {
        boolean G3 = G3(mn0Var.b);
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (!G3) {
            return pageBlock;
        }
        ArrayList l3 = l3(pageBlock);
        ArrayList arrayList = mn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ld7Var) : -1;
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
    public static void T3(az9[] az9VarArr, ArrayList arrayList, jtc jtcVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        az9 az9Var = az9VarArr[0];
        if (az9Var != null) {
            ArrayList arrayList3 = az9Var.w3;
            az9Var.e2();
            ArrayList arrayList4 = az9Var.A4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                mn0 mn0Var = (mn0) arrayList3.get(i4);
                boolean z3 = mn0Var.i;
                ArrayList arrayList5 = mn0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new v21((byte) 1));
                    }
                    if (mn0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            mn0 mn0Var2 = null;
            while (i8 < arrayList3.size()) {
                mn0 mn0Var3 = (mn0) arrayList3.get(i8);
                boolean z5 = mn0Var3.i;
                ArrayList arrayList7 = mn0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        pl4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                jtcVar.L();
                                i9 = 0;
                            }
                            int i12 = ew9.b;
                            yrc M = yrc.M(ew9.class);
                            M.H = mn0Var3;
                            arrayList.add(M);
                            arrayList4.add(mn0Var3);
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
                    if (C3(mn0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) mn0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    jtcVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                jtcVar.M();
                                i9 = i;
                            }
                            iy9 iy9Var = az9Var.s4;
                            int i14 = cw9.b;
                            yrc M2 = yrc.M(cw9.class);
                            M2.H = mn0Var3;
                            M2.I = iy9Var;
                            arrayList.add(M2);
                            arrayList4.add(mn0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(mn0Var3);
                    } else if (i13 == 0) {
                        if (mn0Var2 != null) {
                            ArrayList arrayList8 = mn0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || az9Var.x3.containsKey(l)) {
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
                        if (mn0Var2 != null) {
                            az9Var.x3(mn0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                jtcVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            jtcVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = mn0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            zx9 zx9Var = az9Var.g4;
                            int i17 = gw9.b;
                            yrc M3 = yrc.M(gw9.class);
                            M3.H = mn0Var3;
                            M3.I = zx9Var;
                            arrayList.add(M3);
                        } else if (I3(pageBlock)) {
                            ty9 ty9Var = az9Var.h4;
                            int i18 = wz9.b;
                            yrc M4 = yrc.M(wz9.class);
                            M4.d = (int) mn0Var3.a;
                            M4.H = mn0Var3;
                            M4.I = ty9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = mn0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                uy9 uy9Var = az9Var.i4;
                                int i19 = jv9.b;
                                yrc M5 = yrc.M(jv9.class);
                                M5.H = mn0Var3;
                                M5.I = uy9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                vy9 vy9Var = az9Var.j4;
                                int i20 = iw9.b;
                                yrc M6 = yrc.M(iw9.class);
                                M6.H = mn0Var3;
                                M6.I = vy9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                wy9 wy9Var = az9Var.o4;
                                int i21 = qz9.b;
                                yrc M7 = yrc.M(qz9.class);
                                M7.H = mn0Var3;
                                M7.I = wy9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                fy9 fy9Var = az9Var.p4;
                                int i22 = sz9.b;
                                yrc M8 = yrc.M(sz9.class);
                                M8.H = mn0Var3;
                                M8.I = fy9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                hy9 hy9Var = az9Var.r4;
                                int i23 = g2a.b;
                                yrc M9 = yrc.M(g2a.class);
                                M9.H = mn0Var3;
                                M9.I = hy9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                sy9 sy9Var = az9Var.f4;
                                int i24 = rv9.b;
                                yrc M10 = yrc.M(rv9.class);
                                M10.H = mn0Var3;
                                M10.I = sy9Var;
                                arrayList.add(M10);
                            } else {
                                mn0Var3.p = i8 == 0;
                                mn0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (mn0Var3.b instanceof TL_iv.pageBlockParagraph) && (((mn0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        jy9 jy9Var = az9Var.y4;
                                        int i25 = t2a.b;
                                        yrc M11 = yrc.M(t2a.class);
                                        M11.H = mn0Var3;
                                        M11.I = jy9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(mn0Var3);
                                        mn0Var2 = mn0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                jy9 jy9Var2 = az9Var.y4;
                                int i252 = t2a.b;
                                yrc M112 = yrc.M(t2a.class);
                                M112.H = mn0Var3;
                                M112.I = jy9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(mn0Var3);
                                mn0Var2 = mn0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(mn0Var3);
                        mn0Var2 = mn0Var3;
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
                jtcVar.L();
            }
            if (mn0Var2 != null) {
                az9Var.x3(mn0Var2, D4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                mn0 mn0Var4 = (mn0) arrayList4.get(i27);
                mn0Var4.n = false;
                mn0Var4.o = false;
                mn0Var4.l = 0;
                mn0Var4.m = 0;
                int size2 = mn0Var4.k.size();
                if (size2 != 0) {
                    mn0 mn0Var5 = i27 > 0 ? (mn0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    mn0 mn0Var6 = i28 < arrayList4.size() ? (mn0) arrayList4.get(i28) : null;
                    mn0Var4.l = size2 - v4(mn0Var4, mn0Var5);
                    int v4 = size2 - v4(mn0Var4, mn0Var6);
                    mn0Var4.m = v4;
                    mn0Var4.n = mn0Var4.l > 0 ? i26 : 0;
                    mn0Var4.o = v4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List W3(mn0 mn0Var) {
        if (mn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(mn0Var.b)) {
            ArrayList arrayList = mn0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        ld7 ld7Var = mn0Var.g;
        return ld7Var != null ? Collections.singletonList(ld7Var) : Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mn0 mn0Var = new mn0(pageblockparagraph, i, i2);
        mn0Var.e = z;
        mn0Var.f = z2;
        arrayList.add(mn0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pw9 X3(View view) {
        if (view instanceof v2a) {
            return ((v2a) view).getEditText();
        }
        if (view instanceof wv9) {
            return ((wv9) view).getCaptionEditText();
        }
        if (view instanceof dw9) {
            return ((dw9) view).getEditText();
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

    public static i2a Z2(pw9 pw9Var) {
        for (ViewParent parent = pw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof i2a) {
                return (i2a) parent;
            }
        }
        return null;
    }

    public static ld7 Z3(l17 l17Var, String str) {
        ld7 ld7Var = new ld7();
        ld7Var.b = l17Var.b;
        ld7Var.e = str;
        ld7Var.j = l17Var.F;
        ld7Var.k = l17Var.G;
        String str2 = l17Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        ld7Var.l = z ? 0 : l17Var.J;
        ld7Var.m = z ? 0 : l17Var.K;
        ld7Var.a = (byte) 1;
        ld7Var.f = 0.0f;
        return ld7Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(x2a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!f2c.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                    arrayList.add(new mn0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    b3(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    mn0 mn0Var = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    mn0Var.i = true;
                    arrayList.add(mn0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = zv9.a();
                    b3(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((mn0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new mn0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout b5(i2a i2aVar, boolean z) {
        l2a m;
        f2c model = i2aVar.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : i2aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (f2c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = i2aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return i2aVar;
    }

    public static ArrayList c3(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, richMessage.blocks, hashMap);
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

    public static int[] n5(i2a i2aVar) {
        f2c f2cVar = i2aVar.J;
        for (int size = f2cVar != null ? f2cVar.g.size() : 0; size >= 0; size--) {
            pw9 m = i2aVar.m(size);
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

    public static boolean q4(pw9 pw9Var, float f, float f2) {
        if (pw9Var != null && pw9Var.getVisibility() == 0) {
            pw9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= pw9Var.getWidth() && f4 <= pw9Var.getHeight()) {
                int offsetForPosition = pw9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                pw9Var.Q();
                pw9Var.setSelection(Math.max(0, Math.min(offsetForPosition, pw9Var.length())));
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
            if (childAt instanceof v2a) {
                ((v2a) childAt).setLocked(z);
            } else if (childAt instanceof i2a) {
                ((i2a) childAt).setLocked(z);
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).setLocked(z);
            } else if (childAt instanceof hw9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, mn0 mn0Var, boolean z) {
        if (mn0Var == null) {
            return cn.M(2.0f);
        }
        return hd9.x(16.0f, Math.max(0, i - (mn0Var.k.size() - (z ? mn0Var.l : mn0Var.m))), cn.M(2.0f));
    }

    public static int v4(mn0 mn0Var, mn0 mn0Var2) {
        ArrayList arrayList = mn0Var.k;
        int i = 0;
        if (mn0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mn0Var2.k;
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
        this.U3 = new ox9(this.z4);
        K4();
        this.U3.j();
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.Y();
        }
    }

    public final void A4(mn0 mn0Var, ld7 ld7Var) {
        if (mn0Var == null) {
            return;
        }
        if (!G3(mn0Var.b)) {
            B4(mn0Var);
            return;
        }
        ArrayList l3 = l3(mn0Var.b);
        ArrayList arrayList = mn0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(ld7Var) : -1;
        if (indexOf >= 0) {
            mn0Var.h.remove(indexOf);
            if (l3 != null && indexOf < l3.size()) {
                l3.remove(indexOf);
            }
        }
        if (mn0Var.h.isEmpty()) {
            B4(mn0Var);
            return;
        }
        int size = mn0Var.h.size();
        jtc jtcVar = this.j3;
        if (size != 1) {
            jtcVar.O(true);
            x4(mn0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = mn0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
        mn0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        mn0Var.g = (ld7) mn0Var.h.get(0);
        mn0Var.h = null;
        jtcVar.O(true);
        x4(mn0Var);
    }

    public final boolean B3() {
        int i;
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w() || (i = ny9Var.p0) != ny9Var.s0 || i < 0 || i >= this.A4.size()) {
            return false;
        }
        return L4(i) instanceof wv9;
    }

    public final void B4(mn0 mn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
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
            mn0 mn0Var = (mn0) arrayList.get(i);
            boolean z = mn0Var.i;
            ArrayList arrayList2 = mn0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new v21((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mn0 mn0Var2 = (mn0) arrayList.get(i3);
            ArrayList arrayList3 = mn0Var2.k;
            if (arrayList3.size() == 1 && (mn0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mn0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mn0Var2.b = pageblockblockquote;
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
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (mn0Var.c > 0 && mn0Var.d > 0 && !J3(mn0Var.b)) {
                int i2 = mn0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    mn0 mn0Var2 = (mn0) arrayList.get(i4);
                    int i5 = mn0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !J3(mn0Var2.b)) {
                        if (mn0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                mn0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        ld7 ld7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            mn0 mn0Var = (mn0) arrayList2.get(i);
            if ((mn0Var.b instanceof TL_iv.pageBlockDocument) && (ld7Var = mn0Var.g) != null && ld7Var.b() && (document2 = mn0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) mn0Var.b).document_id = document2.id;
            }
            for (ld7 ld7Var2 : W3(mn0Var)) {
                if (ld7Var2.b() && (document = ld7Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(ld7Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean D3() {
        int i;
        ny9 ny9Var = this.y3;
        return ny9Var != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0 && C3(J4(i));
    }

    public final void D4(String str) {
        ny9 ny9Var = this.y3;
        b2(ny9Var.p0, ny9Var.r0, ny9Var.s0, ny9Var.u0, str.split("\n", -1));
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
            for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                if (ld7Var.b() && (document = ld7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(ld7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final ld7 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                ld7 ld7Var = new ld7();
                ld7Var.c = true;
                ld7Var.a = (byte) 2;
                ld7Var.h = X2;
                ld7Var.i = X2;
                return ld7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                ld7 ld7Var2 = new ld7();
                ld7Var2.d = true;
                ld7Var2.a = (byte) 2;
                ld7Var2.h = X22;
                return ld7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    ld7 ld7Var3 = new ld7();
                    ld7Var3.b = true;
                    ld7Var3.a = (byte) 2;
                    ld7Var3.h = X23;
                    ld7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) X23.attributes.get(i);
                            ld7Var3.j = tL_documentAttributeVideo.w;
                            ld7Var3.k = tL_documentAttributeVideo.h;
                            return ld7Var3;
                        }
                    }
                    return ld7Var3;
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
                            for (ld7 ld7Var4 : W3((mn0) this.w3.get(i2))) {
                                if (ld7Var4 != null && (photo = ld7Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = yz9.a;
                            synchronized (yz9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) yz9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    ld7 ld7Var5 = new ld7();
                    ld7Var5.a = (byte) 2;
                    ld7Var5.g = photo;
                    ld7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
                    if (y != null) {
                        ld7Var5.j = y.w;
                        ld7Var5.k = y.h;
                    }
                    return ld7Var5;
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
            for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                if (ld7Var.b() && (photo = ld7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ld7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(mn0 mn0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 == null || mn0Var == null || (pageBlock = mn0Var.b) == null) {
            return;
        }
        boolean G3 = G3(pageBlock);
        TL_iv.PageBlock pageBlock2 = mn0Var.b;
        if (!G3) {
            ld7 E4 = E4(pageBlock2);
            if (E4 != null) {
                mn0Var.g = E4;
                return;
            }
            return;
        }
        ArrayList l3 = l3(pageBlock2);
        mn0Var.h = new ArrayList();
        if (l3 != null) {
            for (int i = 0; i < l3.size(); i++) {
                ld7 E42 = E4((TL_iv.PageBlock) l3.get(i));
                ArrayList arrayList = mn0Var.h;
                if (E42 == null) {
                    E42 = new ld7();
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
            for (ld7 ld7Var : W3((mn0) arrayList2.get(i))) {
                if (ld7Var.b() && (photo = ld7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(ld7Var.g);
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
            mn0 mn0Var = (mn0) obj;
            boolean G3 = G3(mn0Var.b);
            TL_iv.PageBlock pageBlock = mn0Var.b;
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
                        ld7 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mn0Var.h = arrayList4;
                    arrayList2.add(mn0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                ld7 E42 = E4(pageBlock);
                if (E42 != null) {
                    mn0Var.g = E42;
                    arrayList2.add(mn0Var);
                }
            } else {
                arrayList2.add(mn0Var);
            }
        }
        return arrayList2;
    }

    public final void H2() {
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = f0a.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, f0a.b(g), hashMap);
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.onContentChanged();
            yy9Var.Y();
        }
    }

    public final void H4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.i3.m(i);
            if (m instanceof v2a) {
                v2a v2aVar = (v2a) m;
                pw9 authorEditText = (i2 == 1 && v2aVar.l()) ? v2aVar.getAuthorEditText() : v2aVar.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof i2a)) {
                if (m instanceof wv9) {
                    pw9 captionEditText = ((wv9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            i2a i2aVar = (i2a) m;
            pw9 m2 = i2aVar.m(i2);
            if (m2 == null) {
                m2 = i2aVar.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final mn0 I2() {
        int i;
        mn0 J4;
        mn0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        ny9 ny9Var = this.y3;
        if (ny9Var == null || (i = ny9Var.p0) < 0 || (J4 = J4(i)) == null) {
            return null;
        }
        return J4;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof lv9) {
                lv9 lv9Var = (lv9) childAt;
                lv9Var.b.a(lv9Var.a, new zj9((Object) lv9Var, (byte) 4));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        ny9 ny9Var = this.y3;
        int i = ny9Var.p0;
        int i2 = ny9Var.r0;
        int i3 = ny9Var.s0;
        if (b2(i, i2, i3, ny9Var.u0, new String[]{""})) {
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
            mn0 mn0Var = (mn0) arrayList3.get(max);
            if (mn0Var.t == 0 && arrayList.indexOf(mn0Var) >= 0) {
                arrayList2.add(mn0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.x3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((mn0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        C2();
        b4();
        C4();
        ny9Var.e(false);
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        post(new vx9(this, (mn0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final mn0 J4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.A4;
        if (i < arrayList.size()) {
            return (mn0) arrayList.get(i);
        }
        return null;
    }

    public final boolean K2() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            ny9Var.e(false);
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
        arrayList.add(new mn0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null) {
            ny9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((d0a) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((zz9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        mn0 J4;
        ny9 ny9Var = this.y3;
        return ny9Var != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0 && i >= 0 && i < this.A4.size() && ny9Var.q0 == 1 && ny9Var.t0 == 1 && (J4 = J4(i)) != null && v2a.n(J4.b);
    }

    public final View L4(int i) {
        if (i < 0) {
            return null;
        }
        return this.i3.m(i);
    }

    @Override // ptc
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
            if (C3((mn0) arrayList.get(i3))) {
                i2++;
            } else if (((mn0) arrayList.get(i3)).i) {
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
                    mn0 mn0Var = (mn0) arrayList.get(i);
                    if (!mn0Var.i && !C3(mn0Var)) {
                        if (!mn0Var.k.isEmpty() || v2a.n(mn0Var.b)) {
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
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w()) {
            mn0 V2 = V2();
            int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(J4(ny9Var.p0));
        int indexOf3 = arrayList.indexOf(J4(ny9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final pw9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (L4 instanceof dw9) {
            return ((dw9) L4).getEditText();
        }
        return null;
    }

    public final boolean N3() {
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            int i = ny9Var.p0;
            int i2 = ny9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mn0 J4 = J4(i);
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
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            if (Q3()) {
                int i = ny9Var.p0;
                int i2 = ny9Var.q0;
                int i3 = ny9Var.t0;
                int i4 = ny9Var.r0;
                int i5 = ny9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    pw9 Z4 = Z4(i, i6);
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
                pw9 N2 = N2(ny9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(ny9Var.r0, ny9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(ny9Var.r0, ny9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                pw9 x2 = x2(ny9Var.p0);
                if (x2 != null) {
                    int i9 = ny9Var.r0;
                    int i10 = ny9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), x2.length())) < Math.max(0, Math.min(Math.max(i9, i10), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i11 = ny9Var.p0;
                if (L3) {
                    pw9 t4 = t4(i11);
                    if (t4 != null) {
                        int i12 = ny9Var.r0;
                        int i13 = ny9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), t4.length())) < Math.max(0, Math.min(Math.max(i12, i13), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = ny9Var.s0;
                    int i15 = ny9Var.r0;
                    int i16 = ny9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.A4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            mn0 J4 = J4(i17);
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

    @Override // ptc
    public final void O1() {
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.F();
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
            pw9 N2 = N2(i2);
            return (N2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), N2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), N2.length()))) || (N2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!L3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                mn0 J4 = J4(i6);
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
                            v2a z2 = z2(i6);
                            if (z2 != null ? (z2.getStyleDelegate().c(max3, max4) & i) != 0 : x2a.i(max3, max4, i, v2a.z(J4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        pw9 t4 = t4(i2);
        if (t4 == null || (y = hd9.y(i3, i5, (length = t4.length()), 0)) >= (w = hd9.w(i3, i5, length, 0)) || (t4.c(y, w) & i) == 0) {
        }
    }

    public final int[] O4() {
        ny9 ny9Var = this.y3;
        if (ny9Var == null) {
            return null;
        }
        int i = ny9Var.p0;
        int i2 = ny9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        mn0 J4 = J4(i);
        mn0 J42 = J4(i2);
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

    @Override // ptc
    public final void P1() {
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.T();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            pw9 Z4 = Z4(i2, i7);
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

    public final void P4(pw9 pw9Var) {
        pw9Var.g2 = this.u3;
        pw9Var.E(new gb2(this, (byte) 4));
    }

    @Override // ptc
    public final void Q1(vo9 vo9Var) {
        yy9 yy9Var = this.s3;
        if (yy9Var == null || vo9Var == null) {
            return;
        }
        View view = vo9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.e4 = yy9Var.d(view.getHeight() + r1[1]);
    }

    public final boolean Q3() {
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w()) {
            return false;
        }
        int i = ny9Var.p0;
        int i2 = ny9Var.s0;
        mn0 J4 = J4(i);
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
    public final void Q4(i2a i2aVar) {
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
        d76 d76Var;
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
        final i2a i2aVar2 = i2aVar;
        final f2c model = i2aVar2.getModel();
        LinkedHashSet linkedHashSet = i2aVar2.L;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = i2aVar2.getSelectedCells();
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
                    int o = f2c.o(pagetablecell);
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
                        if (f2c.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= cq7.w1(this.q3).r4.r0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                d76Var = this.u4;
                                                i8 = i;
                                                if (d76Var != null) {
                                                    this.u4 = null;
                                                    d76Var.v();
                                                }
                                                M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout b52 = b5(i2aVar2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                b52.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                                    b5 = b52;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    b5 = b5(i2aVar2, z7);
                                                    r1 = z7;
                                                }
                                                final d76 W = this.s3.W(b5);
                                                W.s = (short) 0;
                                                W.t = false;
                                                W.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(cn.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                pl4.u(12.0f, 2131754010, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = d7c.s6;
                                                z6c z6cVar = this.r3;
                                                f8c.X(textView, i33, z6cVar);
                                                linearLayout.addView(textView, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, eff.r(-2, -2, 17));
                                                gx9 gx9Var = new gx9(R.drawable.iv_align_horiz_left, z6cVar, getContext());
                                                gx9Var.e = (byte) 4;
                                                gx9Var.updateColors();
                                                gx9Var.b();
                                                int i34 = d7c.A8;
                                                gx9Var.c(i34);
                                                linearLayout2.addView(gx9Var, eff.o(32, 32));
                                                gx9 gx9Var2 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar, getContext());
                                                gx9Var2.e = (byte) 4;
                                                gx9Var2.updateColors();
                                                gx9Var2.b();
                                                gx9Var2.c(i34);
                                                linearLayout2.addView(gx9Var2, eff.o(32, 32));
                                                gx9 gx9Var3 = new gx9(R.drawable.iv_align_horiz_right, z6cVar, getContext());
                                                gx9Var3.e = (byte) 4;
                                                gx9Var3.updateColors();
                                                gx9Var3.b();
                                                gx9Var3.c(i34);
                                                final gx9[] gx9VarArr = {gx9Var, gx9Var2, gx9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(gx9Var3, eff.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), eff.o(8, 0));
                                                gx9 gx9Var4 = new gx9(R.drawable.iv_align_vert_top, z6cVar, getContext());
                                                gx9Var4.e = (byte) 4;
                                                gx9Var4.updateColors();
                                                gx9Var4.b();
                                                gx9Var4.c(i34);
                                                linearLayout2.addView(gx9Var4, eff.o(32, 32));
                                                gx9 gx9Var5 = new gx9(R.drawable.iv_align_vert_middle, z6cVar, getContext());
                                                gx9Var5.e = (byte) 4;
                                                gx9Var5.updateColors();
                                                gx9Var5.b();
                                                gx9Var5.c(i34);
                                                linearLayout2.addView(gx9Var5, eff.o(32, 32));
                                                gx9 gx9Var6 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar, getContext());
                                                gx9Var6.e = (byte) 4;
                                                gx9Var6.updateColors();
                                                gx9Var6.b();
                                                gx9Var6.c(i34);
                                                final gx9[] gx9VarArr2 = {gx9Var4, gx9Var5, gx9Var6};
                                                linearLayout2.addView(gx9Var6, eff.o(32, 32));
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
                                                    gx9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    gx9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    gx9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: sx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            gx9[] gx9VarArr3 = gx9VarArr;
                                                            int i37 = i16;
                                                            i2a i2aVar3 = i2aVar2;
                                                            switch (b3) {
                                                                case 0:
                                                                    k2a k2aVar = i2aVar3.w;
                                                                    Iterator it9 = i2aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        f2c.k(pagetablecell4, i37);
                                                                        l2a m = k2aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    k2aVar.invalidate();
                                                                    hy9 hy9Var = i2aVar3.I;
                                                                    if (hy9Var != null && i2aVar3.a != null) {
                                                                        hy9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        gx9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    k2a k2aVar2 = i2aVar3.w;
                                                                    Iterator it10 = i2aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        f2c.m(pagetablecell5, i37);
                                                                        l2a m2 = k2aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    k2aVar2.invalidate();
                                                                    hy9 hy9Var2 = i2aVar3.I;
                                                                    if (hy9Var2 != null && i2aVar3.a != null) {
                                                                        hy9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        gx9VarArr3[i39].setSelected(i39 == i37);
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
                                                    gx9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: sx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            gx9[] gx9VarArr3 = gx9VarArr2;
                                                            int i37 = i17;
                                                            i2a i2aVar3 = i2aVar2;
                                                            switch (b32) {
                                                                case 0:
                                                                    k2a k2aVar = i2aVar3.w;
                                                                    Iterator it9 = i2aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        f2c.k(pagetablecell4, i37);
                                                                        l2a m = k2aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    k2aVar.invalidate();
                                                                    hy9 hy9Var = i2aVar3.I;
                                                                    if (hy9Var != null && i2aVar3.a != null) {
                                                                        hy9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        gx9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    k2a k2aVar2 = i2aVar3.w;
                                                                    Iterator it10 = i2aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        f2c.m(pagetablecell5, i37);
                                                                        l2a m2 = k2aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    k2aVar2.invalidate();
                                                                    hy9 hy9Var2 = i2aVar3.I;
                                                                    if (hy9Var2 != null && i2aVar3.a != null) {
                                                                        hy9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        gx9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                W.o(true);
                                                W.j0 = v28.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = uo6.M0(2131753948, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = uo6.M0(2131753976, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753975;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753974 : 2131753977;
                                                        }
                                                        M0 = uo6.M0(i18, str);
                                                    }
                                                    W.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        W.b(R.drawable.iv_table_merge, uo6.M0(2131753953, null), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b6 = f2cVar2.b(pagetablecell8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b6 = 3;
                                                        W.b(R.drawable.iv_table_unmerge, uo6.M0(2131753945, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b7 = 4;
                                                        W.b(R.drawable.iv_table_insert_left, uo6.M0(2131753963, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b8 = 5;
                                                        W.b(R.drawable.iv_table_insert_right, uo6.M0(2131753962, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    final byte b9 = 7;
                                                    if (i7 != 0) {
                                                        final byte b10 = 6;
                                                        W.b(R.drawable.iv_table_insert_top, uo6.M0(2131753965, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        W.b(R.drawable.iv_table_insert_bottom, uo6.M0(2131753964, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b11, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = uo6.M0(2131753992, str2);
                                                        final byte b11 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b112, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r6 = 1;
                                                        W.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r6 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b12 = 0;
                                                        W.b(R.drawable.iv_table_remove, uo6.M0(2131753988, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b12;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b112, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b122 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                    }
                                                    if (z5) {
                                                        W.b(R.drawable.iv_table_remove, uo6.M0(2131753987, str2), new Runnable(this) { // from class: tx9
                                                            public final /* synthetic */ az9 b;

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
                                                                az9 az9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                i2a i2aVar3 = i2aVar2;
                                                                az9 az9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = i2aVar3.L;
                                                                        if (i2aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            az9Var = az9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = i2aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            f2c f2cVar = i2aVar3.J;
                                                                            f2cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                az9Var = az9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[f2cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < f2cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[f2cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < f2cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    f2cVar.a.rows.clear();
                                                                                    f2cVar.i();
                                                                                    az9Var = az9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = f2cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = f2cVar.b(pagetablecell4);
                                                                                        int a2 = f2cVar.a(pagetablecell4);
                                                                                        int o2 = f2c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        az9 az9Var3 = az9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < f2cVar.b; i44++) {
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
                                                                                        az9Var2 = az9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    az9Var = az9Var2;
                                                                                    f2cVar.j(identityHashMap, i38);
                                                                                    f2cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z10) {
                                                                                i2aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        az9Var.R2();
                                                                        break;
                                                                    case 1:
                                                                        mn0 row = i2aVar3.getRow();
                                                                        az9Var2.R2();
                                                                        if (row != null) {
                                                                            ox9 ox9Var = az9Var2.U3;
                                                                            if (ox9Var != null) {
                                                                                ox9Var.d();
                                                                            }
                                                                            az9Var2.B4(row);
                                                                            ox9 ox9Var2 = az9Var2.U3;
                                                                            if (ox9Var2 != null) {
                                                                                ox9Var2.h();
                                                                            }
                                                                            yy9 yy9Var = az9Var2.s3;
                                                                            if (yy9Var != null) {
                                                                                yy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = i2aVar3.L;
                                                                        if (i2aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, i2aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, i2aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                f2c f2cVar2 = i2aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = f2cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = f2cVar2.a(pagetablecell6);
                                                                                        int o3 = f2c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < f2cVar2.b && i53 < f2cVar2.c) {
                                                                                                    hashSet9.add(f2cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new g21(f2cVar2, (byte) 12));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = f2c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = f2cVar2.d[i47][i48];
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
                                                                                            f2c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = f2cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            f2cVar2.i();
                                                                                            i2aVar3.x();
                                                                                            i2aVar3.w.invalidate();
                                                                                            i2aVar3.s(i45, i46);
                                                                                            i2aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (f2c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = i2aVar3.J.b(pagetablecell9);
                                                                            int a4 = i2aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (i2aVar3.J.p(pagetablecell9)) {
                                                                                i2aVar3.x();
                                                                                i2aVar3.w.invalidate();
                                                                                i2aVar3.s(b112, a4);
                                                                                i2aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 4:
                                                                        i2aVar3.j(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 5:
                                                                        i2aVar3.j(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 6:
                                                                        i2aVar3.k(true);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    case 7:
                                                                        i2aVar3.k(false);
                                                                        az9Var2.R2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = i2aVar3.L;
                                                                        if (i2aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = i2aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            f2c f2cVar3 = i2aVar3.J;
                                                                            f2cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[f2cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < f2cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[f2cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < f2cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    f2cVar3.a.rows.clear();
                                                                                    f2cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = f2cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b122 = f2cVar3.b(pagetablecell10);
                                                                                        int a6 = f2cVar3.a(pagetablecell10);
                                                                                        int o4 = f2c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < f2cVar3.c; i67++) {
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
                                                                                    f2cVar3.j(identityHashMap2, f2cVar3.b);
                                                                                    f2cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            i2aVar3.x();
                                                                            if (z11) {
                                                                                i2aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        az9Var2.R2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                        W.o(r6);
                                                        final byte b13 = 0;
                                                        W.h(new Runnable() { // from class: ux9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b14 = b13;
                                                                c8[] c8VarArr = r4;
                                                                i2a i2aVar3 = i2aVar2;
                                                                f2c f2cVar = model;
                                                                d76 d76Var2 = W;
                                                                switch (b14) {
                                                                    case 0:
                                                                        d76Var2.J0 = true;
                                                                        boolean z10 = !f2cVar.a.bordered;
                                                                        f2c f2cVar2 = i2aVar3.J;
                                                                        if (f2cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                i2aVar3.w.invalidate();
                                                                                hy9 hy9Var = i2aVar3.I;
                                                                                if (hy9Var != null && i2aVar3.a != null) {
                                                                                    hy9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        d76Var2.J0 = true;
                                                                        boolean z11 = !f2cVar.a.compact;
                                                                        f2c f2cVar3 = i2aVar3.J;
                                                                        if (f2cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = f2cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                k2a k2aVar = i2aVar3.w;
                                                                                if (k2aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < k2aVar.getChildCount(); i37++) {
                                                                                        View childAt = k2aVar.getChildAt(i37);
                                                                                        if (childAt instanceof l2a) {
                                                                                            ((l2a) childAt).setCompact(k2aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    k2aVar.requestLayout();
                                                                                    k2aVar.invalidate();
                                                                                }
                                                                                i2aVar3.x.requestLayout();
                                                                                i2aVar3.requestLayout();
                                                                                hy9 hy9Var2 = i2aVar3.I;
                                                                                if (hy9Var2 != null && i2aVar3.a != null) {
                                                                                    hy9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, uo6.M0(2131753944, str2), pageblocktable.bordered);
                                                        final byte b14 = 1;
                                                        i2aVar2 = i2aVar;
                                                        W.h(new Runnable() { // from class: ux9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b142 = b14;
                                                                c8[] c8VarArr = r4;
                                                                i2a i2aVar3 = i2aVar2;
                                                                f2c f2cVar = model;
                                                                d76 d76Var2 = W;
                                                                switch (b142) {
                                                                    case 0:
                                                                        d76Var2.J0 = true;
                                                                        boolean z10 = !f2cVar.a.bordered;
                                                                        f2c f2cVar2 = i2aVar3.J;
                                                                        if (f2cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = f2cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                i2aVar3.w.invalidate();
                                                                                hy9 hy9Var = i2aVar3.I;
                                                                                if (hy9Var != null && i2aVar3.a != null) {
                                                                                    hy9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        d76Var2.J0 = true;
                                                                        boolean z11 = !f2cVar.a.compact;
                                                                        f2c f2cVar3 = i2aVar3.J;
                                                                        if (f2cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = f2cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                k2a k2aVar = i2aVar3.w;
                                                                                if (k2aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < k2aVar.getChildCount(); i37++) {
                                                                                        View childAt = k2aVar.getChildAt(i37);
                                                                                        if (childAt instanceof l2a) {
                                                                                            ((l2a) childAt).setCompact(k2aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    k2aVar.requestLayout();
                                                                                    k2aVar.invalidate();
                                                                                }
                                                                                i2aVar3.x.requestLayout();
                                                                                i2aVar3.requestLayout();
                                                                                hy9 hy9Var2 = i2aVar3.I;
                                                                                if (hy9Var2 != null && i2aVar3.a != null) {
                                                                                    hy9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, uo6.M0(2131753943, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {W.B(), W.B()};
                                                    }
                                                    W.p = new ig9(this, W, i2aVar2, b9);
                                                    this.u4 = W;
                                                    W.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                W.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                                                W.p = new ig9(this, W, i2aVar2, b92);
                                                this.u4 = W;
                                                W.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        d76Var = this.u4;
                                        i8 = i;
                                        if (d76Var != null) {
                                        }
                                        M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout b522 = b5(i2aVar2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        b522.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                        }
                                        final d76 W2 = this.s3.W(b5);
                                        W2.s = (short) 0;
                                        W2.t = false;
                                        W2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(cn.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        pl4.u(12.0f, 2131754010, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = d7c.s6;
                                        z6c z6cVar2 = this.r3;
                                        f8c.X(textView2, i332, z6cVar2);
                                        linearLayout3.addView(textView2, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, eff.r(-2, -2, 17));
                                        gx9 gx9Var7 = new gx9(R.drawable.iv_align_horiz_left, z6cVar2, getContext());
                                        gx9Var7.e = (byte) 4;
                                        gx9Var7.updateColors();
                                        gx9Var7.b();
                                        int i342 = d7c.A8;
                                        gx9Var7.c(i342);
                                        linearLayout22.addView(gx9Var7, eff.o(32, 32));
                                        gx9 gx9Var22 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar2, getContext());
                                        gx9Var22.e = (byte) 4;
                                        gx9Var22.updateColors();
                                        gx9Var22.b();
                                        gx9Var22.c(i342);
                                        linearLayout22.addView(gx9Var22, eff.o(32, 32));
                                        gx9 gx9Var32 = new gx9(R.drawable.iv_align_horiz_right, z6cVar2, getContext());
                                        gx9Var32.e = (byte) 4;
                                        gx9Var32.updateColors();
                                        gx9Var32.b();
                                        gx9Var32.c(i342);
                                        final gx9[] gx9VarArr3 = {gx9Var7, gx9Var22, gx9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(gx9Var32, eff.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), eff.o(8, 0));
                                        gx9 gx9Var42 = new gx9(R.drawable.iv_align_vert_top, z6cVar2, getContext());
                                        gx9Var42.e = (byte) 4;
                                        gx9Var42.updateColors();
                                        gx9Var42.b();
                                        gx9Var42.c(i342);
                                        linearLayout22.addView(gx9Var42, eff.o(32, 32));
                                        gx9 gx9Var52 = new gx9(R.drawable.iv_align_vert_middle, z6cVar2, getContext());
                                        gx9Var52.e = (byte) 4;
                                        gx9Var52.updateColors();
                                        gx9Var52.b();
                                        gx9Var52.c(i342);
                                        linearLayout22.addView(gx9Var52, eff.o(32, 32));
                                        gx9 gx9Var62 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar2, getContext());
                                        gx9Var62.e = (byte) 4;
                                        gx9Var62.updateColors();
                                        gx9Var62.b();
                                        gx9Var62.c(i342);
                                        final gx9[] gx9VarArr22 = {gx9Var42, gx9Var52, gx9Var62};
                                        linearLayout22.addView(gx9Var62, eff.o(32, 32));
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
                                        W2.j0 = v28.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        W2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                                        W2.p = new ig9(this, W2, i2aVar2, b922);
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
                                d76Var = this.u4;
                                i8 = i;
                                if (d76Var != null) {
                                }
                                M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout b5222 = b5(i2aVar2, false);
                                i9 = i5;
                                iArr = new int[2];
                                b5222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                                }
                                final d76 W22 = this.s3.W(b5);
                                W22.s = (short) 0;
                                W22.t = false;
                                W22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(cn.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                pl4.u(12.0f, 2131754010, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = d7c.s6;
                                z6c z6cVar22 = this.r3;
                                f8c.X(textView22, i3322, z6cVar22);
                                linearLayout32.addView(textView22, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, eff.r(-2, -2, 17));
                                gx9 gx9Var72 = new gx9(R.drawable.iv_align_horiz_left, z6cVar22, getContext());
                                gx9Var72.e = (byte) 4;
                                gx9Var72.updateColors();
                                gx9Var72.b();
                                int i3422 = d7c.A8;
                                gx9Var72.c(i3422);
                                linearLayout222.addView(gx9Var72, eff.o(32, 32));
                                gx9 gx9Var222 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar22, getContext());
                                gx9Var222.e = (byte) 4;
                                gx9Var222.updateColors();
                                gx9Var222.b();
                                gx9Var222.c(i3422);
                                linearLayout222.addView(gx9Var222, eff.o(32, 32));
                                gx9 gx9Var322 = new gx9(R.drawable.iv_align_horiz_right, z6cVar22, getContext());
                                gx9Var322.e = (byte) 4;
                                gx9Var322.updateColors();
                                gx9Var322.b();
                                gx9Var322.c(i3422);
                                final gx9[] gx9VarArr32 = {gx9Var72, gx9Var222, gx9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(gx9Var322, eff.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), eff.o(8, 0));
                                gx9 gx9Var422 = new gx9(R.drawable.iv_align_vert_top, z6cVar22, getContext());
                                gx9Var422.e = (byte) 4;
                                gx9Var422.updateColors();
                                gx9Var422.b();
                                gx9Var422.c(i3422);
                                linearLayout222.addView(gx9Var422, eff.o(32, 32));
                                gx9 gx9Var522 = new gx9(R.drawable.iv_align_vert_middle, z6cVar22, getContext());
                                gx9Var522.e = (byte) 4;
                                gx9Var522.updateColors();
                                gx9Var522.b();
                                gx9Var522.c(i3422);
                                linearLayout222.addView(gx9Var522, eff.o(32, 32));
                                gx9 gx9Var622 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar22, getContext());
                                gx9Var622.e = (byte) 4;
                                gx9Var622.updateColors();
                                gx9Var622.b();
                                gx9Var622.c(i3422);
                                final gx9[] gx9VarArr222 = {gx9Var422, gx9Var522, gx9Var622};
                                linearLayout222.addView(gx9Var622, eff.o(32, 32));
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
                                W22.j0 = v28.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                W22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                                W22.p = new ig9(this, W22, i2aVar2, b9222);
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
                            d76Var = this.u4;
                            i8 = i;
                            if (d76Var != null) {
                            }
                            M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout b52222 = b5(i2aVar2, false);
                            i9 = i5;
                            iArr = new int[2];
                            b52222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                            }
                            final d76 W222 = this.s3.W(b5);
                            W222.s = (short) 0;
                            W222.t = false;
                            W222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(cn.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            pl4.u(12.0f, 2131754010, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = d7c.s6;
                            z6c z6cVar222 = this.r3;
                            f8c.X(textView222, i33222, z6cVar222);
                            linearLayout322.addView(textView222, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, eff.r(-2, -2, 17));
                            gx9 gx9Var722 = new gx9(R.drawable.iv_align_horiz_left, z6cVar222, getContext());
                            gx9Var722.e = (byte) 4;
                            gx9Var722.updateColors();
                            gx9Var722.b();
                            int i34222 = d7c.A8;
                            gx9Var722.c(i34222);
                            linearLayout2222.addView(gx9Var722, eff.o(32, 32));
                            gx9 gx9Var2222 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar222, getContext());
                            gx9Var2222.e = (byte) 4;
                            gx9Var2222.updateColors();
                            gx9Var2222.b();
                            gx9Var2222.c(i34222);
                            linearLayout2222.addView(gx9Var2222, eff.o(32, 32));
                            gx9 gx9Var3222 = new gx9(R.drawable.iv_align_horiz_right, z6cVar222, getContext());
                            gx9Var3222.e = (byte) 4;
                            gx9Var3222.updateColors();
                            gx9Var3222.b();
                            gx9Var3222.c(i34222);
                            final gx9[] gx9VarArr322 = {gx9Var722, gx9Var2222, gx9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(gx9Var3222, eff.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), eff.o(8, 0));
                            gx9 gx9Var4222 = new gx9(R.drawable.iv_align_vert_top, z6cVar222, getContext());
                            gx9Var4222.e = (byte) 4;
                            gx9Var4222.updateColors();
                            gx9Var4222.b();
                            gx9Var4222.c(i34222);
                            linearLayout2222.addView(gx9Var4222, eff.o(32, 32));
                            gx9 gx9Var5222 = new gx9(R.drawable.iv_align_vert_middle, z6cVar222, getContext());
                            gx9Var5222.e = (byte) 4;
                            gx9Var5222.updateColors();
                            gx9Var5222.b();
                            gx9Var5222.c(i34222);
                            linearLayout2222.addView(gx9Var5222, eff.o(32, 32));
                            gx9 gx9Var6222 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar222, getContext());
                            gx9Var6222.e = (byte) 4;
                            gx9Var6222.updateColors();
                            gx9Var6222.b();
                            gx9Var6222.c(i34222);
                            final gx9[] gx9VarArr2222 = {gx9Var4222, gx9Var5222, gx9Var6222};
                            linearLayout2222.addView(gx9Var6222, eff.o(32, 32));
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
                            W222.j0 = v28.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            W222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                            W222.p = new ig9(this, W222, i2aVar2, b92222);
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
                        d76Var = this.u4;
                        i8 = i;
                        if (d76Var != null) {
                        }
                        M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout b522222 = b5(i2aVar2, false);
                        i9 = i5;
                        iArr = new int[2];
                        b522222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                        }
                        final d76 W2222 = this.s3.W(b5);
                        W2222.s = (short) 0;
                        W2222.t = false;
                        W2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(cn.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        pl4.u(12.0f, 2131754010, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = d7c.s6;
                        z6c z6cVar2222 = this.r3;
                        f8c.X(textView2222, i332222, z6cVar2222);
                        linearLayout3222.addView(textView2222, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, eff.r(-2, -2, 17));
                        gx9 gx9Var7222 = new gx9(R.drawable.iv_align_horiz_left, z6cVar2222, getContext());
                        gx9Var7222.e = (byte) 4;
                        gx9Var7222.updateColors();
                        gx9Var7222.b();
                        int i342222 = d7c.A8;
                        gx9Var7222.c(i342222);
                        linearLayout22222.addView(gx9Var7222, eff.o(32, 32));
                        gx9 gx9Var22222 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar2222, getContext());
                        gx9Var22222.e = (byte) 4;
                        gx9Var22222.updateColors();
                        gx9Var22222.b();
                        gx9Var22222.c(i342222);
                        linearLayout22222.addView(gx9Var22222, eff.o(32, 32));
                        gx9 gx9Var32222 = new gx9(R.drawable.iv_align_horiz_right, z6cVar2222, getContext());
                        gx9Var32222.e = (byte) 4;
                        gx9Var32222.updateColors();
                        gx9Var32222.b();
                        gx9Var32222.c(i342222);
                        final gx9[] gx9VarArr3222 = {gx9Var7222, gx9Var22222, gx9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(gx9Var32222, eff.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), eff.o(8, 0));
                        gx9 gx9Var42222 = new gx9(R.drawable.iv_align_vert_top, z6cVar2222, getContext());
                        gx9Var42222.e = (byte) 4;
                        gx9Var42222.updateColors();
                        gx9Var42222.b();
                        gx9Var42222.c(i342222);
                        linearLayout22222.addView(gx9Var42222, eff.o(32, 32));
                        gx9 gx9Var52222 = new gx9(R.drawable.iv_align_vert_middle, z6cVar2222, getContext());
                        gx9Var52222.e = (byte) 4;
                        gx9Var52222.updateColors();
                        gx9Var52222.b();
                        gx9Var52222.c(i342222);
                        linearLayout22222.addView(gx9Var52222, eff.o(32, 32));
                        gx9 gx9Var62222 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar2222, getContext());
                        gx9Var62222.e = (byte) 4;
                        gx9Var62222.updateColors();
                        gx9Var62222.b();
                        gx9Var62222.c(i342222);
                        final gx9[] gx9VarArr22222 = {gx9Var42222, gx9Var52222, gx9Var62222};
                        linearLayout22222.addView(gx9Var62222, eff.o(32, 32));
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
                        W2222.j0 = v28.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        W2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                        W2222.p = new ig9(this, W2222, i2aVar2, b922222);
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
                    d76Var = this.u4;
                    i8 = i;
                    if (d76Var != null) {
                    }
                    M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout b5222222 = b5(i2aVar2, false);
                    i9 = i5;
                    iArr = new int[2];
                    b5222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
                    }
                    final d76 W22222 = this.s3.W(b5);
                    W22222.s = (short) 0;
                    W22222.t = false;
                    W22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(cn.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    pl4.u(12.0f, 2131754010, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = d7c.s6;
                    z6c z6cVar22222 = this.r3;
                    f8c.X(textView22222, i3322222, z6cVar22222);
                    linearLayout32222.addView(textView22222, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, eff.r(-2, -2, 17));
                    gx9 gx9Var72222 = new gx9(R.drawable.iv_align_horiz_left, z6cVar22222, getContext());
                    gx9Var72222.e = (byte) 4;
                    gx9Var72222.updateColors();
                    gx9Var72222.b();
                    int i3422222 = d7c.A8;
                    gx9Var72222.c(i3422222);
                    linearLayout222222.addView(gx9Var72222, eff.o(32, 32));
                    gx9 gx9Var222222 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar22222, getContext());
                    gx9Var222222.e = (byte) 4;
                    gx9Var222222.updateColors();
                    gx9Var222222.b();
                    gx9Var222222.c(i3422222);
                    linearLayout222222.addView(gx9Var222222, eff.o(32, 32));
                    gx9 gx9Var322222 = new gx9(R.drawable.iv_align_horiz_right, z6cVar22222, getContext());
                    gx9Var322222.e = (byte) 4;
                    gx9Var322222.updateColors();
                    gx9Var322222.b();
                    gx9Var322222.c(i3422222);
                    final gx9[] gx9VarArr32222 = {gx9Var72222, gx9Var222222, gx9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(gx9Var322222, eff.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), eff.o(8, 0));
                    gx9 gx9Var422222 = new gx9(R.drawable.iv_align_vert_top, z6cVar22222, getContext());
                    gx9Var422222.e = (byte) 4;
                    gx9Var422222.updateColors();
                    gx9Var422222.b();
                    gx9Var422222.c(i3422222);
                    linearLayout222222.addView(gx9Var422222, eff.o(32, 32));
                    gx9 gx9Var522222 = new gx9(R.drawable.iv_align_vert_middle, z6cVar22222, getContext());
                    gx9Var522222.e = (byte) 4;
                    gx9Var522222.updateColors();
                    gx9Var522222.b();
                    gx9Var522222.c(i3422222);
                    linearLayout222222.addView(gx9Var522222, eff.o(32, 32));
                    gx9 gx9Var622222 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar22222, getContext());
                    gx9Var622222.e = (byte) 4;
                    gx9Var622222.updateColors();
                    gx9Var622222.b();
                    gx9Var622222.c(i3422222);
                    final gx9[] gx9VarArr222222 = {gx9Var422222, gx9Var522222, gx9Var622222};
                    linearLayout222222.addView(gx9Var622222, eff.o(32, 32));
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
                    W22222.j0 = v28.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    W22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
                    W22222.p = new ig9(this, W22222, i2aVar2, b9222222);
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
            d76Var = this.u4;
            i8 = i;
            if (d76Var != null) {
            }
            M = cn.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout b52222222 = b5(i2aVar2, false);
            i9 = i5;
            iArr = new int[2];
            b52222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - cn.M(8.0f) >= cn.M(8.0f) + cn.m) {
            }
            final d76 W222222 = this.s3.W(b5);
            W222222.s = (short) 0;
            W222222.t = false;
            W222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(cn.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            pl4.u(12.0f, 2131754010, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = d7c.s6;
            z6c z6cVar222222 = this.r3;
            f8c.X(textView222222, i33222222, z6cVar222222);
            linearLayout322222.addView(textView222222, eff.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, eff.r(-2, -2, 17));
            gx9 gx9Var722222 = new gx9(R.drawable.iv_align_horiz_left, z6cVar222222, getContext());
            gx9Var722222.e = (byte) 4;
            gx9Var722222.updateColors();
            gx9Var722222.b();
            int i34222222 = d7c.A8;
            gx9Var722222.c(i34222222);
            linearLayout2222222.addView(gx9Var722222, eff.o(32, 32));
            gx9 gx9Var2222222 = new gx9(R.drawable.iv_align_horiz_middle, z6cVar222222, getContext());
            gx9Var2222222.e = (byte) 4;
            gx9Var2222222.updateColors();
            gx9Var2222222.b();
            gx9Var2222222.c(i34222222);
            linearLayout2222222.addView(gx9Var2222222, eff.o(32, 32));
            gx9 gx9Var3222222 = new gx9(R.drawable.iv_align_horiz_right, z6cVar222222, getContext());
            gx9Var3222222.e = (byte) 4;
            gx9Var3222222.updateColors();
            gx9Var3222222.b();
            gx9Var3222222.c(i34222222);
            final gx9[] gx9VarArr322222 = {gx9Var722222, gx9Var2222222, gx9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(gx9Var3222222, eff.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), eff.o(8, 0));
            gx9 gx9Var4222222 = new gx9(R.drawable.iv_align_vert_top, z6cVar222222, getContext());
            gx9Var4222222.e = (byte) 4;
            gx9Var4222222.updateColors();
            gx9Var4222222.b();
            gx9Var4222222.c(i34222222);
            linearLayout2222222.addView(gx9Var4222222, eff.o(32, 32));
            gx9 gx9Var5222222 = new gx9(R.drawable.iv_align_vert_middle, z6cVar222222, getContext());
            gx9Var5222222.e = (byte) 4;
            gx9Var5222222.updateColors();
            gx9Var5222222.b();
            gx9Var5222222.c(i34222222);
            linearLayout2222222.addView(gx9Var5222222, eff.o(32, 32));
            gx9 gx9Var6222222 = new gx9(R.drawable.iv_align_vert_bottom, z6cVar222222, getContext());
            gx9Var6222222.e = (byte) 4;
            gx9Var6222222.updateColors();
            gx9Var6222222.b();
            gx9Var6222222.c(i34222222);
            final gx9[] gx9VarArr2222222 = {gx9Var4222222, gx9Var5222222, gx9Var6222222};
            linearLayout2222222.addView(gx9Var6222222, eff.o(32, 32));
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
            W222222.j0 = v28.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            W222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new r47((Object) this, (Object) i2aVar2, z6, (byte) 19), false);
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
            W222222.p = new ig9(this, W222222, i2aVar2, b92222222);
            this.u4 = W222222;
            W222222.c0();
        }
    }

    @Override // ptc
    public final void R1(vo9 vo9Var) {
        mn0 mn0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (mn0Var == null) {
            if (vo9Var != null) {
                View view = vo9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        B4(mn0Var);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.onContentChanged();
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
        d76 d76Var = this.u4;
        if (d76Var != null) {
            this.u4 = null;
            d76Var.v();
        }
        i2a i2aVar = this.t4;
        if (i2aVar != null) {
            LinkedHashSet linkedHashSet = i2aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                i2aVar.w.invalidate();
                i2aVar.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ht htVar = cq7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((mn0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        px9 px9Var = new px9();
        px9Var.d = i2;
        px9Var.b = e3.size() + px9Var.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            px9.b((TL_iv.PageBlock) e3.get(i3), 1, px9Var);
        }
        return px9Var.a <= htVar.n0.f() && px9Var.b <= htVar.o0.f() && px9Var.c <= htVar.p0.f() && px9Var.d <= htVar.q0.f() && px9Var.e <= htVar.r0.f();
    }

    public final v2a R4() {
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w()) {
            return null;
        }
        int i = ny9Var.p0;
        int i2 = ny9Var.s0;
        mn0 J4 = J4(i);
        if (i == i2 && J4 != null && F3(J4.b)) {
            return z2(i);
        }
        return null;
    }

    @Override // ptc
    public final void S1(vo9 vo9Var) {
        int b;
        yrc G;
        mn0 mn0Var = null;
        if (vo9Var != null && (b = vo9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mn0) {
                mn0Var = (mn0) obj;
            }
        }
        this.d4 = mn0Var;
        this.e4 = false;
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.A();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (C3(J4(i))) {
            pw9 N2 = N2(i);
            if (N2 != null) {
                return N2.getText();
            }
            return null;
        }
        if (L3()) {
            pw9 t4 = t4(i);
            if (t4 != null) {
                return t4.getText();
            }
            return null;
        }
        mn0 J4 = J4(i);
        if (J4 == null || !F3(J4.b)) {
            return null;
        }
        int m2 = m2(i);
        if (hd9.y(i2, i4, m2, 0) >= hd9.w(i2, i4, m2, 0)) {
            return null;
        }
        v2a z2 = z2(i);
        return z2 != null ? z2.getEditText().getText() : v2a.z(J4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock T4(mn0 mn0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!F3(mn0Var.b)) {
            return null;
        }
        Editable Y4 = Y4(mn0Var);
        int length = Y4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = mn0Var.b;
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
                rk4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        v2a.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final pw9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return (pw9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                return ((v2a) childAt).getEditText();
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
                return new int[]{size2, v2a.y(((mn0) this.Y3.get(size2)).b).length()};
            }
            int length = v2a.y(((mn0) arrayList.get(i2)).b).length();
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
        mn0 mn0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        ox9 ox9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        ox9 ox9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.w3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        mn0 mn0Var2 = (mn0) arrayList3.get(i5);
                        if (!mn0Var2.i && !C3(mn0Var2) && !J3(mn0Var2.b) && !q3(mn0Var2.b) && !(mn0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    mn0Var = (mn0) arrayList3.get(i);
                    mn0 mn0Var3 = (mn0) arrayList3.get(i2);
                    z = v2a.z(mn0Var.b);
                    z2 = i != i2 ? z : v2a.z(mn0Var3.b);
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
                    ox9Var = this.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !K3((mn0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock Y3 = Y3(mn0Var.b);
                            v2a.b(Y3, subSequence);
                            arrayList2.add(0, new mn0(Y3, mn0Var.c, mn0Var.d));
                        }
                        mn0Var = (mn0) y50.g(1, arrayList);
                        if (mn0Var != null) {
                            boolean C3 = C3(mn0Var);
                            TL_iv.PageBlock pageBlock = mn0Var.b;
                            if (C3) {
                                i6 = x2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock)) && (z3 = v2a.z(mn0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock Y32 = Y3(mn0Var3.b);
                                v2a.b(Y32, subSequence2);
                                arrayList2.add(new mn0(Y32, mn0Var3.c, mn0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (mn0) arrayList2.get(i7));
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
                        CharSequence z4 = v2a.z(((mn0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        v2a.b(mn0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    C4();
                    this.y3.e(false);
                    this.j3.O(false);
                    ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    post(new xx9(this, mn0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                mn0Var = (mn0) arrayList3.get(i);
                mn0 mn0Var32 = (mn0) arrayList3.get(i2);
                z = v2a.z(mn0Var.b);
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
                ox9Var = this.U3;
                if (ox9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                mn0Var = (mn0) y50.g(1, arrayList);
                if (mn0Var != null) {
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
                ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                }
                post(new xx9(this, mn0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean V1(mn0 mn0Var, mn0 mn0Var2, int i) {
        if (F3(mn0Var.b)) {
            TL_iv.PageBlock pageBlock = mn0Var2.b;
            ArrayList arrayList = mn0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(mn0Var2);
                if (L1 instanceof v2a) {
                    pw9 editText = ((v2a) L1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = s24.n(v2a.z(mn0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, H3(mn0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        v2a.b(mn0Var.b, editText.getText());
                        mn0Var2.b = mn0Var.b;
                        mn0Var2.c = mn0Var.c;
                        mn0Var2.d = mn0Var.d;
                        mn0Var2.e = mn0Var.e;
                        mn0Var2.f = mn0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mn0Var.k);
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

    public final mn0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                if (v2aVar.getEditText().isFocused() || (v2aVar.l() && v2aVar.h.isFocused())) {
                    return v2aVar.getRow();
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
            mn0 mn0Var = (mn0) arrayList.get(i3);
            if (C3(mn0Var)) {
                i2++;
            } else if (mn0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void V4(View view) {
        vo9 W;
        int b;
        if (view == null || this.k3 == null || !this.n3 || (W = W(view)) == null || (b = W.b()) < 0 || this.j3.H(b) < 0) {
            return;
        }
        this.L3 = true;
        ny9 ny9Var = this.y3;
        if (ny9Var.w()) {
            ny9Var.e(false);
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
        ox9 ox9Var;
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.d();
        }
        mn0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (indexOf >= 0 && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = zv9.a();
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
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && V2.g == null && v2a.y(pageBlock2).isEmpty()) {
                V2.b = pageBlock;
                this.n4 = V2;
                if (q3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(V2) + 1;
                    if (indexOf2 >= arrayList.size() || J3(((mn0) arrayList.get(indexOf2)).b)) {
                        mn0 mn0Var = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            mn0Var.k.addAll(V2.k);
                        }
                        arrayList.add(indexOf2, mn0Var);
                        V2 = mn0Var;
                    } else {
                        V2 = (mn0) arrayList.get(indexOf2);
                    }
                }
                this.j3.O(false);
                ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.h();
                }
                post(new vx9(this, V2, b));
            }
        }
        mn0 mn0Var2 = new mn0(pageBlock, 0, 0);
        if (z) {
            mn0Var2.k.addAll(V2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, mn0Var2);
        } else {
            arrayList.add(mn0Var2);
        }
        V2 = mn0Var2;
        this.n4 = V2;
        if (q3(pageBlock)) {
        }
        this.j3.O(false);
        ox9Var = this.U3;
        if (ox9Var != null) {
        }
        post(new vx9(this, V2, b));
    }

    public final i2a W2() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return Z2((pw9) findFocus);
        }
        return null;
    }

    public final void W4(mn0 mn0Var, ld7 ld7Var, l17 l17Var) {
        d0a d0aVar = (d0a) this.k4.remove(ld7Var);
        if (d0aVar != null) {
            d0aVar.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        zz9 zz9Var = (zz9) identityHashMap.remove(ld7Var);
        if (zz9Var != null) {
            zz9Var.a();
        }
        ld7Var.a = (byte) 1;
        ld7Var.f = 0.0f;
        zz9 zz9Var2 = new zz9(this.q3, l17Var, new xg8((Object) this, (Object) ld7Var, (Object) mn0Var, (byte) 6));
        identityHashMap.put(ld7Var, zz9Var2);
        if (zz9Var2.f || zz9Var2.h || zz9Var2.n) {
            return;
        }
        zz9Var2.f = true;
        int i = l17Var.F;
        int i2 = l17Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(l17Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        bzc bzcVar = null;
        r8 = null;
        ArrayList arrayList = null;
        bzcVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = l17Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            bzc bzcVar2 = new bzc();
            bzcVar2.a = 0L;
            bzcVar2.d = 0.0f;
            long j = 3000;
            bzcVar2.b = Math.min(3000L, l17Var.t);
            while (true) {
                long j2 = bzcVar2.b;
                if (j2 <= 0) {
                    bzcVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    bzcVar2.b = j2 << 1;
                }
            }
            bzcVar2.e = j;
            bzcVar2.f = 1;
            bzcVar2.g = 0;
            bzcVar2.o = l17Var.I;
            bzcVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            bzcVar2.r = j;
            bzcVar2.n = 30;
            bzcVar2.w = j;
            bzcVar2.B = l17Var.o;
            String str = l17Var.k;
            if (str != null) {
                bzcVar2.C = str;
                ArrayList arrayList2 = l17Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = l17Var.q;
                }
                bzcVar2.H = arrayList;
            } else {
                bzcVar2.C = l17Var.j;
                bzcVar2.H = l17Var.p;
            }
            bzcVar2.J = true;
            d17 d17Var = l17Var.A;
            if (d17Var != null) {
                int i5 = d17Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * d17Var.e);
                i2 = (int) (i2 * d17Var.f);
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
                i7 = hd9.e(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = hd9.e(i8, 16.0f, 1) << 4;
            }
            bzcVar2.k = i7;
            bzcVar2.h = i7;
            bzcVar2.l = i8;
            bzcVar2.i = i8;
            bzcVar2.m = -1;
            bzcVar2.u = true;
            bzcVar2.c = 0L;
            bzcVar = bzcVar2;
        }
        zz9Var2.d = bzcVar;
        if (bzcVar == null || !bzcVar.b()) {
            zz9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(mk4.B(4), "rich_anim_" + xwa.p() + ".mp4").getAbsolutePath();
        zz9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        qh7 qh7Var = new qh7(zz9Var2.a, tL_message, null, false, false);
        zz9Var2.c = qh7Var;
        qh7Var.r0 = zz9Var2.d;
        v28 f3 = v28.f(zz9Var2.a);
        f3.a(zz9Var2, v28.c2);
        f3.a(zz9Var2, v28.d2);
        f3.a(zz9Var2, v28.e2);
        MediaController.x().e0(zz9Var2.c, false, false, false);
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
            for (ld7 ld7Var : W3((mn0) this.w3.get(i2))) {
                if (ld7Var != null && (document2 = ld7Var.h) != null && document2.id == j) {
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
        HashMap hashMap = yz9.a;
        synchronized (yz9.class) {
            document = j != 0 ? (TLRPC.Document) yz9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void X4(mn0 mn0Var, ld7 ld7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        d0a d0aVar = (d0a) identityHashMap.remove(ld7Var);
        if (d0aVar != null) {
            d0aVar.b();
        }
        d0a d0aVar2 = new d0a(this.q3, str, z, i, i2, i3, new my9(this, ld7Var, mn0Var));
        identityHashMap.put(ld7Var, d0aVar2);
        d0aVar2.d();
    }

    public final void Y1(mn0 mn0Var, l17 l17Var) {
        az9 az9Var;
        if (mn0Var == null || !I3(mn0Var.b)) {
            return;
        }
        String str = l17Var.h;
        if (str == null) {
            str = l17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        ld7 Z3 = Z3(l17Var, str2);
        boolean c = zz9.c(l17Var);
        TL_iv.PageBlock pageblockvideo = (l17Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (G3(mn0Var.b)) {
            l3(mn0Var.b).add(pageblockvideo);
            ArrayList arrayList = mn0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                mn0Var.h = arrayList;
            }
            arrayList.add(Z3);
        } else {
            ld7 ld7Var = mn0Var.g;
            if (ld7Var == null || ld7Var.a == 0) {
                mn0Var.b = pageblockvideo;
                mn0Var.g = Z3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = mn0Var.b.caption;
                vv9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(mn0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                mn0Var.h = arrayList3;
                arrayList3.add(mn0Var.g);
                mn0Var.h.add(Z3);
                mn0Var.g = null;
                mn0Var.b = pageblockcollage;
            }
        }
        this.j3.O(false);
        x4(mn0Var);
        if (c) {
            W4(mn0Var, Z3, l17Var);
            az9Var = this;
        } else {
            az9Var = this;
            az9Var.X4(mn0Var, Z3, str2, l17Var.b, l17Var.F, l17Var.G, l17Var.E);
        }
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        az9Var.s3.onContentChanged();
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (!mn0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mn0 mn0Var2 = (mn0) arrayList.get(i5);
                    if (C3(mn0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mn0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mn0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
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

    public final Editable Y4(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        return L1 instanceof v2a ? ((v2a) L1).getEditText().getText() : v2a.z(mn0Var.b);
    }

    public final void Z1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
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
        b3(arrayList4, richMessage.blocks, this.x3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            F4((mn0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.w3;
        int size = arrayList5.size();
        mn0 V2 = V2();
        if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && v2a.y(pageBlock).isEmpty()) {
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
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        yy9 yy9Var = this.s3;
        if (yy9Var != null) {
            yy9Var.onContentChanged();
        }
    }

    public final pw9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (L4 instanceof i2a) {
            return ((i2a) L4).m(i2);
        }
        return null;
    }

    public final mn0 a2(mn0 mn0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        mn0 mn0Var2 = (mn0) arrayList.get(i2);
        if (mn0Var2.t != 0) {
            return mn0Var2;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                v2aVar.f.L();
                v2aVar.h.L();
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).getEditText().L();
            }
        }
    }

    public final mn0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i >= arrayList.size()) {
                return null;
            }
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (!mn0Var.i) {
                if (mn0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return mn0Var;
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
        jtc jtcVar;
        String str;
        i2a i2aVar;
        f2c model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        ox9 ox9Var;
        int i6 = i2;
        int i7 = i4;
        mn0 J4 = J4(i);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        mn0 mn0Var = (mn0) arrayList.get(indexOf);
        mn0 mn0Var2 = (mn0) arrayList.get(indexOf2);
        ny9 ny9Var = this.y3;
        int i8 = 1;
        if (indexOf == indexOf2 && C3(mn0Var)) {
            View L1 = L1(mn0Var);
            if (!(L1 instanceof dw9) || !(mn0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            pw9 editText = ((dw9) L1).getEditText();
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.d();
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
            int y = hd9.y(i6, i7, length4, 0);
            spannableStringBuilder.replace(y, hd9.w(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) mn0Var.b).title = x2a.f(spannableStringBuilder);
            int length5 = sb2.length() + y;
            ny9Var.e(false);
            ox9 ox9Var3 = this.U3;
            if (ox9Var3 != null) {
                ox9Var3.h();
            }
            post(new cy9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            jtcVar = this.j3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                ox9 ox9Var4 = this.U3;
                if (ox9Var4 != null) {
                    ox9Var4.d();
                }
                TL_iv.PageBlock pageBlock = mn0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = mn0Var2.b instanceof TL_iv.pageBlockTable;
                yy9 yy9Var = this.s3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = ny9Var.q0;
                        int i13 = ny9Var.t0;
                        View L12 = L1(mn0Var);
                        if ((L12 instanceof i2a) && (model = (i2aVar = (i2a) L12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = mn0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    ox9 ox9Var5 = this.U3;
                                    if (ox9Var5 != null) {
                                        ox9Var5.d();
                                    }
                                    String l = x2a.l(pageblocktable.title);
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
                                    pw9 titleEditText = i2aVar.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    ny9Var.e(false);
                                    ox9 ox9Var6 = this.U3;
                                    if (ox9Var6 != null) {
                                        ox9Var6.h();
                                    }
                                    yy9Var.onContentChanged();
                                    post(new cy9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    ox9 ox9Var7 = this.U3;
                                    if (ox9Var7 != null) {
                                        ox9Var7.d();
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
                                        String g = f2c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        f2c.c(pagetablecell, str3);
                                        l2a m = i2aVar.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = f2c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        f2c.c(pagetablecell, concat);
                                        l2a m2 = i2aVar.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            f2c.c(pagetablecell3, "");
                                            l2a m3 = i2aVar.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = f2c.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        f2c.c(pagetablecell2, substring);
                                        l2a m4 = i2aVar.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    ny9Var.e(false);
                                    ox9 ox9Var8 = this.U3;
                                    if (ox9Var8 != null) {
                                        ox9Var8.h();
                                    }
                                    post(new v79((Object) i2aVar, (Object) pagetablecell, i19, (byte) 6));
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
                    boolean q32 = q3(mn0Var2.b);
                    if (q3) {
                        if (q32 && indexOf == indexOf2) {
                            View L13 = L1(mn0Var);
                            if (L13 instanceof wv9) {
                                wv9 wv9Var = (wv9) L13;
                                pw9 captionEditText = wv9Var.getCaptionEditText();
                                ox9 ox9Var9 = this.U3;
                                if (ox9Var9 != null) {
                                    ox9Var9.d();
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
                                int y2 = hd9.y(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(y2, hd9.w(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                wv9Var.b();
                                int length8 = sb8.length() + y2;
                                ny9Var.e(false);
                                ox9 ox9Var10 = this.U3;
                                if (ox9Var10 != null) {
                                    ox9Var10.h();
                                }
                                post(new cy9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!q32) {
                        if (indexOf == indexOf2 && v2a.n(mn0Var.b) && ny9Var.q0 == i11 && ny9Var.t0 == i11) {
                            View L14 = L1(mn0Var);
                            if (L14 instanceof v2a) {
                                v2a v2aVar = (v2a) L14;
                                pw9 authorEditText = v2aVar.getAuthorEditText();
                                ox9 ox9Var11 = this.U3;
                                if (ox9Var11 != null) {
                                    ox9Var11.d();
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
                                int y3 = hd9.y(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(y3, hd9.w(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                v2aVar.v();
                                int length10 = sb10.length() + y3;
                                ny9Var.e(false);
                                ox9 ox9Var12 = this.U3;
                                if (ox9Var12 != null) {
                                    ox9Var12.h();
                                }
                                yy9Var.onContentChanged();
                                post(new cy9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = v2a.z(mn0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : v2a.z(mn0Var2.b);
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
                            v2a.b(mn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            v2a.b(mn0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = mn0Var.c;
                                int i25 = mn0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new mn0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            v2a.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = mn0Var.c;
                            int i27 = mn0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new mn0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        C4();
                        mn0 mn0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (mn0) arrayList.get(indexOf);
                        byte b2 = 0;
                        ny9Var.e(false);
                        jtcVar.O(false);
                        ox9 ox9Var13 = this.U3;
                        if (ox9Var13 != null) {
                            ox9Var13.h();
                        }
                        post(new xx9(this, mn0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((mn0) arrayList.get(i10)).i || C3((mn0) arrayList.get(i10))) {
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
        mn0 mn0Var4 = (mn0) arrayList.get(indexOf);
        mn0 mn0Var5 = (mn0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || C3(mn0Var4) || mn0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || C3(mn0Var5) || mn0Var5.i) ? z ? 1 : 0 : false;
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
        ox9 ox9Var14 = this.U3;
        if (ox9Var14 != null) {
            ox9Var14.d();
        }
        if (!z8) {
            String y4 = v2a.y(mn0Var4.b);
            String substring2 = y4.substring(0, Math.max(0, Math.min(i6, y4.length())));
            if (!z9) {
                String y5 = v2a.y(mn0Var5.b);
                str = y5.substring(Math.max(0, Math.min(i7, y5.length())));
            }
            v2a.c(mn0Var4.b, substring2 + sb12 + str);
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
                mn0Var4 = new mn0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), mn0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    mn0Var4 = new mn0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(mn0Var4);
                    length3 = r6;
                }
                C4();
                ny9Var.e(r6);
                jtcVar.O(r6);
                ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.h();
                }
                post(new xx9(this, mn0Var4, length3, (byte) 3));
                return z;
            }
            String y6 = v2a.y(mn0Var5.b);
            v2a.c(mn0Var5.b, sb12.concat(y6.substring(Math.max(0, Math.min(i7, y6.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            mn0Var4 = mn0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        C4();
        ny9Var.e(r6);
        jtcVar.O(r6);
        ox9Var = this.U3;
        if (ox9Var != null) {
        }
        post(new xx9(this, mn0Var4, length3, (byte) 3));
        return z;
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                return;
            }
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (!mn0Var.k.isEmpty() && v2a.n(mn0Var.b)) {
                long a = zv9.a();
                TL_iv.RichText i2 = v2a.i(mn0Var.b);
                if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                    this.x3.put(Long.valueOf(a), i2);
                }
                mn0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = mn0Var.b.text;
                mn0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void c2() {
        v2a v2aVar;
        mn0 mn0Var;
        s2a s2aVar;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof v2a) && (mn0Var = (v2aVar = (v2a) childAt).y) != null && (s2aVar = v2aVar.H) != null) {
                v2aVar.d(mn0Var, s2aVar, v2aVar.I);
            }
        }
    }

    public final void c4(mn0 mn0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf < 0) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        mn0Var2.k.addAll(mn0Var.k);
        arrayList.add(indexOf + 1, mn0Var2);
        C4();
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        post(new vx9(this, mn0Var2, (byte) 24));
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
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                if (M3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        mn0 mn0Var = (mn0) arrayList.get(i3);
                        boolean z = mn0Var.i;
                        ArrayList arrayList2 = mn0Var.k;
                        if (!z && !C3(mn0Var)) {
                            if (v2a.n(mn0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = mn0Var.b.text;
                                mn0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                pl4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = zv9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        mn0 mn0Var2 = (mn0) arrayList.get(i4);
                        boolean z2 = mn0Var2.i;
                        ArrayList arrayList3 = mn0Var2.k;
                        if (!z2 && !C3(mn0Var2)) {
                            if (v2a.n(mn0Var2.b)) {
                                long a2 = zv9.a();
                                TL_iv.RichText i5 = v2a.i(mn0Var2.b);
                                if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                    this.x3.put(Long.valueOf(a2), i5);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = mn0Var2.b.text;
                                mn0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                C2();
                b4();
                C4();
                ny9 ny9Var = this.y3;
                boolean z3 = ny9Var != null && ny9Var.w();
                mn0 mn0Var3 = (mn0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                mn0 mn0Var4 = (mn0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.j3.O(false);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                if (z3) {
                    post(new ig9((Object) this, (Object) mn0Var3, (Object) mn0Var4, (byte) 8));
                } else {
                    post(new vx9(this, mn0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        ny9 ny9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            mn0 mn0Var = (mn0) this.Y3.get(U3[0]);
            if (U3[0] == U32[0] || max == max2) {
                View L1 = L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    pw9 editText = v2aVar.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(U3[1], length), Math.min(U32[1], length));
                }
            } else {
                View L12 = L1(mn0Var);
                View L13 = L1(this.Y3.get(U32[0]));
                if ((L12 instanceof v2a) && (L13 instanceof v2a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        ny9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        ny9Var.W(i3, v2a.y(((mn0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    v2a v2aVar2 = (v2a) L12;
                    int length2 = v2aVar2.getEditText().length();
                    if (U3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!ny9Var.i0(v2aVar2, 0, U3[1], length2)) {
                        v2aVar2.A();
                        return true;
                    }
                    ny9Var.a0(0, U32[1], (v2a) L13);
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
        az9 az9Var;
        int i4;
        int i5;
        az9 az9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            mn0 mn0Var = (mn0) arrayList2.get(i6);
            boolean z3 = mn0Var.i;
            ArrayList arrayList3 = mn0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mn0 mn0Var2 = (mn0) arrayList2.get(i7);
                    if (mn0Var2.k.size() <= i3 || ((Long) mn0Var2.k.get(i3)).longValue() != longValue) {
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
            } else if (C3(mn0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mn0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = mn0Var.c;
                if (i8 <= 0) {
                    O2(mn0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    az9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mn0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        az9Var = this;
                    } else {
                        z2 = false;
                        az9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = az9Var.o2(i6, i8, i4, i5, z2, iArr);
                    az9Var2 = az9Var;
                    if (o2 != null) {
                        arrayList.add(o2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = az9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) y50.g(1, arrayList))) {
                pl4.v(1, arrayList);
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
    public final boolean d4(mn0 mn0Var, boolean z) {
        int i;
        boolean z2;
        pw9 editText;
        Editable text;
        int i2;
        ox9 ox9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            ArrayList arrayList2 = mn0Var.k;
            byte b = 1;
            if (H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                g5(mn0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = mn0Var.c;
            byte b2 = 2;
            int i4 = -1;
            jtc jtcVar = this.j3;
            if (i3 > 0) {
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.d();
                }
                View L1 = L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    if (v2aVar.getEditText().isFocused()) {
                        i4 = v2aVar.getEditText().getSelectionEnd();
                    }
                }
                y2(indexOf);
                C4();
                if (!(findFocus() instanceof pw9)) {
                    jtcVar.O(false);
                    ox9 ox9Var3 = this.U3;
                    if (ox9Var3 != null) {
                        ox9Var3.h();
                    }
                    post(new ey9(this, mn0Var, b));
                    return true;
                }
                c2();
                ox9 ox9Var4 = this.U3;
                if (ox9Var4 != null) {
                    ox9Var4.h();
                }
                if (i4 >= 0) {
                    post(new xx9(this, mn0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((mn0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            mn0 mn0Var2 = (mn0) arrayList.get(indexOf - 1);
                            if (mn0Var2.k.size() > size) {
                            }
                        }
                        ox9Var = this.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        C2();
                        C4();
                        if (findFocus() instanceof pw9) {
                            jtcVar.O(false);
                            ox9 ox9Var5 = this.U3;
                            if (ox9Var5 != null) {
                                ox9Var5.h();
                            }
                            post(new ey9(this, mn0Var, b2));
                            return true;
                        }
                        l5();
                        ox9 ox9Var6 = this.U3;
                        if (ox9Var6 != null) {
                            ox9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((mn0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            mn0 mn0Var3 = (mn0) arrayList.get(i5);
                            if (mn0Var3.k.size() > size2) {
                            }
                        }
                    }
                    ox9Var = this.U3;
                    if (ox9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    C2();
                    C4();
                    if (findFocus() instanceof pw9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    mn0 mn0Var4 = (mn0) arrayList.get(i6);
                    if (mn0Var4.i && F3(mn0Var.b)) {
                        View L12 = L1(mn0Var);
                        if ((L12 instanceof v2a) && ((v2a) L12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                mn0 mn0Var5 = (mn0) arrayList.get(i8);
                                if (!mn0Var5.i) {
                                    if (C3(mn0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                ox9 ox9Var7 = this.U3;
                                if (ox9Var7 != null) {
                                    ox9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((mn0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, mn0Var);
                                mn0 mn0Var6 = (mn0) arrayList.get(indexOf - 2);
                                if (C3(mn0Var6) || mn0Var6.i || !V1(mn0Var6, mn0Var, i6)) {
                                    C4();
                                    l5();
                                }
                                ox9 ox9Var8 = this.U3;
                                if (ox9Var8 != null) {
                                    ox9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (C3(mn0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((mn0) arrayList.get(i2)).i && F3(mn0Var.b)) {
                        View L13 = L1(mn0Var);
                        if ((L13 instanceof v2a) && ((v2a) L13).getEditText().isFocused()) {
                            ox9 ox9Var9 = this.U3;
                            if (ox9Var9 != null) {
                                ox9Var9.d();
                            }
                            pw9 editText2 = ((v2a) L1(mn0Var)).getEditText();
                            CharSequence m = s24.m(x2a.r(((TL_iv.pageBlockDetails) mn0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            v2a.b(mn0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            C4();
                            l5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            ox9 ox9Var10 = this.U3;
                            if (ox9Var10 != null) {
                                ox9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (C3(mn0Var4) || mn0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (C3(mn0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((mn0) arrayList.get(i)).i)) {
                            return true;
                        }
                        ox9 ox9Var11 = this.U3;
                        if (ox9Var11 != null) {
                            ox9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        C4();
                        jtcVar.O(false);
                        ox9 ox9Var12 = this.U3;
                        if (ox9Var12 != null) {
                            ox9Var12.h();
                        }
                        post(new ey9(this, mn0Var4, (byte) 3));
                        return true;
                    }
                    boolean J3 = J3(mn0Var4.b);
                    ox9 ox9Var13 = this.U3;
                    byte b3 = 4;
                    if (J3) {
                        if (ox9Var13 != null) {
                            ox9Var13.d();
                        }
                        arrayList.remove(i6);
                        C4();
                        if (!(findFocus() instanceof pw9)) {
                            jtcVar.O(false);
                            ox9 ox9Var14 = this.U3;
                            if (ox9Var14 != null) {
                                ox9Var14.h();
                            }
                            post(new ey9(this, mn0Var, b3));
                            return true;
                        }
                        l5();
                        ox9 ox9Var15 = this.U3;
                        if (ox9Var15 != null) {
                            ox9Var15.h();
                            return true;
                        }
                    } else {
                        if (ox9Var13 != null) {
                            ox9Var13.d();
                        }
                        if (!V1(mn0Var4, mn0Var, indexOf)) {
                            View L14 = L1(mn0Var4);
                            ArrayList arrayList5 = this.A4;
                            int indexOf2 = arrayList5.indexOf(mn0Var);
                            if (!(L14 instanceof v2a) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = v2a.z(mn0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) v2a.z(mn0Var.b));
                                v2a.b(mn0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                C2();
                                C4();
                                jtcVar.O(false);
                                ox9 ox9Var16 = this.U3;
                                if (ox9Var16 != null) {
                                    ox9Var16.h();
                                }
                                post(new xx9(this, mn0Var4, length2, (byte) 5));
                                return true;
                            }
                            v2a v2aVar2 = (v2a) L14;
                            pw9 editText3 = v2aVar2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = v2a.z(mn0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            v2a.b(mn0Var4.b, editText3.getText());
                            View L15 = L1(mn0Var);
                            if (!(L15 instanceof v2a) || (text = (editText = ((v2a) L15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            v2aVar2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean C2 = C2();
                            C4();
                            if (C2) {
                                jtcVar.O(false);
                                ox9 ox9Var17 = this.U3;
                                if (ox9Var17 != null) {
                                    ox9Var17.h();
                                }
                                post(new xx9(this, mn0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            jtcVar.T();
                            z4(indexOf);
                            eo9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            jtcVar.s(indexOf2);
                            if ((mn0Var4.d > 0 || mn0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                jtcVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new wx9(this, itemAnimator, (byte) 2));
                            ox9 ox9Var18 = this.U3;
                            if (ox9Var18 == null) {
                                return z2;
                            }
                            ox9Var18.h();
                            return z2;
                        }
                        ox9 ox9Var19 = this.U3;
                        if (ox9Var19 != null) {
                            ox9Var19.h();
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
    public final void d5(mn0 mn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        mn0 mn0Var2;
        ox9 ox9Var;
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf >= 0) {
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.d();
            }
            mn0Var.b = pageBlock;
            mn0Var.c = i;
            mn0Var.d = i2;
            mn0Var.e = z;
            mn0Var.f = z2;
            C4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || J3(((mn0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new mn0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (J3(pageBlock)) {
                if (I3(pageBlock) && mn0Var.g == null) {
                    mn0Var.g = new ld7();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || J3(((mn0) arrayList.get(i4)).b)) {
                    mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, mn0Var2);
                } else {
                    mn0Var2 = (mn0) arrayList.get(i4);
                }
                if (mn0Var2 == mn0Var || z3 || J3(pageBlock) || !(findFocus() instanceof pw9)) {
                    this.j3.O(false);
                    ox9Var = this.U3;
                    if (ox9Var != null) {
                        ox9Var.h();
                    }
                    post(new vx9(this, mn0Var2, (byte) 17));
                }
                c2();
                ox9 ox9Var3 = this.U3;
                if (ox9Var3 != null) {
                    ox9Var3.h();
                }
                View L1 = L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(v2aVar.getEditText().length());
                    return;
                }
                return;
            }
            mn0Var2 = mn0Var;
            if (mn0Var2 == mn0Var) {
            }
            this.j3.O(false);
            ox9Var = this.U3;
            if (ox9Var != null) {
            }
            post(new vx9(this, mn0Var2, (byte) 17));
        }
    }

    @Override // ptc, un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mn0 mn0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mn0 mn0Var2;
        mn0 mn0Var3;
        float f;
        mn0 mn0Var4;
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
                mn0 mn0Var5 = (U < 0 || U >= arrayList.size()) ? null : (mn0) arrayList.get(U);
                if (mn0Var5 != null) {
                    ArrayList arrayList3 = mn0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    sr9 sr9Var = new sr9(this);
                    this.B4 = sr9Var;
                    sr9Var.a(null, null, null, this.r3, 1);
                    clf.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mn0 mn0Var6 = null;
                    mn0 mn0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            mn0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (mn0) arrayList.get(U2);
                            if (mn0Var != null) {
                                ArrayList arrayList4 = mn0Var.k;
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
                            mn0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mn0Var2 = mn0Var6;
                            mn0Var3 = mn0Var7;
                            f = f3;
                        } else {
                            int u4 = u4(i6, mn0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, mn0Var7, false);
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
                                int z3 = jz6.z(16.0f, getWidth(), M);
                                if (z3 - M2 > cn.M(8.0f)) {
                                    float floor = (float) Math.floor(xwa.U0 / 3.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(M2, u4 + f2, z3, f4 - u42);
                                    mn0Var2 = mn0Var6;
                                    mn0Var3 = mn0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mn0Var2 = mn0Var6;
                            mn0Var3 = mn0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            mn0Var7 = mn0Var3;
                            f3 = f;
                            mn0Var4 = mn0Var2;
                        } else {
                            if (z2) {
                                mn0Var4 = mn0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mn0Var4 = mn0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (mn0Var == null || mn0Var != this.d4) {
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
                            mn0Var7 = mn0Var;
                        }
                        i7++;
                        mn0Var6 = mn0Var4;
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
            mn0 mn0Var = (mn0) arrayList6.get(i6);
            ArrayList arrayList7 = mn0Var.j;
            ArrayList arrayList8 = mn0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (mn0Var.i) {
                if (!arrayList.isEmpty()) {
                    pl4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new zv9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((zv9) arrayList.get(i9));
                }
                int max = Math.max(i5, mn0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = mn0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(zv9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !J3(mn0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(mn0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new zv9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new zv9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (C3(mn0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) mn0Var.b).open;
                    zv9.a();
                    arrayList.add(new zv9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (v2a.n(mn0Var.b)) {
                    zv9.a();
                    arrayList7.add(new zv9());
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
    public final boolean e4(mn0 mn0Var, boolean z) {
        int i;
        ox9 ox9Var;
        int indexOf = this.w3.indexOf(mn0Var);
        if (indexOf >= 0) {
            View L1 = L1(mn0Var);
            if (L1 instanceof v2a) {
                v2a v2aVar = (v2a) L1;
                if (v2aVar.getEditText().isFocused()) {
                    i = v2aVar.getEditText().getSelectionEnd();
                    ox9Var = this.U3;
                    if (ox9Var != null) {
                        ox9Var.d();
                    }
                    if (v3(indexOf, z, false)) {
                        C4();
                        if (findFocus() instanceof pw9) {
                            c2();
                        } else {
                            this.j3.O(false);
                        }
                        ox9 ox9Var2 = this.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new xx9(this, mn0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            ox9Var = this.U3;
            if (ox9Var != null) {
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
        i2a i2aVar;
        int[] n5;
        int[] n52;
        ArrayList arrayList;
        boolean z;
        int length;
        wv9 wv9Var;
        v2a v2aVar;
        int l;
        if (this.w3.isEmpty()) {
            return false;
        }
        ny9 ny9Var = this.y3;
        boolean w = ny9Var.w();
        SparseIntArray sparseIntArray = ny9Var.y0;
        tsb tsbVar = ny9Var.m0;
        e5c e5cVar = null;
        if (w) {
            int i = ny9Var.p0;
            if (i == ny9Var.s0) {
                View L4 = L4(i);
                if ((L4 instanceof i2a) && (((n5 = n5((i2aVar = (i2a) L4))) == null || ny9Var.q0 != 0 || ny9Var.r0 != 0 || ny9Var.t0 != n5[0] || ny9Var.u0 != n5[1]) && (n52 = n5(i2aVar)) != null)) {
                    int i2 = n52[0];
                    int i3 = n52[1];
                    ArrayList arrayList2 = ny9Var.A0;
                    int c0 = ny9Var.c0(i2aVar);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        ny9Var.W = i2aVar;
                        ny9Var.s0 = c0;
                        ny9Var.p0 = c0;
                        ny9Var.q0 = 0;
                        ny9Var.t0 = i2;
                        ny9Var.r0 = 0;
                        ny9Var.u0 = i3;
                        ny9Var.u = 0;
                        ny9Var.v = i3;
                        ny9Var.B0 = c0;
                        ny9Var.D0 = 0;
                        ny9Var.C0 = 0;
                        ny9Var.g0(i2aVar, c0);
                        arrayList2.clear();
                        i2aVar.g(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            ny9Var.a = ((p5c) arrayList2.get(0)).getX();
                            ny9Var.b = ((p5c) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            ny9Var.a = ((p5c) arrayList2.get(0)).getX();
                            ny9Var.b = ((p5c) arrayList2.get(0)).getY();
                        }
                        q5c q5cVar = ny9Var.C;
                        if (q5cVar != null) {
                            q5cVar.setVisibility(0);
                        }
                        ny9Var.S();
                        ny9Var.v();
                        ny9Var.t();
                        cn.r(tsbVar);
                        cn.g3(tsbVar);
                        hof hofVar = ny9Var.D;
                        if (hofVar != null) {
                            hofVar.a(true);
                        }
                        i2aVar.invalidate();
                        return true;
                    }
                }
            }
        } else {
            pw9 U2 = U2();
            if (U2 != 0 && U2.getText() != null && (length = U2.getText().length()) > 0) {
                i2a Z2 = Z2(U2);
                if (Z2 != null) {
                    if (U2 == Z2.getTitleEditText()) {
                        l = 0;
                    } else {
                        l2a q = Z2.q(U2);
                        l = q != null ? Z2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = ny9Var.i0(Z2, l, 0, length);
                    }
                } else {
                    if (!(U2 instanceof wv9)) {
                        ViewParent parent = U2.getParent();
                        while (true) {
                            if (parent == null) {
                                wv9Var = null;
                                break;
                            }
                            if (parent instanceof wv9) {
                                wv9Var = (wv9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        wv9Var = (wv9) U2;
                    }
                    if (wv9Var instanceof e5c) {
                        U2.setSelection(U2.getSelectionEnd());
                        z = ny9Var.i0((e5c) wv9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = U2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                v2aVar = null;
                                break;
                            }
                            if (parent2 instanceof v2a) {
                                v2aVar = (v2a) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (v2aVar != null) {
                            int i4 = U2 == v2aVar.getAuthorEditText() ? 1 : 0;
                            U2.setSelection(U2.getSelectionEnd());
                            z = ny9Var.i0(v2aVar, i4, 0, length);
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
            mn0 mn0Var = (mn0) arrayList.get(i5);
            long j = mn0Var.t;
            if (j != 0) {
                ny9Var.W(i5, x2a.l((TL_iv.RichText) this.x3.get(Long.valueOf(j))));
            } else {
                ny9Var.W(i5, v2a.y(mn0Var.b));
                if (v2a.n(mn0Var.b)) {
                    String l2 = x2a.l(v2a.i(mn0Var.b));
                    if (!l2.isEmpty()) {
                        ny9Var.w0.put(65536 + i5, f5c.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        mn0 mn0Var2 = (mn0) arrayList.get(size);
        String l3 = (mn0Var2.t == 0 && v2a.n(mn0Var2.b)) ? x2a.l(v2a.i(mn0Var2.b)) : "";
        if (l3.isEmpty()) {
            ny9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (ny9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= ny9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = ny9Var.F.getChildAt(i6);
                    if (childAt instanceof e5c) {
                        e5c e5cVar2 = (e5c) childAt;
                        if (ny9Var.c0(e5cVar2) == size) {
                            e5cVar = e5cVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            ny9Var.W = e5cVar;
            ny9Var.u = 0;
            ny9Var.v = length2;
            ny9Var.p0 = 0;
            ny9Var.s0 = size;
            ny9Var.q0 = 0;
            ny9Var.t0 = 1;
            ny9Var.r0 = 0;
            ny9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            ny9Var.B0 = 0;
            ny9Var.D0 = 0;
            ny9Var.C0 = 0;
            q5c q5cVar2 = ny9Var.C;
            if (q5cVar2 != null) {
                q5cVar2.setVisibility(0);
            }
            ny9Var.S();
            ny9Var.v();
            ny9Var.t();
            cn.r(tsbVar);
            cn.g3(tsbVar);
            hof hofVar2 = ny9Var.D;
            if (hofVar2 != null) {
                hofVar2.a(true);
            }
        }
        return true;
    }

    public final void f2(qh7 qh7Var) {
        TLRPC.Document I0;
        if (qh7Var == null || (I0 = qh7Var.I0()) == null) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        mn0 mn0Var = new mn0(pageblockaudio, 0, 0);
        ld7 ld7Var = new ld7();
        mn0Var.g = ld7Var;
        ld7Var.c = true;
        long j = I0.id;
        boolean z = j == 0 || I0.dc_id == 0 || I0.access_hash == 0;
        if (z) {
            TLRPC.Message message = qh7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ld7 ld7Var2 = mn0Var.g;
            ld7Var2.i = I0;
            ld7Var2.e = str;
            ld7Var2.a = (byte) 1;
            ld7Var2.f = 0.0f;
        } else {
            ld7Var.h = I0;
            ld7Var.i = I0;
            ld7Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        z3(mn0Var);
        if (z) {
            ld7 ld7Var3 = mn0Var.g;
            String str2 = ld7Var3.e;
            IdentityHashMap identityHashMap = this.k4;
            d0a d0aVar = (d0a) identityHashMap.remove(ld7Var3);
            if (d0aVar != null) {
                d0aVar.b();
            }
            d0a d0aVar2 = new d0a(this.q3, str2, I0, new ly9(this, ld7Var3, mn0Var));
            identityHashMap.put(ld7Var3, d0aVar2);
            d0aVar2.d();
        }
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        this.s3.onContentChanged();
    }

    public final boolean f3() {
        ArrayList arrayList = this.w3;
        mn0 mn0Var = arrayList.isEmpty() ? null : (mn0) y50.g(1, arrayList);
        if (mn0Var != null && !J3(mn0Var.b) && !mn0Var.i && !C3(mn0Var) && !P2(mn0Var.b)) {
            if (!(L1(mn0Var) instanceof v2a)) {
                return false;
            }
            j3(mn0Var);
            return true;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mn0Var2);
        this.j3.O(false);
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        post(new vx9(this, mn0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.h();
        }
        this.s3.y();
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
        l2a m;
        int lineForVertical3;
        if (view != 0) {
            ny9 ny9Var = this.y3;
            if (!ny9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof v2a) {
                    v2a v2aVar = (v2a) view;
                    pw9 pw9Var = v2aVar.h;
                    pw9 pw9Var2 = v2aVar.f;
                    LinearLayout linearLayout = v2aVar.b;
                    if (v2a.x(pw9Var2, pw9Var2.getLeft() + linearLayout.getLeft(), pw9Var2.getTop() + linearLayout.getTop(), left, top) || (pw9Var.getVisibility() == 0 && v2a.x(pw9Var, pw9Var.getLeft(), pw9Var.getTop(), left, top))) {
                        ny9Var.j0(v2aVar, left, top);
                        ny9Var.k0();
                        return true;
                    }
                } else if (view instanceof i2a) {
                    i2a i2aVar = (i2a) view;
                    h2a h2aVar = i2aVar.x;
                    ez9 ez9Var = i2aVar.s;
                    k2a k2aVar = i2aVar.w;
                    TL_iv.pageTableCell o = i2aVar.o(left, top);
                    if (o != null && (m = k2aVar.m(o)) != null) {
                        pw9 pw9Var3 = m.a;
                        int scrollX = ez9Var.getScrollX() + (((left - ez9Var.getLeft()) - h2aVar.getLeft()) - k2aVar.getLeft());
                        int top2 = ((top - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
                        int left2 = (scrollX - m.getLeft()) - pw9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - pw9Var3.getTop();
                        Layout layout = pw9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - pw9Var3.getPaddingTop();
                            int paddingLeft = left2 - pw9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    pw9 pw9Var4 = i2aVar.r;
                    Layout layout2 = pw9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (pw9Var4.getPaddingLeft() + pw9Var4.getLeft());
                        int paddingTop2 = top - (pw9Var4.getPaddingTop() + pw9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof wv9) {
                    if (((wv9) view).a(left, top)) {
                        ny9Var.j0(view, left, top);
                        ny9Var.k0();
                        return true;
                    }
                } else if (view instanceof dw9) {
                    dw9 dw9Var = (dw9) view;
                    pw9 pw9Var5 = dw9Var.d;
                    Layout layout3 = pw9Var5.getLayout();
                    if (layout3 != null && pw9Var5.length() != 0) {
                        int paddingLeft3 = left - (pw9Var5.getPaddingLeft() + pw9Var5.getLeft());
                        int paddingTop3 = top - (pw9Var5.getPaddingTop() + pw9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = cn.M(24.0f);
                            int max = Math.max(0, (pw9Var5.getWidth() - pw9Var5.getPaddingLeft()) - pw9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                ny9Var.j0(dw9Var, left, top);
                                ny9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof tz9) {
                    tz9 tz9Var = (tz9) view;
                    if (tz9Var.x != null) {
                        int[] iArr = new int[4];
                        tz9Var.j(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            ny9Var.j0(view, left, top);
                            ny9Var.k0();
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

    public final void g3(mn0 mn0Var, boolean z) {
        View L1 = L1(mn0Var);
        if (!(L1 instanceof a2a)) {
            h3(mn0Var, z);
            return;
        }
        pw9 pw9Var = ((a2a) L1).r;
        pw9Var.P();
        pw9Var.setSelection(z ? pw9Var.length() : 0);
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
        pw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        ny9 ny9Var = this.y3;
        if (Q3) {
            int i = ny9Var.p0;
            int i2 = ny9Var.q0;
            if (i2 != ny9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = hd9.y(ny9Var.r0, ny9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = hd9.w(ny9Var.r0, ny9Var.u0, length5, 0))) {
                return;
            }
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            if (x2a.h(Z4.getText(), y5, w5)) {
                x2a.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                y4();
            }
            Z4.Y1 = y5;
            Z4.Z1 = w5;
            Z4.D();
            return;
        }
        if (D3()) {
            int i3 = ny9Var.p0;
            pw9 N2 = N2(i3);
            if (N2 == null || (y4 = hd9.y(ny9Var.r0, ny9Var.u0, (length4 = N2.length()), 0)) >= (w4 = hd9.w(ny9Var.r0, ny9Var.u0, length4, 0))) {
                return;
            }
            ox9 ox9Var3 = this.U3;
            if (ox9Var3 != null) {
                ox9Var3.d();
            }
            if (x2a.h(N2.getText(), y4, w4)) {
                x2a.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                ox9 ox9Var4 = this.U3;
                if (ox9Var4 != null) {
                    ox9Var4.h();
                }
                y4();
            }
            N2.Y1 = y4;
            N2.Z1 = w4;
            N2.D();
            return;
        }
        if (B3()) {
            int i4 = ny9Var.p0;
            pw9 x2 = x2(i4);
            if (x2 == null || (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = x2.length()), 0)) >= (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                return;
            }
            ox9 ox9Var5 = this.U3;
            if (ox9Var5 != null) {
                ox9Var5.d();
            }
            if (x2a.h(x2.getText(), y3, w3)) {
                x2a.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                ox9 ox9Var6 = this.U3;
                if (ox9Var6 != null) {
                    ox9Var6.h();
                }
                y4();
            }
            x2.Y1 = y3;
            x2.Z1 = w3;
            x2.D();
            return;
        }
        if (L3()) {
            int i5 = ny9Var.p0;
            pw9 t4 = t4(i5);
            if (t4 == null || (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = t4.length()), 0)) >= (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                return;
            }
            ox9 ox9Var7 = this.U3;
            if (ox9Var7 != null) {
                ox9Var7.d();
            }
            if (x2a.h(t4.getText(), y2, w2)) {
                x2a.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                ox9 ox9Var8 = this.U3;
                if (ox9Var8 != null) {
                    ox9Var8.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t4.D();
            return;
        }
        v2a R4 = R4();
        if (R4 == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
            return;
        }
        ox9 ox9Var9 = this.U3;
        if (ox9Var9 != null) {
            ox9Var9.d();
        }
        if (x2a.h(R4.getEditText().getText(), y, w)) {
            x2a.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            ox9 ox9Var10 = this.U3;
            if (ox9Var10 != null) {
                ox9Var10.h();
            }
            y4();
        }
        pw9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        R4.getEditText().D();
    }

    public final void g5(mn0 mn0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.w3;
        if (arrayList.indexOf(mn0Var2) < 0 || C3(mn0Var2) || mn0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = mn0Var2.b;
        if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
            v2a z22 = z2(arrayList.indexOf(mn0Var2));
            v2a.b(pageBlock, z22 != null ? z22.getEditText().getText() : v2a.z(mn0Var2.b));
            TL_iv.RichText i3 = v2a.i(mn0Var2.b);
            if (i3 != null && v2a.i(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                }
            }
        }
        d5(mn0Var2, pageBlock, i, i2, z, z2);
    }

    public pw9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof pw9) {
            return (pw9) findFocus;
        }
        return null;
    }

    public pz9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public f5c getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            mn0 mn0Var = new mn0(pageblockdocument, 0, 0);
            ld7 ld7Var = new ld7();
            mn0Var.g = ld7Var;
            ld7Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                ld7Var.h = document;
                ld7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !bs1.t(str)) {
                    return;
                }
                ld7 ld7Var2 = mn0Var.g;
                ld7Var2.h = document;
                ld7Var2.e = str;
                ld7Var2.a = (byte) 1;
                ld7Var2.f = 0.0f;
            }
            z3(mn0Var);
            if (z) {
                ld7 ld7Var3 = mn0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                d0a d0aVar = (d0a) identityHashMap.remove(ld7Var3);
                if (d0aVar != null) {
                    d0aVar.b();
                }
                d0a d0aVar2 = new d0a(this.q3, str, document, new ky9(this, ld7Var3, mn0Var, str));
                identityHashMap.put(ld7Var3, d0aVar2);
                d0aVar2.d();
            }
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(mn0 mn0Var, boolean z) {
        View L1 = L1(mn0Var);
        if (!(L1 instanceof i2a)) {
            if (z && (L1 instanceof v2a)) {
                v2a v2aVar = (v2a) L1;
                if (v2aVar.l()) {
                    v2aVar.f();
                    return;
                }
            }
            pw9 X3 = X3(L1);
            if (X3 == null) {
                i3(mn0Var);
                return;
            }
            X3.P();
            if (z) {
                X3.setSelection(X3.length());
                return;
            }
            return;
        }
        i2a i2aVar = (i2a) L1;
        pw9 pw9Var = i2aVar.r;
        f2c f2cVar = i2aVar.J;
        if (f2cVar != null) {
            if (!z) {
                pw9Var.P();
                pw9Var.setSelection(0);
            } else {
                if (f2cVar.g.isEmpty()) {
                    return;
                }
                l2a m = i2aVar.w.m((TL_iv.pageTableCell) y50.g(1, i2aVar.J.g));
                if (m != null) {
                    pw9 pw9Var2 = m.a;
                    pw9Var2.P();
                    pw9Var2.setSelection(pw9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h4(int i) {
        ox9 ox9Var;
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
        ox9 ox9Var2;
        int i4;
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w()) {
            return;
        }
        boolean Q3 = Q3();
        yy9 yy9Var = this.s3;
        int i5 = 0;
        if (Q3) {
            int i6 = ny9Var.p0;
            int i7 = ny9Var.q0;
            int i8 = ny9Var.t0;
            int i9 = ny9Var.r0;
            int i10 = ny9Var.u0;
            boolean P3 = P3(i, i6, i7, i9, i8, i10);
            int B2 = !P3 ? B2(i) : 0;
            ox9 ox9Var3 = this.U3;
            if (ox9Var3 != null) {
                ox9Var3.d();
            }
            this.T3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                pw9 Z4 = Z4(i6, i11);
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
            if (z2 && (ox9Var2 = this.U3) != null) {
                ox9Var2.h();
            }
            yy9Var.y();
            if (z2) {
                y4();
                return;
            }
            return;
        }
        if (D3()) {
            int i15 = ny9Var.p0;
            pw9 N2 = N2(i15);
            if (N2 == null || (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = N2.length()), 0)) >= (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (N2.c(y3, w3) & i) == 0;
            ox9 ox9Var4 = this.U3;
            if (ox9Var4 != null) {
                ox9Var4.d();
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
            ox9 ox9Var5 = this.U3;
            if (ox9Var5 != null) {
                ox9Var5.h();
            }
            yy9Var.y();
            y4();
            return;
        }
        if (B3()) {
            int i16 = ny9Var.p0;
            pw9 x2 = x2(i16);
            if (x2 == null || (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = x2.length()), 0)) >= (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (x2.c(y2, w2) & i) == 0;
            int B23 = z4 ? B2(i) : 0;
            ox9 ox9Var6 = this.U3;
            if (ox9Var6 != null) {
                ox9Var6.d();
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
            ox9 ox9Var7 = this.U3;
            if (ox9Var7 != null) {
                ox9Var7.h();
            }
            yy9Var.y();
            y4();
            return;
        }
        boolean L3 = L3();
        int i17 = ny9Var.p0;
        if (L3) {
            pw9 t4 = t4(i17);
            if (t4 == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = t4.length()), 0)) >= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (t4.c(y, w) & i) == 0;
            int B24 = z5 ? B2(i) : 0;
            ox9 ox9Var8 = this.U3;
            if (ox9Var8 != null) {
                ox9Var8.d();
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
            ox9 ox9Var9 = this.U3;
            if (ox9Var9 != null) {
                ox9Var9.h();
            }
            yy9Var.y();
            y4();
            return;
        }
        int i18 = ny9Var.s0;
        int i19 = ny9Var.r0;
        int i20 = ny9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.A4.size()) {
            return;
        }
        int i21 = i;
        boolean O3 = O3(i21, i17, i19, i18, i20);
        boolean z6 = !O3;
        int B25 = !O3 ? B2(i21) : 0;
        ox9 ox9Var10 = this.U3;
        if (ox9Var10 != null) {
            ox9Var10.d();
        }
        this.T3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            mn0 J4 = J4(i22);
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
                        v2a z22 = z2(i22);
                        if (z22 != null) {
                            ev4 styleDelegate = z22.getStyleDelegate();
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
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(v2a.z(J4.b));
                            if (O3 || B25 == 0) {
                                i2 = B25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = B25;
                                i3 = max3;
                                x2a.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            x2a.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            v2a.b(J4.b, spannableStringBuilder);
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
        if (z8 && (ox9Var = this.U3) != null) {
            ox9Var.h();
        }
        yy9Var.y();
        if (z8) {
            y4();
        }
    }

    public final void h5(mn0 mn0Var, TL_iv.PageBlock pageBlock) {
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 == null) {
            return;
        }
        g5(mn0Var2, pageBlock, mn0Var2.c, mn0Var2.d, mn0Var2.e, mn0Var2.f);
    }

    public final void i2(Uri uri) {
        if (uri != null) {
            mn0 mn0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.C4;
            this.C4 = i - 1;
            Utilities.e.b(new ie5(this, uri, startsWith, str2, i, mn0Var));
        }
    }

    public final void i3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            ((v2a) L1).A();
        } else if (L1 instanceof dw9) {
            ((dw9) L1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i4(View view) {
        az9 az9Var;
        pw9 editText;
        pw9 pw9Var;
        zy9 zy9Var = null;
        if (p2()) {
            boolean Q3 = Q3();
            ny9 ny9Var = this.y3;
            if (Q3) {
                int i = ny9Var.p0;
                int i2 = ny9Var.q0;
                if (i2 == ny9Var.t0) {
                    editText = Z4(i, i2);
                    pw9Var = editText;
                    if (pw9Var != null) {
                        int length = pw9Var.length();
                        az9Var = this;
                        zy9Var = new zy9(az9Var, pw9Var, hd9.y(ny9Var.r0, ny9Var.u0, length, 0), hd9.w(ny9Var.r0, ny9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(ny9Var.p0);
                } else if (B3()) {
                    editText = x2(ny9Var.p0);
                } else if (L3()) {
                    editText = t4(ny9Var.p0);
                } else {
                    v2a R4 = R4();
                    if (R4 != null) {
                        editText = R4.getEditText();
                    }
                }
                pw9Var = editText;
                if (pw9Var != null) {
                }
            }
            if (zy9Var == null) {
                az9Var.t3(false);
                az9Var.s3.S(zy9Var, view);
                return;
            }
            return;
        }
        az9Var = this;
        if (zy9Var == null) {
        }
    }

    public final void i5(mn0 mn0Var, int i) {
        if (mn0Var == null) {
            mn0Var = j5();
        }
        mn0 mn0Var2 = mn0Var;
        if (mn0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(mn0Var2, mn0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mn0Var2.c);
        int max2 = i == 2 ? Math.max(1, mn0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = mn0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        g5(mn0Var2, pageBlock, max, max2, z, z && mn0Var2.f);
    }

    public final void j2(l17 l17Var) {
        az9 az9Var;
        String str = l17Var.h;
        if (str == null) {
            str = l17Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        boolean c = zz9.c(l17Var);
        mn0 mn0Var = new mn0((l17Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        mn0Var.g = Z3(l17Var, str2);
        z3(mn0Var);
        ld7 ld7Var = mn0Var.g;
        if (c) {
            W4(mn0Var, ld7Var, l17Var);
            az9Var = this;
        } else {
            az9Var = this;
            az9Var.X4(mn0Var, ld7Var, str2, l17Var.b, l17Var.F, l17Var.G, l17Var.E);
        }
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        az9Var.s3.onContentChanged();
    }

    public final void j3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            v2a v2aVar = (v2a) L1;
            v2aVar.A();
            pw9 editText = v2aVar.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (L1 instanceof dw9) {
            dw9 dw9Var = (dw9) L1;
            dw9Var.d.P();
            pw9 editText2 = dw9Var.getEditText();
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
        pw9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        yy9 yy9Var = this.s3;
        ny9 ny9Var = this.y3;
        if (Q3) {
            int i = ny9Var.p0;
            int i2 = ny9Var.q0;
            if (i2 != ny9Var.t0 || (Z4 = Z4(i, i2)) == null || (y5 = hd9.y(ny9Var.r0, ny9Var.u0, (length5 = Z4.length()), 0)) >= (w5 = hd9.w(ny9Var.r0, ny9Var.u0, length5, 0))) {
                return;
            }
            boolean h = x2a.h(Z4.getText(), y5, w5);
            ox9 ox9Var = this.U3;
            if (h) {
                if (ox9Var != null) {
                    ox9Var.d();
                }
                x2a.n(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                yy9Var.y();
                y4();
                return;
            }
            if (ox9Var != null) {
                ox9Var.d();
            }
            if (x2a.g(Z4.getText(), y5, w5)) {
                x2a.m(Z4.getText(), y5, w5);
                Z4.f();
                p4(i, i2);
                ox9 ox9Var3 = this.U3;
                if (ox9Var3 != null) {
                    ox9Var3.h();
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
            int i3 = ny9Var.p0;
            pw9 N2 = N2(i3);
            if (N2 == null || (y4 = hd9.y(ny9Var.r0, ny9Var.u0, (length4 = N2.length()), 0)) >= (w4 = hd9.w(ny9Var.r0, ny9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = x2a.h(N2.getText(), y4, w4);
            ox9 ox9Var4 = this.U3;
            if (h2) {
                if (ox9Var4 != null) {
                    ox9Var4.d();
                }
                x2a.n(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                ox9 ox9Var5 = this.U3;
                if (ox9Var5 != null) {
                    ox9Var5.h();
                }
                yy9Var.y();
                y4();
                return;
            }
            if (ox9Var4 != null) {
                ox9Var4.d();
            }
            if (x2a.g(N2.getText(), y4, w4)) {
                x2a.m(N2.getText(), y4, w4);
                N2.f();
                n4(i3);
                ox9 ox9Var6 = this.U3;
                if (ox9Var6 != null) {
                    ox9Var6.h();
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
            int i4 = ny9Var.p0;
            pw9 x2 = x2(i4);
            if (x2 == null || (y3 = hd9.y(ny9Var.r0, ny9Var.u0, (length3 = x2.length()), 0)) >= (w3 = hd9.w(ny9Var.r0, ny9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = x2a.h(x2.getText(), y3, w3);
            ox9 ox9Var7 = this.U3;
            if (h3) {
                if (ox9Var7 != null) {
                    ox9Var7.d();
                }
                x2a.n(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                ox9 ox9Var8 = this.U3;
                if (ox9Var8 != null) {
                    ox9Var8.h();
                }
                yy9Var.y();
                y4();
                return;
            }
            if (ox9Var7 != null) {
                ox9Var7.d();
            }
            if (x2a.g(x2.getText(), y3, w3)) {
                x2a.m(x2.getText(), y3, w3);
                x2.f();
                m4(i4);
                ox9 ox9Var9 = this.U3;
                if (ox9Var9 != null) {
                    ox9Var9.h();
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
            int i5 = ny9Var.p0;
            pw9 t4 = t4(i5);
            if (t4 == null || (y2 = hd9.y(ny9Var.r0, ny9Var.u0, (length2 = t4.length()), 0)) >= (w2 = hd9.w(ny9Var.r0, ny9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = x2a.h(t4.getText(), y2, w2);
            ox9 ox9Var10 = this.U3;
            if (h4) {
                if (ox9Var10 != null) {
                    ox9Var10.d();
                }
                x2a.n(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                ox9 ox9Var11 = this.U3;
                if (ox9Var11 != null) {
                    ox9Var11.h();
                }
                yy9Var.y();
                y4();
                return;
            }
            if (ox9Var10 != null) {
                ox9Var10.d();
            }
            if (x2a.g(t4.getText(), y2, w2)) {
                x2a.m(t4.getText(), y2, w2);
                t4.f();
                o4(i5);
                ox9 ox9Var12 = this.U3;
                if (ox9Var12 != null) {
                    ox9Var12.h();
                }
                y4();
            }
            t4.Y1 = y2;
            t4.Z1 = w2;
            t3(false);
            P4(t4);
            return;
        }
        v2a R4 = R4();
        if (R4 == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = x2a.h(R4.getEditText().getText(), y, w);
        ox9 ox9Var13 = this.U3;
        if (h5) {
            if (ox9Var13 != null) {
                ox9Var13.d();
            }
            x2a.n(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            ox9 ox9Var14 = this.U3;
            if (ox9Var14 != null) {
                ox9Var14.h();
            }
            yy9Var.y();
            y4();
            return;
        }
        if (ox9Var13 != null) {
            ox9Var13.d();
        }
        if (x2a.g(R4.getEditText().getText(), y, w)) {
            x2a.m(R4.getEditText().getText(), y, w);
            R4.getEditText().f();
            R4.w();
            ox9 ox9Var15 = this.U3;
            if (ox9Var15 != null) {
                ox9Var15.h();
            }
            y4();
        }
        pw9 editText = R4.getEditText();
        editText.Y1 = y;
        editText.Z1 = w;
        t3(false);
        P4(R4.getEditText());
    }

    public final mn0 j5() {
        ny9 ny9Var;
        int i;
        mn0 V2 = V2();
        return (V2 == null && (ny9Var = this.y3) != null && ny9Var.w() && (i = ny9Var.p0) == ny9Var.s0) ? J4(i) : V2;
    }

    public final void k2(i2a i2aVar) {
        i2a i2aVar2 = this.t4;
        if (i2aVar2 != null && i2aVar2 != i2aVar) {
            LinkedHashSet linkedHashSet = i2aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                i2aVar2.w.invalidate();
                i2aVar2.v();
            }
        }
        this.t4 = i2aVar;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        i2aVar.setCellSelectionListener(this.x4);
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w()) {
            ny9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof v2a) {
            v2a v2aVar = (v2a) L1;
            v2aVar.A();
            v2aVar.getEditText().setSelection(0);
        } else if (L1 instanceof dw9) {
            dw9 dw9Var = (dw9) L1;
            dw9Var.d.P();
            dw9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        pw9 editText;
        Runnable rx9Var;
        int length;
        final int y;
        final int w;
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (Q3()) {
            int i = ny9Var.p0;
            int i2 = ny9Var.q0;
            if (i2 != ny9Var.t0) {
                return;
            }
            editText = Z4(i, i2);
            rx9Var = new yx9(this, i, i2, (byte) 1);
        } else if (D3()) {
            int i3 = ny9Var.p0;
            editText = N2(i3);
            rx9Var = new qx9(this, i3, b2);
        } else if (B3()) {
            int i4 = ny9Var.p0;
            editText = x2(i4);
            rx9Var = new qx9(this, i4, b);
        } else if (L3()) {
            int i5 = ny9Var.p0;
            editText = t4(i5);
            rx9Var = new qx9(this, i5, (byte) 2);
        } else {
            v2a R4 = R4();
            if (R4 == null) {
                return;
            }
            editText = R4.getEditText();
            rx9Var = new rx9(R4, b2);
        }
        final pw9 pw9Var = editText;
        final Runnable runnable = rx9Var;
        if (pw9Var == null || (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = pw9Var.length()), 0)) > (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
            return;
        }
        Editable text = pw9Var.getText();
        int i6 = yy6.h;
        String str = null;
        if (text != null) {
            yy6[] yy6VarArr = (yy6[]) text.getSpans(y, w, yy6.class);
            if (yy6VarArr.length > 0) {
                str = yy6VarArr[0].a;
            }
        }
        if (str == null) {
            str = pw9Var.getText().subSequence(y, w).toString();
        }
        final float M = cn.M(xwa.S0 + 4);
        int i7 = d7c.A6;
        z6c z6cVar = this.r3;
        final int u0 = d7c.u0(i7, z6cVar);
        ob2.o0(getContext(), str, new cxc() { // from class: dy9
            @Override // cxc
            public final void a(Object obj) {
                yy6 a;
                String str2 = (String) obj;
                az9 az9Var = az9.this;
                az9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = yy6.a(str2, u0, M)) == null) {
                    return;
                }
                ox9 ox9Var = az9Var.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                ny9 ny9Var2 = az9Var.y3;
                if (ny9Var2 != null) {
                    ny9Var2.e(false);
                }
                pw9 pw9Var2 = pw9Var;
                pw9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = pw9Var2.getText();
                int max = Math.max(0, Math.min(y, text2.length()));
                text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                runnable.run();
                ox9 ox9Var2 = az9Var.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
                az9Var.s3.onContentChanged();
                int min = Math.min(max + 1, pw9Var2.length());
                pw9Var2.P();
                az9Var.post(new cy9(pw9Var2, min, (byte) 3));
            }
        }, z6cVar);
    }

    public final void k5(float f, float f2) {
        TL_iv.pageTableCell o;
        i2a i2aVar = this.t4;
        if (!this.M3 || i2aVar == null || this.I3 != i2aVar || (o = i2aVar.o((int) ((f - i2aVar.getLeft()) - getLeft()), (int) ((f2 - i2aVar.getTop()) - getTop()))) == null || o == this.P3) {
            return;
        }
        this.P3 = o;
        i2aVar.y(this.O3, o);
    }

    public final ry9 l2() {
        int i;
        int i2;
        ny9 ny9Var = this.y3;
        if (ny9Var == null || !ny9Var.w() || L3()) {
            return null;
        }
        mn0 J4 = J4(ny9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(ny9Var.s0));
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
            mn0 mn0Var = (mn0) arrayList.get(i3);
            if (mn0Var.i || C3(mn0Var)) {
                return null;
            }
        }
        return new ry9(this, i, i2, ny9Var.r0, ny9Var.u0);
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
        az9 az9Var;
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
            ny9 ny9Var = this.y3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    G4 = G4(hz9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    az9Var = this;
                }
                if (!G4.isEmpty()) {
                    ArrayList arrayList = this.w3;
                    az9Var = this;
                    try {
                        if (az9Var.U4(arrayList.indexOf(J4(ny9Var.p0)), arrayList.indexOf(J4(ny9Var.s0)), ny9Var.r0, ny9Var.u0, G4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            az9Var.x3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        rk4.g(e, true);
                        coerceToText = itemAt.coerceToText(az9Var.getContext());
                        if (coerceToText == null) {
                        }
                        az9Var.b2(ny9Var.p0, ny9Var.r0, ny9Var.s0, ny9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(az9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    az9Var.b2(ny9Var.p0, ny9Var.r0, ny9Var.s0, ny9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            az9Var = this;
            coerceToText = itemAt.coerceToText(az9Var.getContext());
            if (coerceToText == null) {
            }
            az9Var.b2(ny9Var.p0, ny9Var.r0, ny9Var.s0, ny9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        ny9 ny9Var2 = this.y3;
        if (!isEmpty) {
        }
        az9Var = this;
        coerceToText = itemAt.coerceToText(az9Var.getContext());
        if (coerceToText == null) {
        }
        az9Var.b2(ny9Var2.p0, ny9Var2.r0, ny9Var2.s0, ny9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void l5() {
        v2a v2aVar;
        mn0 mn0Var;
        s2a s2aVar;
        eo9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof v2a) && (mn0Var = (v2aVar = (v2a) childAt).y) != null && (s2aVar = v2aVar.H) != null) {
                v2aVar.d(mn0Var, s2aVar, v2aVar.I);
            }
        }
        post(new wx9(this, itemAnimator, b));
    }

    public final int m2(int i) {
        pw9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        v2a z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        mn0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return v2a.y(J4.b).length();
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
        i2a Z2;
        int i2;
        i2a i2aVar;
        a2a a2aVar;
        mn0 mn0Var;
        int indexOf;
        boolean z2;
        int i3;
        pw9 X3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        v2a v2aVar;
        mn0 a4;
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
        mn0 V2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        ox9 ox9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        ny9 ny9Var = this.y3;
        boolean w = ny9Var.w();
        if (isCtrlPressed && !isAltPressed && (ox9Var = this.U3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    ox9Var.k();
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
            ny9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = ny9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                o5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = ny9Var.q();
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
            if (L1 instanceof v2a) {
                v2a v2aVar2 = (v2a) L1;
                pw9 editText = v2aVar2.getEditText();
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
                                    mn0 mn0Var2 = (mn0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        ny9Var.W(i22, v2a.y(((mn0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (ny9Var.i0(v2aVar2, 0, max, length2)) {
                                                KeyEvent.Callback L12 = L1(mn0Var2);
                                                if (L12 instanceof e5c) {
                                                    ny9Var.a0(0, 0, (e5c) L12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new vx9(this, mn0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (ny9Var.i0(v2aVar2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback L13 = L1(mn0Var2);
                                            if (L13 instanceof e5c) {
                                                ny9Var.a0(0, L13 instanceof v2a ? ((v2a) L13).getEditText().length() : 0, (e5c) L13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new vx9(this, mn0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && A3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = ny9Var.B0;
                                        int i26 = ny9Var.D0;
                                        int i27 = ny9Var.C0;
                                        int i28 = ny9Var.p0;
                                        int i29 = ny9Var.q0;
                                        int i30 = ny9Var.r0;
                                        int i31 = ny9Var.s0;
                                        int i32 = ny9Var.t0;
                                        int i33 = ny9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View L4 = L4(i28);
                                        if (L4 != null) {
                                            if (L4 instanceof i2a) {
                                                i2a i2aVar2 = (i2a) L4;
                                                f2c model = i2aVar2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        pw9 m = i2aVar2.m(i34);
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
                                                                                    pw9 m2 = i2aVar2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = i2aVar2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, f2c.o(pagetablecell2)) + b4;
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
                                                                            pw9 m3 = i2aVar2.m(i40);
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
                                                if (L4 instanceof v2a) {
                                                    Layout layout7 = ((v2a) L4).getEditText().getLayout();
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
                                                    if ((L4 instanceof hw9) || (L4 instanceof xz9) || (L4 instanceof kv9) || (L4 instanceof rz9) || (L4 instanceof tz9)) {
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
                                                if (L42 instanceof e5c) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = ny9Var.a0(i12, i10, (e5c) L42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new wp2(this, i11, i12, i10, (byte) 2));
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
                                        this.A3 = z6 ? ny9Var.s0 : ny9Var.p0;
                                        this.B3 = z6 ? ny9Var.u0 : ny9Var.r0;
                                        this.C3 = z6 ? ny9Var.t0 : ny9Var.q0;
                                        ny9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!ny9Var.Z() && !e5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof i2a) {
                                                        i2aVar = (i2a) childAt;
                                                        if (!i2aVar.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    i2aVar = null;
                                                }
                                            }
                                            jtc jtcVar = this.j3;
                                            if (i2aVar == null) {
                                                int indexOf3 = arrayList.indexOf(i2aVar.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!i2aVar.t()) {
                                                            int Y2 = Y2(indexOf3 + 1, 1);
                                                            if (Y2 < 0) {
                                                                mn0 mn0Var3 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mn0Var3);
                                                                jtcVar.O(false);
                                                                post(new vx9(this, mn0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new vx9(this, (mn0) arrayList.get(Y2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int Y22 = Y2(indexOf3 - 1, -1);
                                                        if (Y22 >= 0) {
                                                            post(new vx9(this, (mn0) arrayList.get(Y22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof a2a) {
                                                            a2aVar = (a2a) childAt2;
                                                            if (!a2aVar.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        a2aVar = null;
                                                    }
                                                }
                                                if (a2aVar != null) {
                                                    pw9 pw9Var = a2aVar.r;
                                                    int indexOf4 = this.A4.indexOf(a2aVar.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = pw9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(pw9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            mn0 a42 = a4(indexOf4 + i5, i5);
                                                            if (a42 == null) {
                                                                mn0 mn0Var4 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mn0Var4);
                                                                jtcVar.O(false);
                                                                post(new vx9(this, mn0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new vx9(this, a42, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (a4 = a4(indexOf4 - 1, -1)) != null) {
                                                            post(new vx9(this, a4, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof v2a) {
                                                                v2aVar = (v2a) childAt3;
                                                                if (v2aVar.getEditText().isFocused() || (v2aVar.l() && v2aVar.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof wv9) {
                                                                wv9 wv9Var = (wv9) childAt3;
                                                                if (wv9Var.getCaptionEditText().isFocused()) {
                                                                    mn0Var = wv9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof dw9) {
                                                                    dw9 dw9Var = (dw9) childAt3;
                                                                    if (dw9Var.getEditText().isFocused()) {
                                                                        mn0Var = dw9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            mn0Var = null;
                                                        }
                                                    }
                                                    mn0Var = v2aVar.getRow();
                                                    if (mn0Var != null && (indexOf = arrayList.indexOf(mn0Var)) >= 0) {
                                                        View L14 = L1(mn0Var);
                                                        boolean z8 = L14 instanceof v2a;
                                                        if (z8) {
                                                            final v2a v2aVar3 = (v2a) L14;
                                                            pw9 pw9Var2 = v2aVar3.f;
                                                            pw9 pw9Var3 = v2aVar3.h;
                                                            if (v2aVar3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!pw9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = v2aVar3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = pw9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(pw9Var2.getSelectionEnd(), pw9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (pw9Var3.getVisibility() != 0) {
                                                                            pw9Var3.setVisibility(i4);
                                                                            v2aVar3.requestLayout();
                                                                        }
                                                                        pw9Var3.P();
                                                                        final byte b5 = 1;
                                                                        pw9Var3.post(new Runnable() { // from class: m2a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                v2a v2aVar4 = v2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        pw9 pw9Var4 = v2aVar4.f;
                                                                                        Layout layout11 = pw9Var4.getLayout();
                                                                                        int length5 = pw9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        pw9Var4.setSelection(Math.max(0, Math.min(length5, pw9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        pw9 pw9Var5 = v2aVar4.h;
                                                                                        Layout layout12 = pw9Var5.getLayout();
                                                                                        int length6 = pw9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        pw9Var5.setSelection(Math.max(0, Math.min(length6, pw9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (pw9Var3.isFocused() && ((layout2 = v2aVar3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(v2aVar3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = pw9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(pw9Var3.getSelectionEnd(), pw9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        pw9Var2.P();
                                                                        pw9Var2.post(new Runnable() { // from class: m2a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                v2a v2aVar4 = v2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        pw9 pw9Var4 = v2aVar4.f;
                                                                                        Layout layout112 = pw9Var4.getLayout();
                                                                                        int length5 = pw9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        pw9Var4.setSelection(Math.max(0, Math.min(length5, pw9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        pw9 pw9Var5 = v2aVar4.h;
                                                                                        Layout layout12 = pw9Var5.getLayout();
                                                                                        int length6 = pw9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        pw9Var5.setSelection(Math.max(0, Math.min(length6, pw9Var5.length())));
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
                                                                    v2a v2aVar4 = (v2a) L14;
                                                                    X3 = (v2aVar4.l() && v2aVar4.h.isFocused()) ? v2aVar4.getAuthorEditText() : v2aVar4.getEditText();
                                                                }
                                                                if (X3 != null && (layout = X3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(X3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            mn0 a22 = a2(mn0Var, -1);
                                                                            if (a22 != null) {
                                                                                post(new vx9(this, a22, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int Y23 = Y2(i3 - 1, -1);
                                                                                if (Y23 >= 0) {
                                                                                    post(new vx9(this, (mn0) arrayList.get(Y23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        mn0 a23 = a2(mn0Var, 1);
                                                                        if (a23 != null) {
                                                                            post(new vx9(this, a23, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int Y24 = Y2(i3 + 1, 1);
                                                                            if (Y24 < 0) {
                                                                                mn0 mn0Var5 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(mn0Var5);
                                                                                jtcVar.O(false);
                                                                                post(new vx9(this, mn0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new vx9(this, (mn0) arrayList.get(Y24), (byte) 11));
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
                                            if (findFocus instanceof pw9) {
                                                if ((Z2 = Z2((r3 = (pw9) findFocus))) != null) {
                                                    if (findFocus != Z2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = ny9Var.p0;
                                            int i47 = ny9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    mn0 J4 = J4(i46);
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
                                    mn0 mn0Var22 = (mn0) arrayList2.get(i21);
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
                                        jtc jtcVar2 = this.j3;
                                        if (i2aVar == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof pw9) && (Z2 = Z2((r3 = (pw9) findFocus))) != null) {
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
        if (L4 instanceof wv9) {
            ((wv9) L4).b();
        }
    }

    public final void m5(mn0 mn0Var, String str) {
        mn0 mn0Var2;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                pageblockpreformatted.language = str;
                v2a z2 = z2(this.w3.indexOf(mn0Var));
                if (z2 != null && (mn0Var2 = z2.y) != null) {
                    z2.J(mn0Var2.b, true);
                    z2.L = null;
                    z2.B();
                }
                ox9 ox9Var2 = this.U3;
                if (ox9Var2 != null) {
                    ox9Var2.h();
                }
            }
        }
    }

    public final TL_iv.RichMessage n2() {
        if (!p3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> e3 = e3();
        if (e3.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = e3;
        richMessage.photos = G2();
        richMessage.documents = D2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0427  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n3(MotionEvent motionEvent) {
        boolean z;
        mn0 row;
        int i;
        i2a i2aVar;
        int action = motionEvent.getAction();
        byte b = 2;
        ny9 ny9Var = this.y3;
        View view = null;
        if (action == 0) {
            this.G3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.H3 = y;
            this.K3 = false;
            this.L3 = false;
            int i2 = (int) this.G3;
            int top = ((int) y) - getTop();
            i2a i2aVar2 = this.t4;
            if (i2aVar2 == null) {
                i2aVar2 = W2();
            }
            if (i2aVar2 != null && i2aVar2.getParent() == this) {
                int left = i2 - i2aVar2.getLeft();
                int top2 = top - i2aVar2.getTop();
                if (i2aVar2.r(left, top2) >= 0 || i2aVar2.p(left, top2) >= 0) {
                    view = i2aVar2;
                    this.I3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = ny9Var.w() && eventTime - this.Q3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.G3 - this.R3) <= ((float) cn.M(24.0f)) && Math.abs(this.H3 - this.S3) <= ((float) cn.M(24.0f));
                    this.Q3 = eventTime;
                    float f = this.G3;
                    this.R3 = f;
                    float f2 = this.H3;
                    this.S3 = f2;
                    if (!z && f5(this.I3, f, f2)) {
                        this.L3 = true;
                        this.Q3 = 0L;
                        tsb tsbVar = ny9Var.m0;
                        if (!ny9Var.w()) {
                            return true;
                        }
                        ny9Var.i = false;
                        ny9Var.R = false;
                        ny9Var.k = false;
                        q5c q5cVar = ny9Var.C;
                        if (q5cVar != null) {
                            q5cVar.invalidate();
                        }
                        cn.r(tsbVar);
                        cn.g3(tsbVar);
                        return true;
                    }
                    if (this.I3 != null) {
                        Runnable runnable = this.J3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        gb2 gb2Var = new gb2(this, b);
                        this.J3 = gb2Var;
                        postDelayed(gb2Var, ViewConfiguration.getLongPressTimeout());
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
            if (ny9Var.w()) {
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
                    i2a i2aVar3 = this.t4;
                    if (this.M3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.M3 = false;
                    this.O3 = null;
                    this.P3 = null;
                    this.N3 = i2aVar3 != null && i2aVar3.getSelectedCells().size() > 1;
                    if (i2aVar3 != null && !i2aVar3.L.isEmpty()) {
                        Q4(i2aVar3);
                    }
                    this.I3 = null;
                    this.L3 = false;
                    return true;
                }
                if (!this.K3 && !this.L3) {
                    View view2 = this.I3;
                    if (view2 instanceof i2a) {
                        if (o3((i2a) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.I3 = null;
                            this.L3 = false;
                            return false;
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (i2aVar = this.t4) != null) {
                    View view3 = this.I3;
                    if (view3 == i2aVar) {
                        i2a i2aVar4 = (i2a) view3;
                        TL_iv.pageTableCell o = i2aVar4.o((int) ((motionEvent.getX() - i2aVar4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - i2aVar4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.v4 >= 0 || this.w4 >= 0) {
                                R2();
                            } else {
                                LinkedHashSet linkedHashSet = i2aVar4.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                i2aVar4.w.invalidate();
                                i2aVar4.v();
                            }
                        }
                    } else if (view3 != null) {
                        R2();
                    }
                }
                boolean z2 = this.K3;
                jtc jtcVar = this.j3;
                ArrayList arrayList = this.w3;
                if (!z2 && !this.L3 && this.I3 == null && !ny9Var.w() && this.t4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int z3 = jz6.z(60.0f, view4.getHeight(), Math.max(Math.max(this.b4, this.Z3), this.a4));
                        if (y2 >= paddingTop && y2 <= z3) {
                            mn0 mn0Var = arrayList.isEmpty() ? null : (mn0) y50.g(1, arrayList);
                            if (mn0Var == null || !mn0Var.k.isEmpty() || J3(mn0Var.b) || mn0Var.i || C3(mn0Var) || P2(mn0Var.b)) {
                                ox9 ox9Var = this.U3;
                                if (ox9Var != null) {
                                    ox9Var.d();
                                }
                                mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(mn0Var2);
                                jtcVar.O(false);
                                ox9 ox9Var2 = this.U3;
                                if (ox9Var2 != null) {
                                    ox9Var2.h();
                                }
                                post(new vx9(this, mn0Var2, (byte) 18));
                            } else {
                                j3(mn0Var);
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && this.I3 == null && !ny9Var.w() && this.t4 == null) {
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
                            if (y3 >= cn.M(60.0f) + getTop() && y3 <= i) {
                                mn0 mn0Var3 = arrayList.isEmpty() ? null : (mn0) arrayList.get(0);
                                if (mn0Var3 == null || J3(mn0Var3.b) || mn0Var3.i || C3(mn0Var3) || P2(mn0Var3.b)) {
                                    ox9 ox9Var3 = this.U3;
                                    if (ox9Var3 != null) {
                                        ox9Var3.d();
                                    }
                                    mn0 mn0Var4 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, mn0Var4);
                                    jtcVar.O(false);
                                    ox9 ox9Var4 = this.U3;
                                    if (ox9Var4 != null) {
                                        ox9Var4.h();
                                    }
                                    post(new vx9(this, mn0Var4, (byte) 15));
                                } else {
                                    k3(mn0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.K3 && !this.L3 && (this.I3 instanceof tz9) && !ny9Var.w() && this.t4 == null && (row = ((tz9) this.I3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        ob2.o0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new ut9(this, pageblockmath, (byte) 4), this.r3);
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
                if ((y4 * y4) + (x3 * x3) > cn.M(8.0f) * cn.M(8.0f)) {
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
        mn0 J4 = J4(i);
        pw9 N2 = N2(i);
        if (!C3(J4) || N2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) J4.b).title = x2a.f(N2.getText());
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mn0 mn0Var;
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
            az9 az9Var = this;
            ArrayList arrayList2 = az9Var.w3;
            mn0 mn0Var2 = (mn0) arrayList2.get(i9);
            if (mn0Var2.k.size() > i8 || (i5 = mn0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((mn0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean J3 = J3(mn0Var2.b);
            if (J3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = mn0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(mn0Var2, arrayList3);
            }
            while (i11 < i7) {
                mn0 mn0Var3 = (mn0) arrayList2.get(i11);
                if (mn0Var3.k.size() > i8) {
                    break;
                }
                mn0Var = mn0Var2;
                int i12 = mn0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (mn0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        az9 az9Var2 = az9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = az9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        az9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mn0Var2 = mn0Var;
                        arrayList3 = arrayList;
                    } else if (J3(mn0Var3.b)) {
                        O2(mn0Var3, arrayList3);
                        i11++;
                        mn0Var2 = mn0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mn0Var = mn0Var2;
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
                    tL_pageListOrderedItemBlocks.num = bs1.o(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = mn0Var.e;
                    tL_pageListOrderedItemBlocks.checked = mn0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = mn0Var.e;
                    tL_pageListItemBlocks.checked = mn0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = bs1.o(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = mn0Var.e;
                tL_pageListOrderedItemText.checked = mn0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = mn0Var.e;
                tL_pageListItemText.checked = mn0Var.f;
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
    public final boolean o3(i2a i2aVar, int i, int i2) {
        f2c f2cVar;
        f2c f2cVar2;
        int r = i2aVar.r(i, i2);
        LinkedHashSet linkedHashSet = i2aVar.L;
        k2a k2aVar = i2aVar.w;
        if (r >= 0) {
            int r2 = (k2aVar.v() && r == k2aVar.k()) ? k2aVar.r() : r;
            if (i2aVar == this.t4 && (f2cVar2 = i2aVar.J) != null && r >= 0 && r2 >= r && r2 < f2cVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        f2c f2cVar3 = i2aVar.J;
                        if (i4 < f2cVar3.c) {
                            if (!linkedHashSet.contains(f2cVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                Q4(i2aVar);
                return true;
            }
            k2(i2aVar);
            f2c f2cVar4 = i2aVar.J;
            if (f2cVar4 != null && r >= 0 && r2 >= r && r2 < f2cVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        f2c f2cVar5 = i2aVar.J;
                        if (i6 < f2cVar5.c) {
                            TL_iv.pageTableCell pagetablecell = f2cVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                k2aVar.invalidate();
                i2aVar.v();
            }
            this.v4 = r;
            return true;
        }
        int p = i2aVar.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (k2aVar.u() && p == k2aVar.j()) ? k2aVar.q() : p;
        if (i2aVar == this.t4 && (f2cVar = i2aVar.J) != null && p >= 0 && q >= p && q < f2cVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    f2c f2cVar6 = i2aVar.J;
                    if (i8 < f2cVar6.b) {
                        if (!linkedHashSet.contains(f2cVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            Q4(i2aVar);
            return true;
        }
        k2(i2aVar);
        f2c f2cVar7 = i2aVar.J;
        if (f2cVar7 != null && p >= 0 && q >= p && q < f2cVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    f2c f2cVar8 = i2aVar.J;
                    if (i10 < f2cVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = f2cVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            k2aVar.invalidate();
            i2aVar.v();
        }
        this.w4 = p;
        return true;
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof v2a) {
            ((v2a) L4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        rk4.g(r0, r3);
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
        ny9 ny9Var = this.y3;
        mn0 J4 = J4(ny9Var.p0);
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(J4);
        int indexOf2 = arrayList.indexOf(J4(ny9Var.s0));
        int i4 = ny9Var.r0;
        int i5 = ny9Var.u0;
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
                    em2 em2Var = new em2((byte) 3);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    hz9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, em2Var, false, 0, hashMap);
                    em2Var.c(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        yz9.a(F2(i2, i7), E2(i2, i7));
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
                em2 em2Var2 = new em2((byte) 3);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                hz9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, em2Var2, false, 0, hashMap2);
                em2Var2.c(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            rk4.g(e, z);
            return;
        }
        str = null;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.X3);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.X3);
        this.l3 = false;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                    post(new qx9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        pw9 editText;
        int length;
        int y;
        int w;
        Editable text;
        ny9 ny9Var = this.y3;
        if (ny9Var != null && ny9Var.w() && ny9Var.p0 == ny9Var.s0) {
            if (Q3()) {
                int i = ny9Var.p0;
                int i2 = ny9Var.q0;
                if (i2 == ny9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = hd9.y(ny9Var.r0, ny9Var.u0, (length = editText.length()), 0)) < (w = hd9.w(ny9Var.r0, ny9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (oz9 oz9Var : (oz9[]) text.getSpans(y, w, oz9.class)) {
                                if (text.getSpanStart(oz9Var) >= w || text.getSpanEnd(oz9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(ny9Var.p0);
                } else if (B3()) {
                    editText = x2(ny9Var.p0);
                } else if (L3()) {
                    editText = t4(ny9Var.p0);
                } else {
                    v2a R4 = R4();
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
            mn0 mn0Var = (mn0) arrayList.get(i);
            if (!v2a.y(mn0Var.b).isEmpty()) {
                break;
            }
            if (!I3(mn0Var.b)) {
                TL_iv.PageBlock pageBlock = mn0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (ld7 ld7Var : W3(mn0Var)) {
                if (ld7Var.b() || ld7Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = mn0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = mn0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = rz9.Q;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && a5((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = mn0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void p4(int i, int i2) {
        l2a m;
        View L4 = L4(i);
        if (L4 instanceof i2a) {
            i2a i2aVar = (i2a) L4;
            if (i2 == 0) {
                i2aVar.w();
                return;
            }
            TL_iv.pageTableCell h = i2aVar.h(i2);
            if (h == null || (m = i2aVar.getGrid().m(h)) == null) {
                return;
            }
            f2c.d(h, m.a.getText());
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((mn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(mn0 mn0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mn0Var == null || (indexOf = (arrayList = this.w3).indexOf(mn0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        mn0 mn0Var2 = (mn0) arrayList.get(indexOf);
        if (mn0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = mn0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((mn0) arrayList.get(indexOf - 1)).c < mn0Var2.c) {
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
            Iterator it = W3((mn0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((ld7) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(pw9 pw9Var) {
        if (pw9Var == null) {
            return;
        }
        pw9Var.g2 = this.u3;
        pw9Var.setInlineButtonContext(this.q3);
        pw9Var.setInlineButtonClickListener(new ay9(this));
    }

    public final boolean s2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.w3;
        return i < arrayList.size() && J3(((mn0) arrayList.get(i)).b) && ((mn0) arrayList.get(i - 1)).c >= 1;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof v2a) {
                v2a v2aVar = (v2a) childAt;
                v2aVar.f.m();
                v2aVar.h.m();
            } else if (childAt instanceof i2a) {
                i2a i2aVar = (i2a) childAt;
                k2a k2aVar = i2aVar.w;
                i2aVar.r.m();
                for (int i2 = 0; i2 < k2aVar.getChildCount(); i2++) {
                    View childAt2 = k2aVar.getChildAt(i2);
                    if (childAt2 instanceof l2a) {
                        ((l2a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof wv9) {
                ((wv9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof dw9) {
                ((dw9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof v2a) || (layout = ((v2a) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(qh7 qh7Var) {
        this.t3 = qh7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, f0a.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((mn0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((mn0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        ny9 ny9Var = this.y3;
        if (ny9Var != null) {
            if (z) {
                ny9Var.e(false);
            } else {
                cn.r(ny9Var.m0);
                ny9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final pw9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof v2a) {
            return ((v2a) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(mn0 mn0Var) {
        ArrayList arrayList;
        int indexOf;
        return mn0Var != null && (indexOf = (arrayList = this.w3).indexOf(mn0Var)) >= 0 && mn0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((mn0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean u3(int i) {
        return ((mn0) this.w3.get(i)).c + 1 <= cq7.w1(this.q3).r4.p0.f() + (-6);
    }

    public final boolean v2() {
        ox9 ox9Var = this.U3;
        if (ox9Var != null) {
            return ox9Var.e || !ox9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                mn0 mn0Var = (mn0) arrayList.get(i);
                if (z) {
                    if (mn0Var.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (mn0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || s2(i)) && u3(i)) {
                        mn0 mn0Var2 = i > 0 ? (mn0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            mn0Var.c = mn0Var2.c;
                            mn0Var.d = mn0Var2.d > 0 ? 1 : 0;
                            mn0Var.e = false;
                            mn0Var.f = false;
                            return true;
                        }
                        mn0Var.c = 1;
                        if (mn0Var2 != null && mn0Var2.d > 0) {
                            i2 = 1;
                        }
                        mn0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mn0) arrayList.get(i - 1)).c >= mn0Var.c)) && u3(i)) {
                    mn0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(mn0 mn0Var, ld7 ld7Var) {
        yy9 yy9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (ld7Var != null) {
            d0a d0aVar = (d0a) identityHashMap2.remove(ld7Var);
            if (d0aVar != null) {
                d0aVar.b();
            }
            zz9 zz9Var = (zz9) identityHashMap.remove(ld7Var);
            if (zz9Var != null) {
                zz9Var.a();
            }
            ox9 ox9Var = this.U3;
            if (ox9Var != null) {
                ox9Var.d();
            }
            A4(mn0Var, ld7Var);
            ox9 ox9Var2 = this.U3;
            if (ox9Var2 != null) {
                ox9Var2.h();
            }
            yy9Var.onContentChanged();
            return;
        }
        for (ld7 ld7Var2 : W3(mn0Var)) {
            d0a d0aVar2 = (d0a) identityHashMap2.remove(ld7Var2);
            if (d0aVar2 != null) {
                d0aVar2.b();
            }
            zz9 zz9Var2 = (zz9) identityHashMap.remove(ld7Var2);
            if (zz9Var2 != null) {
                zz9Var2.a();
            }
        }
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(mn0Var);
        if (indexOf >= 0) {
            ox9 ox9Var3 = this.U3;
            if (ox9Var3 != null) {
                ox9Var3.d();
            }
            arrayList.remove(indexOf);
            this.j3.O(true);
            ox9 ox9Var4 = this.U3;
            if (ox9Var4 != null) {
                ox9Var4.h();
            }
        }
        yy9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        mn0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i != i2) {
                w4(i, i2, z);
                return;
            }
            I2 = (mn0) this.w3.get(i);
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
                ox9 ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.d();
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
                    mn0 mn0Var = (mn0) arrayList.get(i);
                    if (mn0Var.c >= 1 && (i == 0 || ((mn0) arrayList.get(i - 1)).c < mn0Var.c)) {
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
                    if (findFocus() instanceof pw9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    ox9 ox9Var2 = this.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final pw9 x2(int i) {
        KeyEvent.Callback L4 = L4(i);
        if (L4 instanceof wv9) {
            return ((wv9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(mn0 mn0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mn0Var.k;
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
                mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                mn0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mn0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = z1a.b;
                yrc M = yrc.M(z1a.class);
                M.H = mn0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(mn0Var2);
            }
        }
    }

    public final void x4(mn0 mn0Var) {
        View L1 = L1(mn0Var);
        if (L1 instanceof xz9) {
            xz9 xz9Var = (xz9) L1;
            ArrayList arrayList = xz9Var.H;
            if (xz9Var.a != null) {
                xz9Var.p();
                if (xz9Var.d0 >= arrayList.size()) {
                    xz9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                xz9Var.q(false);
                xz9Var.requestLayout();
                xz9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        mn0 mn0Var;
        int i2;
        ArrayList arrayList = this.w3;
        mn0 mn0Var2 = (mn0) arrayList.get(i);
        int i3 = mn0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        mn0Var2.c = i4;
        if (i4 == 0) {
            mn0Var2.d = 0;
            mn0Var2.e = false;
            mn0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (mn0Var = (mn0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                mn0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y3() {
        ox9 ox9Var;
        ox9 ox9Var2 = this.U3;
        if (ox9Var2 != null) {
            ox9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        mn0 mn0Var = new mn0(pageblockdetails, 0, 0);
        mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        mn0 mn0Var3 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        mn0Var3.i = true;
        mn0 V2 = V2();
        ArrayList arrayList = this.w3;
        int indexOf = V2 != null ? arrayList.indexOf(V2) : -1;
        if (V2 != null) {
            TL_iv.PageBlock pageBlock = V2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && !V2.i && v2a.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, mn0Var3);
                arrayList.add(indexOf, mn0Var2);
                arrayList.add(indexOf, mn0Var);
                this.j3.O(false);
                ox9Var = this.U3;
                if (ox9Var != null) {
                    ox9Var.h();
                }
                post(new vx9(this, mn0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, mn0Var3);
        arrayList.add(indexOf, mn0Var2);
        arrayList.add(indexOf, mn0Var);
        this.j3.O(false);
        ox9Var = this.U3;
        if (ox9Var != null) {
        }
        post(new vx9(this, mn0Var, (byte) 19));
    }

    public final void y4() {
        post(new gb2(this, (byte) 3));
    }

    public final v2a z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (m instanceof v2a) {
            return (v2a) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z3(mn0 mn0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = mn0Var.k;
        mn0 V2 = V2();
        if (V2 == null) {
            V2 = this.n4;
        }
        ArrayList arrayList2 = this.w3;
        int indexOf3 = V2 != null ? arrayList2.indexOf(V2) : -1;
        if (indexOf3 < 0 || !(V2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = zv9.a();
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
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && V2.g == null && v2a.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, mn0Var);
                this.n4 = mn0Var;
                indexOf = arrayList2.indexOf(mn0Var);
                if (indexOf < arrayList2.size() - 1 || J3(((mn0) arrayList2.get(indexOf + 1)).b)) {
                    mn0 mn0Var2 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        mn0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, mn0Var2);
                }
                this.j3.O(!z);
                indexOf2 = arrayList2.indexOf(mn0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || J3(((mn0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new vx9(this, (mn0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, mn0Var);
        } else {
            arrayList2.add(mn0Var);
        }
        this.n4 = mn0Var;
        indexOf = arrayList2.indexOf(mn0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        mn0 mn0Var22 = new mn0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, mn0Var22);
        this.j3.O(!z);
        indexOf2 = arrayList2.indexOf(mn0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mn0 mn0Var = (mn0) arrayList.get(max);
            if (mn0Var.c > 0) {
                View L1 = L1(mn0Var);
                if (L1 instanceof v2a) {
                    ((v2a) L1).F();
                }
            }
        }
    }
}
